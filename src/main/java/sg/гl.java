package sg;

public abstract class гl extends Лм implements Ж弟 {
   static 9Ы ASCENDING_AABB;
   static 9Ы FLAT_AABB;
   boolean disableCorners;

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         this.updateRailState(var1, var2, var3, var5);
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      ЯO var5 = var1.isIn(this) ? (ЯO)var1.get(this.getShapeProperty()) : null;
      return var5 != null && var5.isAscending() ? ASCENDING_AABB : FLAT_AABB;
   }

   public static void ЬO() {
      FLAT_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
      ASCENDING_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
   }

   protected void updateState(йщ var1, Вг var2, цМ var3, Лм var4) {
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return hasSolidSideOnTop(var2, var3.down());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean isValidRailDirection(цМ var0, Вг var1, ЯO var2) {
      if (!hasSolidSideOnTop(var1, var0.down())) {
         return true;
      } else {
         switch (_7.$SwitchMap$net$minecraft$state$properties$RailShape[var2.ordinal()]) {
            case 1:
               return !hasSolidSideOnTop(var1, var0.east());
            case 2:
               return !hasSolidSideOnTop(var1, var0.west());
            case 3:
               return !hasSolidSideOnTop(var1, var0.north());
            case 4:
               return !hasSolidSideOnTop(var1, var0.south());
            default:
               return false;
         }
      }
   }

   protected йщ updateRailState(йщ var1, Вг var2, цМ var3, boolean var4) {
      var1 = this.getUpdatedState(var2, var3, var1, true);
      if (this.disableCorners) {
         var1.neighborChanged(var2, var3, this, var3, var4);
      }

      return var1;
   }

   public boolean areCornersDisabled() {
      return this.disableCorners;
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.NORMAL;
   }

   protected гl(boolean var1, щя$ф var2) {
      super(var2);
      this.disableCorners = var1;
   }

   protected йщ getUpdatedState(Вг var1, цМ var2, йщ var3, boolean var4) {
      if (var1.isRemote) {
         return var3;
      } else {
         ЯO var5 = (ЯO)var3.get(this.getShapeProperty());
         return new 0А(var1, var2, var3).placeRail(var1.isBlockPowered(var2), var4, var5).getNewState();
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = super.getDefaultState();
      弟l var3 = var1.getPlacementHorizontalFacing();
      boolean var4 = var3 == 弟l.EAST || var3 == 弟l.WEST;
      return (йщ)var2.with(this.getShapeProperty(), var4 ? ЯO.EAST_WEST : ЯO.NORTH_SOUTH);
   }

   public static boolean isRail(Вг var0, цМ var1) {
      return isRail(var0.getBlockState(var1));
   }

   public abstract ЩФ getShapeProperty();

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5) {
         super.onReplaced(var1, var2, var3, var4, var5);
         if (((ЯO)var1.get(this.getShapeProperty())).isAscending()) {
            var2.notifyNeighborsOfStateChange(var3.up(), this);
         }

         if (this.disableCorners) {
            var2.notifyNeighborsOfStateChange(var3, this);
            var2.notifyNeighborsOfStateChange(var3.down(), this);
         }
      }
   }

   public static boolean isRail(йщ var0) {
      return var0.isIn(Еи.RAILS) && var0.getBlock() instanceof гl;
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (!var2.isRemote && var2.getBlockState(var3).isIn(this)) {
         ЯO var7 = (ЯO)var1.get(this.getShapeProperty());
         if (isValidRailDirection(var3, var2, var7)) {
            spawnDrops(var1, var2, var3);
            var2.removeBlock(var3, var6);
         } else {
            this.updateState(var1, var2, var3, var4);
         }
      }
   }
}
