package sg;

public interface чВ {
   int func_230290_eL_();

   static boolean func_234403_a_(ск var0, ск var1) {
      float var2 = (float)var0.getAttributeValue(Эч.ATTACK_DAMAGE);
      float var3;
      if (!var0.isChild() && (int)var2 > 0) {
         var3 = var2 / 2.0F + (float)var0.world.rand.nextInt((int)var2);
      } else {
         var3 = var2;
      }

      boolean var4 = var1.attackEntityFrom(ЪЭ.causeMobDamage(var0), var3);
      if (var4) {
         var0.applyEnchantments(var0, var1);
         if (!var0.isChild()) {
            func_234404_b_(var0, var1);
         }
      }

      return var4;
   }

   static void func_234404_b_(ск var0, ск var1) {
      double var2 = var0.getAttributeValue(Эч.ATTACK_KNOCKBACK);
      double var4 = var1.getAttributeValue(Эч.KNOCKBACK_RESISTANCE);
      double var6 = var2 - var4;
      if (!(var6 <= 0.0)) {
         double var8 = var1.getPosX() - var0.getPosX();
         double var10 = var1.getPosZ() - var0.getPosZ();
         float var12 = (float)(var0.world.rand.nextInt(21) - 10);
         double var13 = var6 * (double)(var0.world.rand.nextFloat() * 0.5F + 0.2F);
         Ды var15 = new Ды(var8, 0.0, var10).normalize().scale(var13).rotateYaw(var12);
         double var16 = var6 * (double)var0.world.rand.nextFloat() * 0.5;
         var1.addVelocity(var15.x, var16, var15.z);
         var1.velocityChanged = true;
      }
   }
}
