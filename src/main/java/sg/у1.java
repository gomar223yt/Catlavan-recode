package sg;

import java.util.Random;
import java.util.stream.IntStream;

public class у1 extends Лм implements Ж弟, 6ь, Оз, 4l {
   Лм modelBlock;
   йщ modelState;
   static ОП FACING;
   static ЦА SHAPE;
   static ЦА HALF;
   static ъо WATERLOGGED;
   9Ы AABB_SLAB_TOP;
   9Ы AABB_SLAB_BOTTOM;
   9Ы NWD_CORNER;
   9Ы SWD_CORNER;
   9Ы NWU_CORNER;
   9Ы SWU_CORNER;
   9Ы NED_CORNER;
   9Ы SED_CORNER;
   9Ы NEU_CORNER;
   9Ы SEU_CORNER;
   static 9Ы[] SLAB_TOP_SHAPES;
   static 9Ы[] SLAB_BOTTOM_SHAPES;
   static int[] PALETTE_SHAPE_MAP;
   4ч stateContainer;

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (var1.get(HALF) == 弟о.TOP ? SLAB_TOP_SHAPES : SLAB_BOTTOM_SHAPES)[PALETTE_SHAPE_MAP[this.getPaletteId(var1)]];
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var1.isIn(var1.getBlock())) {
         this.modelState.neighborChanged(var2, var3, Рщ.AIR, var3, false);
         this.modelBlock.onBlockAdded(this.modelState, var2, var3, var4, false);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, HALF, SHAPE, WATERLOGGED);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public float getExplosionResistance() {
      return this.modelBlock.getExplosionResistance();
   }

   private static 9Ы[] makeShapes(9Ы var0, 9Ы var1, 9Ы var2, 9Ы var3, 9Ы var4) {
      return IntStream.range(0, 16).mapToObj(var5 -> combineShapes(var5, var0, var1, var2, var3, var4)).toArray(9Ы[]::new);
   }

   private static нц getShapeProperty(йщ var0, O0 var1, цМ var2) {
      弟l var3 = (弟l)var0.get(FACING);
      йщ var4 = var1.getBlockState(var2.offset(var3));
      if (isBlockStairs(var4) && var0.get(HALF) == var4.get(HALF)) {
         弟l var5 = (弟l)var4.get(FACING);
         if (var5.getAxis() != ((弟l)var0.get(FACING)).getAxis() && isDifferentStairs(var0, var1, var2, var5.getOpposite())) {
            if (var5 == var3.rotateYCCW()) {
               return нц.OUTER_LEFT;
            }

            return нц.OUTER_RIGHT;
         }
      }

      йщ var7 = var1.getBlockState(var2.offset(var3.getOpposite()));
      if (isBlockStairs(var7) && var0.get(HALF) == var7.get(HALF)) {
         弟l var6 = (弟l)var7.get(FACING);
         if (var6.getAxis() != ((弟l)var0.get(FACING)).getAxis() && isDifferentStairs(var0, var1, var2, var6)) {
            if (var6 == var3.rotateYCCW()) {
               return нц.INNER_LEFT;
            }

            return нц.INNER_RIGHT;
         }
      }

      return нц.STRAIGHT;
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      return this.modelState.onBlockActivated(var2, var4, var5, var6);
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      this.modelBlock.tick(var1, var2, var3, var4);
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      this.modelBlock.randomTick(var1, var2, var3, var4);
   }

   private static 9Ы combineShapes(int var0, 9Ы var1, 9Ы var2, 9Ы var3, 9Ы var4, 9Ы var5) {
      9Ы var6 = var1;
      if ((var0 & 1) != 0) {
         var6 = OЯ.or(var1, var2);
      }

      if ((var0 & 2) != 0) {
         var6 = OЯ.or(var6, var3);
      }

      if ((var0 & 4) != 0) {
         var6 = OЯ.or(var6, var4);
      }

      if ((var0 & 8) != 0) {
         var6 = OЯ.or(var6, var5);
      }

      return var6;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   public void onExplosionDestroy(Вг var1, цМ var2, 6ю var3) {
      this.modelBlock.onExplosionDestroy(var1, var2, var3);
   }

   private static boolean isDifferentStairs(йщ var0, O0 var1, цМ var2, 弟l var3) {
      йщ var4 = var1.getBlockState(var2.offset(var3));
      return !isBlockStairs(var4) || var4.get(FACING) != var0.get(FACING) || var4.get(HALF) != var0.get(HALF);
   }

   public static void иО() {
      FACING = рЬ.HORIZONTAL_FACING;
      HALF = Бм.HALF;
      SHAPE = Бм.STAIRS_SHAPE;
      WATERLOGGED = Бм.WATERLOGGED;
      AABB_SLAB_TOP = ЮЧ.TOP_SHAPE;
      AABB_SLAB_BOTTOM = ЮЧ.BOTTOM_SHAPE;
      NWD_CORNER = Лм.makeCuboidShape(0.0, 0.0, 0.0, 8.0, 8.0, 8.0);
      SWD_CORNER = Лм.makeCuboidShape(0.0, 0.0, 8.0, 8.0, 8.0, 16.0);
      NWU_CORNER = Лм.makeCuboidShape(0.0, 8.0, 0.0, 8.0, 16.0, 8.0);
      SWU_CORNER = Лм.makeCuboidShape(0.0, 8.0, 8.0, 8.0, 16.0, 16.0);
      NED_CORNER = Лм.makeCuboidShape(8.0, 0.0, 0.0, 16.0, 8.0, 8.0);
      SED_CORNER = Лм.makeCuboidShape(8.0, 0.0, 8.0, 16.0, 8.0, 16.0);
      NEU_CORNER = Лм.makeCuboidShape(8.0, 8.0, 0.0, 16.0, 16.0, 8.0);
      SEU_CORNER = Лм.makeCuboidShape(8.0, 8.0, 8.0, 16.0, 16.0, 16.0);
      SLAB_TOP_SHAPES = makeShapes(AABB_SLAB_TOP, NWD_CORNER, NED_CORNER, SWD_CORNER, SED_CORNER);
      SLAB_BOTTOM_SHAPES = makeShapes(AABB_SLAB_BOTTOM, NWU_CORNER, NEU_CORNER, SWU_CORNER, SEU_CORNER);
      PALETTE_SHAPE_MAP = new int[]{12, 5, 3, 10, 14, 13, 7, 11, 13, 7, 11, 14, 8, 4, 1, 2, 4, 1, 2, 8};
   }

   public static boolean isBlockStairs(йщ var0) {
      return var0.getBlock() instanceof у1;
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   @Override
   public void onPlayerDestroy(西Б var1, цМ var2, йщ var3) {
      this.modelBlock.onPlayerDestroy(var1, var2, var3);
   }

   @Override
   public void onBlockClicked(йщ var1, Вг var2, цМ var3, М3 var4) {
      this.modelState.onBlockClicked(var2, var3, var4);
   }

   @Override
   public boolean ticksRandomly(йщ var1) {
      return this.modelBlock.ticksRandomly(var1);
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var1.isIn(var4.getBlock())) {
         this.modelState.onReplaced(var2, var3, var4, var5);
      }
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      this.modelBlock.animateTick(var1, var2, var3, var4);
   }

   @Override
   public void onEntityWalk(Вг var1, цМ var2, ЪЮ var3) {
      this.modelBlock.onEntityWalk(var1, var2, var3);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      弟l var3 = (弟l)var1.get(FACING);
      нц var4 = (нц)var1.get(SHAPE);
      switch (Жв.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            if (var3.getAxis() == 弟l$ы.Z) {
               switch (Жв.$SwitchMap$net$minecraft$state$properties$StairsShape[var4.ordinal()]) {
                  case 1:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.INNER_RIGHT);
                  case 2:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.INNER_LEFT);
                  case 3:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.OUTER_RIGHT);
                  case 4:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.OUTER_LEFT);
                  default:
                     return var1.rotate(Х9.CLOCKWISE_180);
               }
            }
            break;
         case 2:
            if (var3.getAxis() == 弟l$ы.X) {
               switch (Жв.$SwitchMap$net$minecraft$state$properties$StairsShape[var4.ordinal()]) {
                  case 1:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.INNER_LEFT);
                  case 2:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.INNER_RIGHT);
                  case 3:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.OUTER_RIGHT);
                  case 4:
                     return (йщ)var1.rotate(Х9.CLOCKWISE_180).with(SHAPE, нц.OUTER_LEFT);
                  case 5:
                     return var1.rotate(Х9.CLOCKWISE_180);
               }
            }
      }

      return super.mirror(var1, var2);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var2.getAxis().isHorizontal()
         ? (йщ)var1.with(SHAPE, getShapeProperty(var1, var4, var5))
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   protected у1(йщ var1, щя$ф var2) {
      super(var2);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(HALF, 弟о.BOTTOM)).with(SHAPE, нц.STRAIGHT))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
      this.modelBlock = var1.getBlock();
      this.modelState = var1;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      弟l var2 = var1.getFace();
      цМ var3 = var1.getPos();
      Сй var4 = var1.getWorld().getFluidState(var3);
      йщ var5 = (йщ)((йщ)((йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing()))
            .with(HALF, var2 == 弟l.DOWN || var2 != 弟l.UP && var1.getHitVec().y - (double)var3.getY() > 0.5 ? 弟о.TOP : 弟о.BOTTOM))
         .with(WATERLOGGED, Boolean.valueOf(var4.getFluid() == яЙ.WATER));
      return (йщ)var5.with(SHAPE, getShapeProperty(var5, var1.getWorld(), var3));
   }

   private int getPaletteId(йщ var1) {
      return ((нц)var1.get(SHAPE)).ordinal() * 4 + ((弟l)var1.get(FACING)).getHorizontalIndex();
   }
}
