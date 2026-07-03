package sg;

import java.util.Random;

public class э西 extends Лм implements Ж弟, 6ь, Оз, 4l {
   static тФ DISTANCE;
   static ъо WATERLOGGED;
   static ъо BOTTOM;
   9Ы TOP_SLAB_SHAPE;
   9Ы field_220124_g;
   9Ы BOTTOM_SLAB_SHAPE;
   9Ы FULL_SHAPE;
   4ч stateContainer;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(DISTANCE, WATERLOGGED, BOTTOM);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      цМ var2 = var1.getPos();
      Вг var3 = var1.getWorld();
      int var4 = getDistance(var3, var2);
      return (йщ)((йщ)((йщ)this.getDefaultState().with(WATERLOGGED, Boolean.valueOf(var3.getFluidState(var2).getFluid() == яЙ.WATER)))
            .with(DISTANCE, Integer.valueOf(var4)))
         .with(BOTTOM, Boolean.valueOf(this.hasScaffoldingBelow(var3, var2, var4)));
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      if (var4.func_216378_a(OЯ.fullCube(), var3, true) && !var4.getPosY()) {
         return TOP_SLAB_SHAPE;
      } else {
         return var1.get(DISTANCE) != 0 && var1.get(BOTTOM) && var4.func_216378_a(field_220124_g, var3, true) ? BOTTOM_SLAB_SHAPE : OЯ.empty();
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      if (!var4.hasItem(var1.getBlock().asItem())) {
         return var1.get(BOTTOM) ? FULL_SHAPE : TOP_SLAB_SHAPE;
      } else {
         return OЯ.fullCube();
      }
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var2.isRemote) {
         var2.getPendingBlockTicks().scheduleTick(var3, this, 1);
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      int var5 = getDistance(var2, var3);
      йщ var6 = (йщ)((йщ)var1.with(DISTANCE, Integer.valueOf(var5))).with(BOTTOM, Boolean.valueOf(this.hasScaffoldingBelow(var2, var3, var5)));
      if ((Integer)var6.get(DISTANCE) == 7) {
         if ((Integer)var1.get(DISTANCE) == 7) {
            var2.addEntity(
               new ЗК(var2, (double)var3.getX() + 0.5, (double)var3.getY(), (double)var3.getZ() + 0.5, (йщ)var6.with(WATERLOGGED, Boolean.valueOf(false)))
            );
         } else {
            var2.destroyBlock(var3, true);
         }
      } else if (var1 != var6) {
         var2.setBlockState(var3, var6, 3);
      }
   }

   public static void ж0() {
      BOTTOM_SLAB_SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
      field_220124_g = OЯ.fullCube().withOffset(0.0, -1.0, 0.0);
      DISTANCE = Бм.DISTANCE_0_7;
      WATERLOGGED = Бм.WATERLOGGED;
      BOTTOM = Бм.BOTTOM;
      9Ы var0 = Лм.makeCuboidShape(0.0, 14.0, 0.0, 16.0, 16.0, 16.0);
      9Ы var1 = Лм.makeCuboidShape(0.0, 0.0, 0.0, 2.0, 16.0, 2.0);
      9Ы var2 = Лм.makeCuboidShape(14.0, 0.0, 0.0, 16.0, 16.0, 2.0);
      9Ы var3 = Лм.makeCuboidShape(0.0, 0.0, 14.0, 2.0, 16.0, 16.0);
      9Ы var4 = Лм.makeCuboidShape(14.0, 0.0, 14.0, 16.0, 16.0, 16.0);
      TOP_SLAB_SHAPE = OЯ.or(var0, var1, var2, var3, var4);
      9Ы var5 = Лм.makeCuboidShape(0.0, 0.0, 0.0, 2.0, 2.0, 16.0);
      9Ы var6 = Лм.makeCuboidShape(14.0, 0.0, 0.0, 16.0, 2.0, 16.0);
      9Ы var7 = Лм.makeCuboidShape(0.0, 0.0, 14.0, 16.0, 2.0, 16.0);
      9Ы var8 = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 2.0);
      FULL_SHAPE = OЯ.or(BOTTOM_SLAB_SHAPE, TOP_SLAB_SHAPE, var6, var5, var8, var7);
   }

   @Override
   public 9Ы getRaytraceShape(йщ var1, O0 var2, цМ var3) {
      return OЯ.fullCube();
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      if (!var4.isRemote()) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      return var1;
   }

   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      return var2.getItem().getItem() == this.asItem();
   }

   protected э西(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(DISTANCE, Integer.valueOf(7))).with(WATERLOGGED, Boolean.valueOf(false)))
            .with(BOTTOM, Boolean.valueOf(false))
      );
   }

   private boolean hasScaffoldingBelow(O0 var1, цМ var2, int var3) {
      return var3 > 0 && !var1.getBlockState(var2.down()).isIn(this);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return getDistance(var2, var3) < 7;
   }

   public static int getDistance(O0 var0, цМ var1) {
      цМ$Л var2 = var1.toMutable().move(弟l.DOWN);
      йщ var3 = var0.getBlockState(var2);
      int var4 = 7;
      if (var3.isIn(Рщ.SCAFFOLDING)) {
         var4 = (Integer)var3.get(DISTANCE);
      } else if (var3.isSolidSide(var0, var2, 弟l.UP)) {
         return 0;
      }

      for (弟l var6 : 弟l$Б.HORIZONTAL) {
         йщ var7 = var0.getBlockState(var2.setAndMove(var1, var6));
         if (var7.isIn(Рщ.SCAFFOLDING)) {
            var4 = Math.min(var4, (Integer)var7.get(DISTANCE) + 1);
            if (var4 == 1) {
               break;
            }
         }
      }

      return var4;
   }
}
