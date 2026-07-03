package sg;

public class Яб extends 0И implements Ащ, Чй, ЕЦ {
   Вг world;

   public Яб(Вг var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(1Х.SMALL_FIREBALL, var2, var4, var6, var8, var10, var12, var1);
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      if (!this.world.isRemote) {
         ЪЮ var2 = var1.getEntity();
         if (!var2.isImmuneToFire()) {
            ЪЮ var3 = this.func_234616_v_();
            int var4 = var2.getFireTimer();
            var2.setFire(5);
            boolean var5 = var2.attackEntityFrom(ЪЭ.func_233547_a_(this, var3), 5.0F);
            if (!var5) {
               var2.forceFireTicks(var4);
            } else if (var3 instanceof ск) {
               this.applyEnchantments((ск)var3, var2);
            }
         }
      }
   }

   public Яб(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void func_230299_a_(8衣 var1) {
      super.func_230299_a_(var1);
      if (!this.world.isRemote) {
         ЪЮ var2 = this.func_234616_v_();
         if (var2 == null || !(var2 instanceof 0Ф) || this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
            цМ var3 = var1.getPos().offset(var1.getFace());
            if (this.world.isAirBlock(var3)) {
               this.world.setBlockState(var3, ТК.getFireForPlacement(this.world, var3));
            }
         }
      }
   }

   public Яб(Вг var1, ск var2, double var3, double var5, double var7) {
      super(1Х.SMALL_FIREBALL, var2, var3, var5, var7, var1);
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      if (!this.world.isRemote) {
         this.remove();
      }
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return false;
   }

   @Override
   public boolean canBeCollidedWith() {
      return false;
   }
}
