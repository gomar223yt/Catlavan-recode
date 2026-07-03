package sg;

import java.util.List;
import java.util.Optional;
import org.apache.commons.lang3.ArrayUtils;

public class КI extends рЬ implements Ж弟, 4ь {
   static ОП HORIZONTAL_FACING;
   static ЦА PART;
   static ъо OCCUPIED;
   9Ы BED_BASE_SHAPE;
   9Ы CORNER_NW;
   9Ы CORNER_SW;
   9Ы CORNER_NE;
   9Ы CORNER_SE;
   static 9Ы NORTH_FACING_SHAPE;
   static 9Ы SOUTH_FACING_SHAPE;
   static 9Ы WEST_FACING_SHAPE;
   static 9Ы EAST_FACING_SHAPE;
   лЗ color;
   4ч stateContainer;

   public static 弟l getBedDirection(O0 var0, цМ var1) {
      йщ var2 = var0.getBlockState(var1);
      return var2.getBlock() instanceof КI ? (弟l)var2.get(HORIZONTAL_FACING) : null;
   }

   private static int[][] func_242655_a(弟l var0) {
      return new int[][]{{0, 0}, {-var0.getXOffset(), -var0.getZOffset()}};
   }

   private static Optional func_242653_a(1Х var0, ю3 var1, цМ var2, 弟l var3, 弟l var4) {
      int[][] var5 = func_242658_b(var3, var4);
      Optional var6 = func_242654_a(var0, var1, var2, var5, true);
      if (var6.isPresent()) {
         return var6;
      } else {
         цМ var7 = var2.down();
         Optional var8 = func_242654_a(var0, var1, var7, var5, true);
         if (var8.isPresent()) {
            return var8;
         } else {
            int[][] var9 = func_242655_a(var3);
            Optional var10 = func_242654_a(var0, var1, var2, var9, true);
            if (var10.isPresent()) {
               return var10;
            } else {
               Optional var11 = func_242654_a(var0, var1, var2, var5, false);
               if (var11.isPresent()) {
                  return var11;
               } else {
                  Optional var12 = func_242654_a(var0, var1, var7, var5, false);
                  return var12.isPresent() ? var12 : func_242654_a(var0, var1, var2, var9, false);
               }
            }
         }
      }
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.CONSUME;
      } else {
         if (var1.get(PART) != РИ.HEAD) {
            var3 = var3.offset((弟l)var1.get(HORIZONTAL_FACING));
            var1 = var2.getBlockState(var3);
            if (!var1.isIn(this)) {
               return _8.CONSUME;
            }
         }

         if (!doesBedWork(var2)) {
            var2.removeBlock(var3, false);
            цМ var7 = var3.offset(((弟l)var1.get(HORIZONTAL_FACING)).getOpposite());
            if (var2.getBlockState(var7).isIn(this)) {
               var2.removeBlock(var7, false);
            }

            var2.createExplosion(
               (ЪЮ)null, ЪЭ.func_233546_a_(), (я诶)null, (double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5, 5.0F, true, х.DESTROY
            );
            return _8.SUCCESS;
         } else if ((Boolean)var1.get(OCCUPIED)) {
            if (!this.tryWakeUpVillager(var2, var3)) {
               var4.sendStatusMessage(new йа("block.minecraft.bed.occupied"), true);
            }

            return _8.SUCCESS;
         } else {
            var4.trySleep(var3).ifLeft(var1x -> {
               if (var1x != null) {
                  var4.sendStatusMessage(var1x.getMessage(), true);
               }
            });
            return _8.SUCCESS;
         }
      }
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.ENTITYBLOCK_ANIMATED;
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote && var4.isCreative()) {
         РИ var5 = (РИ)var3.get(PART);
         if (var5 == РИ.FOOT) {
            цМ var6 = var2.offset(getDirectionToOther(var5, (弟l)var3.get(HORIZONTAL_FACING)));
            йщ var7 = var1.getBlockState(var6);
            if (var7.getBlock() == this && var7.get(PART) == РИ.HEAD) {
               var1.setBlockState(var6, Рщ.AIR.getDefaultState(), 35);
               var1.playEvent(var4, 2001, var6, Лм.getStateId(var7));
            }
         }
      }

