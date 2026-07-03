package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

public class Уъ extends 3Д implements Ж弟 {
   static ъо LIT;
   Map BURNED_TORCHES;
   4ч stateContainer;
   Х5 particleData;

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   public static void _п/* $VF was: 3п*/() {
      LIT = Бм.LIT;
      BURNED_TORCHES = new WeakHashMap();
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      for (弟l var9 : 弟l.values()) {
         var2.notifyNeighborsOfStateChange(var3.offset(var9), this);
      }
   }

   protected Уъ(щя$ф var1) {
      super(var1, ПЭ.REDSTONE_DUST);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(LIT, Boolean.valueOf(true)));
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var4 == 弟l.DOWN ? var1.getWeakPower(var2, var3, var4) : 0;
   }

   protected boolean shouldBeOff(Вг var1, цМ var2, йщ var3) {
      return var1.isSidePowered(var2.down(), 弟l.DOWN);
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(LIT) && 弟l.UP != var4 ? 15 : 0;
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5) {
         for (弟l var9 : 弟l.values()) {
            var2.notifyNeighborsOfStateChange(var3.offset(var9), this);
         }
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(LIT);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(LIT)) {
         double var5 = (double)var3.getX() + 0.5 + (var4.nextDouble() - 0.5) * 0.2;
         double var7 = (double)var3.getY() + 0.7 + (var4.nextDouble() - 0.5) * 0.2;
         double var9 = (double)var3.getZ() + 0.5 + (var4.nextDouble() - 0.5) * 0.2;
         var2.addParticle(this.particleData, var5, var7, var9, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if ((Boolean)var1.get(LIT) == this.shouldBeOff(var2, var3, var1) && !var2.getPendingBlockTicks().isTickPending(var3, this)) {
         var2.getPendingBlockTicks().scheduleTick(var3, this, 2);
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      boolean var5 = this.shouldBeOff(var2, var3, var1);
      List var6 = (List)BURNED_TORCHES.get(var2);

      while (var6 != null && !var6.isEmpty() && var2.getGameTime() - ((8Я)var6.get(0)).time > 60L) {
         var6.remove(0);
      }

      if ((Boolean)var1.get(LIT)) {
         if (var5) {
            var2.setBlockState(var3, (йщ)var1.with(LIT, Boolean.valueOf(false)), 3);
            if (isBurnedOut(var2, var3, true)) {
               var2.playEvent(1502, var3, 0);
               var2.getPendingBlockTicks().scheduleTick(var3, var2.getBlockState(var3).getBlock(), 160);
            }
         }
      } else if (!var5 && !isBurnedOut(var2, var3, false)) {
         var2.setBlockState(var3, (йщ)var1.with(LIT, Boolean.valueOf(true)), 3);
      }
   }

   private static boolean isBurnedOut(Вг var0, цМ var1, boolean var2) {
      List var3 = BURNED_TORCHES.computeIfAbsent(var0, var0x -> Lists.newArrayList());
      if (var2) {
         var3.add(new 8Я(var1.toImmutable(), var0.getGameTime()));
      }

      int var4 = 0;

      for (int var5 = 0; var5 < var3.size(); var5++) {
         8Я var6 = (8Я)var3.get(var5);
         if (var6.pos.equals(var1)) {
            if (++var4 >= 8) {
               return true;
            }
         }
      }

      return false;
   }
}
