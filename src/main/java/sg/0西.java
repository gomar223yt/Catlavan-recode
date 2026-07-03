package sg;

import java.util.Random;

public class 0西 extends ПЙ implements Ж弟 {
   static ОП FACING;
   4ч stateContainer;
   static 9Ы END_ROD_EW_AABB;
   static 9Ы END_ROD_NS_AABB;
   static 9Ы END_ROD_VERTICAL_AABB;

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   protected _西/* $VF was: 0西*/(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.UP));
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return (йщ)var1.with(FACING, var2.mirror((弟l)var1.get(FACING)));
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.NORMAL;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      弟l var2 = var1.getFace();
      йщ var3 = var1.getWorld().getBlockState(var1.getPos().offset(var2.getOpposite()));
      return var3.isIn(this) && var3.get(FACING) == var2
         ? (йщ)this.getDefaultState().with(FACING, var2.getOpposite())
         : (йщ)this.getDefaultState().with(FACING, var2);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (эш.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l)var1.get(FACING)).getAxis().ordinal()]) {
         case 1:
         default:
            return END_ROD_EW_AABB;
         case 2:
            return END_ROD_NS_AABB;
         case 3:
            return END_ROD_VERTICAL_AABB;
      }
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      弟l var5 = (弟l)var1.get(FACING);
      double var6 = (double)var3.getX() + 0.55 - (double)(var4.nextFloat() * 0.1F);
      double var8 = (double)var3.getY() + 0.55 - (double)(var4.nextFloat() * 0.1F);
      double var10 = (double)var3.getZ() + 0.55 - (double)(var4.nextFloat() * 0.1F);
      double var12 = (double)(0.4F - (var4.nextFloat() + var4.nextFloat()) * 0.4F);
      if (var4.nextInt(5) == 0) {
         var2.addParticle(
            ъН.END_ROD,
            var6 + (double)var5.getXOffset() * var12,
            var8 + (double)var5.getYOffset() * var12,
            var10 + (double)var5.getZOffset() * var12,
            var4.nextGaussian() * 0.005,
            var4.nextGaussian() * 0.005,
            var4.nextGaussian() * 0.005
         );
      }
   }

   public static void ттб() {
      END_ROD_VERTICAL_AABB = Лм.makeCuboidShape(6.0, 0.0, 6.0, 10.0, 16.0, 10.0);
      END_ROD_NS_AABB = Лм.makeCuboidShape(6.0, 6.0, 0.0, 10.0, 10.0, 16.0);
      END_ROD_EW_AABB = Лм.makeCuboidShape(0.0, 6.0, 6.0, 16.0, 10.0, 10.0);
   }
}
