package catlavan.lib.optifine;

import catlavan.util.ArrayUtil;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.Map;
import org.lwjgl.BufferUtils;
import sg.ТЗ;

public class DrawBuffersMap implements Map {
   int[] mappingArray;
   IntBuffer glDrawBuffers;
   IntBuffer bufferData;
   String name;
   int maxBuffers;
   int capacity;

   private String getBufferName(int var1) {
      return var1 >= 0 && var1 < this.maxBuffers ? var1 + "" : "N";
   }

   public DrawBuffersMap fill(int var1) {
      for (int var2 = 0; var2 < this.bufferData.limit(); var2++) {
         this.bufferData.put(var2, var1);
      }

      this.invalidateCache();
      return this;
   }

   public IntBuffer getGlDrawBuffers() {
      if (this.glDrawBuffers == null) {
         this.glDrawBuffers = remapDrawBuffers(this.bufferData, this.method634());
      }

      return this.glDrawBuffers;
   }

   @Override
   public String toString() {
      return this.name
         + ": "
         + ТЗ.ы(this.bufferData)
         + ", mapping: "
         + ArrayUtil.intArrayToString(this.mappingArray)
         + ", glDrawBuffers: "
         + ТЗ.ы(this.glDrawBuffers);
   }

   public int[] method634() {
      if (this.mappingArray == null) {
         this.mappingArray = buildMappingArray(this.bufferData, this.maxBuffers, this.capacity);
      }

      return this.mappingArray;
   }

   public DrawBuffersMap(String var1, int var2, int var3) {
      this.name = var1;
      this.maxBuffers = var2;
      this.capacity = var3;
      this.bufferData = IntBuffer.wrap(new int[var3]);
   }

   private static int findAvailableSlot(int var0, int var1, int[] var2) {
      if (var0 < var1) {
         return var0;
      } else if (var2[var0] >= 0) {
         return var2[var0];
      } else {
         for (int var3 = 0; var3 < var1; var3++) {
            if (!ArrayUtil.intArrayContains(var2, var3)) {
               return var3;
            }
         }

         return -1;
      }
   }

   public int getPosition() {
      return this.bufferData.position();
   }

   public DrawBuffersMap put(int var1) {
      this.invalidateCache();
      this.bufferData.put(var1);
      return this;
   }

   public DrawBuffersMap putAt(int var1, int var2) {
      this.invalidateCache();
      this.bufferData.put(var1, var2);
      return this;
   }

   public int get(int var1) {
      return this.bufferData.get(var1);
   }

   public DrawBuffersMap limit(int var1) {
      this.invalidateCache();
      ((Buffer)this.bufferData).limit(var1);
      return this;
   }

   private static IntBuffer remapDrawBuffers(IntBuffer var0, int[] var1) {
      IntBuffer var2 = BufferUtils.createIntBuffer(var0.capacity());

      for (int var3 = 0; var3 < var0.limit(); var3++) {
         int var4 = var0.get(var3);
         int var5 = var4 - 36064;
         int var6 = 0;
         if (var5 >= 0 && var5 < var1.length) {
            var6 = 36064 + var1[var5];
         }

         var2.put(var3, var6);
      }

      ((Buffer)var2).limit(var0.limit());
      ((Buffer)var2).position(var0.position());
      return var2;
   }

   public int getCapacity() {
      return this.bufferData.capacity();
   }

   private static int[] buildMappingArray(IntBuffer var0, int var1, int var2) {
      int[] var3 = new int[var1];
      Arrays.fill(var3, -1);

      for (int var4 = 0; var4 < var0.limit(); var4++) {
         int var5 = var0.get(var4);
         int var6 = var5 - 36064;
         if (var6 >= 0 && var6 < var2) {
            var3[var6] = var6;
         }
      }

      for (int var8 = 0; var8 < var0.limit(); var8++) {
         int var9 = var0.get(var8);
         int var10 = var9 - 36064;
         if (var10 >= var2 && var10 < var1) {
            int var7 = findAvailableSlot(var10, var2, var3);
            if (var7 < 0) {
               throw new RuntimeException("Too many draw buffers, mapping: " + ArrayUtil.intArrayToString(var3));
            }

            var3[var10] = var7;
         }
      }

      return var3;
   }

   public int indexOf(int var1) {
      for (int var2 = 0; var2 < this.getLimit(); var2++) {
         if (this.get(var2) == var1) {
            return var2;
         }
      }

      return -1;
   }

   public DrawBuffersMap position(int var1) {
      this.invalidateCache();
      ((Buffer)this.bufferData).position(var1);
      return this;
   }

   public String toMappedString(boolean var1) {
      StringBuffer var2 = new StringBuffer();

      for (int var3 = 0; var3 < this.bufferData.limit(); var3++) {
         int var4 = this.bufferData.get(var3);
         int var5 = var4 - 36064;
         if (var1) {
            int[] var6 = this.method634();
            if (var5 >= 0 && var5 < var6.length) {
               var5 = var6[var5];
            }
         }

         String var7 = this.getBufferName(var5);
         var2.append(var7);
      }

      return var2.toString();
   }

   private void invalidateCache() {
      this.mappingArray = null;
      this.glDrawBuffers = null;
   }

   public int getLimit() {
      return this.bufferData.limit();
   }
}
