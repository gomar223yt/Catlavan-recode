package sg;

import catlavan.network.ViaVersionManager;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Еу implements ViaPlatform {
   ViaAPI й = new Ю6();
   Logger Ъ;
   O诶 й;

   public void onReload() {
   }

   public String getPluginVersion() {
      return "4.7.1";
   }

   public void sendMessage(UUID var1, String var2) {
      if (var1 == null) {
         this.getLogger().info(var2);
      } else {
         this.getLogger().info("[" + var1 + "] " + var2);
      }
   }

   public Collection getUnsupportedSoftwareClasses() {
      return super.getUnsupportedSoftwareClasses();
   }

   public ViaAPI getApi() {
      return this.й;
   }

   public File getDataFolder() {
      return ViaVersionManager.getInstance().getDataFolder();
   }

   public JsonObject getDump() {
      return ViaVersionManager.getInstance().getCustomBuilderSupplier() == null
         ? new JsonObject()
         : (JsonObject)ViaVersionManager.getInstance().getCustomBuilderSupplier().get();
   }

   public хЙ runRepeatingSync(Runnable var1, long var2) {
      return this.runRepeatingAsync(var1, var2);
   }

   public Еу(Logger var1) {
      this.Ъ = var1;
      this.й = new O诶(new File(ViaVersionManager.getInstance().getDataFolder(), "viaversion.yml"));
   }

   public хЙ runSync(Runnable var1) {
      return this.runAsync(var1);
   }

   public boolean hasPlugin(String var1) {
      return false;
   }

   public static List createVersionList() {
      List var0 = new ArrayList<>(ProtocolVersion.getProtocols())
         .stream()
         .filter(var0x -> var0x != ProtocolVersion.unknown && ProtocolVersion.getProtocols().indexOf(var0x) >= 7)
         .collect(Collectors.toList());
      Collections.reverse(var0);
      return var0;
   }

   public Logger getLogger() {
      return this.Ъ;
   }

   public boolean isPluginEnabled() {
      return true;
   }

   public хЙ runRepeatingAsync(Runnable var1, long var2) {
      return new хЙ(Via.getManager().getScheduler().scheduleRepeating(var1, 0L, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public ConfigurationProvider getConfigurationProvider() {
      return this.й;
   }

   public хЙ runSync(Runnable var1, long var2) {
      return new хЙ(Via.getManager().getScheduler().schedule(var1, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public String getPlatformName() {
      return "CatlavanVia";
   }

   public boolean kickPlayer(UUID var1, String var2) {
      return false;
   }

   public boolean isOldClientsAllowed() {
      return true;
   }

   public boolean disconnect(UserConnection var1, String var2) {
      return super.disconnect(var1, var2);
   }

   public String getPlatformVersion() {
      return "${vialoadingbase_version}";
   }

   public хЙ runAsync(Runnable var1) {
      return new хЙ(Via.getManager().getScheduler().execute(var1));
   }

   public ViaCommandSender[] getOnlinePlayers() {
      return new ViaCommandSender[0];
   }

   public boolean isProxy() {
      return true;
   }

   public ViaVersionConfig getConf() {
      return this.й;
   }
}
