package sg;

import java.util.Random;

public class Щэ extends Лм implements Ж弟 {
   Лм deadBlock;

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!this.canLive(var2, var3)) {
         var2.setBlockState(var3, this.deadBlock.getDefaultState(), 2);
      }
   }

   protected boolean canLive(O0 var1, цМ var2) {
      for (弟l var6 : 弟l.values()) {
         Сй var7 = var1.getFluidState(var2.offset(var6));
         if (var7.isTagged(оI.WATER)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (!this.canLive(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 60 + var4.getRandom().nextInt(40));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public Щэ(Лм var1, щя$ф var2) {
      super(var2);
      this.deadBlock = var1;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      if (!this.canLive(var1.getWorld(), var1.getPos())) {
         var1.getWorld().getPendingBlockTicks().scheduleTick(var1.getPos(), this, 60 + var1.getWorld().getRandom().nextInt(40));
      }

      return this.getDefaultState();
   }
}
