package sg;

public class КЧ extends 5ы implements Ж弟, 4ь {
   static 9Ы SHAPE;
   static тФ POWER;
   static ъо INVERTED;
   4ч stateContainer;

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   public static void Юн() {
      POWER = Бм.POWER_0_15;
      INVERTED = Бм.INVERTED;
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 6.0, 16.0);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(POWER, INVERTED);
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public ев createNewTileEntity(O0 var1) {
      return new O5();
   }

   public static void updatePower(йщ var0, Вг var1, цМ var2) {
      if (var1.getDimensionType().hasSkyLight()) {
         int var3 = var1.getLightFor(ЮЦ.SKY, var2) - var1.getSkylightSubtracted();
         float var4 = var1.getCelestialAngleRadians(1.0F);
         boolean var5 = (Boolean)var0.get(INVERTED);
         if (var5) {
            var3 = 15 - var3;
         } else if (var3 > 0) {
            float var6 = var4 < (float) Math.PI ? 0.0F : (float) (Math.PI * 2);
            var4 += (var6 - var4) * 0.2F;
            var3 = Math.round((float)var3 * УХ.cos(var4));
         }

         var3 = УХ.clamp(var3, 0, 15);
         if ((Integer)var0.get(POWER) != var3) {
            var1.setBlockState(var2, (йщ)var0.with(POWER, Integer.valueOf(var3)), 3);
         }
      }
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var4.isAllowEdit()) {
         if (var2.isRemote) {
            return _8.SUCCESS;
         } else {
            йщ var7 = (йщ)var1.func_235896_a_(INVERTED);
            var2.setBlockState(var3, var7, 4);
            updatePower(var7, var2, var3);
            return _8.CONSUME;
         }
      } else {
         return super.onBlockActivated(var1, var2, var3, var4, var5, var6);
      }
   }

   public КЧ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(POWER, Integer.valueOf(0))).with(INVERTED, Boolean.valueOf(false)));
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.MODEL;
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return (Integer)var1.get(POWER);
   }
}
