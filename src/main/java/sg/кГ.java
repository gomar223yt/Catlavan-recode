package sg;

import com.mojang.bridge.game.Language;

public class кГ implements Comparable, Language {
   String languageCode;
   String name;
   String region;
   boolean bidirectional;

   public int compareTo(кГ var1) {
      return this.languageCode.compareTo(var1.languageCode);
   }

   @Override
   public int hashCode() {
      return this.languageCode.hashCode();
   }

   @Override
   public String toString() {
      return String.format("%s (%s)", this.name, this.region);
   }

   public String getName() {
      return this.name;
   }

   public кГ(String var1, String var2, String var3, boolean var4) {
      this.languageCode = var1;
      this.region = var2;
      this.name = var3;
      this.bidirectional = var4;
   }

   public String getRegion() {
      return this.region;
   }

   public boolean isBidirectional() {
      return this.bidirectional;
   }

   public String getCode() {
      return this.languageCode;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof кГ) ? false : this.languageCode.equals(((кГ)var1).languageCode);
      }
   }
}
