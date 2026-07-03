package sg;

public class ЬЗ implements O0, В8 {
   Вг world;
   int chunkStartX;
   int chunkStartZ;
   Пх[][] chunks;
   цМ cacheStartPos;
   int cacheSizeX;
   int cacheSizeY;
   int cacheSizeZ;
   йщ[] blockStates;
   Сй[] fluidStates;

   public 1У getBiome(цМ var1) {
      return this.world.getBiome(var1);
   }

   public ев getTileEntity(цМ var1, Пх$西 var2) {
      int var3 = (var1.getX() >> 4) - this.chunkStartX;
      int var4 = (var1.getZ() >> 4) - this.chunkStartZ;
      return this.chunks[var3][var4].getTileEntity(var1, var2);
   }

   public int getBlockColor(цМ var1, Ъи var2) {
      return this.world.getBlockColor(var1, var2);
   }

   public static boolean func_241718_a_(цМ var0, цМ var1, int var2, int var3, Пх[][] var4) {
      for (int var5 = var0.getX() >> 4; var5 <= var1.getX() >> 4; var5++) {
         for (int var6 = var0.getZ() >> 4; var6 <= var1.getZ() >> 4; var6++) {
            Пх var7 = var4[var5 - var2][var6 - var3];
            if (!var7.isEmptyBetween(var0.getY(), var1.getY())) {
               return false;
            }
         }
      }

      return true;
   }

   public static ЬЗ generateCache(Вг var0, цМ var1, цМ var2, int var3) {
      return generateCache(var0, var1, var2, var3, true);
   }

   public static ЬЗ generateCache(Вг var0, цМ var1, цМ var2, int var3, boolean var4) {
      int var5 = var1.getX() - var3 >> 4;
      int var6 = var1.getZ() - var3 >> 4;
      int var7 = var2.getX() + var3 >> 4;
      int var8 = var2.getZ() + var3 >> 4;
      Пх[][] var9 = new Пх[var7 - var5 + 1][var8 - var6 + 1];

      for (int var10 = var5; var10 <= var7; var10++) {
         for (int var11 = var6; var11 <= var8; var11++) {
            var9[var10 - var5][var11 - var6] = var0.getChunk(var10, var11);
         }
      }

      if (var4 && func_241718_a_(var1, var2, var5, var6, var9)) {
         return null;
      } else {
         boolean var13 = true;
         цМ var14 = var1.add(-1, -1, -1);
         цМ var12 = var2.add(1, 1, 1);
         return new ЬЗ(var0, var5, var6, var9, var14, var12);
      }
   }

   public ЬЗ(Вг var1, int var2, int var3, Пх[][] var4, цМ var5, цМ var6) {
      this.world = var1;
      this.chunkStartX = var2;
      this.chunkStartZ = var3;
      this.chunks = var4;
      this.cacheStartPos = var5;
      this.cacheSizeX = var6.getX() - var5.getX() + 1;
      this.cacheSizeY = var6.getY() - var5.getY() + 1;
      this.cacheSizeZ = var6.getZ() - var5.getZ() + 1;
      this.blockStates = null;
      this.fluidStates = null;
   }

   @Override
   public Сй getFluidState(цМ var1) {
      int var2 = (var1.getX() >> 4) - this.chunkStartX;
      int var3 = (var1.getZ() >> 4) - this.chunkStartZ;
      return this.chunks[var2][var3].getFluidState(var1);
   }

   protected final int getIndex(цМ var1) {
      return this.getIndex(var1.getX(), var1.getY(), var1.getZ());
   }

   @Override
   public йщ getBlockState(цМ var1) {
      int var2 = (var1.getX() >> 4) - this.chunkStartX;
      int var3 = (var1.getZ() >> 4) - this.chunkStartZ;
      return this.chunks[var2][var3].getBlockState(var1);
   }

   public Пх getChunk(int var1, int var2) {
      return this.chunks[var1][var2];
   }

   public float func_230487_a_(弟l var1, boolean var2) {
      return this.world.func_230487_a_(var1, var2);
   }

   public 20 getLightManager() {
      return this.world.getLightManager();
   }

   protected int getIndex(int var1, int var2, int var3) {
      int var4 = var1 - this.cacheStartPos.getX();
      int var5 = var2 - this.cacheStartPos.getY();
      int var6 = var3 - this.cacheStartPos.getZ();
      return var6 * this.cacheSizeX * this.cacheSizeY + var5 * this.cacheSizeX + var4;
   }

   @Override
   public ев getTileEntity(цМ var1) {
      return this.getTileEntity(var1, Пх$西.IMMEDIATE);
   }
}
