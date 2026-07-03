package sg;

import catlavan.render.MipmapGenerator;
import catlavan.util.IntRectCallback;
import java.util.function.Function;

public class ЦЯ implements Function {
   float[] POWS22;

   public static void Ан() {
      POWS22 = (float[])诶У.make(new float[256], var0 -> {
         for (int var1 = 0; var1 < var0.length; var1++) {
            var0[var1] = (float)Math.pow((double)((float)var1 / 255.0F), 2.2);
         }
      });
   }

   public static Н3[] generateMipmaps(Н3 var0, int var1) {
      return generateMipmaps(var0, var1, (IntRectCallback)null);
   }

   private static float getPow22(int var0) {
      return POWS22[var0 & 0xFF];
   }

   private static int alphaBlend(int var0, int var1, int var2, int var3, boolean var4) {
      return MipmapGenerator.blendFourPixels(var0, var1, var2, var3);
   }

   public static Н3[] generateMipmaps(Н3 var0, int var1, IntRectCallback var2) {
      Н3[] var3 = new Н3[var1 + 1];
      var3[0] = var0;
      if (var1 > 0) {
         boolean var4 = false;

         for (int var5 = 1; var5 <= var1; var5++) {
            Н3 var6 = var3[var5 - 1];
            Н3 var7 = new Н3(var6.getWidth() >> 1, var6.getHeight() >> 1, false);
            int var8 = var7.getWidth();
            int var9 = var7.getHeight();

            for (int var10 = 0; var10 < var8; var10++) {
               for (int var11 = 0; var11 < var9; var11++) {
                  if (var2 != null) {
                     var7.setPixelRGBA(
                        var10,
                        var11,
                        var2.compute(
                           var6.getPixelRGBA(var10 * 2 + 0, var11 * 2 + 0),
                           var6.getPixelRGBA(var10 * 2 + 1, var11 * 2 + 0),
                           var6.getPixelRGBA(var10 * 2 + 0, var11 * 2 + 1),
                           var6.getPixelRGBA(var10 * 2 + 1, var11 * 2 + 1)
                        )
                     );
                  } else {
                     var7.setPixelRGBA(
                        var10,
                        var11,
                        alphaBlend(
                           var6.getPixelRGBA(var10 * 2 + 0, var11 * 2 + 0),
                           var6.getPixelRGBA(var10 * 2 + 1, var11 * 2 + 0),
                           var6.getPixelRGBA(var10 * 2 + 0, var11 * 2 + 1),
                           var6.getPixelRGBA(var10 * 2 + 1, var11 * 2 + 1),
                           var4
                        )
                     );
                  }
               }
            }

            var3[var5] = var7;
         }
      }

      return var3;
   }

   private static int gammaBlend(int var0, int var1, int var2, int var3, int var4) {
      float var5 = getPow22(var0 >> var4);
      float var6 = getPow22(var1 >> var4);
      float var7 = getPow22(var2 >> var4);
      float var8 = getPow22(var3 >> var4);
      float var9 = (float)((double)((float)Math.pow((double)(var5 + var6 + var7 + var8) * 0.25, 0.45454545454545453)));
      return (int)((double)var9 * 255.0);
   }
}
