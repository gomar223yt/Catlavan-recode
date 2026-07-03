package catlavan.render;

import sg.В8;
import sg.Нх;
import sg.йщ;
import sg.цМ;

class SpruceFoliageColorProvider implements RenderSorterInterface {
   @Override
   public boolean isColorMapAbsent() {
      return CustomColors.birchColormap == null;
   }

   @Override
   public int getColor(йщ var1, В8 var2, цМ var3) {
      return CustomColors.birchColormap != null ? CustomColors.birchColormap.getColorForBiomePos(var2, var3) : Нх.getSpruce();
   }
}
