package sg;

public class бй extends РК implements Ащ, Чй {
   чщ INVULNERABLE;
   lЦ dataManager;
   Вг world;

   @Override
   public boolean isBurning() {
      return false;
   }

   public бй(Вг var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(1Х.WITHER_SKULL, var2, var4, var6, var8, var10, var12, var1);
   }

   @Override
   public boolean canBeCollidedWith() {
      return false;
   }

   public бй(Вг var1, ск var2, double var3, double var5, double var7) {
      super(1Х.WITHER_SKULL, var2, var3, var5, var7, var1);
   }

   @Override
   protected boolean isFireballFiery() {
      return false;
   }

   public static void __() {
      INVULNERABLE = lЦ.createKey(бй.class, КМ.BOOLEAN);
   }

   public boolean isSkullInvulnerable() {
      return (Boolean)this.dataManager.get(INVULNERABLE);
   }

   public void setSkullInvulnerable(boolean var1) {
      this.dataManager.set(INVULNERABLE, var1);
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return false;
   }

   @Override
   protected float getMotionFactor() {
      return this.isSkullInvulnerable() ? 0.73F : super.getMotionFactor();
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      if (!this.world.isRemote) {
         х var2 = this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING) ? х.DESTROY : х.NONE;
         this.world.createExplosion(this, this.getPosX(), this.getPosY(), this.getPosZ(), 1.0F, false, var2);
         this.remove();
      }
   }

   public бй(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void registerData() {
      this.dataManager.register(INVULNERABLE, false);
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      if (!this.world.isRemote) {
         ЪЮ var2 = var1.getEntity();
         ЪЮ var3 = this.func_234616_v_();
         boolean var4;
         if (var3 instanceof ск) {
            ск var5 = (ск)var3;
            var4 = var2.attackEntityFrom(ЪЭ.func_233549_a_(this, var5), 8.0F);
            if (var4) {
               if (var2.isAlive()) {
                  this.applyEnchantments(var5, var2);
               } else {
                  var5.heal(5.0F);
               }
            }
         } else {
            var4 = var2.attackEntityFrom(ЪЭ.MAGIC, 5.0F);
         }

         if (var4 && var2 instanceof ск) {
            byte var6 = 0;
            if (this.world.getDifficulty() == яl.NORMAL) {
               var6 = 10;
            } else if (this.world.getDifficulty() == яl.HARD) {
               var6 = 40;
            }

            if (var6 > 0) {
               ((ск)var2).addPotionEffect(new хЛ(кЕ.WITHER, 20 * var6, 1));
            }
         }
      }
   }

   @Override
   public float getExplosionResistance(6ю var1, O0 var2, цМ var3, йщ var4, Сй var5, float var6) {
      return this.isSkullInvulnerable() && Вэ.canDestroyBlock(var4) ? Math.min(0.8F, var6) : var6;
   }
}
