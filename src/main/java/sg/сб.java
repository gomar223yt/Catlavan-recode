package sg;

public class сб extends жг implements Ащ, Чй {
   int duration = 200;
   Вг world;
   boolean inGround;

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Duration", this.duration);
   }

   public сб(Вг var1, double var2, double var4, double var6) {
      super(1Х.SPECTRAL_ARROW, var2, var4, var6, var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("Duration")) {
         this.duration = var1.getInt("Duration");
      }
   }

   public сб(Вг var1, ск var2) {
      super(1Х.SPECTRAL_ARROW, var2, var1);
   }

   @Override
   protected void arrowHit(ск var1) {
      super.arrowHit(var1);
      хЛ var2 = new хЛ(кЕ.GLOWING, this.duration, 0);
      var1.addPotionEffect(var2);
   }

   @Override
   public void tick() {
      super.tick();
      if (this.world.isRemote && !this.inGround) {
         this.world.addParticle(ъН.INSTANT_EFFECT, this.getPosX(), this.getPosY(), this.getPosZ(), 0.0, 0.0, 0.0);
      }
   }

   public сб(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected мЕ getArrowStack() {
      return new мЕ(оТ.SPECTRAL_ARROW);
   }
}
