package sg;

import java.util.Random;

public class 4в extends ПЙ implements Ж弟 {
   static ъо POWERED;
   static ОП FACING;
   4ч stateContainer;

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(POWERED)) {
         var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(false)), 2);
      } else {
         var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(true)), 2);
         var2.getPendingBlockTicks().scheduleTick(var3, this, 2);
      }

      this.updateNeighborsInFront(var2, var3, var1);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   public static void Ю4е() {
      POWERED = Бм.POWERED;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(FACING, var1.getNearestLookingDirection().getOpposite().getOpposite());
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, POWERED);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var1.isIn(var4.getBlock()) && !var2.isRemote() && (Boolean)var1.get(POWERED) && !var2.getPendingBlockTicks().isTickScheduled(var3, this)) {
         йщ var6 = (йщ)var1.with(POWERED, Boolean.valueOf(false));
         var2.setBlockState(var3, var6, 18);
         this.updateNeighborsInFront(var2, var3, var6);
      }
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) && var1.get(FACING) == var4 ? 15 : 0;
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var1.isIn(var4.getBlock()) && !var2.isRemote && (Boolean)var1.get(POWERED) && var2.getPendingBlockTicks().isTickScheduled(var3, this)) {
         this.updateNeighborsInFront(var2, var3, (йщ)var1.with(POWERED, Boolean.valueOf(false)));
      }
   }

   private void startSignal(西Б var1, цМ var2) {
      if (!var1.isRemote() && !var1.getPendingBlockTicks().isTickScheduled(var2, this)) {
         var1.getPendingBlockTicks().scheduleTick(var2, this, 2);
      }
   }

   public _в/* $VF was: 4в*/(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.SOUTH)).with(POWERED, Boolean.valueOf(false)));
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.getWeakPower(var2, var3, var4);
   }

   protected void updateNeighborsInFront(Вг var1, цМ var2, йщ var3) {
      弟l var4 = (弟l)var3.get(FACING);
      цМ var5 = var2.offset(var4.getOpposite());
      var1.neighborChanged(var5, this, var2);
      var1.notifyNeighborsOfStateExcept(var5, this, var4);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var1.get(FACING) == var2 && !(Boolean)var1.get(POWERED)) {
         this.startSignal(var4, var5);
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }
}
