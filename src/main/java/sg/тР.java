package sg;

import com.google.common.base.Predicates;

public class тР extends Лм implements Ж弟 {
   4ч stateContainer;
   static ОП FACING;
   static ъо EYE;
   static 9Ы BASE_SHAPE;
   9Ы EYE_SHAPE;
   static 9Ы BASE_WITH_EYE_SHAPE;
   сЦ portalShape;

   public тР(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(EYE, Boolean.valueOf(false)));
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public int getComparatorInputOverride(йщ var1, Вг var2, цМ var3) {
      return var1.get(EYE) ? 15 : 0;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, EYE);
   }

   @Override
   public boolean hasComparatorInputOverride(йщ var1) {
      return true;
   }

   public static void Щ1с() {
      FACING = рЬ.HORIZONTAL_FACING;
      EYE = Бм.EYE;
      BASE_SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 13.0, 16.0);
      EYE_SHAPE = Лм.makeCuboidShape(4.0, 13.0, 4.0, 12.0, 16.0, 12.0);
      BASE_WITH_EYE_SHAPE = OЯ.or(BASE_SHAPE, EYE_SHAPE);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return var1.get(EYE) ? BASE_WITH_EYE_SHAPE : BASE_SHAPE;
   }

   public static сЦ getOrCreatePortalShape() {
      if (portalShape == null) {
         portalShape = БА.start()
            .aisle("?vvv?", ">???<", ">???<", ">???<", "?^^^?")
            .where('?', ъМ.hasState(西х.ANY))
            .where('^', ъМ.hasState(西х.forBlock(Рщ.END_PORTAL_FRAME).where(EYE, Predicates.equalTo(true)).where(FACING, Predicates.equalTo(弟l.SOUTH))))
            .where('>', ъМ.hasState(西х.forBlock(Рщ.END_PORTAL_FRAME).where(EYE, Predicates.equalTo(true)).where(FACING, Predicates.equalTo(弟l.WEST))))
            .where('v', ъМ.hasState(西х.forBlock(Рщ.END_PORTAL_FRAME).where(EYE, Predicates.equalTo(true)).where(FACING, Predicates.equalTo(弟l.NORTH))))
            .where('<', ъМ.hasState(西х.forBlock(Рщ.END_PORTAL_FRAME).where(EYE, Predicates.equalTo(true)).where(FACING, Predicates.equalTo(弟l.EAST))))
            .build();
      }

      return portalShape;
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)((йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing().getOpposite())).with(EYE, Boolean.valueOf(false));
   }
}
