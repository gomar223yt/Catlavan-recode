package sg;

public abstract class л1 extends Тм {
   int rideCooldownCounter;

   public boolean func_213439_d(ГЕ var1) {
      ЛЛ var2 = new ЛЛ();
      var2.putString("id", this.getEntityString());
      this.writeWithoutTypeId(var2);
      if (var1.addShoulderEntity(var2)) {
         this.remove();
         return true;
      } else {
         return false;
      }
   }

   public boolean canSitOnShoulder() {
      return this.rideCooldownCounter > 100;
   }

   protected л1(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void tick() {
      this.rideCooldownCounter++;
      super.tick();
   }
}
