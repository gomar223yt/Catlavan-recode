package sg;

import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.BitSet;
import java.util.Map;
import java.util.stream.Stream;

public class нС extends ьI implements эж, O0, чы {
   Пх chunk;

   @Override
   public LongSet func_230346_b_(Гь var1) {
      return this.chunk.func_230346_b_(var1);
   }

   @Override
   public void setBiomes(4К var1) {
   }

   @Override
   public int getMaxLightLevel() {
      return this.chunk.getMaxLightLevel();
   }

   @Override
   public void setLastSaveTime(long var1) {
   }

   public Пх getChunk() {
      return this.chunk;
   }

   @Override
   public BitSet getCarvingMask(Ъ5$西 var1) {
      throw (UnsupportedOperationException)诶У.pauseDevMode(new UnsupportedOperationException("Meaningless in this context"));
   }

   @Override
   public void markBlockForPostprocessing(цМ var1) {
   }

   @Override
   public void func_230344_a_(Гь var1, 衣д var2) {
   }

   @Override
   public void setLight(boolean var1) {
      this.chunk.setLight(var1);
   }

   public нС(Пх var1) {
      super(var1.getPos(), Х1.EMPTY);
      this.chunk = var1;
   }

   @Override
   public ЛЛ getTileEntityNBT(цМ var1) {
      return this.chunk.getTileEntityNBT(var1);
   }

   @Override
   public void addTileEntity(цМ var1, ев var2) {
   }

   @Override
   public 4Х getBlocksToBeTicked() {
      return new 4Х(var0 -> var0.getDefaultState().isAir(), this.getPos());
   }

   @Override
   public РМ getStatus() {
      return this.chunk.getStatus();
   }

   @Override
   public void addEntity(ЪЮ var1) {
   }

   @Override
   public void setStructureReferences(Map var1) {
   }

   @Override
   public Stream getLightSources() {
      return this.chunk.getLightSources();
   }

   @Override
   public void setStructureStarts(Map var1) {
   }

   @Override
   public 20 getWorldLightManager() {
      return this.chunk.getWorldLightManager();
   }

   @Override
   public 衣д func_230342_a_(Гь var1) {
      return this.chunk.func_230342_a_(var1);
   }

   @Override
   public void removeTileEntity(цМ var1) {
   }

   @Override
   public boolean hasLight() {
      return this.chunk.hasLight();
   }

   @Override
   public void addTileEntity(ЛЛ var1) {
   }

   @Override
   public ев getTileEntity(цМ var1) {
      return this.chunk.getTileEntity(var1);
   }

   @Override
   public BitSet getOrAddCarvingMask(Ъ5$西 var1) {
      throw (UnsupportedOperationException)诶У.pauseDevMode(new UnsupportedOperationException("Meaningless in this context"));
   }

   @Override
   public Сй getFluidState(цМ var1) {
      return this.chunk.getFluidState(var1);
   }

   @Override
   public void setModified(boolean var1) {
   }

   private 必Ч$西 func_209532_c(必Ч$西 var1) {
      if (var1 == 必Ч$西.WORLD_SURFACE_WG) {
         return 必Ч$西.WORLD_SURFACE;
      } else {
         return var1 == 必Ч$西.OCEAN_FLOOR_WG ? 必Ч$西.OCEAN_FLOOR : var1;
      }
   }

   @Override
   public йщ getBlockState(цМ var1) {
      return this.chunk.getBlockState(var1);
   }

   @Override
   public 4К getBiomes() {
      return this.chunk.getBiomes();
   }

   @Override
   public ъС getPos() {
      return this.chunk.getPos();
   }

   @Override
   public Map getStructureReferences() {
      return this.chunk.getStructureReferences();
   }

   @Override
   public Map getStructureStarts() {
      return this.chunk.getStructureStarts();
   }

   @Override
   public ЛЛ getDeferredTileEntity(цМ var1) {
      return this.chunk.getDeferredTileEntity(var1);
   }

   @Override
   public void func_230343_a_(Гь var1, long var2) {
   }

   @Override
   public 4Х getFluidsToBeTicked() {
      return new 4Х(var0 -> var0 == яЙ.EMPTY, this.getPos());
   }

   @Override
   public int getTopBlockY(必Ч$西 var1, int var2, int var3) {
      return this.chunk.getTopBlockY(this.func_209532_c(var1), var2, var3);
   }

   @Override
   public void setHeightmap(必Ч$西 var1, long[] var2) {
   }

   @Override
   public boolean isModified() {
      return false;
   }

   @Override
   public void setStatus(РМ var1) {
   }

   @Override
   public йщ setBlockState(цМ var1, йщ var2, boolean var3) {
      return null;
   }

   @Override
   public кН[] getSections() {
      return this.chunk.getSections();
   }
}
