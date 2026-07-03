package sg;

public class ЬВ extends Лм implements Ж弟 {
   static ЦА AXIS;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(AXIS, var1.getFace().getAxis());
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(AXIS);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (кя.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
         case 2:
            switch (кя.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l$ы)var1.get(AXIS)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(AXIS, 弟l$ы.Z);
               case 2:
                  return (йщ)var1.with(AXIS, 弟l$ы.X);
               default:
                  return var1;
            }
         default:
            return var1;
      }
   }

   public ЬВ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)this.getDefaultState().with(AXIS, 弟l$ы.Y));
   }

   public static void шЮ() {
      AXIS = Бм.AXIS;
   }
}
