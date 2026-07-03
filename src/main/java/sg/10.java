package sg;

import catlavan.util.ArrayBiConsumer;
import catlavan.util.ExtendedChunk;
import catlavan.util.Reflector;
import java.util.function.BooleanSupplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 10 extends ГI implements й弟, AutoCloseable {
   20 lightManager;
   уц array;
   Logger LOGGER;
   Э诶 world;
   Пх empty;

   private static int adjustViewDistance(int var0) {
      return Math.max(2, var0) + 3;
   }

   @Override
   public 20 getLightManager() {
      return this.lightManager;
   }

   public Пх loadChunk(int var1, int var2, 4К var3, 6д var4, ЛЛ var5, int var6, boolean var7) {
      if (!this.array.inView(var1, var2)) {
         LOGGER.warn("Ignoring chunk since it's not in the view range: {}, {}", var1, var2);
         return null;
      } else {
         int var8 = this.array.getIndex(var1, var2);
         Object var9 = (Пх)this.array.chunks.get(var8);
         if (!var7 && isValid((Пх)var9, var1, var2)) {
            boolean var10 = false;
            if (var9 instanceof ExtendedChunk) {
               ExtendedChunk var11 = (ExtendedChunk)var9;
               Object var12 = var4.getCustomData("ChunkDataOF");
               if (var12 instanceof ArrayBiConsumer) {
                  ArrayBiConsumer var13 = (ArrayBiConsumer)var12;
                  var11.setChunkData(var13);
                  кН.THREAD_CHUNK_DATA_OF.set(var13);
                  var10 = true;
               }
            }

            ((Пх)var9).read(var3, var4, var5, var6);
            if (var10) {
               кН.THREAD_CHUNK_DATA_OF.set((ArrayBiConsumer)null);
            }
         } else {
            if (var3 == null) {
               LOGGER.warn("Ignoring chunk since we don't have complete data: {}, {}", var1, var2);
               return null;
            }

            if (var9 != null) {
               ((Пх)var9).setLoaded(false);
            }

            var9 = new ExtendedChunk(this.world, new ъС(var1, var2), var3);
            ((Пх)var9).read(var3, var4, var5, var6);
            this.array.replace(var8, (Пх)var9);
         }

         кН[] var14 = ((Пх)var9).getSections();
         20 var15 = this.getLightManager();
         var15.enableLightSources(new ъС(var1, var2), true);

         for (int var16 = 0; var16 < var14.length; var16++) {
            кН var17 = var14[var16];
            var15.updateSectionStatus(Гд.of(var1, var16, var2), кН.isEmpty(var17));
         }

         this.world.onChunkLoaded(var1, var2);
         if (Reflector.chunkEventLoadCtor.exists()) {
            Reflector.newInstanceBoolean(Reflector.chunkEventLoadCtor, var9);
         }

         ((Пх)var9).setLoaded(true);
         return (Пх)var9;
      }
   }

   public void unloadChunk(int var1, int var2) {
      if (this.array.inView(var1, var2)) {
         int var3 = this.array.getIndex(var1, var2);
         Пх var4 = this.array.get(var3);
         if (isValid(var4, var1, var2)) {
            if (Reflector.chunkEventUnloadCtor.exists()) {
               Reflector.newInstanceBoolean(Reflector.chunkEventUnloadCtor, var4);
            }

            var4.setLoaded(false);
            this.array.unload(var3, var4, (Пх)null);
         }
      }
   }

   @Override
   public boolean isChunkLoaded(ЪЮ var1) {
      return this.chunkExists(УХ.floor(var1.getPosX()) >> 4, УХ.floor(var1.getPosZ()) >> 4);
   }

   @Override
   public void markLightChanged(ЮЦ var1, Гд var2) {
      西ж.getInstance().worldRenderer.markForRerender(var2.getSectionX(), var2.getSectionY(), var2.getSectionZ());
   }

   @Override
   public boolean canTick(цМ var1) {
      return this.chunkExists(var1.getX() >> 4, var1.getZ() >> 4);
   }

   @Override
   public String makeString() {
      return "Client Chunk Cache: " + this.array.chunks.length() + ", " + this.getLoadedChunksCount();
   }

   public _0/* $VF was: 10*/(Э诶 var1, int var2) {
      this.world = var1;
      this.empty = new и5(var1, new ъС(0, 0));
      this.lightManager = new 20(this, true, var1.getDimensionType().hasSkyLight());
      this.array = new уц(this, adjustViewDistance(var2));
   }

   @Override
   public boolean isChunkLoaded(ъС var1) {
      return this.chunkExists(var1.x, var1.z);
   }

   public int getLoadedChunksCount() {
      return this.array.loaded;
   }

   public void setViewDistance(int var1) {
      int var2 = this.array.viewDistance;
      int var3 = adjustViewDistance(var1);
      if (var2 != var3) {
         уц var4 = new уц(this, var3);
         var4.centerX = this.array.centerX;
         var4.centerZ = this.array.centerZ;

         for (int var5 = 0; var5 < this.array.chunks.length(); var5++) {
            Пх var6 = (Пх)this.array.chunks.get(var5);
            if (var6 != null) {
               ъС var7 = var6.getPos();
               if (var4.inView(var7.x, var7.z)) {
                  var4.replace(var4.getIndex(var7.x, var7.z), var6);
               }
            }
         }

         this.array = var4;
      }
   }

   public Пх getChunk(int var1, int var2, РМ var3, boolean var4) {
      if (this.array.inView(var1, var2)) {
         Пх var5 = this.array.get(this.array.getIndex(var1, var2));
         if (isValid(var5, var1, var2)) {
            return var5;
         }
      }

      return var4 ? this.empty : null;
   }

   public static void ЪфЭ() {
      LOGGER = LogManager.getLogger();
   }

   public void setCenter(int var1, int var2) {
      this.array.centerX = var1;
      this.array.centerZ = var2;
   }

   public void tick(BooleanSupplier var1) {
   }

   @Override
   public O0 getWorld() {
      return this.world;
   }

   private static boolean isValid(Пх var0, int var1, int var2) {
      if (var0 == null) {
         return false;
      } else {
         ъС var3 = var0.getPos();
         return var3.x == var1 && var3.z == var2;
      }
   }
}
