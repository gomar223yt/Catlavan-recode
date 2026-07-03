package sg;

import java.util.function.Predicate;
import java.util.stream.Stream;

public class O7 implements O0, ю3 {
   Вг world;
   int chunkX;
   int chunkZ;
   чы[][] chunks;
   boolean empty;

   @Override
   public ев getTileEntity(цМ var1) {
      чы var2 = this.getChunk(var1);
      return var2.getTileEntity(var1);
   }

   @Override
   public Stream func_230318_c_(ЪЮ var1, эл var2, Predicate var3) {
      return Stream.empty();
   }

   @Override
   public O0 getBlockReader(int var1, int var2) {
      return this.getChunk(var1, var2);
   }

   @Override
   public йщ getBlockState(цМ var1) {
      if (Вг.isOutsideBuildHeight(var1)) {
         return Рщ.AIR.getDefaultState();
      } else {
         чы var2 = this.getChunk(var1);
         return var2.getBlockState(var1);
      }
   }

   @Override
   public Stream func_234867_d_(ЪЮ var1, эл var2, Predicate var3) {
      return this.getCollisionShapes(var1, var2);
   }

   public O7(Вг var1, цМ var2, цМ var3) {
      this.world = var1;
      this.chunkX = var2.getX() >> 4;
      this.chunkZ = var2.getZ() >> 4;
      int var4 = var3.getX() >> 4;
      int var5 = var3.getZ() >> 4;
      this.chunks = new чы[var4 - this.chunkX + 1][var5 - this.chunkZ + 1];
      ГI var6 = var1.getChunkProvider();
      this.empty = true;

      for (int var7 = this.chunkX; var7 <= var4; var7++) {
         for (int var8 = this.chunkZ; var8 <= var5; var8++) {
            this.chunks[var7 - this.chunkX][var8 - this.chunkZ] = var6.getChunkNow(var7, var8);
         }
      }

      for (int var10 = var2.getX() >> 4; var10 <= var3.getX() >> 4; var10++) {
         for (int var11 = var2.getZ() >> 4; var11 <= var3.getZ() >> 4; var11++) {
            чы var9 = this.chunks[var10 - this.chunkX][var11 - this.chunkZ];
            if (var9 != null && !var9.isEmptyBetween(var2.getY(), var3.getY())) {
               this.empty = false;
               return;
            }
         }
      }
   }

   @Override
   public Сй getFluidState(цМ var1) {
      if (Вг.isOutsideBuildHeight(var1)) {
         return яЙ.EMPTY.getDefaultState();
      } else {
         чы var2 = this.getChunk(var1);
         return var2.getFluidState(var1);
      }
   }

   private чы getChunk(цМ var1) {
      return this.getChunk(var1.getX() >> 4, var1.getZ() >> 4);
   }

   @Override
   public пг getWorldBorder() {
      return this.world.getWorldBorder();
   }

   private чы getChunk(int var1, int var2) {
      int var3 = var1 - this.chunkX;
      int var4 = var2 - this.chunkZ;
      if (var3 >= 0 && var3 < this.chunks.length && var4 >= 0 && var4 < this.chunks[var3].length) {
         чы var5 = this.chunks[var3][var4];
         return (чы)(var5 != null ? var5 : new и5(this.world, new ъС(var1, var2)));
      } else {
         return new и5(this.world, new ъС(var1, var2));
      }
   }
}
