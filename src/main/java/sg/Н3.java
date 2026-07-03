package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import catlavan.util.DirectBufferMemoryTracker;
import com.google.common.base.Charsets;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.EnumSet;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.stb.STBImage;
import org.lwjgl.stb.STBImageResize;
import org.lwjgl.stb.STBImageWrite;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class Н3 implements AutoCloseable {
   Ю7 pixelFormat;
   int width;
   long imagePointer;
   long size;
   int height;
   boolean stbiPointer;
   static Set OPEN_OPTIONS;
   Logger LOGGER;

   private void uploadTextureSubRaw(
      int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10, boolean var11
   ) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      this.checkImage();
      setMinMagFilters(var8, var10);
      setWrapST(var9);
      if (var6 == this.getWidth()) {
         GlStateManager.pixelStorei(3314, 0);
      } else {
         GlStateManager.pixelStorei(3314, this.getWidth());
      }

      GlStateManager.pixelStorei(3316, var4);
      GlStateManager.pixelStorei(3315, var5);
      this.pixelFormat.setGlUnpackAlignment();
      GlStateManager.texSubImage2DLong(3553, var1, var2, var3, var6, var7, this.pixelFormat.getGlFormat(), 5121, this.imagePointer);
      if (var11) {
         this.close();
      }
   }

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public void resizeSubRectTo(int var1, int var2, int var3, int var4, Н3 var5) {
      this.checkImage();
      if (var5.getFormat() != this.pixelFormat) {
         throw new UnsupportedOperationException("resizeSubRectTo only works for images of the same format.");
      } else {
         int var6 = this.pixelFormat.getPixelSize();
         STBImageResize.nstbir_resize_uint8(
            this.imagePointer + (long)((var1 + var2 * this.getWidth()) * var6),
            var3,
            var4,
            this.getWidth() * var6,
            var5.imagePointer,
            var5.getWidth(),
            var5.getHeight(),
            0,
            var6
         );
      }
   }

   public int getPixelRGBA(int var1, int var2) {
      if (this.pixelFormat != Ю7.RGBA) {
         throw new IllegalArgumentException(String.format("getPixelRGBA only works on RGBA images; have %s", this.pixelFormat));
      } else if (var1 >= 0 && var2 >= 0 && var1 < this.width && var2 < this.height) {
         this.checkImage();
         long var3 = (long)((var1 + var2 * this.width) * 4);
         return MemoryUtil.memGetInt(this.imagePointer + var3);
      } else {
         throw new IllegalArgumentException(String.format("(%s, %s) outside of image bounds (%s, %s)", var1, var2, this.width, this.height));
      }
   }

   public void flip() {
      this.checkImage();
      MemoryStack var1 = MemoryStack.stackPush();
      int var2 = this.pixelFormat.getPixelSize();
      int var3 = this.getWidth() * var2;
      long var4 = var1.nmalloc(var3);

      for (int var6 = 0; var6 < this.getHeight() / 2; var6++) {
         int var7 = var6 * this.getWidth() * var2;
         int var8 = (this.getHeight() - 1 - var6) * this.getWidth() * var2;
         MemoryUtil.memCopy(this.imagePointer + (long)var7, var4, (long)var3);
         MemoryUtil.memCopy(this.imagePointer + (long)var8, this.imagePointer + (long)var7, (long)var3);
         MemoryUtil.memCopy(var4, this.imagePointer + (long)var8, (long)var3);
      }

      if (var1 != null) {
         var1.close();
      }
   }

   public static Н3 read(Ю7 var0, InputStream var1) {
      Buffer var2 = null;
      var2 = вO.readToBuffer(var1);
      var2.rewind();
      Н3 var3 = read(var0, var2);
      MemoryUtil.memFree(var2);
      IOUtils.closeQuietly(var1);
      return var3;
   }

   public static Н3 read(InputStream var0) {
      return read(Ю7.RGBA, var0);
   }

   public Н3(int var1, int var2, boolean var3) {
      this(Ю7.RGBA, var1, var2, var3);
   }

   public int getWidth() {
      return this.width;
   }

   @Override
   public String toString() {
      return "NativeImage[" + this.pixelFormat + " " + this.width + "x" + this.height + "@" + this.imagePointer + (this.stbiPointer ? "S" : "N") + "]";
   }

   public void downloadFromFramebuffer(boolean var1) {
      this.checkImage();
      this.pixelFormat.setGlPackAlignment();
      if (var1) {
         GlStateManager.pixelTransferf(3357, Float.MAX_VALUE);
      }

      GlStateManager.readPixelsLong(0, 0, this.width, this.height, this.pixelFormat.getGlFormat(), 5121, this.imagePointer);
      if (var1) {
         GlStateManager.pixelTransferf(3357, 0.0F);
      }
   }

   public byte getPixelLuminanceOrAlpha(int var1, int var2) {
      if (!this.pixelFormat.hasLuminanceOrAlpha()) {
         throw new IllegalArgumentException(String.format("no luminance or alpha in %s", this.pixelFormat));
      } else if (var1 >= 0 && var2 >= 0 && var1 < this.width && var2 < this.height) {
         int var3 = (var1 + var2 * this.width) * this.pixelFormat.getPixelSize() + this.pixelFormat.getOffsetAlphaBits() / 8;
         return MemoryUtil.memGetByte(this.imagePointer + (long)var3);
      } else {
         throw new IllegalArgumentException(String.format("(%s, %s) outside of image bounds (%s, %s)", var1, var2, this.width, this.height));
      }
   }

   public void untrack() {
      ыУ.untrack(this.imagePointer);
   }

   public static void setWrapST(boolean var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0) {
         GlStateManager.texParameteri(3553, 10242, 33071);
         GlStateManager.texParameteri(3553, 10243, 33071);
      } else {
         GlStateManager.texParameteri(3553, 10242, 10497);
         GlStateManager.texParameteri(3553, 10243, 10497);
      }
   }

   public static Н3 read(Ю7 var0, ByteBuffer var1) {
      if (var0 != null && !var0.isSerializable()) {
         throw new UnsupportedOperationException("Don't know how to read format " + var0);
      } else if (MemoryUtil.memAddress(var1) == 0L) {
         throw new IllegalArgumentException("Invalid buffer");
      } else {
         MemoryStack var3 = MemoryStack.stackPush();
         IntBuffer var4 = var3.mallocInt(1);
         IntBuffer var5 = var3.mallocInt(1);
         IntBuffer var6 = var3.mallocInt(1);
         ByteBuffer var7 = STBImage.stbi_load_from_memory(var1, var4, var5, var6, var0 == null ? 0 : var0.pixelSize);
         if (var7 == null) {
            throw new IOException("Could not load image: " + STBImage.stbi_failure_reason());
         } else {
            Н3 var2 = new Н3(var0 == null ? Ю7.fromChannelCount(var6.get(0)) : var0, var4.get(0), var5.get(0), true, MemoryUtil.memAddress(var7));
            DirectBufferMemoryTracker.onFree(var2);
            if (var3 != null) {
               var3.close();
            }

            return var2;
         }
      }
   }

   public void write(Path var1) {
      if (!this.pixelFormat.isSerializable()) {
         throw new UnsupportedOperationException("Don't know how to write format " + this.pixelFormat);
      } else {
         this.checkImage();
         SeekableByteChannel var2 = Files.newByteChannel(var1, OPEN_OPTIONS);
         if (!this.write(var2)) {
            throw new IOException("Could not write image to the PNG file \"" + var1.toAbsolutePath() + "\": " + STBImage.stbi_failure_reason());
         } else {
            if (var2 != null) {
               var2.close();
            }
         }
      }
   }

   public void downloadFromTexture(int var1, boolean var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      this.checkImage();
      this.pixelFormat.setGlPackAlignment();
      GlStateManager.getTexImage(3553, var1, this.pixelFormat.getGlFormat(), 5121, this.imagePointer);
      if (var2 && this.pixelFormat.hasAlpha()) {
         for (int var3 = 0; var3 < this.getHeight(); var3++) {
            for (int var4 = 0; var4 < this.getWidth(); var4++) {
               this.setPixelRGBA(var4, var3, this.getPixelRGBA(var4, var3) | 255 << this.pixelFormat.getOffsetAlpha());
            }
         }
      }
   }

   public void uploadTextureSub(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10, boolean var11) {
      if (!RenderSystem.isOnRenderOrGameThread()) {
         RenderSystem.glObjectLabel(() -> this.uploadTextureSubRaw(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11));
      } else {
         this.uploadTextureSubRaw(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      }
   }

   public IntBuffer getBufferRGBA() {
      if (this.pixelFormat != Ю7.RGBA) {
         throw new IllegalArgumentException(String.format("getBuffer only works on RGBA images; have %s", this.pixelFormat));
      } else {
         this.checkImage();
         return MemoryUtil.memIntBuffer(this.imagePointer, (int)this.size);
      }
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static void щк() {
      LOGGER = LogManager.getLogger();
      OPEN_OPTIONS = EnumSet.of(StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
   }

   public static Н3 readBase64(String var0) {
      byte[] var1 = Base64.getDecoder().decode(var0.replaceAll("\n", "").getBytes(Charsets.UTF_8));
      MemoryStack var3 = MemoryStack.stackPush();
      ByteBuffer var4 = var3.malloc(var1.length);
      var4.put(var1);
      ((Buffer)var4).rewind();
      Н3 var2 = read(var4);
      if (var3 != null) {
         var3.close();
      }

      return var2;
   }

   private void checkImage() {
      if (this.imagePointer == 0L) {
         throw new IllegalStateException("Image is not allocated.");
      }
   }

   @Override
   public void close() {
      if (this.imagePointer != 0L) {
         if (this.stbiPointer) {
            STBImage.nstbi_image_free(this.imagePointer);
         } else {
            MemoryUtil.nmemFree(this.imagePointer);
         }

         DirectBufferMemoryTracker.onAllocation(this);
      }

      this.imagePointer = 0L;
   }

   public void write(File var1) {
      this.write(var1.toPath());
   }

   public Н3(Ю7 var1, int var2, int var3, boolean var4) {
      this.pixelFormat = var1;
      this.width = var2;
      this.height = var3;
      this.size = (long)var2 * (long)var3 * (long)var1.getPixelSize();
      this.stbiPointer = false;
      if (var4) {
         this.imagePointer = MemoryUtil.nmemCalloc(1L, this.size);
      } else {
         this.imagePointer = MemoryUtil.nmemAlloc(this.size);
      }

      this.checkImage();
      DirectBufferMemoryTracker.onFree(this);
   }

   public static Н3 read(ByteBuffer var0) {
      return read(Ю7.RGBA, var0);
   }

   public void setPixelRGBA(int var1, int var2, int var3) {
      if (this.pixelFormat != Ю7.RGBA) {
         throw new IllegalArgumentException(String.format("getPixelRGBA only works on RGBA images; have %s", this.pixelFormat));
      } else if (var1 >= 0 && var2 >= 0 && var1 < this.width && var2 < this.height) {
         this.checkImage();
         long var4 = (long)((var1 + var2 * this.width) * 4);
         MemoryUtil.memPutInt(this.imagePointer + var4, var3);
      } else {
         throw new IllegalArgumentException(String.format("(%s, %s) outside of image bounds (%s, %s)", var1, var2, this.width, this.height));
      }
   }

   public long getSize() {
      return this.size;
   }

   private boolean write(WritableByteChannel var1) {
      ШЭ var2 = new ШЭ(var1);
      int var4 = Math.min(this.getHeight(), Integer.MAX_VALUE / this.getWidth() / this.pixelFormat.getPixelSize());
      if (var4 < this.getHeight()) {
         LOGGER.warn("Dropping image height from {} to {} to fit the size into 32-bit signed int", this.getHeight(), var4);
      }

      if (STBImageWrite.nstbi_write_png_to_func(var2.address(), 0L, this.getWidth(), var4, this.pixelFormat.getPixelSize(), this.imagePointer, 0) == 0) {
         boolean var5 = false;
         var2.free();
         return var5;
      } else {
         var2.propagateException();
         boolean var3 = true;
         var2.free();
         return var3;
      }
   }

   public void copyImageData(Н3 var1) {
      if (var1.getFormat() != this.pixelFormat) {
         throw new UnsupportedOperationException("Image formats don't match.");
      } else {
         int var2 = this.pixelFormat.getPixelSize();
         this.checkImage();
         var1.checkImage();
         if (this.width == var1.width) {
            MemoryUtil.memCopy(var1.imagePointer, this.imagePointer, Math.min(this.size, var1.size));
         } else {
            int var3 = Math.min(this.getWidth(), var1.getWidth());
            int var4 = Math.min(this.getHeight(), var1.getHeight());

            for (int var5 = 0; var5 < var4; var5++) {
               int var6 = var5 * var1.getWidth() * var2;
               int var7 = var5 * this.getWidth() * var2;
               MemoryUtil.memCopy(var1.imagePointer + (long)var6, this.imagePointer + (long)var7, (long)var3 * (long)var2);
            }
         }
      }
   }

   public Ю7 getFormat() {
      return this.pixelFormat;
   }

   public void fillAreaRGBA(int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = var2; var6 < var2 + var4; var6++) {
         for (int var7 = var1; var7 < var1 + var3; var7++) {
            this.setPixelRGBA(var7, var6, var5);
         }
      }
   }

   public static int getCombined(int var0, int var1, int var2, int var3) {
      return (var0 & 0xFF) << 24 | (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | (var3 & 0xFF) << 0;
   }

   public void copyAreaRGBA(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
      for (int var9 = 0; var9 < var6; var9++) {
         for (int var10 = 0; var10 < var5; var10++) {
            int var11 = var7 ? var5 - 1 - var10 : var10;
            int var12 = var8 ? var6 - 1 - var9 : var9;
            int var13 = this.getPixelRGBA(var1 + var10, var2 + var9);
            this.setPixelRGBA(var1 + var3 + var11, var2 + var4 + var12, var13);
         }
      }
   }

   private Н3(Ю7 var1, int var2, int var3, boolean var4, long var5) {
      this.pixelFormat = var1;
      this.width = var2;
      this.height = var3;
      this.stbiPointer = var4;
      this.imagePointer = var5;
      this.size = (long)(var2 * var3 * var1.getPixelSize());
   }

   public void uploadTextureSub(int var1, int var2, int var3, boolean var4) {
      this.uploadTextureSub(var1, var2, var3, 0, 0, this.width, this.height, false, var4);
   }

   public int[] makePixelArray() {
      if (this.pixelFormat != Ю7.RGBA) {
         throw new UnsupportedOperationException("can only call makePixelArray for RGBA images.");
      } else {
         this.checkImage();
         int[] var1 = new int[this.getWidth() * this.getHeight()];

         for (int var2 = 0; var2 < this.getHeight(); var2++) {
            for (int var3 = 0; var3 < this.getWidth(); var3++) {
               int var4 = this.getPixelRGBA(var3, var2);
               int var5 = getAlpha(var4);
               int var6 = getBlue(var4);
               int var7 = getGreen(var4);
               int var8 = getRed(var4);
               int var9 = var5 << 24 | var8 << 16 | var7 << 8 | var6;
               var1[var3 + var2 * this.getWidth()] = var9;
            }
         }

         return var1;
      }
   }

   public void renderGlyph(STBTTFontinfo var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      if (var9 < 0 || var9 + var3 > this.getWidth() || var10 < 0 || var10 + var4 > this.getHeight()) {
         throw new IllegalArgumentException(
            String.format("Out of bounds: start: (%s, %s) (size: %sx%s); size: %sx%s", var9, var10, var3, var4, this.getWidth(), this.getHeight())
         );
      } else if (this.pixelFormat.getPixelSize() != 1) {
         throw new IllegalArgumentException("Can only write fonts into 1-component images.");
      } else {
         STBTruetype.nstbtt_MakeGlyphBitmapSubpixel(
            var1.address(), this.imagePointer + (long)var9 + (long)(var10 * this.getWidth()), var3, var4, this.getWidth(), var5, var6, var7, var8, var2
         );
      }
   }

   public int getHeight() {
      return this.height;
   }

   public static void setMinMagFilters(boolean var0, boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0) {
         GlStateManager.texParameteri(3553, 10241, var1 ? 9987 : 9729);
         GlStateManager.texParameteri(3553, 10240, 9729);
      } else {
         int var2 = Config.getMipmapFilter();
         GlStateManager.texParameteri(3553, 10241, var1 ? var2 : 9728);
         GlStateManager.texParameteri(3553, 10240, 9728);
      }
   }

   public static int getBlue(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public void uploadTextureSub(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      this.uploadTextureSub(var1, var2, var3, var4, var5, var6, var7, false, false, var8, var9);
   }

   public byte[] getBytes() {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      WritableByteChannel var3 = Channels.newChannel(var2);
      if (!this.write(var3)) {
         throw new IOException("Could not write image to byte array: " + STBImage.stbi_failure_reason());
      } else {
         byte[] var1 = var2.toByteArray();
         if (var3 != null) {
            var3.close();
         }

         var2.close();
         return var1;
      }
   }

   public void fillRGBA(int var1) {
      if (this.pixelFormat != Ю7.RGBA) {
         throw new IllegalArgumentException(String.format("getBuffer only works on RGBA images; have %s", this.pixelFormat));
      } else {
         this.checkImage();
         MemoryUtil.memSet(this.imagePointer, var1, this.size);
      }
   }

   public static int getRed(int var0) {
      return var0 >> 0 & 0xFF;
   }
}
