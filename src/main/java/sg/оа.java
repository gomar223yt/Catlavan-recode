package sg;

public class оа extends гl implements Ж弟 {
   static ЦА SHAPE;
   4ч stateContainer;

   public static void сш() {
      SHAPE = Бм.RAIL_SHAPE;
   }

   @Override
   protected void updateState(йщ var1, Вг var2, цМ var3, Лм var4) {
      if (var4.getDefaultState().canProvidePower() && new 0А(var2, var3, var1).countAdjacentRails() == 3) {
         this.getUpdatedState(var2, var3, var1, false);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(SHAPE);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (Е4.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            switch (Е4.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
            }
         case 2:
            switch (Е4.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.EAST_WEST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_SOUTH);
            }
         case 3:
            switch (Е4.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.EAST_WEST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_SOUTH);
            }
         default:
            return var1;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      ЯO var3 = (ЯO)var1.get(SHAPE);
      switch (Е4.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            switch (Е4.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               default:
                  return super.mirror(var1, var2);
            }
         case 2:
            switch (Е4.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 3:
               case 4:
               default:
                  break;
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
            }
         default:
            return super.mirror(var1, var2);
      }
   }

   @Override
   public ЩФ getShapeProperty() {
      return SHAPE;
   }

   protected оа(щя$ф var1) {
      super(false, var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(SHAPE, ЯO.NORTH_SOUTH));
   }
}
