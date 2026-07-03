package sg;

public class 必П extends гl implements Ж弟 {
   static ЦА SHAPE;
   static ъо POWERED;
   4ч stateContainer;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (Йг.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
            }
         case 2:
            switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.EAST_WEST);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_SOUTH);
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
            }
         case 3:
            switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(SHAPE, ЯO.EAST_WEST);
               case 2:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_SOUTH);
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
            }
         default:
            return var1;
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(SHAPE, POWERED);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      ЯO var3 = (ЯO)var1.get(SHAPE);
      switch (Йг.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
               case 5:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_SOUTH);
               case 6:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_NORTH);
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               default:
                  return super.mirror(var1, var2);
            }
         case 2:
            switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
               case 3:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_WEST);
               case 4:
                  return (йщ)var1.with(SHAPE, ЯO.ASCENDING_EAST);
               case 5:
               case 6:
               default:
                  break;
               case 7:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_WEST);
               case 8:
                  return (йщ)var1.with(SHAPE, ЯO.SOUTH_EAST);
               case 9:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_EAST);
               case 10:
                  return (йщ)var1.with(SHAPE, ЯO.NORTH_WEST);
            }
         default:
            return super.mirror(var1, var2);
      }
   }

   protected 必П(щя$ф var1) {
      super(true, var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(SHAPE, ЯO.NORTH_SOUTH)).with(POWERED, Boolean.valueOf(false)));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected boolean findPoweredRailSignal(Вг var1, цМ var2, йщ var3, boolean var4, int var5) {
      if (var5 >= 8) {
         return false;
      } else {
         int var6 = var2.getX();
         int var7 = var2.getY();
         int var8 = var2.getZ();
         boolean var9 = true;
         ЯO var10 = (ЯO)var3.get(SHAPE);
         switch (Йг.$SwitchMap$net$minecraft$state$properties$RailShape[var10.ordinal()]) {
            case 1:
               if (var4) {
                  var8++;
               } else {
                  var8--;
               }
               break;
            case 2:
               if (var4) {
                  var6--;
               } else {
                  var6++;
               }
               break;
            case 3:
               if (var4) {
                  var6--;
               } else {
                  var6++;
                  var7++;
                  var9 = false;
               }

               var10 = ЯO.EAST_WEST;
               break;
            case 4:
               if (var4) {
                  var6--;
                  var7++;
                  var9 = false;
               } else {
                  var6++;
               }

               var10 = ЯO.EAST_WEST;
               break;
            case 5:
               if (var4) {
                  var8++;
               } else {
                  var8--;
                  var7++;
                  var9 = false;
               }

               var10 = ЯO.NORTH_SOUTH;
               break;
            case 6:
               if (var4) {
                  var8++;
                  var7++;
                  var9 = false;
               } else {
                  var8--;
               }

               var10 = ЯO.NORTH_SOUTH;
         }

         return this.isSamePoweredRail(var1, new цМ(var6, var7, var8), var4, var5, var10)
            ? true
            : var9 && this.isSamePoweredRail(var1, new цМ(var6, var7 - 1, var8), var4, var5, var10);
      }
   }

   @Override
   protected void updateState(йщ var1, Вг var2, цМ var3, Лм var4) {
      boolean var5 = (Boolean)var1.get(POWERED);
      boolean var6 = var2.isBlockPowered(var3)
         || this.findPoweredRailSignal(var2, var3, var1, true, 0)
         || this.findPoweredRailSignal(var2, var3, var1, false, 0);
      if (var6 != var5) {
         var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(var6)), 3);
         var2.notifyNeighborsOfStateChange(var3.down(), this);
         if (((ЯO)var1.get(SHAPE)).isAscending()) {
            var2.notifyNeighborsOfStateChange(var3.up(), this);
         }
      }
   }

   protected boolean isSamePoweredRail(Вг var1, цМ var2, boolean var3, int var4, ЯO var5) {
      йщ var6 = var1.getBlockState(var2);
      if (!var6.isIn(this)) {
         return false;
      } else {
         ЯO var7 = (ЯO)var6.get(SHAPE);
         if (var5 != ЯO.EAST_WEST || var7 != ЯO.NORTH_SOUTH && var7 != ЯO.ASCENDING_NORTH && var7 != ЯO.ASCENDING_SOUTH) {
            if (var5 != ЯO.NORTH_SOUTH || var7 != ЯO.EAST_WEST && var7 != ЯO.ASCENDING_EAST && var7 != ЯO.ASCENDING_WEST) {
               if ((Boolean)var6.get(POWERED)) {
                  return var1.isBlockPowered(var2) ? true : this.findPoweredRailSignal(var1, var2, var6, var3, var4 + 1);
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public ЩФ getShapeProperty() {
      return SHAPE;
   }

   public static void 西西Ф() {
      SHAPE = Бм.RAIL_SHAPE_STRAIGHT;
      POWERED = Бм.POWERED;
   }
}
