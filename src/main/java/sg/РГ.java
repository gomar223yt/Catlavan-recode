package sg;

import java.util.List;
import java.util.Map;
import java.util.Random;

public class РГ extends Лм implements Ж弟 {
   static ъо POWERED;
   static ъо DISARMED;
   static ъо NORTH;
   static ъо EAST;
   static ъо SOUTH;
   static ъо WEST;
   static ъо ATTACHED;
   жК hook;
   Map FACING_TO_PROPERTY_MAP;
   static 9Ы AABB;
   static 9Ы TRIP_WRITE_ATTACHED_AABB;
   4ч stateContainer;

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         this.notifyHook(var2, var3, var1);
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Boolean)var2.getBlockState(var3).get(POWERED)) {
         this.updateState(var2, var3);
      }
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var2.isRemote && !(Boolean)var1.get(POWERED)) {
         this.updateState(var2, var3);
      }
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote && !var4.getHeldItemMainhand().isEmpty() && var4.getHeldItemMainhand().getItem() == оТ.SHEARS) {
         var1.setBlockState(var2, (йщ)var3.with(DISARMED, Boolean.valueOf(true)), 4);
      }

      super.onBlockHarvested(var1, var2, var3, var4);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      return (йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(NORTH, Boolean.valueOf(this.shouldConnectTo(var2.getBlockState(var3.north()), 弟l.NORTH))))
               .with(EAST, Boolean.valueOf(this.shouldConnectTo(var2.getBlockState(var3.east()), 弟l.EAST))))
            .with(SOUTH, Boolean.valueOf(this.shouldConnectTo(var2.getBlockState(var3.south()), 弟l.SOUTH))))
         .with(WEST, Boolean.valueOf(this.shouldConnectTo(var2.getBlockState(var3.west()), 弟l.WEST)));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (Дд.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(SOUTH))).with(EAST, (Boolean)var1.get(WEST))).with(SOUTH, (Boolean)var1.get(NORTH)))
               .with(WEST, (Boolean)var1.get(EAST));
         case 2:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(EAST))).with(EAST, (Boolean)var1.get(SOUTH))).with(SOUTH, (Boolean)var1.get(WEST)))
               .with(WEST, (Boolean)var1.get(NORTH));
         case 3:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(WEST))).with(EAST, (Boolean)var1.get(NORTH))).with(SOUTH, (Boolean)var1.get(EAST)))
               .with(WEST, (Boolean)var1.get(SOUTH));
         default:
            return var1;
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(POWERED, ATTACHED, DISARMED, NORTH, EAST, WEST, SOUTH);
   }

   private void notifyHook(Вг var1, цМ var2, йщ var3) {
      for (弟l var7 : new 弟l[]{弟l.SOUTH, 弟l.WEST}) {
         for (int var8 = 1; var8 < 42; var8++) {
            цМ var9 = var2.offset(var7, var8);
            йщ var10 = var1.getBlockState(var9);
            if (var10.isIn(this.hook)) {
               if (var10.get(жК.FACING) == var7.getOpposite()) {
                  this.hook.calculateState(var1, var9, var10, false, true, var8, var3);
               }
               break;
            }

            if (!var10.isIn(this)) {
               break;
            }
         }
      }
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         this.notifyHook(var2, var3, (йщ)var1.with(POWERED, Boolean.valueOf(true)));
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2.getAxis().isHorizontal()
         ? (йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2), Boolean.valueOf(this.shouldConnectTo(var3, var2)))
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   private void updateState(Вг var1, цМ var2) {
      йщ var3 = var1.getBlockState(var2);
      boolean var4 = (Boolean)var3.get(POWERED);
      boolean var5 = false;
      List var6 = var1.getEntitiesWithinAABBExcludingEntity((ЪЮ)null, var3.getShape(var1, var2).getBoundingBox().offset(var2));
      if (!var6.isEmpty()) {
         for (ЪЮ var8 : var6) {
            if (!var8.doesEntityNotTriggerPressurePlate()) {
               var5 = true;
               break;
            }
         }
      }

      if (var5 != var4) {
         var3 = (йщ)var3.with(POWERED, Boolean.valueOf(var5));
         var1.setBlockState(var2, var3, 3);
         this.notifyHook(var1, var2, var3);
      }

      if (var5) {
         var1.getPendingBlockTicks().scheduleTick(new цМ(var2), this, 10);
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return var1.get(ATTACHED) ? AABB : TRIP_WRITE_ATTACHED_AABB;
   }

   public boolean shouldConnectTo(йщ var1, 弟l var2) {
      Лм var3 = var1.getBlock();
      return var3 == this.hook ? var1.get(жК.FACING) == var2.getOpposite() : var3 == this;
   }

   public static void Тв() {
      POWERED = Бм.POWERED;
      ATTACHED = Бм.ATTACHED;
      DISARMED = Бм.DISARMED;
      NORTH = пЩ.NORTH;
      EAST = пЩ.EAST;
      SOUTH = пЩ.SOUTH;
      WEST = пЩ.WEST;
      FACING_TO_PROPERTY_MAP = _ш.FACING_TO_PROPERTY_MAP;
      AABB = Лм.makeCuboidShape(0.0, 1.0, 0.0, 16.0, 2.5, 16.0);
      TRIP_WRITE_ATTACHED_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      switch (Дд.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(SOUTH))).with(SOUTH, (Boolean)var1.get(NORTH));
         case 2:
            return (йщ)((йщ)var1.with(EAST, (Boolean)var1.get(WEST))).with(WEST, (Boolean)var1.get(EAST));
         default:
            return super.mirror(var1, var2);
      }
   }

   public РГ(жК var1, щя$ф var2) {
      super(var2);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(POWERED, Boolean.valueOf(false)))
                           .with(ATTACHED, Boolean.valueOf(false)))
                        .with(DISARMED, Boolean.valueOf(false)))
                     .with(NORTH, Boolean.valueOf(false)))
                  .with(EAST, Boolean.valueOf(false)))
               .with(SOUTH, Boolean.valueOf(false)))
            .with(WEST, Boolean.valueOf(false))
      );
      this.hook = var1;
   }
}