      super.onBlockHarvested(var1, var2, var3, var4);
   }

   private static boolean isBedBelow(O0 var0, цМ var1) {
      return var0.getBlockState(var1.down()).getBlock() instanceof КI;
   }

   private static Optional func_242654_a(1Х var0, ю3 var1, цМ var2, int[][] var3, boolean var4) {
      цМ$Л var5 = new цМ$Л();

      for (int[] var9 : var3) {
         var5.setPos(var2.getX() + var9[0], var2.getY(), var2.getZ() + var9[1]);
         Ды var10 = юи.func_242379_a(var0, var1, var5, var4);
         if (var10 != null) {
            return Optional.of(var10);
         }
      }

      return Optional.empty();
   }

   public static void Мг() {
      PART = Бм.BED_PART;
      OCCUPIED = Бм.OCCUPIED;
      BED_BASE_SHAPE = Лм.makeCuboidShape(0.0, 3.0, 0.0, 16.0, 9.0, 16.0);
      CORNER_NW = Лм.makeCuboidShape(0.0, 0.0, 0.0, 3.0, 3.0, 3.0);
      CORNER_SW = Лм.makeCuboidShape(0.0, 0.0, 13.0, 3.0, 3.0, 16.0);
      CORNER_NE = Лм.makeCuboidShape(13.0, 0.0, 0.0, 16.0, 3.0, 3.0);
      CORNER_SE = Лм.makeCuboidShape(13.0, 0.0, 13.0, 16.0, 3.0, 16.0);
      NORTH_FACING_SHAPE = OЯ.or(BED_BASE_SHAPE, CORNER_NW, CORNER_NE);
      SOUTH_FACING_SHAPE = OЯ.or(BED_BASE_SHAPE, CORNER_SW, CORNER_SE);
      WEST_FACING_SHAPE = OЯ.or(BED_BASE_SHAPE, CORNER_NW, CORNER_SW);
      EAST_FACING_SHAPE = OЯ.or(BED_BASE_SHAPE, CORNER_NE, CORNER_SE);
   }

   private void bounceEntity(ЪЮ var1) {
      Ды var2 = var1.getMotion();
      if (var2.y < 0.0) {
         double var3 = var1 instanceof ск ? 1.0 : 0.8;
         var1.setMotion(var2.x, -var2.y * 0.66F * var3, var2.z);
      }
   }

   private static int[][] func_242658_b(弟l var0, 弟l var1) {
      return new int[][]{
         {var1.getXOffset(), var1.getZOffset()},
         {var1.getXOffset() - var0.getXOffset(), var1.getZOffset() - var0.getZOffset()},
         {var1.getXOffset() - var0.getXOffset() * 2, var1.getZOffset() - var0.getZOffset() * 2},
         {-var0.getXOffset() * 2, -var0.getZOffset() * 2},
         {-var1.getXOffset() - var0.getXOffset() * 2, -var1.getZOffset() - var0.getZOffset() * 2},
         {-var1.getXOffset() - var0.getXOffset(), -var1.getZOffset() - var0.getZOffset()},
         {-var1.getXOffset(), -var1.getZOffset()},
         {-var1.getXOffset() + var0.getXOffset(), -var1.getZOffset() + var0.getZOffset()},
         {var0.getXOffset(), var0.getZOffset()},
         {var1.getXOffset() + var0.getXOffset(), var1.getZOffset() + var0.getZOffset()}
      };
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      弟l var2 = var1.getPlacementHorizontalFacing();
      цМ var3 = var1.getPos();
      цМ var4 = var3.offset(var2);
      return var1.getWorld().getBlockState(var4).isReplaceable(var1) ? (йщ)this.getDefaultState().with(HORIZONTAL_FACING, var2) : null;
   }

   @Override
   public long getPositionRandom(йщ var1, цМ var2) {
      цМ var3 = var2.offset((弟l)var1.get(HORIZONTAL_FACING), var1.get(PART) == РИ.HEAD ? 0 : 1);
      return УХ.getCoordinateRandom(var3.getX(), var2.getY(), var3.getZ());
   }

   public лЗ getColor() {
      return this.color;
   }

   @Override
   public void onLanded(O0 var1, ЪЮ var2) {
      if (var2.isSuppressingBounce()) {
         super.onLanded(var1, var2);
      } else {
         this.bounceEntity(var2);
      }
   }

   private static 弟l getDirectionToOther(РИ var0, 弟l var1) {
      return var0 == РИ.FOOT ? var1 : var1.getOpposite();
   }

   private boolean tryWakeUpVillager(Вг var1, цМ var2) {
      List var3 = var1.getEntitiesWithinAABB(йИ.class, new эл(var2), ск::isSleeping);
      if (var3.isEmpty()) {
         return false;
      } else {
         ((йИ)var3.get(0)).wakeUp();
         return true;
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING, PART, OCCUPIED);
   }

   @Override
   public void onBlockPlacedBy(Вг var1, цМ var2, йщ var3, ск var4, мЕ var5) {
      super.onBlockPlacedBy(var1, var2, var3, var4, var5);
      if (!var1.isRemote) {
         цМ var6 = var2.offset((弟l)var3.get(HORIZONTAL_FACING));
         var1.setBlockState(var6, (йщ)var3.with(PART, РИ.HEAD), 3);
         var1.func_230547_a_(var2, Рщ.AIR);
         var3.updateNeighbours(var1, var2, 3);
      }
   }

   public static 弟l getFootDirection(йщ var0) {
      弟l var1 = (弟l)var0.get(HORIZONTAL_FACING);
      return var0.get(PART) == РИ.HEAD ? var1.getOpposite() : var1;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      弟l var5 = getFootDirection(var1).getOpposite();
      switch (а必.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
         case 1:
            return NORTH_FACING_SHAPE;
         case 2:
            return SOUTH_FACING_SHAPE;
         case 3:
            return WEST_FACING_SHAPE;
         default:
            return EAST_FACING_SHAPE;
      }
   }

   public static Optional func_242652_a(1Х var0, ю3 var1, цМ var2, float var3) {
      弟l var4 = (弟l)var1.getBlockState(var2).get(HORIZONTAL_FACING);
      弟l var5 = var4.rotateY();
      弟l var6 = var5.hasOrientation(var3) ? var5.getOpposite() : var5;
      if (isBedBelow(var1, var2)) {
         return func_242653_a(var0, var1, var2, var4, var6);
      } else {
         int[][] var7 = func_242656_a(var4, var6);
         Optional var8 = func_242654_a(var0, var1, var2, var7, true);
         return var8.isPresent() ? var8 : func_242654_a(var0, var1, var2, var7, false);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 != getDirectionToOther((РИ)var1.get(PART), (弟l)var1.get(HORIZONTAL_FACING))) {
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         return var3.isIn(this) && var3.get(PART) != var1.get(PART) ? (йщ)var1.with(OCCUPIED, (Boolean)var3.get(OCCUPIED)) : Рщ.AIR.getDefaultState();
      }
   }

   public static ую getMergeType(йщ var0) {
      РИ var1 = (РИ)var0.get(PART);
      return var1 == РИ.HEAD ? ую.FIRST : ую.SECOND;
   }

   public static boolean doesBedWork(Вг var0) {
      return var0.getDimensionType().doesBedWork();
   }

   @Override
   public void onFallenUpon(Вг var1, цМ var2, ЪЮ var3, float var4) {
      super.onFallenUpon(var1, var2, var3, var4 * 0.5F);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   public КI(лЗ var1, щя$ф var2) {
      super(var2);
      this.color = var1;
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(PART, РИ.FOOT)).with(OCCUPIED, Boolean.valueOf(false)));
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.DESTROY;
   }

   private static int[][] func_242656_a(弟l var0, 弟l var1) {
      return (int[][])ArrayUtils.addAll(func_242658_b(var0, var1), func_242655_a(var0));
   }

   @Override
   public ев createNewTileEntity(O0 var1) {
      return new ся(this.color);
   }
}
