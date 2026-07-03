package sg;

public class гг extends Дс implements Ж弟, 4ь, Ъ0 {
   static тФ ROTATION;
   static 9Ы SHAPE;
   4ч stateContainer;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(ROTATION, Integer.valueOf(УХ.floor((double)(var1.getPlacementYaw() * 16.0F / 360.0F) + 0.5) & 15));
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.mirrorRotation((Integer)var1.get(ROTATION), 16)));
   }

   public static void _к/* $VF was: 9к*/() {
      ROTATION = Бм.ROTATION_0_15;
      SHAPE = Лм.makeCuboidShape(4.0, 0.0, 4.0, 12.0, 8.0, 12.0);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(ROTATION);
   }

   protected гг(Iа var1, щя$ф var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(ROTATION, Integer.valueOf(0)));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.rotate((Integer)var1.get(ROTATION), 16)));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public 9Ы getRenderShape(йщ var1, O0 var2, цМ var3) {
      return OЯ.empty();
   }
}
