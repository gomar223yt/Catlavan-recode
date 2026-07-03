package sg;

import java.util.Random;

public class Ад extends Уъ implements Ж弟 {
   static ОП FACING;
   4ч stateContainer;
   static ъо REDSTONE_TORCH_LIT;
   Х5 particleData;

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return Рщ.WALL_TORCH.mirror(var1, var2);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return 5В.getShapeForState(var1);
   }

   @Override
   protected boolean shouldBeOff(Вг var1, цМ var2, йщ var3) {
      弟l var4 = ((弟l)var3.get(FACING)).getOpposite();
      return var1.isSidePowered(var2.offset(var4), var4);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return Рщ.WALL_TORCH.isValidPosition(var1, var2, var3);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = Рщ.WALL_TORCH.getStateForPlacement(var1);
      return var2 == null ? null : (йщ)this.getDefaultState().with(FACING, (弟l)var2.get(FACING));
   }

   protected Ад(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(REDSTONE_TORCH_LIT, Boolean.valueOf(true)));
   }

   public static void _衣/* $VF was: 1衣*/() {
      FACING = рЬ.HORIZONTAL_FACING;
      REDSTONE_TORCH_LIT = Уъ.LIT;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return Рщ.WALL_TORCH.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(REDSTONE_TORCH_LIT) && var1.get(FACING) != var4 ? 15 : 0;
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return Рщ.WALL_TORCH.rotate(var1, var2);
   }

   @Override
   public String getTranslationKey() {
      return this.asItem().getTranslationKey();
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(REDSTONE_TORCH_LIT)) {
         弟l var5 = ((弟l)var1.get(FACING)).getOpposite();
         double var6 = 0.27;
         double var8 = (double)var3.getX() + 0.5 + (var4.nextDouble() - 0.5) * 0.2 + 0.27 * (double)var5.getXOffset();
         double var10 = (double)var3.getY() + 0.7 + (var4.nextDouble() - 0.5) * 0.2 + 0.22;
         double var12 = (double)var3.getZ() + 0.5 + (var4.nextDouble() - 0.5) * 0.2 + 0.27 * (double)var5.getZOffset();
         var2.addParticle(this.particleData, var8, var10, var12, 0.0, 0.0, 0.0);
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, REDSTONE_TORCH_LIT);
   }
}
