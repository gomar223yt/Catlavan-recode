package sg;

public class _м extends рЬ implements Ж弟 {
   static ОП HORIZONTAL_FACING;

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.PUSH_ONLY;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(HORIZONTAL_FACING, var1.getPlacementHorizontalFacing().getOpposite());
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING);
   }

   public _м(щя$ф var1) {
      super(var1);
   }
}
