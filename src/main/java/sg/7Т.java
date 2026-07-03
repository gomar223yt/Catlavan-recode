package sg;

public class 7Т extends А5 implements Ж弟, 6ь, Оз, 4l, ЪУ {
   лЗ color;
   4ч stateContainer;
   static ъо NORTH;
   static ъо EAST;
   static ъо SOUTH;
   static ъо WEST;
   static ъо WATERLOGGED;

   @Override
   public лЗ getColor() {
      return this.color;
   }

   public _Т/* $VF was: 7Т*/(лЗ var1, щя$ф var2) {
      super(var2);
      this.color = var1;
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false)))
                  .with(SOUTH, Boolean.valueOf(false)))
               .with(WEST, Boolean.valueOf(false)))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
   }
}
