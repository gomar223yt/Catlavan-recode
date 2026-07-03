package sg;

import java.util.Arrays;
import java.util.function.Consumer;

public class Ае extends рИ implements Consumer {
   static int[][] BODY_SIZES;
   static int[][] BODY_TEXS;
   static int BODY_COUNT = 4;
   ЭЩ[] bodyParts = new ЭЩ[BODY_COUNT];

   public static void щЪ() {
      BODY_SIZES = new int[][]{{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
      BODY_TEXS = new int[][]{{0, 0}, {0, 5}, {0, 14}, {0, 18}};
      BODY_COUNT = BODY_SIZES.length;
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      for (int var7 = 0; var7 < this.bodyParts.length; var7++) {
         this.bodyParts[var7].rotateAngleY = УХ.cos(var4 * 0.9F + (float)var7 * 0.15F * (float) Math.PI)
            * (float) Math.PI
            * 0.01F
            * (float)(1 + Math.abs(var7 - 2));
         this.bodyParts[var7].rotationPointX = УХ.sin(var4 * 0.9F + (float)var7 * 0.15F * (float) Math.PI) * (float) Math.PI * 0.1F * (float)Math.abs(var7 - 2);
      }
   }

   @Override
   public Iterable getParts() {
      return Arrays.asList(this.bodyParts);
   }

   public Ае() {
      float var1 = -3.5F;

      for (int var2 = 0; var2 < this.bodyParts.length; var2++) {
         this.bodyParts[var2] = new ЭЩ(this, BODY_TEXS[var2][0], BODY_TEXS[var2][1]);
         this.bodyParts[var2]
            .addBox(
               (float)BODY_SIZES[var2][0] * -0.5F,
               0.0F,
               (float)BODY_SIZES[var2][2] * -0.5F,
               (float)BODY_SIZES[var2][0],
               (float)BODY_SIZES[var2][1],
               (float)BODY_SIZES[var2][2]
            );
         this.bodyParts[var2].setRotationPoint(0.0F, (float)(24 - BODY_SIZES[var2][1]), var1);
         if (var2 < this.bodyParts.length - 1) {
            var1 += (float)(BODY_SIZES[var2][2] + BODY_SIZES[var2 + 1][2]) * 0.5F;
         }
      }
   }
}
