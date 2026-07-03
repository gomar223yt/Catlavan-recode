package sg;

import com.google.gson.JsonObject;
import java.io.File;
import java.net.SocketAddress;

public class 2и extends вЪ implements Вя {
   public boolean isBanned(SocketAddress var1) {
      String var2 = this.addressToString(var1);
      return this.hasEntry(var2);
   }

   public Пг getBanEntry(SocketAddress var1) {
      String var2 = this.addressToString(var1);
      return (Пг)this.getEntry(var2);
   }

   @Override
   protected 4Э createEntry(JsonObject var1) {
      return new Пг(var1);
   }

   public _и/* $VF was: 2и*/(File var1) {
      super(var1);
   }

   private String addressToString(SocketAddress var1) {
      String var2 = var1.toString();
      if (var2.contains("/")) {
         var2 = var2.substring(var2.indexOf(47) + 1);
      }

      if (var2.contains(":")) {
         var2 = var2.substring(0, var2.indexOf(58));
      }

      return var2;
   }

   public boolean isBanned(String var1) {
      return this.hasEntry(var1);
   }
}
