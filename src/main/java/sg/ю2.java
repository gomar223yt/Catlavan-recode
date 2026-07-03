package sg;

public class ю2 extends рЬ implements Ж弟 {
   static ОП HORIZONTAL_FACING;
   щЖ CONTAINER_NAME;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING);
   }

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new пР(var2x, var3x, бС.of(var2, var3)), CONTAINER_NAME);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(HORIZONTAL_FACING, var1.getPlacementHorizontalFacing().getOpposite());
   }

   protected ю2(щя$ф var1) {
      super(var1);
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.INTERACT_WITH_LOOM);
         return _8.CONSUME;
      }
   }

   public static void цгЫ() {
      CONTAINER_NAME = new йа("container.loom");
   }
}
