package sg;

public class гЛ extends Лм implements Ж弟 {
   static ОП FACING;
   4ч stateContainer;
   щЖ CONTAINER_NAME;
   static 9Ы SHAPE;

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   public гЛ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH));
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new нф(var2x, var3x, бС.of(var2, var3)), CONTAINER_NAME);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING);
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.MODEL;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing().getOpposite());
   }

   public static void ЮП() {
      CONTAINER_NAME = new йа("container.stonecutter");
      FACING = рЬ.HORIZONTAL_FACING;
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.INTERACT_WITH_STONECUTTER);
         return _8.CONSUME;
      }
   }
}
