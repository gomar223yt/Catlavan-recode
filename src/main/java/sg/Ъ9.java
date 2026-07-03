package sg;

import java.util.Random;
import java.util.random.RandomGenerator;

public class Ъ9 extends Random implements RandomGenerator {
   int usageCount;

   public long setLargeFeatureSeedWithSalt(long var1, int var3, int var4, int var5) {
      long var6 = (long)var3 * 341873128712L + (long)var4 * 132897987541L + var1 + (long)var5;
      this.setSeed(var6);
      return var6;
   }

   public long setLargeFeatureSeed(long var1, int var3, int var4) {
      this.setSeed(var1);
      long var5 = this.nextLong();
      long var7 = this.nextLong();
      long var9 = (long)var3 * var5 ^ (long)var4 * var7 ^ var1;
      this.setSeed(var9);
      return var9;
   }

   public long setFeatureSeed(long var1, int var3, int var4) {
      long var5 = var1 + (long)var3 + (long)(10000 * var4);
      this.setSeed(var5);
      return var5;
   }

   public static Random seedSlimeChunk(int var0, int var1, long var2, long var4) {
      return new Random(var2 + (long)(var0 * var0 * 4987142) + (long)(var0 * 5947611) + (long)(var1 * var1) * 4392871L + (long)(var1 * 389711) ^ var4);
   }

   public void skip(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.next(1);
      }
   }

   public Ъ9() {
   }

   public long setDecorationSeed(long var1, int var3, int var4) {
      this.setSeed(var1);
      long var5 = this.nextLong() | 1L;
      long var7 = this.nextLong() | 1L;
      long var9 = (long)var3 * var5 + (long)var4 * var7 ^ var1;
      this.setSeed(var9);
      return var9;
   }

   public long setBaseChunkSeed(int var1, int var2) {
      long var3 = (long)var1 * 341873128712L + (long)var2 * 132897987541L;
      this.setSeed(var3);
      return var3;
   }

   @Override
   protected int next(int var1) {
      this.usageCount++;
      return super.next(var1);
   }

   public Ъ9(long var1) {
      super(var1);
   }
}
