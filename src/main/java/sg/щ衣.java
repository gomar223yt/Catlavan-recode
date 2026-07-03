package sg;

import java.util.Random;

public class щ衣 extends ф9 implements Ж弟 {
   Random random;

   public щ衣(ф9$西 var1) {
      super(var1);
   }

   @Override
   public _8 onItemUse(西П var1) {
      М3 var2 = var1.getPlayer();
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      йщ var5 = var3.getBlockState(var4);
      if (НВ.canBeLit(var5)) {
         var3.playSound(var2, var4, фы.ITEM_FLINTANDSTEEL_USE, А衣.BLOCKS, 1.0F, random.nextFloat() * 0.4F + 0.8F);
         var3.setBlockState(var4, (йщ)var5.with(Бм.LIT, Boolean.valueOf(true)), 11);
         if (var2 != null) {
            var1.getItem().damageItem(1, var2, var1x -> var1x.sendBreakAnimation(var1.getHand()));
         }

         return _8.func_233537_a_(var3.isRemote());
      } else {
         цМ var6 = var4.offset(var1.getFace());
         if (ТК.canLightBlock(var3, var6, var1.getPlacementHorizontalFacing())) {
            var3.playSound(var2, var6, фы.ITEM_FLINTANDSTEEL_USE, А衣.BLOCKS, 1.0F, random.nextFloat() * 0.4F + 0.8F);
            йщ var7 = ТК.getFireForPlacement(var3, var6);
            var3.setBlockState(var6, var7, 11);
            мЕ var8 = var1.getItem();
            if (var2 instanceof ГЕ) {
               Сl.PLACED_BLOCK.trigger((ГЕ)var2, var6, var8);
               var8.damageItem(1, var2, var1x -> var1x.sendBreakAnimation(var1.getHand()));
            }

            return _8.func_233537_a_(var3.isRemote());
         } else {
            return _8.FAIL;
         }
      }
   }
}
