package catlavan.util;

import sg.4К;
import sg.O0;
import sg.Вг;
import sg.Пх;
import sg.ЪЮ;
import sg.кН;
import sg.чы;
import sg.ъС;
import sg.эж;

public class ExtendedChunk extends Пх implements эж, O0, чы {
   boolean hasEntitiesAdded;
   ArrayBiConsumer chunkData;
   boolean isLoaded;

   public static ArrayBiConsumer captureChunkData(Пх var0) {
      ShortRgbColor[] var1 = null;
      кН var2 = var0.getLastExtendedBlockStorage();
      if (var2 != null) {
         int var3 = (var2.getYLocation() >> 4) + 1;
         var1 = new ShortRgbColor[var3];
         кН[] var4 = var0.getSections();

         for (int var5 = 0; var5 < var3; var5++) {
            кН var6 = var4[var5];
            if (var6 != null) {
               short var7 = var6.getBlockRefCount();
               short var8 = var6.getTickRefCount();
               short var9 = var6.getFluidRefCount();
               var1[var5] = new ShortRgbColor(var7, var8, var9);
            }
         }
      }

      return new ArrayBiConsumer(var1);
   }

   @Override
   public void addEntity(ЪЮ var1) {
      this.hasEntitiesAdded = true;
      super.addEntity(var1);
   }

   public ArrayBiConsumer getChunkData() {
      return this.chunkData;
   }

   public boolean hasEntitiesAdded() {
      return this.hasEntitiesAdded;
   }

   @Override
   public void setLoaded(boolean var1) {
      this.isLoaded = var1;
      super.setLoaded(var1);
   }

   public void setChunkData(ArrayBiConsumer var1) {
      this.chunkData = var1;
   }

   public ExtendedChunk(Вг var1, ъС var2, 4К var3) {
      super(var1, var2, var3);
   }

   @Override
   public void setHasEntities(boolean var1) {
      this.hasEntitiesAdded = var1;
      super.setHasEntities(var1);
   }

   public boolean isLoaded() {
      return this.isLoaded;
   }
}
