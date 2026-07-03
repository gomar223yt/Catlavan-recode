package sg;

import java.util.List;

class Oб extends Ы衣 implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      цМ var3 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
      List var4 = var1.getWorld().getEntitiesWithinAABB(ск.class, new эл(var3), var0 -> {
         if (!(var0 instanceof Шм)) {
            return false;
         } else {
            Шм var1x = (Шм)var0;
            return !var1x.isHorseSaddled() && var1x.func_230264_L__();
         }
      });
      if (!var4.isEmpty()) {
         ((Шм)var4.get(0)).func_230266_a_(А衣.BLOCKS);
         var2.shrink(1);
         this.setSuccessful(true);
         return var2;
      } else {
         return super.dispenseStack(var1, var2);
      }
   }
}
