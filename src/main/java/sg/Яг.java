package sg;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class Яг extends вЪ implements Вя {
   @Override
   protected 4Э createEntry(JsonObject var1) {
      return new ф3(var1);
   }

   @Override
   public String[] getKeys() {
      String[] var1 = new String[this.getEntries().size()];
      int var2 = 0;

      for (4Э var4 : this.getEntries()) {
         var1[var2++] = ((GameProfile)var4.getValue()).getName();
      }

      return var1;
   }

   public Яг(File var1) {
      super(var1);
   }

   public boolean bypassesPlayerLimit(GameProfile var1) {
      ф3 var2 = (ф3)this.getEntry(var1);
      return var2 != null ? var2.bypassesPlayerLimit() : false;
   }

   protected String getObjectKey(GameProfile var1) {
      return var1.getId().toString();
   }
}
