package sg;

import java.util.Map;

public class 2Ъ extends 8 implements Ж弟 {
   Лм wallBlock;

   @Override
   public void addToBlockToItemMap(Map var1, ф9 var2) {
      super.addToBlockToItemMap(var1, var2);
      var1.put(this.wallBlock, var2);
   }

   public _Ъ/* $VF was: 2Ъ*/(Лм var1, Лм var2, ф9$西 var3) {
      super(var1, var3);
      this.wallBlock = var2;
   }

   @Override
   protected йщ getStateForPlacement(Рм var1) {
      йщ var2 = this.wallBlock.getStateForPlacement(var1);
      йщ var3 = null;
      Вг var4 = var1.getWorld();
      цМ var5 = var1.getPos();

      for (弟l var9 : var1.getNearestLookingDirections()) {
         if (var9 != 弟l.UP) {
            йщ var10 = var9 == 弟l.DOWN ? this.getBlock().getStateForPlacement(var1) : var2;
            if (var10 != null && var10.isValidPosition(var4, var5)) {
               var3 = var10;
               break;
            }
         }
      }

      return var3 != null && var4.placedBlockCollides(var3, var5, 弟н.dummy()) ? var3 : null;
   }
}
