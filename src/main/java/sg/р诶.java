package sg;

public class р诶 extends Лм implements Ж弟, 6ь, Оз, 4l {
   static ъо WATERLOGGED;
   static ОП FACING;
   static 9Ы LADDER_EAST_AABB;
   static 9Ы LADDER_WEST_AABB;
   static 9Ы LADDER_SOUTH_AABB;
   static 9Ы LADDER_NORTH_AABB;
   4ч stateContainer;

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   public static void ЖлЬ() {
      FACING = рЬ.HORIZONTAL_FACING;
      WATERLOGGED = Бм.WATERLOGGED;
      LADDER_EAST_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 3.0, 16.0, 16.0);
      LADDER_WEST_AABB = Лм.makeCuboidShape(13.0, 0.0, 0.0, 16.0, 16.0, 16.0);
      LADDER_SOUTH_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 3.0);
      LADDER_NORTH_AABB = Лм.makeCuboidShape(0.0, 0.0, 13.0, 16.0, 16.0, 16.0);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      if (!var1.replacingClickedOnBlock()) {
         йщ var2 = var1.getWorld().getBlockState(var1.getPos().offset(var1.getFace().getOpposite()));
         if (var2.isIn(this) && var2.get(FACING) == var1.getFace()) {
            return null;
         }
      }

      йщ var10 = this.getDefaultState();
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      Сй var5 = var1.getWorld().getFluidState(var1.getPos());

      for (弟l var9 : var1.getNearestLookingDirections()) {
         if (var9.getAxis().isHorizontal()) {
            var10 = (йщ)var10.with(FACING, var9.getOpposite());
            if (var10.isValidPosition(var3, var4)) {
               return (йщ)var10.with(WATERLOGGED, Boolean.valueOf(var5.getFluid() == яЙ.WATER));
            }
         }
      }

      return null;
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2.getOpposite() == var1.get(FACING) && !var1.isValidPosition(var4, var5)) {
         return Рщ.AIR.getDefaultState();
      } else {
         if ((Boolean)var1.get(WATERLOGGED)) {
            var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         }

         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, WATERLOGGED);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      弟l var4 = (弟l)var1.get(FACING);
      return this.canAttachTo(var2, var3.offset(var4.getOpposite()), var4);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (яэ.$SwitchMap$net$minecraft$util$Direction[((弟l)var1.get(FACING)).ordinal()]) {
         case 1:
            return LADDER_NORTH_AABB;
         case 2:
            return LADDER_SOUTH_AABB;
         case 3:
            return LADDER_WEST_AABB;
         case 4:
         default:
            return LADDER_EAST_AABB;
      }
   }

   protected р诶(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(WATERLOGGED, Boolean.valueOf(false)));
   }

   private boolean canAttachTo(O0 var1, цМ var2, 弟l var3) {
      йщ var4 = var1.getBlockState(var2);
      return var4.isSolidSide(var1, var2, var3);
   }
}
