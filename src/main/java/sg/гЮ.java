package sg;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class гЮ extends вЪ implements Вя {
   public boolean isWhitelisted(GameProfile var1) {
      return this.hasEntry(var1);
   }

   @Override
   protected 4Э createEntry(JsonObject var1) {
      return new ЬO(var1);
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

   public гЮ(File var1) {
      super(var1);
   }

   protected String getObjectKey(GameProfile var1) {
      return var1.getId().toString();
   }
}
