package sg;

public abstract class ГI implements й弟, AutoCloseable {
   public boolean canTick(цМ var1) {
      return true;
   }

   @Override
   public void close() {
   }

   @Override
   public O0 getChunkForLight(int var1, int var2) {
      return this.getChunk(var1, var2, РМ.EMPTY, false);
   }

   public abstract 20 getLightManager();

   public abstract String makeString();

   public Пх getChunkNow(int var1, int var2) {
      return this.getChunk(var1, var2, false);
   }

   public boolean isChunkLoaded(ъС var1) {
      return true;
   }

   public Пх getChunk(int var1, int var2, boolean var3) {
      return (Пх)this.getChunk(var1, var2, РМ.FULL, var3);
   }

   public abstract чы getChunk(int var1, int var2, РМ var3, boolean var4);

   public void setAllowedSpawnTypes(boolean var1, boolean var2) {
   }

   public boolean chunkExists(int var1, int var2) {
      return this.getChunk(var1, var2, РМ.FULL, false) != null;
   }

   public void forceChunk(ъС var1, boolean var2) {
   }

   public boolean isChunkLoaded(ЪЮ var1) {
      return true;
   }
}
