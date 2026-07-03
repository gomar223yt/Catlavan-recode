package sg;

import java.util.Random;

public class тТ extends Лм implements Ж弟 {
   static ъо LIT;

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(LIT) && !var2.isBlockPowered(var3)) {
         var2.setBlockState(var3, (йщ)var1.func_235896_a_(LIT), 2);
      }
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (!var2.isRemote) {
         boolean var7 = (Boolean)var1.get(LIT);
         if (var7 != var2.isBlockPowered(var3)) {
            if (var7) {
               var2.getPendingBlockTicks().scheduleTick(var3, this, 4);
            } else {
               var2.setBlockState(var3, (йщ)var1.func_235896_a_(LIT), 2);
            }
         }
      }
   }

   public static void су() {
      LIT = Уъ.LIT;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(LIT);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(LIT, Boolean.valueOf(var1.getWorld().isBlockPowered(var1.getPos())));
   }

   public тТ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)this.getDefaultState().with(LIT, Boolean.valueOf(false)));
   }
}
