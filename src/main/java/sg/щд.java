package sg;

public class щд extends 0И implements Ащ, Чй, ЕЦ {
   Вг world;
   int explosionPower = 1;

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      if (!this.world.isRemote) {
         ЪЮ var2 = var1.getEntity();
         ЪЮ var3 = this.func_234616_v_();
         var2.attackEntityFrom(ЪЭ.func_233547_a_(this, var3), 6.0F);
         if (var3 instanceof ск) {
            this.applyEnchantments((ск)var3, var2);
         }
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("ExplosionPower", 99)) {
         this.explosionPower = var1.getInt("ExplosionPower");
      }
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      if (!this.world.isRemote) {
         boolean var2 = this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING);
         this.world.createExplosion((ЪЮ)null, this.getPosX(), this.getPosY(), this.getPosZ(), (float)this.explosionPower, var2, var2 ? х.DESTROY : х.NONE);
         this.remove();
      }
   }

   public щд(Вг var1, ск var2, double var3, double var5, double var7) {
      super(1Х.FIREBALL, var2, var3, var5, var7, var1);
   }

   public щд(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("ExplosionPower", this.explosionPower);
   }

   public щд(Вг var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(1Х.FIREBALL, var2, var4, var6, var8, var10, var12, var1);
   }
}
