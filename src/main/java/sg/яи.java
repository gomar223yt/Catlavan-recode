package sg;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class яи extends вЪ implements AutoCloseable {
   protected String getObjectKey(GameProfile var1) {
      return var1.getId().toString();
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

   public boolean isBanned(GameProfile var1) {
      return this.hasEntry(var1);
   }

   public яи(File var1) {
      super(var1);
   }

   @Override
   protected 4Э createEntry(JsonObject var1) {
      return new ущ(var1);
   }
}
