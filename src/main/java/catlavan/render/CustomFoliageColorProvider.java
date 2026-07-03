package catlavan.render;

import catlavan.util.BiomeRegistry;
import sg.1У;
import sg.В8;
import sg.йщ;
import sg.цМ;

class CustomFoliageColorProvider implements RenderSorterInterface {
   @Override
   public int getColor(йщ var1, В8 var2, цМ var3) {
      1У var4 = CustomColors.getFluidType(var2, var3);
      return CustomColors.swampFoliageColormap != null && var4 == BiomeRegistry.swampBiome
         ? CustomColors.swampFoliageColormap.getColorForMode(var4, var3)
         : var4.getFoliageColor();
   }

   @Override
   public boolean isColorMapAbsent() {
      return false;
   }
}
