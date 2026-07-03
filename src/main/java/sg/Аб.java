package sg;

public class Аб extends б4 implements Ащ, Чй, ЕЦ {
   Вг world;

   public Аб(Вг var1, double var2, double var4, double var6) {
      super(1Х.SNOWBALL, var2, var4, var6, var1);
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      if (!this.world.isRemote) {
         this.world.setEntityState(this, (byte)3);
         this.remove();
      }
   }

   private Х5 makeParticle() {
      мЕ var1 = this.func_213882_k();
      return (Х5)(var1.isEmpty() ? ъН.ITEM_SNOWBALL : new Еэ(ъН.ITEM, var1));
   }

   @Override
   protected ф9 getDefaultItem() {
      return оТ.SNOWBALL;
   }

   public Аб(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public Аб(Вг var1, ск var2) {
      super(1Х.SNOWBALL, var2, var1);
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 3) {
         Х5 var2 = this.makeParticle();

         for (int var3 = 0; var3 < 8; var3++) {
            this.world.addParticle(var2, this.getPosX(), this.getPosY(), this.getPosZ(), 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      ЪЮ var2 = var1.getEntity();
      int var3 = var2 instanceof оэ ? 3 : 0;
      var2.attackEntityFrom(ЪЭ.causeThrownDamage(this, this.func_234616_v_()), (float)var3);
   }
}
