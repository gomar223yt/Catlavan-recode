package sg;

import catlavan.render.MatrixStack;
import catlavan.util.KeyValuePair;
import java.util.function.Function;

public class эч extends пА implements Function {
   до field_229131_a_;

   public эч(ци var1) {
      super(var1);
   }

   @Override
   protected int func_225631_a_(ск var1) {
      return var1.getBeeStingCount();
   }

   public static void 诶Щ() {
      field_229131_a_ = new до("textures/entity/bee/bee_stinger.png");
   }

   @Override
   protected void func_225632_a_(MatrixStack var1, ЫК var2, int var3, ЪЮ var4, float var5, float var6, float var7, float var8) {
      float var9 = УХ.sqrt(var5 * var5 + var7 * var7);
      float var10 = (float)(Math.atan2((double)var5, (double)var7) * 180.0F / (float)Math.PI);
      float var11 = (float)(Math.atan2((double)var6, (double)var9) * 180.0F / (float)Math.PI);
      var1.translate(0.0, 0.0, 0.0);
      var1.multiply(0с.YP.rotationDegrees(var10 - 90.0F));
      var1.multiply(0с.ZP.rotationDegrees(var11));
      float var12 = 0.0F;
      float var13 = 0.125F;
      float var14 = 0.0F;
      float var15 = 0.0625F;
      float var16 = 0.03125F;
      var1.multiply(0с.XP.rotationDegrees(45.0F));
      var1.scale(0.03125F, 0.03125F, 0.03125F);
      var1.translate(2.5, 0.0, 0.0);
      5г var17 = var2.getBuffer(Аж.getEntityCutoutNoCull(field_229131_a_));

      for (int var18 = 0; var18 < 4; var18++) {
         var1.multiply(0с.XP.rotationDegrees(90.0F));
         KeyValuePair var19 = var1.peek();
         Ф8 var20 = var19.getKey();
         2Ф var21 = var19.getValue();
         func_229132_a_(var17, var20, var21, -4.5F, -1, 0.0F, 0.0F, var3);
         func_229132_a_(var17, var20, var21, 4.5F, -1, 0.125F, 0.0F, var3);
         func_229132_a_(var17, var20, var21, 4.5F, 1, 0.125F, 0.0625F, var3);
         func_229132_a_(var17, var20, var21, -4.5F, 1, 0.0F, 0.0625F, var3);
      }
   }

   private static void func_229132_a_(5г var0, Ф8 var1, 2Ф var2, float var3, int var4, float var5, float var6, int var7) {
      var0.Х(var1, var3, (float)var4, 0.0F).color(255, 255, 255, 255).tex(var5, var6).必(Ощ.NO_OVERLAY).О(var7).Х(var2, 0.0F, 1.0F, 0.0F).endVertex();
   }
}
