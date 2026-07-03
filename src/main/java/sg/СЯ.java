package sg;

import java.util.Random;

public class СЯ extends б4 implements Ащ, Чй, ЕЦ {
   Вг world;
   Random rand;
   float rotationYaw;

   @Override
   protected ф9 getDefaultItem() {
      return оТ.EGG;
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      var1.getEntity().attackEntityFrom(ЪЭ.causeThrownDamage(this, this.func_234616_v_()), 0.0F);
   }

   @Override
   protected void onImpact(фУ var1) {
      super.onImpact(var1);
      if (!this.world.isRemote) {
         if (this.rand.nextInt(8) == 0) {
            byte var2 = 1;
            if (this.rand.nextInt(32) == 0) {
               var2 = 4;
            }

            for (int var3 = 0; var3 < var2; var3++) {
               Лю var4 = (Лю)1Х.CHICKEN.create(this.world);
               var4.setGrowingAge(-24000);
               var4.setLocationAndAngles(this.getPosX(), this.getPosY(), this.getPosZ(), this.rotationYaw, 0.0F);
               this.world.addEntity(var4);
            }
         }

         this.world.setEntityState(this, (byte)3);
         this.remove();
      }
   }

   public СЯ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public СЯ(Вг var1, double var2, double var4, double var6) {
      super(1Х.EGG, var2, var4, var6, var1);
   }

   public СЯ(Вг var1, ск var2) {
      super(1Х.EGG, var2, var1);
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 3) {
         double var2 = 0.08;

         for (int var4 = 0; var4 < 8; var4++) {
            this.world
               .addParticle(
                  new Еэ(ъН.ITEM, this.getItem()),
                  this.getPosX(),
                  this.getPosY(),
                  this.getPosZ(),
                  ((double)this.rand.nextFloat() - 0.5) * 0.08,
                  ((double)this.rand.nextFloat() - 0.5) * 0.08,
                  ((double)this.rand.nextFloat() - 0.5) * 0.08
               );
         }
      }
   }
}
