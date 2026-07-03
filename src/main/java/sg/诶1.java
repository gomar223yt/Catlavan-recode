package sg;

import java.util.Random;

public class 诶1 extends Лм implements Ж弟 {
   static тФ POWER;
   4ч stateContainer;

   private static void powerTarget(西Б var0, йщ var1, int var2, цМ var3, int var4) {
      var0.setBlockState(var3, (йщ)var1.with(POWER, Integer.valueOf(var2)), 3);
      var0.getPendingBlockTicks().scheduleTick(var3, var1.getBlock(), var4);
   }

   @Override
   public void onProjectileCollision(Вг var1, йщ var2, 8衣 var3, Щ7 var4) {
      int var5 = getPowerFromHitVec(var1, var2, var3, var4);
      ЪЮ var6 = var4.func_234616_v_();
      if (var6 instanceof ГЕ) {
         ГЕ var7 = (ГЕ)var6;
         var7.addStat(Oс.field_232863_aD_);
         Сl.TARGET_HIT.test(var7, var4, var3.getHitVec(), var5);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(POWER);
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   private static int getPowerFromHitVec(8衣 var0, Ды var1) {
      弟l var2 = var0.getFace();
      double var3 = Math.abs(УХ.frac(var1.x) - 0.5);
      double var5 = Math.abs(УХ.frac(var1.y) - 0.5);
      double var7 = Math.abs(УХ.frac(var1.z) - 0.5);
      弟l$ы var9 = var2.getAxis();
      double var10;
      if (var9 == 弟l$ы.Y) {
         var10 = Math.max(var3, var7);
      } else if (var9 == 弟l$ы.Z) {
         var10 = Math.max(var3, var5);
      } else {
         var10 = Math.max(var5, var7);
      }

      return Math.max(1, УХ.ceil(15.0 * УХ.clamp((0.5 - var10) / 0.5, 0.0, 1.0)));
   }

   public static void _мЭ/* $VF was: 8мЭ*/() {
      POWER = Бм.POWER_0_15;
   }

   private static int getPowerFromHitVec(西Б var0, йщ var1, 8衣 var2, ЪЮ var3) {
      int var4 = getPowerFromHitVec(var2, var2.getHitVec());
      int var5 = var3 instanceof жг ? 20 : 8;
      if (!var0.getPendingBlockTicks().isTickScheduled(var2.getPos(), var1.getBlock())) {
         powerTarget(var0, var1, var4, var2.getPos(), var5);
      }

      return var4;
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Integer)var1.get(POWER) != 0) {
         var2.setBlockState(var3, (йщ)var1.with(POWER, Integer.valueOf(0)), 3);
      }
   }

   public 诶1(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(POWER, Integer.valueOf(0)));
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var2.isRemote() && !var1.isIn(var4.getBlock()) && (Integer)var1.get(POWER) > 0 && !var2.getPendingBlockTicks().isTickScheduled(var3, this)) {
         var2.setBlockState(var3, (йщ)var1.with(POWER, Integer.valueOf(0)), 18);
      }
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return (Integer)var1.get(POWER);
   }
}
