package sg;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.sound.sampled.AudioFormat;
import org.lwjgl.PointerBuffer;
import org.lwjgl.stb.STBVorbis;
import org.lwjgl.stb.STBVorbisAlloc;
import org.lwjgl.stb.STBVorbisInfo;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class С西 implements AutoCloseable, Closeable, Ч4 {
   long pointer;
   ByteBuffer buffer = MemoryUtil.memAlloc(8192);
   InputStream stream;
   AudioFormat format;

   @Override
   public void close() {
      if (this.pointer != 0L) {
         STBVorbis.stb_vorbis_close(this.pointer);
         this.pointer = 0L;
      }

      MemoryUtil.memFree(this.buffer);
      this.stream.close();
   }

   private boolean readOgg(у9 var1) {
      if (this.pointer == 0L) {
         return false;
      } else {
         MemoryStack var2 = MemoryStack.stackPush();
         PointerBuffer var3 = var2.mallocPointer(1);
         IntBuffer var4 = var2.mallocInt(1);
         IntBuffer var5 = var2.mallocInt(1);

         while (true) {
            int var6 = STBVorbis.stb_vorbis_decode_frame_pushdata(this.pointer, this.buffer, var4, var3, var5);
            ((Buffer)this.buffer).position(this.buffer.position() + var6);
            int var7 = STBVorbis.stb_vorbis_get_error(this.pointer);
            if (var7 == 1) {
               this.clearInputBuffer();
               if (!this.readToBuffer()) {
                  boolean var12 = false;
                  if (var2 != null) {
                     var2.close();
                  }

                  return var12;
               }
            } else {
               if (var7 != 0) {
                  throw new IOException("Failed to read Ogg file " + var7);
               }

               int var8 = var5.get(0);
               if (var8 != 0) {
                  int var9 = var4.get(0);
                  PointerBuffer var10 = var3.getPointerBuffer(var9);
                  if (var9 != 1) {
                     if (var9 == 2) {
                        this.copyFromDualChannels(var10.getFloatBuffer(0, var8), var10.getFloatBuffer(1, var8), var1);
                        boolean var13 = true;
                        if (var2 != null) {
                           var2.close();
                        }

                        return var13;
                     }

                     throw new IllegalStateException("Invalid number of channels: " + var9);
                  }

                  this.copyFromSingleChannel(var10.getFloatBuffer(0, var8), var1);
                  boolean var11 = true;
                  if (var2 != null) {
                     var2.close();
                  }

                  return var11;
               }
            }
         }
      }
   }

   private void copyFromSingleChannel(FloatBuffer var1, у9 var2) {
      while (var1.hasRemaining()) {
         var2.appendOggAudioBytes(var1.get());
      }
   }

   @Override
   public AudioFormat getAudioFormat() {
      return this.format;
   }

   private void copyFromDualChannels(FloatBuffer var1, FloatBuffer var2, у9 var3) {
      while (var1.hasRemaining() && var2.hasRemaining()) {
         var3.appendOggAudioBytes(var1.get());
         var3.appendOggAudioBytes(var2.get());
      }
   }

   private boolean readToBuffer() {
      int var1 = this.buffer.limit();
      int var2 = this.buffer.capacity() - var1;
      if (var2 == 0) {
         return true;
      } else {
         byte[] var3 = new byte[var2];
         int var4 = this.stream.read(var3);
         if (var4 == -1) {
            return false;
         } else {
            int var5 = this.buffer.position();
            ((Buffer)this.buffer).limit(var1 + var4);
            ((Buffer)this.buffer).position(var1);
            this.buffer.put(var3, 0, var4);
            ((Buffer)this.buffer).position(var5);
            return true;
         }
      }
   }

   public С西(InputStream var1) {
      this.stream = var1;
      ((Buffer)this.buffer).limit(0);
      MemoryStack var2 = MemoryStack.stackPush();
      IntBuffer var3 = var2.mallocInt(1);
      IntBuffer var4 = var2.mallocInt(1);

      while (this.pointer == 0L) {
         if (!this.readToBuffer()) {
            throw new IOException("Failed to find Ogg header");
         }

         int var5 = this.buffer.position();
         ((Buffer)this.buffer).position(0);
         this.pointer = STBVorbis.stb_vorbis_open_pushdata(this.buffer, var3, var4, (STBVorbisAlloc)null);
         ((Buffer)this.buffer).position(var5);
         int var6 = var4.get(0);
         if (var6 == 1) {
            this.clearInputBuffer();
         } else if (var6 != 0) {
            throw new IOException("Failed to read Ogg file " + var6);
         }
      }

      ((Buffer)this.buffer).position(this.buffer.position() + var3.get(0));
      STBVorbisInfo var7 = STBVorbisInfo.mallocStack(var2);
      STBVorbis.stb_vorbis_get_info(this.pointer, var7);
      this.format = new AudioFormat((float)var7.sample_rate(), 16, var7.channels(), true, false);
      if (var2 != null) {
         var2.close();
      }
   }

   private void clearInputBuffer() {
      boolean var1 = this.buffer.position() == 0;
      boolean var2 = this.buffer.position() == this.buffer.limit();
      if (var2 && !var1) {
         ((Buffer)this.buffer).position(0);
         ((Buffer)this.buffer).limit(0);
      } else {
         ByteBuffer var3 = MemoryUtil.memAlloc(var1 ? 2 * this.buffer.capacity() : this.buffer.capacity());
         var3.put(this.buffer);
         MemoryUtil.memFree(this.buffer);
         ((Buffer)var3).flip();
         this.buffer = var3;
      }
   }

   @Override
   public ByteBuffer readOggSoundWithCapacity(int var1) {
      у9 var2 = new у9(var1 + 8192);

      while (this.readOgg(var2) && var2.filledBytes < var1) {
      }

      return var2.mergeBuffers();
   }

   public ByteBuffer readOggSound() {
      у9 var1 = new у9(16384);

      while (this.readOgg(var1)) {
      }

      return var1.mergeBuffers();
   }
}
