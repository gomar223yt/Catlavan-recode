package sg;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class ъС {
   int cachedHashCode = 0;
   int x;
   int z;
   long SENTINEL;

   @Override
   public int hashCode() {
      if (this.cachedHashCode != 0) {
         return this.cachedHashCode;
      } else {
         int var1 = 1664525 * this.x + 1013904223;
         int var2 = 1664525 * (this.z ^ -559038737) + 1013904223;
         this.cachedHashCode = var1 ^ var2;
         return this.cachedHashCode;
      }
   }

   public int getZEnd() {
      return (this.z << 4) + 15;
   }

   public static int getZ(long var0) {
      return (int)(var0 >>> 32 & 4294967295L);
   }

   @Override
   public String toString() {
      return "[" + this.x + ", " + this.z + "]";
   }

   public static Stream getAllInBox(ъС var0, ъС var1) {
      int var2 = Math.abs(var0.x - var1.x) + 1;
      int var3 = Math.abs(var0.z - var1.z) + 1;
      int var4 = var0.x < var1.x ? 1 : -1;
      int var5 = var0.z < var1.z ? 1 : -1;
      return StreamSupport.stream(new ъС$西((long)(var2 * var3), 64, var0, var1, var5, var4), false);
   }

   public long asLong() {
      return asLong(this.x, this.z);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ъС)) {
         return false;
      } else {
         ъС var2 = (ъС)var1;
         return this.x == var2.x && this.z == var2.z;
      }
   }

   public int getRegionPositionX() {
      return this.x & 31;
   }

   public int getRegionPositionZ() {
      return this.z & 31;
   }

   public int getChessboardDistance(ъС var1) {
      return Math.max(Math.abs(this.x - var1.x), Math.abs(this.z - var1.z));
   }

   public цМ asBlockPos() {
      return new цМ(this.getXStart(), 0, this.getZStart());
   }

   public static void ЯЮ() {
      SENTINEL = asLong(1875016, 1875016);
   }

   public static long asLong(int var0, int var1) {
      return (long)var0 & 4294967295L | ((long)var1 & 4294967295L) << 32;
   }

   public ъС(цМ var1) {
      this.x = var1.getX() >> 4;
      this.z = var1.getZ() >> 4;
   }

   public static Stream getAllInBox(ъС var0, int var1) {
      return getAllInBox(new ъС(var0.x - var1, var0.z - var1), new ъС(var0.x + var1, var0.z + var1));
   }

   public int getXStart() {
      return this.x << 4;
   }

   public int getRegionCoordZ() {
      return this.z >> 5;
   }

   public int getXEnd() {
      return (this.x << 4) + 15;
   }

   public static int getX(long var0) {
      return (int)(var0 & 4294967295L);
   }

   public int getZStart() {
      return this.z << 4;
   }

   public int getRegionCoordX() {
      return this.x >> 5;
   }

   public ъС(long var1) {
      this.x = (int)var1;
      this.z = (int)(var1 >> 32);
   }

   public ъС(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }
}
