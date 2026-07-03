package sg;

import java.util.function.Function;

public class жД implements Function {
   float additionalDifficulty;
   яl worldDifficulty;

   public boolean isHarderThan(float var1) {
      return this.additionalDifficulty > var1;
   }

   public жД(яl var1, long var2, long var4, float var6) {
      this.worldDifficulty = var1;
      this.additionalDifficulty = this.calculateAdditionalDifficulty(var1, var2, var4, var6);
   }

   public яl getDifficulty() {
      return this.worldDifficulty;
   }

   private float calculateAdditionalDifficulty(яl var1, long var2, long var4, float var6) {
      if (var1 == яl.PEACEFUL) {
         return 0.0F;
      } else {
         boolean var7 = var1 == яl.HARD;
         float var8 = 0.75F;
         float var9 = УХ.clamp(((float)var2 + -72000.0F) / 1440000.0F, 0.0F, 1.0F) * 0.25F;
         var8 += var9;
         float var10 = 0.0F;
         var10 += УХ.clamp((float)var4 / 3600000.0F, 0.0F, 1.0F) * (var7 ? 1.0F : 0.75F);
         var10 += УХ.clamp(var6 * 0.25F, 0.0F, var9);
         if (var1 == яl.EASY) {
            var10 *= 0.5F;
         }

         var8 += var10;
         return (float)var1.getId() * var8;
      }
   }

   public float getClampedAdditionalDifficulty() {
      if (this.additionalDifficulty < 2.0F) {
         return 0.0F;
      } else {
         return this.additionalDifficulty > 4.0F ? 1.0F : (this.additionalDifficulty - 2.0F) / 2.0F;
      }
   }

   public float getAdditionalDifficulty() {
      return this.additionalDifficulty;
   }
}
