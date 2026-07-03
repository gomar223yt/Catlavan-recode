package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.render.ShaderRenderFilter;
import sg.йщ;

public class BlockFilter {
   int blockId = -1;
   int[] metadataValues = null;

   public BlockFilter(int var1, int var2) {
      this.blockId = var1;
      if (var2 >= 0) {
         this.metadataValues = new int[]{var2};
      }
   }

   public void addMetadataValues(int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         int var3 = var1[var2];
         this.addMetadata(var3);
      }
   }

   public int getBlockId() {
      return this.blockId;
   }

   public boolean matches(int var1, int var2) {
      return var1 != this.blockId ? false : ShaderRenderFilter.matchesIntArray(var2, this.metadataValues);
   }

   @Override
   public String toString() {
      return this.blockId + ":" + Config.joinIntArray(this.metadataValues);
   }

   public int[] getMetadataValues() {
      return this.metadataValues;
   }

   public BlockFilter(int var1, int[] var2) {
      this.blockId = var1;
      this.metadataValues = var2;
   }

   public boolean matchesBlockState(йщ var1) {
      return var1.getBlockId() != this.blockId ? false : ShaderRenderFilter.matchesIntArray(var1.getMetadata(), this.metadataValues);
   }

   public BlockFilter(int var1) {
      this.blockId = var1;
   }

   public void addMetadata(int var1) {
      if (this.metadataValues != null && var1 >= 0) {
         for (int var2 = 0; var2 < this.metadataValues.length; var2++) {
            if (this.metadataValues[var2] == var1) {
               return;
            }
         }

         this.metadataValues = Config.intArrayAppend(this.metadataValues, var1);
      }
   }
}
