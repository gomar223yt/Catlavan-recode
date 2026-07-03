package sg;

import java.util.List;
import java.util.Random;
import java.util.function.Predicate;

public class ЗИ extends гl implements Ж弟 {
   static ъо POWERED;
   4ч stateContainer;
   static ЦА SHAPE;

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      if (!(Boolean)var1.get(POWERED)) {
         return 0;
      } else {
         return var4 == 弟l.UP ? 15 : 0;
      }
   }

   public ЗИ(щя$ф var1) {
      super(true, var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(POWERED, Boolean.valueOf(false))).with(SHAPE, ЯO.NORTH_SOUTH));
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) ? 15 : 0;
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var2.isRemote && !(Boolean)var1.get(POWERED)) {
         this.updatePoweredState(var2, var3, var1);
      }
   }

   protected void updateConnectedRails(Вг var1, цМ var2, йщ var3, boolean var4) {
      0А var5 = new 0А(var1, var2, var3);

      for (цМ var7 : var5.getConnectedRails()) {
         йщ var8 = var1.getBlockState(var7);
         var8.neighborChanged(var1, var7, var8.getBlock(), var2, false);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      ЯO var3 = (ЯO)var1.get(SHAPE);
      switch (зЕ.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            switch (зЕ.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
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
            switch (зЕ.$SwitchMap$net$minecraft$state$properties$RailShape[var3.ordinal()]) {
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
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(POWERED)) {
         this.updatePoweredState(var2, var3, var1);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(SHAPE, POWERED);
   }

   @Override
   public int getComparatorInputOverride(йщ var1, Вг var2, цМ var3) {
      if ((Boolean)var1.get(POWERED)) {
         List var4 = this.findMinecarts(var2, var3, Ри.class, (Predicate)null);
         if (!var4.isEmpty()) {
            return ((Ри)var4.get(0)).getCommandBlockLogic().getSuccessCount();
         }

         List var5 = this.findMinecarts(var2, var3, Ьй.class, 诶А.HAS_INVENTORY);
         if (!var5.isEmpty()) {
            return КУ.calcRedstoneFromInventory((ЬЕ)var5.get(0));
         }
      }

      return 0;
   }

   public static void жКI() {
      SHAPE = Бм.RAIL_SHAPE_STRAIGHT;
      POWERED = Бм.POWERED;
   }

   private void updatePoweredState(Вг var1, цМ var2, йщ var3) {
      if (this.isValidPosition(var3, var1, var2)) {
         boolean var4 = (Boolean)var3.get(POWERED);
         boolean var5 = false;
         List var6 = this.findMinecarts(var1, var2, Ьй.class, (Predicate)null);
         if (!var6.isEmpty()) {
            var5 = true;
         }

         if (var5 && !var4) {
            йщ var7 = (йщ)var3.with(POWERED, Boolean.valueOf(true));
            var1.setBlockState(var2, var7, 3);
            this.updateConnectedRails(var1, var2, var7, true);
            var1.notifyNeighborsOfStateChange(var2, this);
            var1.notifyNeighborsOfStateChange(var2.down(), this);
            var1.markBlockRangeForRenderUpdate(var2, var3, var7);
         }

         if (!var5 && var4) {
            йщ var8 = (йщ)var3.with(POWERED, Boolean.valueOf(false));
            var1.setBlockState(var2, var8, 3);
            this.updateConnectedRails(var1, var2, var8, false);
            var1.notifyNeighborsOfStateChange(var2, this);
            var1.notifyNeighborsOfStateChange(var2.down(), this);
            var1.markBlockRangeForRenderUpdate(var2, var3, var8);
         }

         if (var5) {
            var1.getPendingBlockTicks().scheduleTick(var2, this, 20);
         }

         var1.updateComparatorOutputLevel(var2, this);
      }
   }

   @Override
   public boolean hasComparatorInputOverride(йщ var1) {
      return true;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (зЕ.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            switch (зЕ.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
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
            switch (зЕ.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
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
            switch (зЕ.$SwitchMap$net$minecraft$state$properties$RailShape[((ЯO)var1.get(SHAPE)).ordinal()]) {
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

   @Override
   public ЩФ getShapeProperty() {
      return SHAPE;
   }

   private эл getDectectionBox(цМ var1) {
      double var2 = 0.2;
      return new эл(
         (double)var1.getX() + 0.2,
         (double)var1.getY(),
         (double)var1.getZ() + 0.2,
         (double)(var1.getX() + 1) - 0.2,
         (double)(var1.getY() + 1) - 0.2,
         (double)(var1.getZ() + 1) - 0.2
      );
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         this.updatePoweredState(var2, var3, this.updateRailState(var1, var2, var3, var5));
      }
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   protected List findMinecarts(Вг var1, цМ var2, Class var3, Predicate var4) {
      return var1.getEntitiesWithinAABB(var3, this.getDectectionBox(var2), var4);
   }
}
