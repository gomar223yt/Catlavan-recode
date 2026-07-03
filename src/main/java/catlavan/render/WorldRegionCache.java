package catlavan.render;

import catlavan.util.ArrayPool;
import catlavan.util.MutableBlockPos;
import java.util.Arrays;
import sg.1У;
import sg.20;
import sg.O0;
import sg.В8;
import sg.Пх;
import sg.Пх$西;
import sg.Сй;
import sg.Ъи;
import sg.ЬЗ;
import sg.ЮЦ;
import sg.ев;
import sg.йщ;
import sg.цМ;
import sg.弟l;

public class WorldRegionCache implements O0, В8 {
   ЬЗ world;
   int[] lightDataArray;
   int originX;
   int sizeX;
   int originY;
   int sizeY;
   int originZ;
   int sizeZ;
   int strideXZ;
   int totalSize;
   1У[] biomeCache;
   BlockRenderContext chunkProvider;
   static ArrayPool blockStatePool;
   static ArrayPool intPool;
   йщ[] blockStateCache;
   static ArrayPool biomePool;

   public 20 getLightManager() {
      return this.world.getLightManager();
   }

   public int[] getLightData() {
      return this.lightDataArray;
   }

   public int getPosIndex(цМ var1) {
      int var2 = var1.getX() - this.originX;
      if (var2 >= 0 && var2 < this.sizeX) {
         int var3 = var1.getY() - this.originY;
         if (var3 >= 0 && var3 < this.sizeY) {
            int var4 = var1.getZ() - this.originZ;
            return var4 >= 0 && var4 < this.sizeZ ? var3 * this.strideXZ + var4 * this.sizeX + var2 : -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public 1У getBiomeAt(цМ var1) {
      int var2 = this.getPosIndex(var1);
      if (var2 >= 0 && var2 < this.totalSize && this.biomeCache != null) {
         1У var3 = this.biomeCache[var2];
         if (var3 == null) {
            var3 = this.world.getBiome(var1);
            this.biomeCache[var2] = var3;
         }

         return var3;
      } else {
         return this.world.getBiome(var1);
      }
   }

   public void setChunkProvider(BlockRenderContext var1) {
      this.chunkProvider = var1;
   }

   public boolean canSeeSky(цМ var1) {
      return this.world.canSeeSky(var1);
   }

   public BlockRenderContext getChunkProvider() {
      return this.chunkProvider;
   }

   @Override
   public ев getTileEntity(цМ var1) {
      return this.world.getTileEntity(var1, Пх$西.CHECK);
   }

   public float func_230487_a_(弟l var1, boolean var2) {
      return this.world.func_230487_a_(var1, var2);
   }

   public void release() {
      blockStatePool.recycle(this.lightDataArray);
      this.lightDataArray = null;
      intPool.recycle(this.blockStateCache);
      this.blockStateCache = null;
      biomePool.recycle(this.biomeCache);
      this.biomeCache = null;
   }

   @Override
   public йщ getBlockState(цМ var1) {
      int var2 = this.getPosIndex(var1);
      if (var2 >= 0 && var2 < this.totalSize && this.blockStateCache != null) {
         йщ var3 = this.blockStateCache[var2];
         if (var3 == null) {
            var3 = this.world.getBlockState(var1);
            this.blockStateCache[var2] = var3;
         }

         return var3;
      } else {
         return this.world.getBlockState(var1);
      }
   }

   public int getLightFor(ЮЦ var1, цМ var2) {
      return this.world.getLightFor(var1, var2);
   }

   public int getBlockColor(цМ var1, Ъи var2) {
      return this.world.getBlockColor(var1, var2);
   }

   public WorldRegionCache(ЬЗ var1, цМ var2, цМ var3, int var4) {
      this.world = var1;
      int var5 = var2.getX() - var4 >> 4;
      int var6 = var2.getY() - var4 >> 4;
      int var7 = var2.getZ() - var4 >> 4;
      int var8 = var3.getX() + var4 >> 4;
      int var9 = var3.getY() + var4 >> 4;
      int var10 = var3.getZ() + var4 >> 4;
      this.sizeX = var8 - var5 + 1 << 4;
      this.sizeY = var9 - var6 + 1 << 4;
      this.sizeZ = var10 - var7 + 1 << 4;
      this.strideXZ = this.sizeX * this.sizeZ;
      this.totalSize = this.sizeX * this.sizeY * this.sizeZ;
      this.originX = var5 << 4;
      this.originY = var6 << 4;
      this.originZ = var7 << 4;
   }

   public ев getTileEntityWithMode(цМ var1, Пх$西 var2) {
      return this.world.getTileEntity(var1, var2);
   }

   public static void initPools() {
      blockStatePool = new ArrayPool(int.class, 16);
      intPool = new ArrayPool(йщ.class, 16);
      biomePool = new ArrayPool(1У.class, 16);
   }

   public void allocate() {
      if (this.lightDataArray == null) {
         this.lightDataArray = (int[])blockStatePool.acquire(this.totalSize);
      }

      if (this.blockStateCache == null) {
         this.blockStateCache = (йщ[])intPool.acquire(this.totalSize);
      }

      if (this.biomeCache == null) {
         this.biomeCache = (1У[])biomePool.acquire(this.totalSize);
      }

      Arrays.fill(this.lightDataArray, -1);
      Arrays.fill(this.blockStateCache, null);
      Arrays.fill(this.biomeCache, null);
      this.prefillCenter();
   }

   @Override
   public Сй getFluidState(цМ var1) {
      return this.getBlockState(var1).getFluidState();
   }

   private void prefillCenter() {
      if (this.sizeX == 48 && this.sizeY == 48 && this.sizeZ == 48) {
         Пх var1 = this.world.getChunk(1, 1);
         MutableBlockPos var2 = new MutableBlockPos();

         for (int var3 = 16; var3 < 32; var3++) {
            int var4 = var3 * this.strideXZ;

            for (int var5 = 16; var5 < 32; var5++) {
               int var6 = var5 * this.sizeX;

               for (int var7 = 16; var7 < 32; var7++) {
                  var2.method1687(this.originX + var7, this.originY + var3, this.originZ + var5);
                  int var8 = var4 + var6 + var7;
                  йщ var9 = var1.getBlockState(var2);
                  this.blockStateCache[var8] = var9;
               }
            }
         }
      }
   }
}
