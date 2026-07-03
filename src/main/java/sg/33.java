package sg;

import java.util.Random;

public class 33 extends аГ implements Ж弟 {
   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return super.isValidGround(var1, var2, var3) || var1.isIn(Рщ.NETHERRACK) || var1.isIn(Рщ.SOUL_SAND) || var1.isIn(Рщ.SOUL_SOIL);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      9Ы var5 = this.getShape(var1, var2, var3, 弟н.dummy());
      Ды var6 = var5.getBoundingBox().getCenter();
      double var7 = (double)var3.getX() + var6.x;
      double var9 = (double)var3.getZ() + var6.z;

      for (int var11 = 0; var11 < 3; var11++) {
         if (var4.nextBoolean()) {
            var2.addParticle(
               ъН.SMOKE, var7 + var4.nextDouble() / 5.0, (double)var3.getY() + (0.5 - var4.nextDouble()), var9 + var4.nextDouble() / 5.0, 0.0, 0.0, 0.0
            );
         }
      }
   }

   public _3/* $VF was: 33*/(lЭ var1, щя$ф var2) {
      super(var1, 8, var2);
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var2.isRemote && var2.getDifficulty() != яl.PEACEFUL && var4 instanceof ск) {
         ск var5 = (ск)var4;
         if (!var5.isInvulnerableTo(ЪЭ.WITHER)) {
            var5.addPotionEffect(new хЛ(кЕ.WITHER, 40));
         }
      }
   }
}
