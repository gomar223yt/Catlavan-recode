package sg;

public class чг extends жЭ {
   @Override
   public boolean isTreasureEnchantment() {
      return true;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 15;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.DEPTH_STRIDER;
   }

   public чг(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_FEET, var2);
   }

   public static void freezeNearby(ск var0, Вг var1, цМ var2, int var3) {
      if (var0.isOnGround()) {
         йщ var4 = Рщ.FROSTED_ICE.getDefaultState();
         float var5 = (float)Math.min(16, 2 + var3);
         цМ$Л var6 = new цМ$Л();

         for (цМ var8 : цМ.getAllInBoxMutable(var2.add((double)(-var5), -1.0, (double)(-var5)), var2.add((double)var5, -1.0, (double)var5))) {
            if (var8.withinDistance(var0.getPositionVec(), (double)var5)) {
               var6.setPos(var8.getX(), var8.getY() + 1, var8.getZ());
               йщ var9 = var1.getBlockState(var6);
               if (var9.isAir()) {
                  йщ var10 = var1.getBlockState(var8);
                  if (var10.getMaterial() == щЩ.WATER
                     && (Integer)var10.get(63.LEVEL) == 0
                     && var4.isValidPosition(var1, var8)
                     && var1.placedBlockCollides(var4, var8, 弟н.dummy())) {
                     var1.setBlockState(var8, var4);
                     var1.getPendingBlockTicks().scheduleTick(var8, Рщ.FROSTED_ICE, УХ.nextInt(var0.getRNG(), 60, 120));
                  }
               }
            }
         }
      }
   }

   @Override
   public int getMaxLevel() {
      return 2;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return var1 * 10;
   }
}
