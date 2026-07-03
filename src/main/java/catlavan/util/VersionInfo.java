package catlavan.util;

import java.util.function.Supplier;

public class VersionInfo implements Supplier {
   int patch;
   int minor;
   int major;
   String suffix;

   public VersionInfo(int var1, int var2, int var3) {
      this(var1, var2, var3, (String)null);
   }

   public int getPatch() {
      return this.patch;
   }

   public int getMinor() {
      return this.minor;
   }

   public VersionInfo(int var1, int var2) {
      this(var1, var2, 0);
   }

   public int getVersionCode() {
      if (this.major > 9) {
         return this.minor * 100 + this.major;
      } else {
         return this.patch > 9 ? this.minor * 100 + this.major * 10 + 9 : this.minor * 100 + this.major * 10 + this.patch;
      }
   }

   @Override
   public String toString() {
      return this.suffix == null ? this.minor + "." + this.major + "." + this.patch : this.minor + "." + this.major + "." + this.patch + this.suffix;
   }

   public VersionInfo(int var1, int var2, int var3, String var4) {
      this.minor = var1;
      this.major = var2;
      this.patch = var3;
      this.suffix = var4;
   }

   public int getMajor() {
      return this.major;
   }
}
