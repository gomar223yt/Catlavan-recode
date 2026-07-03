package sg;

import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class Iф implements Вя {
   GameProfile profile;

   public GameProfile getProfile() {
      return this.profile;
   }

   @Override
   public void writePacketData(6д var1) {
      for (int var5 : хф.encodeUUID(this.profile.getId())) {
         var1.writeInt(var5);
      }

      var1.writeString(this.profile.getName());
   }

   @Override
   public void readPacketData(6д var1) {
      int[] var2 = new int[4];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var1.readInt();
      }

      UUID var5 = хф.decodeUUID(var2);
      String var4 = var1.readString(16);
      this.profile = new GameProfile(var5, var4);
   }

   public void processPacket(е1 var1) {
      var1.handleLoginSuccess(this);
   }

   public Iф(GameProfile var1) {
      this.profile = var1;
   }

   public Iф() {
   }
}
