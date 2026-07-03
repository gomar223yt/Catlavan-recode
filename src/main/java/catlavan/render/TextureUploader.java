package catlavan.render;

import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL30;

public final class TextureUploader implements Runnable {
   static int WRAP_S = 33071;
   static int WRAP_T = 33071;
   static int INTERNAL_FORMAT = 32856;

   public static int method8709(BufferedImage var0) {
      int[] var1 = var0.getRGB(0, 0, var0.getWidth(), var0.getHeight(), null, 0, var0.getWidth());
      ByteBuffer var2 = BufferUtils.createByteBuffer(var1.length * 4);

      for (int var6 : var1) {
         var2.put((byte)(var6 >> 16 & 0xFF));
         var2.put((byte)(var6 >> 8 & 0xFF));
         var2.put((byte)(var6 & 0xFF));
         var2.put((byte)(var6 >> 24 & 0xFF));
      }

      var2.flip();
      int var7 = GlStateManager.getError();
      GlStateManager.setActiveTexture(var7);
      GlStateManager.texParameteri(3553, 10242, WRAP_S);
      GlStateManager.texParameteri(3553, 10243, WRAP_T);
      GlStateManager.texParameteri(3553, 10241, 9729);
      GlStateManager.texParameteri(3553, 10240, 9729);
      GL30.glTexImage2D(3553, 0, INTERNAL_FORMAT, var0.getWidth(), var0.getHeight(), 0, 6408, 5121, var2);
      GlStateManager.setActiveTexture(0);
      return var7;
   }
}
