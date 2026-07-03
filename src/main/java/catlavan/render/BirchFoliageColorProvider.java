package catlavan.render;

import sg.В8;
import sg.Нх;
import sg.йщ;
import sg.цМ;

class BirchFoliageColorProvider implements RenderSorterInterface {
   @Override
   public boolean isColorMapAbsent() {
      return CustomColors.pineColormap == null;
   }

   @Override
   public int getColor(йщ var1, В8 var2, цМ var3) {
      return CustomColors.pineColormap != null ? CustomColors.pineColormap.getColorForBiomePos(var2, var3) : Нх.getBirch();
   }
}
