package sg;

public class 诶l extends рЬ implements Ж弟, 6ь, Оз, 4l {
   щЩ material;
   static ъо OPEN;
   static ъо WATERLOGGED;
   static ОП HORIZONTAL_FACING;
   static ЦА HALF;
   static ъо POWERED;
   static 9Ы TOP_AABB;
   static 9Ы BOTTOM_AABB;
   static 9Ы NORTH_OPEN_AABB;
   static 9Ы SOUTH_OPEN_AABB;
   static 9Ы WEST_OPEN_AABB;
   static 9Ы EAST_OPEN_AABB;
   4ч stateContainer;

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (this.material == щЩ.IRON) {
         return _8.PASS;
      } else {
         var1 = (йщ)var1.func_235896_a_(OPEN);
         var2.setBlockState(var3, var1, 2);
         if ((Boolean)var1.get(WATERLOGGED)) {
            var2.getPendingFluidTicks().scheduleTick(var3, яЙ.WATER, яЙ.WATER.getTickRate(var2));
         }

         this.playSound(var4, var2, var3, (Boolean)var1.get(OPEN));
         return _8.func_233537_a_(var2.isRemote);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   protected void playSound(М3 var1, Вг var2, цМ var3, boolean var4) {
      if (var4) {
         int var5 = this.material == щЩ.IRON ? 1037 : 1007;
         var2.playEvent(var1, var5, var3, 0);
      } else {
         int var6 = this.material == щЩ.IRON ? 1036 : 1013;
         var2.playEvent(var1, var6, var3, 0);
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = this.getDefaultState();
      Сй var3 = var1.getWorld().getFluidState(var1.getPos());
      弟l var4 = var1.getFace();
      if (!var1.replacingClickedOnBlock() && var4.getAxis().isHorizontal()) {
         var2 = (йщ)((йщ)var2.with(HORIZONTAL_FACING, var4)).with(HALF, var1.getHitVec().y - (double)var1.getPos().getY() > 0.5 ? 弟о.TOP : 弟о.BOTTOM);
      } else {
         var2 = (йщ)((йщ)var2.with(HORIZONTAL_FACING, var1.getPlacementHorizontalFacing().getOpposite())).with(HALF, var4 == 弟l.UP ? 弟о.BOTTOM : 弟о.TOP);
      }

      if (var1.getWorld().isBlockPowered(var1.getPos())) {
         var2 = (йщ)((йщ)var2.with(OPEN, Boolean.valueOf(true))).with(POWERED, Boolean.valueOf(true));
      }

      return (йщ)var2.with(WATERLOGGED, Boolean.valueOf(var3.getFluid() == яЙ.WATER));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      if (!(Boolean)var1.get(OPEN)) {
         return var1.get(HALF) == 弟о.TOP ? TOP_AABB : BOTTOM_AABB;
      } else {
         switch (衣з.$SwitchMap$net$minecraft$util$Direction[((弟l)var1.get(HORIZONTAL_FACING)).ordinal()]) {
            case 1:
            default:
               return NORTH_OPEN_AABB;
            case 2:
               return SOUTH_OPEN_AABB;
            case 3:
               return WEST_OPEN_AABB;
            case 4:
               return EAST_OPEN_AABB;
         }
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING, OPEN, HALF, POWERED, WATERLOGGED);
   }

   protected 诶l(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(HORIZONTAL_FACING, 弟l.NORTH)).with(OPEN, Boolean.valueOf(false)))
                  .with(HALF, 弟о.BOTTOM))
               .with(POWERED, Boolean.valueOf(false)))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      switch (衣з.$SwitchMap$net$minecraft$pathfinding$PathType[var4.ordinal()]) {
         case 1:
            return (Boolean)var1.get(OPEN);
         case 2:
            return (Boolean)var1.get(WATERLOGGED);
         case 3:
            return (Boolean)var1.get(OPEN);
         default:
            return false;
      }
   }

   public static void Уе() {
      OPEN = Бм.OPEN;
      HALF = Бм.HALF;
      POWERED = Бм.POWERED;
      WATERLOGGED = Бм.WATERLOGGED;
      EAST_OPEN_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 3.0, 16.0, 16.0);
      WEST_OPEN_AABB = Лм.makeCuboidShape(13.0, 0.0, 0.0, 16.0, 16.0, 16.0);
      SOUTH_OPEN_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 3.0);
      NORTH_OPEN_AABB = Лм.makeCuboidShape(0.0, 0.0, 13.0, 16.0, 16.0, 16.0);
      BOTTOM_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 3.0, 16.0);
      TOP_AABB = Лм.makeCuboidShape(0.0, 13.0, 0.0, 16.0, 16.0, 16.0);
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (!var2.isRemote) {
         boolean var7 = var2.isBlockPowered(var3);
         if (var7 != (Boolean)var1.get(POWERED)) {
            if ((Boolean)var1.get(OPEN) != var7) {
               var1 = (йщ)var1.with(OPEN, Boolean.valueOf(var7));
               this.playSound((М3)null, var2, var3, var7);
            }

            var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(var7)), 2);
            if ((Boolean)var1.get(WATERLOGGED)) {
               var2.getPendingFluidTicks().scheduleTick(var3, яЙ.WATER, яЙ.WATER.getTickRate(var2));
            }
         }
      }
   }
}
