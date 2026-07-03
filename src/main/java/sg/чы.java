package sg;

import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import it.unimi.dsi.fastutil.shorts.ShortList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;

public interface чы {
   йщ setBlockState(цМ var1, йщ var2, boolean var3);

   Map getStructureStarts();

   Х1 getUpgradeData();

   кН[] getSections();

   void setStructureStarts(Map var1);

   static ShortList getList(ShortList[] var0, int var1) {
      if (var0[var1] == null) {
         var0[var1] = new ShortArrayList();
      }

      return var0[var1];
   }

   default кН getLastExtendedBlockStorage() {
      кН[] var1 = this.getSections();

      for (int var2 = var1.length - 1; var2 >= 0; var2--) {
         кН var3 = var1[var2];
         if (!кН.isEmpty(var3)) {
            return var3;
         }
      }

      return null;
   }

   Stream getLightSources();

   Set getTileEntitiesPos();

   void addTileEntity(цМ var1, ев var2);

   void removeTileEntity(цМ var1);

   void setLight(boolean var1);

   Collection getHeightmaps();

   boolean isModified();

   void setInhabitedTime(long var1);

   必Ч getHeightmap(必Ч$西 var1);

   int getTopBlockY(必Ч$西 var1, int var2, int var3);

   default void addPackedPosition(short var1, int var2) {
      getList(this.getPackedPositions(), var2).add(var1);
   }

   void setModified(boolean var1);

   еЦ getBlocksToBeTicked();

   boolean hasLight();

   ShortList[] getPackedPositions();

   ЛЛ getTileEntityNBT(цМ var1);

   long getInhabitedTime();

   ъС getPos();

   void setLastSaveTime(long var1);

   default int getTopFilledSegment() {
      кН var1 = this.getLastExtendedBlockStorage();
      return var1 == null ? 0 : var1.getYLocation();
   }

   ЛЛ getDeferredTileEntity(цМ var1);

   еЦ getFluidsToBeTicked();

   РМ getStatus();

   void addEntity(ЪЮ var1);

   void setHeightmap(必Ч$西 var1, long[] var2);

   4К getBiomes();

   default void addTileEntity(ЛЛ var1) {
      LogManager.getLogger().warn("Trying to set a BlockEntity, but this operation is not supported.");
   }

   default void markBlockForPostprocessing(цМ var1) {
      LogManager.getLogger().warn("Trying to mark a block for PostProcessing @ {}, but this operation is not supported.", var1);
   }

   default boolean isEmptyBetween(int var1, int var2) {
      if (var1 < 0) {
         var1 = 0;
      }

      if (var2 >= 256) {
         var2 = 255;
      }

      for (int var3 = var1; var3 <= var2; var3 += 16) {
         if (!кН.isEmpty(this.getSections()[var3 >> 4])) {
            return false;
         }
      }

      return true;
   }
}
