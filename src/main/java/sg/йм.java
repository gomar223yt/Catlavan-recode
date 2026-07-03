package sg;

public class йм extends Лм implements Ж弟, 6ь, Оз, 4l {
   static ъо HANGING;
   static ъо WATERLOGGED;
   4ч stateContainer;
   static 9Ы GROUNDED_SHAPE;
   static 9Ы HANGING_SHAPES;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());

      for (弟l var6 : var1.getNearestLookingDirections()) {
         if (var6.getAxis() == 弟l$ы.Y) {
            йщ var7 = (йщ)this.getDefaultState().with(HANGING, Boolean.valueOf(var6 == 弟l.UP));
            if (var7.isValidPosition(var1.getWorld(), var1.getPos())) {
               return (йщ)var7.with(WATERLOGGED, Boolean.valueOf(var2.getFluid() == яЙ.WATER));
            }
         }
      }

      return null;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      弟l var4 = getBlockConnected(var1).getOpposite();
      return Лм.hasEnoughSolidSide(var2, var3.offset(var4), var4.getOpposite());
   }

   public йм(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(HANGING, Boolean.valueOf(false))).with(WATERLOGGED, Boolean.valueOf(false)));
   }

   public static void цх() {
      HANGING = Бм.HANGING;
      WATERLOGGED = Бм.WATERLOGGED;
      GROUNDED_SHAPE = OЯ.or(Лм.makeCuboidShape(5.0, 0.0, 5.0, 11.0, 7.0, 11.0), Лм.makeCuboidShape(6.0, 7.0, 6.0, 10.0, 9.0, 10.0));
      HANGING_SHAPES = OЯ.or(Лм.makeCuboidShape(5.0, 1.0, 5.0, 11.0, 8.0, 11.0), Лм.makeCuboidShape(6.0, 8.0, 6.0, 10.0, 10.0, 10.0));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return var1.get(HANGING) ? HANGING_SHAPES : GROUNDED_SHAPE;
   }

   protected static 弟l getBlockConnected(йщ var0) {
      return var0.get(HANGING) ? 弟l.DOWN : 弟l.UP;
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.DESTROY;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HANGING, WATERLOGGED);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return getBlockConnected(var1).getOpposite() == var2 && !var1.isValidPosition(var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }
}
