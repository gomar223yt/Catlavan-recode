package sg;

import java.lang.constant.Constable;

public enum ио implements Constable, Comparable {
   static ио[] $VALUES = new ио[]{ио.DIRECT, ио.HTTP, ио.SOCKS4, ио.SOCKS5};
   String й_;
   ио HTTP;
   ио SOCKS5;
   ио DIRECT;
   ио SOCKS4;

   private ио(String var3) {
      this.й_ = var3;
   }

   public String мг() {
      return this.й_;
   }

   public boolean _6/* $VF was: 46*/() {
      return this == HTTP || this == SOCKS5;
   }

   public static ио O(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase().trim();
         if (var1.startsWith("http://") || var1.startsWith("http")) {
            return HTTP;
         } else if (var1.startsWith("socks4://") || var1.startsWith("socks4")) {
            return SOCKS4;
         } else if (var1.startsWith("socks5://") || var1.startsWith("socks5")) {
            return SOCKS5;
         } else {
            return !var1.equals("direct") && !var1.equals("none") ? DIRECT : DIRECT;
         }
      } else {
         return DIRECT;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String мж() {
      String var10000;
      switch (уя.г[this.ordinal()]) {
         case 1:
            var10000 = "http://";
            break;
         case 2:
            var10000 = "socks4://";
            break;
         case 3:
            var10000 = "socks5://";
            break;
         default:
            var10000 = "";
      }

      return var10000;
   }

   public static void Ъ2() {
      DIRECT = new ио("Прямое");
      HTTP = new ио("HTTP");
      SOCKS4 = new ио("SOCKS4");
      SOCKS5 = new ио("SOCKS5");
      $VALUES = $values();
   }
}
