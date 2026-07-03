package sg;

public class Ж6 extends И4 implements Ж弟 {
   эл PRESSURE_AABB;
   int maxWeight;
   static тФ POWER;
   4ч stateContainer;

   @Override
   protected int computeRedstoneStrength(Вг var1, цМ var2) {
      int var3 = Math.min(var1.getEntitiesWithinAABB(ЪЮ.class, PRESSURE_AABB.offset(var2)).size(), this.maxWeight);
      if (var3 > 0) {
         float var4 = (float)Math.min(this.maxWeight, var3) / (float)this.maxWeight;
         return УХ.ceil(var4 * 15.0F);
      } else {
         return 0;
      }
   }

   @Override
   protected int getPoweredDuration() {
      return 10;
   }

   @Override
   protected int getRedstoneStrength(йщ var1) {
      return (Integer)var1.get(POWER);
   }

   @Override
   protected йщ setRedstoneStrength(йщ var1, int var2) {
      return (йщ)var1.with(POWER, Integer.valueOf(var2));
   }

   protected Ж6(int var1, щя$ф var2) {
      super(var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(POWER, Integer.valueOf(0)));
      this.maxWeight = var1;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(POWER);
   }

   public static void Юи() {
      POWER = Бм.POWER_0_15;
   }

   @Override
   protected void playClickOffSound(西Б var1, цМ var2) {
      var1.playSound((М3)null, var2, фы.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF, А衣.BLOCKS, 0.3F, 0.75F);
   }

   @Override
   protected void playClickOnSound(西Б var1, цМ var2) {
      var1.playSound((М3)null, var2, фы.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON, А衣.BLOCKS, 0.3F, 0.90000004F);
   }
}
