package sg;

import java.util.function.Supplier;

public class Цд implements Supplier {
   public static void func_239103_a_(ЭЩ var0, ЭЩ var1, 0Ф var2, float var3, float var4) {
      float var5 = УХ.sin(var3 * (float) Math.PI);
      float var6 = УХ.sin((1.0F - (1.0F - var3) * (1.0F - var3)) * (float) Math.PI);
      var0.rotateAngleZ = 0.0F;
      var1.rotateAngleZ = 0.0F;
      var0.rotateAngleY = (float) (Math.PI / 20);
      var1.rotateAngleY = (float) (-Math.PI / 20);
      if (var2.getPrimaryHand() == аь.RIGHT) {
         var0.rotateAngleX = -1.8849558F + УХ.cos(var4 * 0.09F) * 0.15F;
         var1.rotateAngleX = -0.0F + УХ.cos(var4 * 0.19F) * 0.5F;
         var0.rotateAngleX += var5 * 2.2F - var6 * 0.4F;
         var1.rotateAngleX += var5 * 1.2F - var6 * 0.4F;
      } else {
         var0.rotateAngleX = -0.0F + УХ.cos(var4 * 0.19F) * 0.5F;
         var1.rotateAngleX = -1.8849558F + УХ.cos(var4 * 0.09F) * 0.15F;
         var0.rotateAngleX += var5 * 1.2F - var6 * 0.4F;
         var1.rotateAngleX += var5 * 2.2F - var6 * 0.4F;
      }

      func_239101_a_(var0, var1, var4);
   }

   public static void func_239102_a_(ЭЩ var0, ЭЩ var1, ск var2, boolean var3) {
      ЭЩ var4 = var3 ? var0 : var1;
      ЭЩ var5 = var3 ? var1 : var0;
      var4.rotateAngleY = var3 ? -0.8F : 0.8F;
      var4.rotateAngleX = -0.97079635F;
      var5.rotateAngleX = var4.rotateAngleX;
      float var6 = (float)ыГ.getChargeTime(var2.getActiveItemStack());
      float var7 = УХ.clamp((float)var2.getItemInUseMaxCount(), 0.0F, var6);
      float var8 = var7 / var6;
      var5.rotateAngleY = УХ.lerp(var8, 0.4F, 0.85F) * (float)(var3 ? 1 : -1);
      var5.rotateAngleX = УХ.lerp(var8, var5.rotateAngleX, (float) (-Math.PI / 2));
   }

   public static void func_239105_a_(ЭЩ var0, ЭЩ var1, boolean var2, float var3, float var4) {
      float var5 = УХ.sin(var3 * (float) Math.PI);
      float var6 = УХ.sin((1.0F - (1.0F - var3) * (1.0F - var3)) * (float) Math.PI);
      var1.rotateAngleZ = 0.0F;
      var0.rotateAngleZ = 0.0F;
      var1.rotateAngleY = -(0.1F - var5 * 0.6F);
      var0.rotateAngleY = 0.1F - var5 * 0.6F;
      float var7 = (float) -Math.PI / (var2 ? 1.5F : 2.25F);
      var1.rotateAngleX = var7;
      var0.rotateAngleX = var7;
      var1.rotateAngleX += var5 * 1.2F - var6 * 0.4F;
      var0.rotateAngleX += var5 * 1.2F - var6 * 0.4F;
      func_239101_a_(var1, var0, var4);
   }

   public static void func_239104_a_(ЭЩ var0, ЭЩ var1, ЭЩ var2, boolean var3) {
      ЭЩ var4 = var3 ? var0 : var1;
      ЭЩ var5 = var3 ? var1 : var0;
      var4.rotateAngleY = (var3 ? -0.3F : 0.3F) + var2.rotateAngleY;
      var5.rotateAngleY = (var3 ? 0.6F : -0.6F) + var2.rotateAngleY;
      var4.rotateAngleX = (float) (-Math.PI / 2) + var2.rotateAngleX + 0.1F;
      var5.rotateAngleX = -1.5F + var2.rotateAngleX;
   }

   public static void func_239101_a_(ЭЩ var0, ЭЩ var1, float var2) {
      var0.rotateAngleZ = var0.rotateAngleZ + УХ.cos(var2 * 0.09F) * 0.05F + 0.05F;
      var1.rotateAngleZ = var1.rotateAngleZ - (УХ.cos(var2 * 0.09F) * 0.05F + 0.05F);
      var0.rotateAngleX = var0.rotateAngleX + УХ.sin(var2 * 0.067F) * 0.05F;
      var1.rotateAngleX = var1.rotateAngleX - УХ.sin(var2 * 0.067F) * 0.05F;
   }
}
