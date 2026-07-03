package sg;

public class М弟 extends ЬВ implements Ж弟, 6ь, Оз, 4l {
   static ъо WATERLOGGED;
   static ЦА AXIS;
   4ч stateContainer;
   static 9Ы Y_AXIS_SHAPE;
   static 9Ы Z_AXIS_SHAPE;
   static 9Ы X_AXIS_SHAPE;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());
      boolean var3 = var2.getFluid() == яЙ.WATER;
      return (йщ)super.getStateForPlacement(var1).with(WATERLOGGED, Boolean.valueOf(var3));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(WATERLOGGED).add(AXIS);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   public М弟(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(WATERLOGGED, Boolean.valueOf(false))).with(AXIS, 弟l$ы.Y));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void lШ() {
      WATERLOGGED = Бм.WATERLOGGED;
      Y_AXIS_SHAPE = Лм.makeCuboidShape(6.5, 0.0, 6.5, 9.5, 16.0, 9.5);
      Z_AXIS_SHAPE = Лм.makeCuboidShape(6.5, 6.5, 0.0, 9.5, 9.5, 16.0);
      X_AXIS_SHAPE = Лм.makeCuboidShape(0.0, 6.5, 6.5, 16.0, 9.5, 9.5);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (ов.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l$ы)var1.get(AXIS)).ordinal()]) {
         case 1:
         default:
            return X_AXIS_SHAPE;
         case 2:
            return Z_AXIS_SHAPE;
         case 3:
            return Y_AXIS_SHAPE;
      }
   }
}
