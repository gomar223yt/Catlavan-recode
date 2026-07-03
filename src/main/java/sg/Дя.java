package sg;

class Дя extends lЭ implements Ж弟 {
   Дя(АК var1, int var2) {
      super(var1, var2);
   }

   @Override
   public boolean isReady(int var1, int var2) {
      return true;
   }

   @Override
   public void performEffect(ск var1, int var2) {
      if (var1 instanceof ГЕ && !var1.isSpectator()) {
         ГЕ var3 = (ГЕ)var1;
         Oм var4 = var3.getServerWorld();
         if (var4.getDifficulty() == яl.PEACEFUL) {
            return;
         }

         if (var4.isVillage(var1.getPosition())) {
            var4.getRaids().badOmenTick(var3);
         }
      }
   }
}
