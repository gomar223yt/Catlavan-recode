package sg;

import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class ма implements Вя {
   GameProfile profile;

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.profile.getName());
   }

   public void processPacket(я必 var1) {
      var1.processLoginStart(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.profile = new GameProfile((UUID)null, var1.readString(16));
   }

   public GameProfile getProfile() {
      return this.profile;
   }

   public ма(GameProfile var1) {
      this.profile = var1;
   }

   public ма() {
   }
}
