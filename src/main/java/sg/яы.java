package sg;

import java.util.Random;

class яы extends лщ implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      зВ var4 = О.getDispensePosition(var1);
      double var5 = var4.getX() + (double)((float)var3.getXOffset() * 0.3F);
      double var7 = var4.getY() + (double)((float)var3.getYOffset() * 0.3F);
      double var9 = var4.getZ() + (double)((float)var3.getZOffset() * 0.3F);
      Oм var11 = var1.getWorld();
      Random var12 = var11.rand;
      double var13 = var12.nextGaussian() * 0.05 + (double)var3.getXOffset();
      double var15 = var12.nextGaussian() * 0.05 + (double)var3.getYOffset();
      double var17 = var12.nextGaussian() * 0.05 + (double)var3.getZOffset();
      var11.addEntity((ЪЮ)诶У.make(new Яб(var11, var5, var7, var9, var13, var15, var17), var1x -> var1x.setStack(var2)));
      var2.shrink(1);
      return var2;
   }

   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1018, var1.getBlockPos(), 0);
   }
}
