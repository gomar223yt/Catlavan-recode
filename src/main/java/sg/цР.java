package sg;

public class цР extends ыю implements Ж弟, 4ь, 6ь, Оз, 4l {
   static тФ ROTATION;
   static ъо WATERLOGGED;
   4ч stateContainer;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());
      return (йщ)((йщ)this.getDefaultState().with(ROTATION, Integer.valueOf(УХ.floor((double)((180.0F + var1.getPlacementYaw()) * 16.0F / 360.0F) + 0.5) & 15)))
         .with(WATERLOGGED, Boolean.valueOf(var2.getFluid() == яЙ.WATER));
   }

   public static void _I/* $VF was: 0I*/() {
      ROTATION = Бм.ROTATION_0_15;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN && !this.isValidPosition(var1, var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.mirrorRotation((Integer)var1.get(ROTATION), 16)));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(ROTATION, WATERLOGGED);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.rotate((Integer)var1.get(ROTATION), 16)));
   }

   public цР(щя$ф var1, ЗЪ var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(ROTATION, Integer.valueOf(0))).with(WATERLOGGED, Boolean.valueOf(false)));
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return var2.getBlockState(var3.down()).getMaterial().isSolid();
   }
}
