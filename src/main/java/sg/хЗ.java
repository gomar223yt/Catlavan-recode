package sg;

public class хЗ extends лП {
   _Г cat;

   @Override
   protected boolean shouldMoveTo(да var1, цМ var2) {
      if (!var1.isAirBlock(var2.up())) {
         return false;
      } else {
         йщ var3 = var1.getBlockState(var2);
         if (var3.isIn(Рщ.CHEST)) {
            return 7Д.getPlayersUsing(var1, var2) < 1;
         } else {
            return var3.isIn(Рщ.FURNACE) && var3.get(юЩ.LIT)
               ? true
               : var3.isInAndMatches(Еи.BEDS, var0 -> var0.func_235903_d_(КI.PART).map(var0x -> var0x != РИ.HEAD).orElse(true));
         }
      }
   }

   @Override
   public void resetTask() {
      super.resetTask();
      this.cat.setSleeping(false);
   }

   public хЗ(_Г var1, double var2) {
      super(var1, var2, 8);
      this.cat = var1;
   }

   @Override
   public boolean shouldExecute() {
      return this.cat.isTamed() && !this.cat.isSitting() && super.shouldExecute();
   }

   @Override
   public void startExecuting() {
      super.startExecuting();
      this.cat.setSleeping(false);
   }

   @Override
   public void tick() {
      super.tick();
      this.cat.setSleeping(this.getIsAboveDestination());
   }
}
