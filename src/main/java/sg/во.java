package sg;

public class во extends Ьй implements Ащ, Чй {
   Л3 mobSpawnerLogic = new бЮ(this);

   @Override
   public void tick() {
      super.tick();
      this.mobSpawnerLogic.tick();
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.mobSpawnerLogic.read(var1);
   }

   public во(Вг var1, double var2, double var4, double var6) {
      super(1Х.SPAWNER_MINECART, var1, var2, var4, var6);
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      this.mobSpawnerLogic.write(var1);
   }

   @Override
   public boolean ignoreItemEntityData() {
      return true;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      this.mobSpawnerLogic.setDelayToMin(var1);
   }

   @Override
   public Жъ getMinecartType() {
      return Жъ.SPAWNER;
   }

   public во(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public йщ getDefaultDisplayTile() {
      return Рщ.SPAWNER.getDefaultState();
   }
}
