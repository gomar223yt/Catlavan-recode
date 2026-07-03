package sg;

public class Н8 extends Ьй implements Ащ, Чй {
   Вг world;

   @Override
   public _8 processInitialInteract(М3 var1, ф var2) {
      if (var1.isSecondaryUseActive()) {
         return _8.PASS;
      } else if (this.isBeingRidden()) {
         return _8.PASS;
      } else if (!this.world.isRemote) {
         return var1.startRiding(this) ? _8.CONSUME : _8.PASS;
      } else {
         return _8.SUCCESS;
      }
   }

   @Override
   public Жъ getMinecartType() {
      return Жъ.RIDEABLE;
   }

   @Override
   public void onActivatorRailPass(int var1, int var2, int var3, boolean var4) {
      if (var4) {
         if (this.isBeingRidden()) {
            this.removePassengers();
         }

         if (this.getRollingAmplitude() == 0) {
            this.setRollingDirection(-this.getRollingDirection());
            this.setRollingAmplitude(10);
            this.setDamage(50.0F);
            this.markVelocityChanged();
         }
      }
   }

   public Н8(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public Н8(Вг var1, double var2, double var4, double var6) {
      super(1Х.MINECART, var1, var2, var4, var6);
   }
}
