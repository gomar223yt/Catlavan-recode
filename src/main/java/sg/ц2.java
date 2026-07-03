package sg;

import java.util.List;
import java.util.Random;

public abstract class ц2 extends Г4 implements Ж弟 {
   static ОП HORIZONTAL_FACING;
   static ъо POWERED;
   static ЦА FACE;
   4ч stateContainer;
   boolean wooden;
   static 9Ы AABB_CEILING_X_OFF;
   static 9Ы AABB_CEILING_Z_OFF;
   static 9Ы AABB_FLOOR_X_OFF;
   static 9Ы AABB_FLOOR_Z_OFF;
   static 9Ы AABB_NORTH_OFF;
   static 9Ы AABB_SOUTH_OFF;
   static 9Ы AABB_WEST_OFF;
   static 9Ы AABB_EAST_OFF;
   static 9Ы AABB_CEILING_X_ON;
   static 9Ы AABB_CEILING_Z_ON;
   static 9Ы AABB_FLOOR_X_ON;
   static 9Ы AABB_FLOOR_Z_ON;
   static 9Ы AABB_NORTH_ON;
   static 9Ы AABB_SOUTH_ON;
   static 9Ы AABB_WEST_ON;
   static 9Ы AABB_EAST_ON;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING, POWERED, FACE);
   }

   protected ц2(boolean var1, щя$ф var2) {
      super(var2);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(HORIZONTAL_FACING, 弟l.NORTH)).with(POWERED, Boolean.valueOf(false))).with(FACE, фл.WALL)
      );
      this.wooden = var1;
   }

   private void checkPressed(йщ var1, Вг var2, цМ var3) {
      List var4 = var2.getEntitiesWithinAABB(жг.class, var1.getShape(var2, var3).getBoundingBox().offset(var3));
      boolean var5 = !var4.isEmpty();
      boolean var6 = (Boolean)var1.get(POWERED);
      if (var5 != var6) {
         var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(var5)), 3);
         this.updateNeighbors(var1, var2, var3);
         this.playSound((М3)null, var2, var3, var5);
      }

      if (var5) {
         var2.getPendingBlockTicks().scheduleTick(new цМ(var3), this, this.getActiveDuration());
      }
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   private int getActiveDuration() {
      return this.wooden ? 30 : 20;
   }

   public static void шф() {
      POWERED = Бм.POWERED;
      AABB_CEILING_X_OFF = Лм.makeCuboidShape(6.0, 14.0, 5.0, 10.0, 16.0, 11.0);
      AABB_CEILING_Z_OFF = Лм.makeCuboidShape(5.0, 14.0, 6.0, 11.0, 16.0, 10.0);
      AABB_FLOOR_X_OFF = Лм.makeCuboidShape(6.0, 0.0, 5.0, 10.0, 2.0, 11.0);
      AABB_FLOOR_Z_OFF = Лм.makeCuboidShape(5.0, 0.0, 6.0, 11.0, 2.0, 10.0);
      AABB_NORTH_OFF = Лм.makeCuboidShape(5.0, 6.0, 14.0, 11.0, 10.0, 16.0);
      AABB_SOUTH_OFF = Лм.makeCuboidShape(5.0, 6.0, 0.0, 11.0, 10.0, 2.0);
      AABB_WEST_OFF = Лм.makeCuboidShape(14.0, 6.0, 5.0, 16.0, 10.0, 11.0);
      AABB_EAST_OFF = Лм.makeCuboidShape(0.0, 6.0, 5.0, 2.0, 10.0, 11.0);
      AABB_CEILING_X_ON = Лм.makeCuboidShape(6.0, 15.0, 5.0, 10.0, 16.0, 11.0);
      AABB_CEILING_Z_ON = Лм.makeCuboidShape(5.0, 15.0, 6.0, 11.0, 16.0, 10.0);
      AABB_FLOOR_X_ON = Лм.makeCuboidShape(6.0, 0.0, 5.0, 10.0, 1.0, 11.0);
      AABB_FLOOR_Z_ON = Лм.makeCuboidShape(5.0, 0.0, 6.0, 11.0, 1.0, 10.0);
      AABB_NORTH_ON = Лм.makeCuboidShape(5.0, 6.0, 15.0, 11.0, 10.0, 16.0);
      AABB_SOUTH_ON = Лм.makeCuboidShape(5.0, 6.0, 0.0, 11.0, 10.0, 1.0);
      AABB_WEST_ON = Лм.makeCuboidShape(15.0, 6.0, 5.0, 16.0, 10.0, 11.0);
      AABB_EAST_ON = Лм.makeCuboidShape(0.0, 6.0, 5.0, 1.0, 10.0, 11.0);
   }

   protected void playSound(М3 var1, 西Б var2, цМ var3, boolean var4) {
      var2.playSound(var4 ? var1 : null, var3, this.getSoundEvent(var4), А衣.BLOCKS, 0.3F, var4 ? 0.6F : 0.5F);
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if ((Boolean)var1.get(POWERED)) {
         return _8.CONSUME;
      } else {
         this.powerBlock(var1, var2, var3);
         this.playSound(var4, var2, var3, true);
         return _8.func_233537_a_(var2.isRemote);
      }
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) && getFacing(var1) == var4 ? 15 : 0;
   }

   public void powerBlock(йщ var1, Вг var2, цМ var3) {
      var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(true)), 3);
      this.updateNeighbors(var1, var2, var3);
      var2.getPendingBlockTicks().scheduleTick(var3, this, this.getActiveDuration());
   }

   private void updateNeighbors(йщ var1, Вг var2, цМ var3) {
      var2.notifyNeighborsOfStateChange(var3, this);
      var2.notifyNeighborsOfStateChange(var3.offset(getFacing(var1).getOpposite()), this);
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         if ((Boolean)var1.get(POWERED)) {
            this.updateNeighbors(var1, var2, var3);
         }

         super.onReplaced(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) ? 15 : 0;
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var2.isRemote && this.wooden && !(Boolean)var1.get(POWERED)) {
         this.checkPressed(var1, var2, var3);
      }
   }

   protected abstract бВ getSoundEvent(boolean var1);

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      弟l var5 = (弟l)var1.get(HORIZONTAL_FACING);
      boolean var6 = (Boolean)var1.get(POWERED);
      switch (OГ.$SwitchMap$net$minecraft$state$properties$AttachFace[((фл)var1.get(FACE)).ordinal()]) {
         case 1:
            if (var5.getAxis() == 弟l$ы.X) {
               return var6 ? AABB_FLOOR_X_ON : AABB_FLOOR_X_OFF;
            }

            return var6 ? AABB_FLOOR_Z_ON : AABB_FLOOR_Z_OFF;
         case 2:
            switch (OГ.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
               case 1:
                  return var6 ? AABB_EAST_ON : AABB_EAST_OFF;
               case 2:
                  return var6 ? AABB_WEST_ON : AABB_WEST_OFF;
               case 3:
                  return var6 ? AABB_SOUTH_ON : AABB_SOUTH_OFF;
               case 4:
               default:
                  return var6 ? AABB_NORTH_ON : AABB_NORTH_OFF;
            }
         case 3:
         default:
            if (var5.getAxis() == 弟l$ы.X) {
               return var6 ? AABB_CEILING_X_ON : AABB_CEILING_X_OFF;
            } else {
               return var6 ? AABB_CEILING_Z_ON : AABB_CEILING_Z_OFF;
            }
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(POWERED)) {
         if (this.wooden) {
            this.checkPressed(var1, var2, var3);
         } else {
            var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(false)), 3);
            this.updateNeighbors(var1, var2, var3);
            this.playSound((М3)null, var2, var3, false);
         }
      }
   }
}
