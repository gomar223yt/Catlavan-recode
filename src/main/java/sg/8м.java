package sg;

import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;

public class 8м extends l3 implements AutoCloseable {
   ЛЛ hostPlayerData;

   public _м/* $VF was: 8м*/(4г var1, п1$ф var2, М var3) {
      super(var1, var2, var3, 8);
      this.setViewDistance(10);
   }

   @Override
   public ЛЛ getHostPlayerData() {
      return this.hostPlayerData;
   }

   @Override
   public щЖ canPlayerLogin(SocketAddress var1, GameProfile var2) {
      return (щЖ)(var2.getName().equalsIgnoreCase(this.getServer().getServerOwner()) && this.getPlayerByUsername(var2.getName()) != null
         ? new йа("multiplayer.disconnect.name_taken")
         : super.canPlayerLogin(var1, var2));
   }

   @Override
   protected void writePlayerData(ГЕ var1) {
      if (var1.getName().getString().equals(this.getServer().getServerOwner())) {
         this.hostPlayerData = var1.writeWithoutTypeId(new ЛЛ());
      }

      super.writePlayerData(var1);
   }

   public 4г getServer() {
      return (4г)super.getServer();
   }
}
