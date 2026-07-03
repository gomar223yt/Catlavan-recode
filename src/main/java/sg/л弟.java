package sg;

import java.util.Random;

public class л弟 extends ф9 implements Ж弟 {
   Random random;

   private void playUseSound(Вг var1, цМ var2) {
      var1.playSound((М3)null, var2, фы.ITEM_FIRECHARGE_USE, А衣.BLOCKS, 1.0F, (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F);
   }

   public л弟(ф9$西 var1) {
      super(var1);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      boolean var5 = false;
      if (НВ.canBeLit(var4)) {
         this.playUseSound(var2, var3);
         var2.setBlockState(var3, (йщ)var4.with(НВ.LIT, Boolean.valueOf(true)));
         var5 = true;
      } else {
         var3 = var3.offset(var1.getFace());
         if (ТК.canLightBlock(var2, var3, var1.getPlacementHorizontalFacing())) {
            this.playUseSound(var2, var3);
            var2.setBlockState(var3, ТК.getFireForPlacement(var2, var3));
            var5 = true;
         }
      }

      if (var5) {
         var1.getItem().shrink(1);
         return _8.func_233537_a_(var2.isRemote);
      } else {
         return _8.FAIL;
      }
   }
}
