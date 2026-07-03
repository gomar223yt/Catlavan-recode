package sg;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class 63 extends Лм implements Ж弟, 6ь {
   пю fluid;
   static тФ LEVEL;
   List fluidStatesCache;
   4ч stateContainer;
   static 9Ы LAVA_COLLISION_SHAPE;

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (this.reactWithNeighbors(var2, var3, var1)) {
         var2.getPendingFluidTicks().scheduleTick(var3, var1.getFluidState().getFluid(), this.fluid.getTickRate(var2));
      }
   }

   @Override
   public Хц pickupFluid(西Б var1, цМ var2, йщ var3) {
      if ((Integer)var3.get(LEVEL) == 0) {
         var1.setBlockState(var2, Рщ.AIR.getDefaultState(), 11);
         return this.fluid;
      } else {
         return яЙ.EMPTY;
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var1.getFluidState().isSource() || var3.getFluidState().isSource()) {
         var4.getPendingFluidTicks().scheduleTick(var5, var1.getFluidState().getFluid(), this.fluid.getTickRate(var4));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   protected _3/* $VF was: 63*/(пю var1, щя$ф var2) {
      super(var2);
      this.fluid = var1;
      this.fluidStatesCache = Lists.newArrayList();
      this.fluidStatesCache.add(var1.getStillFluidState(false));

      for (int var3 = 1; var3 < 8; var3++) {
         this.fluidStatesCache.add(var1.getFlowingFluidState(8 - var3, false));
      }

      this.fluidStatesCache.add(var1.getFlowingFluidState(8, true));
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(LEVEL, Integer.valueOf(0)));
   }

   @Override
   public Сй getFluidState(йщ var1) {
      int var2 = (Integer)var1.get(LEVEL);
      return (Сй)this.fluidStatesCache.get(Math.min(var2, 8));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return OЯ.empty();
   }

   @Override
   public boolean isSideInvisible(йщ var1, йщ var2, 弟l var3) {
      return var2.getFluidState().getFluid().isEquivalentTo(this.fluid);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(LEVEL);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return !this.fluid.isIn(оI.LAVA);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (this.reactWithNeighbors(var2, var3, var1)) {
         var2.getPendingFluidTicks().scheduleTick(var3, var1.getFluidState().getFluid(), this.fluid.getTickRate(var2));
      }
   }

   private void triggerMixEffects(西Б var1, цМ var2) {
      var1.playEvent(1501, var2, 0);
   }

   public static void ъП() {
      LEVEL = Бм.LEVEL_0_15;
      LAVA_COLLISION_SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return var4.func_216378_a(LAVA_COLLISION_SHAPE, var3, true) && var1.get(LEVEL) == 0 && var4.func_230426_a_(var2.getFluidState(var3.up()), this.fluid)
         ? LAVA_COLLISION_SHAPE
         : OЯ.empty();
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      var1.getFluidState().randomTick(var2, var3, var4);
   }

   @Override
   public boolean ticksRandomly(йщ var1) {
      return var1.getFluidState().ticksRandomly();
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.INVISIBLE;
   }

   @Override
   public boolean propagatesSkylightDown(йщ var1, O0 var2, цМ var3) {
      return false;
   }

   @Override
   public List getDrops(йщ var1, 9O$ж var2) {
      return Collections.emptyList();
   }

   private boolean reactWithNeighbors(Вг var1, цМ var2, йщ var3) {
      if (this.fluid.isIn(оI.LAVA)) {
         boolean var4 = var1.getBlockState(var2.down()).isIn(Рщ.SOUL_SOIL);

         for (弟l var8 : 弟l.values()) {
            if (var8 != 弟l.DOWN) {
               цМ var9 = var2.offset(var8);
               if (var1.getFluidState(var9).isTagged(оI.WATER)) {
                  Лм var10 = var1.getFluidState(var2).isSource() ? Рщ.OBSIDIAN : Рщ.COBBLESTONE;
                  var1.setBlockState(var2, var10.getDefaultState());
                  this.triggerMixEffects(var1, var2);
                  return false;
               }

               if (var4 && var1.getBlockState(var9).isIn(Рщ.BLUE_ICE)) {
                  var1.setBlockState(var2, Рщ.BASALT.getDefaultState());
                  this.triggerMixEffects(var1, var2);
                  return false;
               }
            }
         }
      }

      return true;
   }
}
