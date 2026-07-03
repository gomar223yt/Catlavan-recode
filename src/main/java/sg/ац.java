package sg;

import java.util.Random;

public class ац extends Лм implements Ж弟 {
   static тФ DISTANCE;
   static ъо PERSISTENT;
   4ч stateContainer;

   @Override
   public boolean ticksRandomly(йщ var1) {
      return (Integer)var1.get(DISTANCE) == 7 && !(Boolean)var1.get(PERSISTENT);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if (var2.isRainingAt(var3.up()) && var4.nextInt(15) == 1) {
         цМ var5 = var3.down();
         йщ var6 = var2.getBlockState(var5);
         if (!var6.isSolid() || !var6.isSolidSide(var2, var5, 弟l.UP)) {
            double var7 = (double)var3.getX() + var4.nextDouble();
            double var9 = (double)var3.getY() - 0.05;
            double var11 = (double)var3.getZ() + var4.nextDouble();
            var2.addParticle(ъН.DRIPPING_WATER, var7, var9, var11, 0.0, 0.0, 0.0);
         }
      }
   }

   private static йщ updateDistance(йщ var0, 西Б var1, цМ var2) {
      int var3 = 7;
      цМ$Л var4 = new цМ$Л();

      for (弟l var8 : 弟l.values()) {
         var4.setAndMove(var2, var8);
         var3 = Math.min(var3, getDistance(var1.getBlockState(var4)) + 1);
         if (var3 == 1) {
            break;
         }
      }

      return (йщ)var0.with(DISTANCE, Integer.valueOf(var3));
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3) {
      return OЯ.empty();
   }

   @Override
   public int getOpacity(йщ var1, O0 var2, цМ var3) {
      return 1;
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      var2.setBlockState(var3, updateDistance(var1, var2, var3), 3);
   }

   public ац(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(DISTANCE, Integer.valueOf(7))).with(PERSISTENT, Boolean.valueOf(false)));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return updateDistance((йщ)this.getDefaultState().with(PERSISTENT, Boolean.valueOf(true)), var1.getWorld(), var1.getPos());
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!(Boolean)var1.get(PERSISTENT) && (Integer)var1.get(DISTANCE) == 7) {
         spawnDrops(var1, var2, var3);
         var2.removeBlock(var3, false);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(DISTANCE, PERSISTENT);
   }

   public static void Ър() {
      DISTANCE = Бм.DISTANCE_1_7;
      PERSISTENT = Бм.PERSISTENT;
   }

   private static int getDistance(йщ var0) {
      if (Еи.LOGS.contains(var0.getBlock())) {
         return 0;
      } else {
         return var0.getBlock() instanceof ац ? (Integer)var0.get(DISTANCE) : 7;
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      int var7 = getDistance(var3) + 1;
      if (var7 != 1 || (Integer)var1.get(DISTANCE) != var7) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      return var1;
   }
}
