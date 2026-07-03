package sg;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandler;
import java.util.Collections;

public class щБ implements ChannelHandler, ChannelInboundHandler {
   public void setResourceMode(ДЫ var1) {
      this.resourceMode = var1;
   }

   public boolean isOnLAN() {
      return this.lanServer;
   }

   public ЛЛ getNBTCompound() {
      ЛЛ var1 = new ЛЛ();
      var1.putString("name", this.serverName);
      var1.putString("ip", this.serverIP);
      if (this.serverIcon != null) {
         var1.putString("icon", this.serverIcon);
      }

      if (this.resourceMode == ДЫ.ENABLED) {
         var1.putBoolean("acceptTextures", true);
      } else if (this.resourceMode == ДЫ.DISABLED) {
         var1.putBoolean("acceptTextures", false);
      }

      return var1;
   }

   public void setBase64EncodedIconData(String var1) {
      this.serverIcon = var1;
   }

   public щБ(String var1, String var2, boolean var3) {
      this.version = Тщ.getVersion().getProtocolVersion();
      this.gameVersion = new аЖ(Тщ.getVersion().getName());
      this.playerList = Collections.emptyList();
      this.resourceMode = ДЫ.PROMPT;
      this.serverName = var1;
      this.serverIP = var2;
      this.lanServer = var3;
   }

   public static щБ getServerDataFromNBTCompound(ЛЛ var0) {
      щБ var1 = new щБ(var0.getString("name"), var0.getString("ip"), false);
      if (var0.contains("icon", 8)) {
         var1.setBase64EncodedIconData(var0.getString("icon"));
      }

      if (var0.contains("acceptTextures", 1)) {
         if (var0.getBoolean("acceptTextures")) {
            var1.setResourceMode(ДЫ.ENABLED);
         } else {
            var1.setResourceMode(ДЫ.DISABLED);
         }
      } else {
         var1.setResourceMode(ДЫ.PROMPT);
      }

      return var1;
   }

   public String getBase64EncodedIconData() {
      return this.serverIcon;
   }

   public ДЫ getResourceMode() {
      return this.resourceMode;
   }

   public void copyFrom(щБ var1) {
      this.serverIP = var1.serverIP;
      this.serverName = var1.serverName;
      this.setResourceMode(var1.getResourceMode());
      this.serverIcon = var1.serverIcon;
      this.lanServer = var1.lanServer;
   }
}
