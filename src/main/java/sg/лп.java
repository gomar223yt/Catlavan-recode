package sg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class лп implements Runnable {
   Же usage;
   int index;
   Logger LOGGER;
   String name;
   int elementCount;
   уй type;
   int sizeBytes;

   public void clearBufferState() {
      this.usage.clearBufferState(this.index);
   }

   public final Же getUsage() {
      return this.usage;
   }

   public final int getIndex() {
      return this.index;
   }

   public static void ХПЧ() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public String toString() {
      return this.name != null ? this.name : this.elementCount + "," + this.usage.getDisplayName() + "," + this.type.getDisplayName();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         лп var2 = (лп)var1;
         if (this.elementCount != var2.elementCount) {
            return false;
         } else if (this.index != var2.index) {
            return false;
         } else {
            return this.type != var2.type ? false : this.usage == var2.usage;
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = 31 * var1 + this.usage.hashCode();
      var1 = 31 * var1 + this.index;
      return 31 * var1 + this.elementCount;
   }

   public void setupBufferState(long var1, int var3) {
      this.usage.setupBufferState(this.elementCount, this.type.getGlConstant(), var3, var1, this.index);
   }

   public final int getElementCount() {
      return this.elementCount;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   private boolean isFirstOrUV(int var1, Же var2) {
      return var1 == 0 || var2 == Же.UV;
   }

   public final уй getType() {
      return this.type;
   }

   public лп(int var1, уй var2, Же var3, int var4) {
      if (this.isFirstOrUV(var1, var3)) {
         this.usage = var3;
      } else {
         LOGGER.warn("Multiple vertex elements of the same type other than UVs are not supported. Forcing type to UV.");
         this.usage = Же.UV;
      }

      this.type = var2;
      this.index = var1;
      this.elementCount = var4;
      this.sizeBytes = var2.getSize() * this.elementCount;
   }

   public String getName() {
      return this.name;
   }

   public final int getSize() {
      return this.sizeBytes;
   }
}
