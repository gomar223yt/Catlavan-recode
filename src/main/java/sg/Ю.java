package sg;

import java.util.List;

public class Ю extends ф9 implements Ж弟 {
   public Ю(ф9$西 var1) {
      super(var1);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      if (!var4.isIn(Рщ.OBSIDIAN) && !var4.isIn(Рщ.BEDROCK)) {
         return _8.FAIL;
      } else {
         цМ var5 = var3.up();
         if (!var2.isAirBlock(var5)) {
            return _8.FAIL;
         } else {
            double var6 = (double)var5.getX();
            double var8 = (double)var5.getY();
            double var10 = (double)var5.getZ();
            List var12 = var2.getEntitiesWithinAABBExcludingEntity((ЪЮ)null, new эл(var6, var8, var10, var6 + 1.0, var8 + 2.0, var10 + 1.0));
            if (!var12.isEmpty()) {
               return _8.FAIL;
            } else {
               if (var2 instanceof Oм) {
                  УМ var13 = new УМ(var2, var6 + 0.5, var8, var10 + 0.5);
                  var13.setShowBottom(false);
                  var2.addEntity(var13);
                  衣Н var14 = ((Oм)var2).func_241110_C_();
                  if (var14 != null) {
                     var14.tryRespawnDragon();
                  }
               }

               var1.getItem().shrink(1);
               return _8.func_233537_a_(var2.isRemote);
            }
         }
      }
   }

   @Override
   public boolean hasEffect(мЕ var1) {
      return true;
   }
}
