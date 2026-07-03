package catlavan.render;

import catlavan.util.BiomeRegistry;
import sg.1У;
import sg.В8;
import sg.йщ;
import sg.цМ;

class GrassColorProvider implements RenderSorterInterface {
   @Override
   public boolean isColorMapAbsent() {
      return false;
   }

   @Override
   public int getColor(йщ var1, В8 var2, цМ var3) {
      1У var4 = CustomColors.getFluidType(var2, var3);
      return CustomColors.swampGrassColormap != null && var4 == BiomeRegistry.swampBiome
         ? CustomColors.swampGrassColormap.getColorForMode(var4, var3)
         : var4.getGrassColor((double)var3.getX(), (double)var3.getZ());
   }
}
