package sg;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.datafixers.DataFixer;
import java.net.InetAddress;
import java.net.Proxy;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;

public class 衣I extends ОЮ implements AutoCloseable, Executor, Г9, ЭФ, Чй, х诶 {
   public ч弟 getPlayerList() {
      return (ч弟)super.getPlayerList();
   }

   @Override
   public boolean isBlockProtected(Oм var1, цМ var2, М3 var3) {
      if (var1.getDimensionKey() != Вг.OVERWORLD) {
         return false;
      } else if (this.getPlayerList().getOppedPlayers().isEmpty()) {
         return false;
      } else if (this.getPlayerList().canSendCommands(var3.getGameProfile())) {
         return false;
      } else if (this.getSpawnProtectionSize() <= 0) {
         return false;
      } else {
         цМ var4 = var1.getSpawnPoint();
         int var5 = УХ.abs(var2.getX() - var4.getX());
         int var6 = УХ.abs(var2.getZ() - var4.getZ());
         int var7 = Math.max(var5, var6);
         return var7 <= this.getSpawnProtectionSize();
      }
   }

   public void setGuiEnabled() {
      if (this.serverGui == null) {
         this.serverGui = кЗ.func_219048_a(this);
      }
   }

   @Override
   public boolean isCommandBlockEnabled() {
      return this.getServerProperties().enableCommandBlock;
   }

   @Override
   public String func_230542_k__() {
      return this.anvilConverterForAnvilFile.getSaveName();
   }

   public long getMaxTickTime() {
      return this.getServerProperties().maxTickTime;
   }

   @Override
   public мХ func_244435_a(ГЕ var1) {
      return this.field_244714_r != null ? this.field_244714_r.func_244566_a(var1.getGameProfile()) : null;
   }

   @Override
   public String handleRConCommand(String var1) {
      this.rconConsoleSource.resetLog();
      this.runImmediately(() -> this.getCommandManager().handleCommand(this.rconConsoleSource.getCommandSource(), var1));
      return this.rconConsoleSource.getLogContents();
   }

   @Override
   public void func_230543_p_() {
      this.setDifficultyForAllWorlds(this.getServerProperties().difficulty, true);
   }

   @Override
   public int func_230512_b_(int var1) {
      return this.getServerProperties().field_241081_R_ * var1 / 100;
   }

   @Override
   public boolean func_230541_aj_() {
      return this.getServerProperties().field_241080_Q_;
   }

   @Override
   public int func_241871_k() {
      return this.getServerProperties().rateLimit;
   }

   @Override
   public String getHostname() {
      return this.getServerHostname();
   }

   @Override
   public void setPlayerIdleTimeout(int var1) {
      super.setPlayerIdleTimeout(var1);
      this.settings.func_219033_a(var2 -> (АЕ)var2.playerIdleTimeout.func_244381_a(this.func_244267_aX(), var1));
   }

   @Override
   public boolean isDedicatedServer() {
      return true;
   }

   public String loadResourcePackSHA() {
      АЕ var1 = this.settings.getProperties();
      String var2;
      if (!var1.resourcePackSha1.isEmpty()) {
         var2 = var1.resourcePackSha1;
         if (!Strings.isNullOrEmpty(var1.resourcePackHash)) {
            LOGGER.warn("resource-pack-hash is deprecated and found along side resource-pack-sha1. resource-pack-hash will be ignored.");
         }
      } else if (!Strings.isNullOrEmpty(var1.resourcePackHash)) {
         LOGGER.warn("resource-pack-hash is deprecated. Please use resource-pack-sha1 instead.");
         var2 = var1.resourcePackHash;
      } else {
         var2 = "";
      }

      if (!var2.isEmpty() && !RESOURCE_PACK_SHA1_PATTERN.matcher(var2).matches()) {
         LOGGER.warn("Invalid sha1 for ressource-pack-sha1");
      }

      if (!var1.resourcePack.isEmpty() && var2.isEmpty()) {
         LOGGER.warn("You specified a resource pack without providing a sha1 hash. Pack will be updated on the client only if you change the name of the pack.");
      }

      return var2;
   }

   @Override
   public НЙ addServerInfoToCrashReport(НЙ var1) {
      var1 = super.addServerInfoToCrashReport(var1);
      var1.getCategory().addDetail("Is Modded", () -> this.func_230045_q_().orElse("Unknown (can't tell)"));
      var1.getCategory().addDetail("Type", () -> "Dedicated Server (map_server.txt)");
      return var1;
   }

   @Override
   public boolean allowLoggingRcon() {
      return this.getServerProperties().broadcastRconToOps;
   }

   public void handleConsoleInput(String var1, Эп var2) {
      this.pendingCommandList.add(new эН(var1, var2));
   }

   @Override
   public boolean func_230536_N_() {
      return this.settings.getProperties().spawnMonsters && super.func_230536_N_();
   }

   @Override
   public boolean getAllowNether() {
      return this.getServerProperties().allowNether;
   }

   @Override
   public boolean shareToLAN(ТШ var1, boolean var2, int var3) {
      return false;
   }

   @Override
   public boolean getGuiEnabled() {
      return this.serverGui != null;
   }

   @Override
   public String getMotd() {
      return this.getMOTD();
   }

   @Override
   public void stopServer() {
      super.stopServer();
      诶У.shutdown();
   }

   @Override
   public boolean isServerOwner(GameProfile var1) {
      return false;
   }

   @Override
   public boolean func_230538_V_() {
      return this.settings.getProperties().spawnNPCs && super.func_230538_V_();
   }

   @Override
   public boolean allowLogging() {
      return this.getServerProperties().broadcastConsoleToOps;
   }

   @Override
   public boolean shouldUseNativeTransport() {
      return this.getServerProperties().useNativeTransport;
   }

   public void func_213223_o(boolean var1) {
      this.settings.func_219033_a(var2 -> (АЕ)var2.whitelistEnabled.func_244381_a(this.func_244267_aX(), var1));
   }

   @Override
   public АЕ getServerProperties() {
      return this.settings.getProperties();
   }

   public 衣I(
      Thread var1,
      п1$ф var2,
      Б衣$西 var3,
      9Э var4,
      ЗЦ var5,
      ьа var6,
      9Н var7,
      DataFixer var8,
      MinecraftSessionService var9,
      GameProfileRepository var10,
      цШ var11,
      Хф var12
   ) {
      super(var1, var2, var3, var6, var4, Proxy.NO_PROXY, var8, var5, var9, var10, var11, var12);
      this.pendingCommandList = Collections.synchronizedList(Lists.newArrayList());
      this.settings = var7;
      this.rconConsoleSource = new 5Л(this);
      this.field_244714_r = null;
   }

   @Override
   public boolean isHardcore() {
      return this.getServerProperties().hardcore;
   }

   public void executePendingCommands() {
      while (!this.pendingCommandList.isEmpty()) {
         эН var1 = (эН)this.pendingCommandList.remove(0);
         this.getCommandManager().handleCommand(var1.sender, var1.command);
      }
   }

   public static void ФТ() {
      LOGGER = LogManager.getLogger();
      RESOURCE_PACK_SHA1_PATTERN = Pattern.compile("^[a-fA-F0-9]{40}$");
   }

   @Override
   public void fillSnooper(нO var1) {
      var1.addClientStat("whitelist_enabled", this.getPlayerList().isWhiteListEnabled());
      var1.addClientStat("whitelist_count", this.getPlayerList().getWhitelistedPlayerNames().length);
      super.fillSnooper(var1);
   }

   @Override
   public Optional func_230045_q_() {
      String var1 = this.getServerModName();
      return !"vanilla".equals(var1) ? Optional.of("Definitely; Server brand changed to '" + var1 + "'") : Optional.empty();
   }

   @Override
   public String getPlugins() {
      return "";
   }

   @Override
   public boolean func_230540_aS_() {
      return this.settings.getProperties().field_241078_O_;
   }

   @Override
   public int getOpPermissionLevel() {
      return this.getServerProperties().opPermissionLevel;
   }

   @Override
   public boolean func_230537_U_() {
      return this.getServerProperties().spawnAnimals && super.func_230537_U_();
   }

   protected boolean convertFiles() {
      boolean var1 = false;

      for (int var2 = 0; !var1 && var2 <= 2; var2++) {
         if (var2 > 0) {
            LOGGER.warn("Encountered a problem while converting the user banlist, retrying in a few seconds");
            this.sleepFiveSeconds();
         }

         var1 = ТП.convertUserBanlist(this);
      }

      boolean var7 = false;

      for (int var3 = 0; !var7 && var3 <= 2; var3++) {
         if (var3 > 0) {
            LOGGER.warn("Encountered a problem while converting the ip banlist, retrying in a few seconds");
            this.sleepFiveSeconds();
         }

         var7 = ТП.convertIpBanlist(this);
      }

      boolean var8 = false;

      for (int var4 = 0; !var8 && var4 <= 2; var4++) {
         if (var4 > 0) {
            LOGGER.warn("Encountered a problem while converting the op list, retrying in a few seconds");
            this.sleepFiveSeconds();
         }

         var8 = ТП.convertOplist(this);
      }

      boolean var9 = false;

      for (int var5 = 0; !var9 && var5 <= 2; var5++) {
         if (var5 > 0) {
            LOGGER.warn("Encountered a problem while converting the whitelist, retrying in a few seconds");
            this.sleepFiveSeconds();
         }

         var9 = ТП.convertWhitelist(this);
      }

      boolean var10 = false;

      for (int var6 = 0; !var10 && var6 <= 2; var6++) {
         if (var6 > 0) {
            LOGGER.warn("Encountered a problem while converting the player save files, retrying in a few seconds");
            this.sleepFiveSeconds();
         }

         var10 = ТП.convertSaveFiles(this);
      }

      return var1 || var7 || var8 || var9 || var10;
   }

   @Override
   public int getFunctionLevel() {
      return this.getServerProperties().functionPermissionLevel;
   }

   @Override
   public int getNetworkCompressionThreshold() {
      return this.getServerProperties().networkCompressionThreshold;
   }

   @Override
   public boolean getPublic() {
      return true;
   }

   @Override
   public int getSpawnProtectionSize() {
      return this.getServerProperties().spawnProtection;
   }

   private void sleepFiveSeconds() {
      Thread.sleep(5000L);
   }

   @Override
   public void updateTimeLightAndEntities(BooleanSupplier var1) {
      super.updateTimeLightAndEntities(var1);
      this.executePendingCommands();
   }

   @Override
   public int getPort() {
      return this.getServerPort();
   }

   @Override
   public void systemExitNow() {
      if (this.field_244714_r != null) {
         this.field_244714_r.close();
      }

      if (this.serverGui != null) {
         this.serverGui.func_219050_b();
      }

      if (this.rconThread != null) {
         this.rconThread.func_219591_b();
      }

      if (this.rconQueryThread != null) {
         this.rconQueryThread.func_219591_b();
      }
   }

   @Override
   public int getMaxWorldSize() {
      return this.getServerProperties().maxWorldSize;
   }

   @Override
   public boolean init() {
      вг var1 = new вг(this, "Server console handler");
      var1.setDaemon(true);
      var1.setUncaughtExceptionHandler(new Эц(LOGGER));
      var1.start();
      LOGGER.info("Starting minecraft server version " + Тщ.getVersion().getName());
      if (Runtime.getRuntime().maxMemory() / 1024L / 1024L < 512L) {
         LOGGER.warn("To start the server with more ram, launch it as \"java -Xmx1024M -Xms1024M -jar minecraft_server.jar\"");
      }

      LOGGER.info("Loading properties");
      АЕ var2 = this.settings.getProperties();
      if (this.isSinglePlayer()) {
         this.setHostname("127.0.0.1");
      } else {
         this.setOnlineMode(var2.onlineMode);
         this.setPreventProxyConnections(var2.preventProxyConnections);
         this.setHostname(var2.serverIp);
      }

      this.setAllowPvp(var2.allowPvp);
      this.setAllowFlight(var2.allowFlight);
      this.setResourcePack(var2.resourcePack, this.loadResourcePackSHA());
      this.setMOTD(var2.motd);
      this.setForceGamemode(var2.forceGamemode);
      super.setPlayerIdleTimeout((Integer)var2.playerIdleTimeout.get());
      this.setWhitelistEnabled(var2.enforceWhitelist);
      this.field_240768_i_.setGameType(var2.gamemode);
      LOGGER.info("Default game type: {}", var2.gamemode);
      InetAddress var3 = null;
      if (!this.getServerHostname().isEmpty()) {
         var3 = InetAddress.getByName(this.getServerHostname());
      }

      if (this.getServerPort() < 0) {
         this.setServerPort(var2.serverPort);
      }

      this.func_244801_P();
      LOGGER.info("Starting Minecraft server on {}:{}", this.getServerHostname().isEmpty() ? "*" : this.getServerHostname(), this.getServerPort());
      this.getNetworkSystem().addEndpoint(var3, this.getServerPort());
      if (!this.isServerInOnlineMode()) {
         LOGGER.warn("**** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!");
         LOGGER.warn("The server will make no attempt to authenticate usernames. Beware.");
         LOGGER.warn(
            "While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose."
         );
         LOGGER.warn("To change this, set \"online-mode\" to \"true\" in the server.properties file.");
      }

      if (this.convertFiles()) {
         this.getPlayerProfileCache().save();
      }

      if (!ТП.func_219587_e(this)) {
         return false;
      } else {
         this.setPlayerList(new ч弟(this, this.field_240767_f_, this.playerDataManager));
         long var4 = 诶У.nanoTime();
         this.setBuildLimit(var2.maxBuildHeight);
         дп.setProfileCache(this.getPlayerProfileCache());
         дп.setSessionService(this.getMinecraftSessionService());
         цШ.setOnlineMode(this.isServerInOnlineMode());
         LOGGER.info("Preparing level \"{}\"", this.func_230542_k__());
         this.func_240800_l__();
         long var6 = 诶У.nanoTime() - var4;
         String var8 = String.format(Locale.ROOT, "%.3fs", (double)var6 / 1.0E9);
         LOGGER.info("Done ({})! For help, type \"help\"", var8);
         if (var2.announceAdvancements != null) {
            ((Бя)this.getGameRules().get(вЯ.ANNOUNCE_ADVANCEMENTS)).set(var2.announceAdvancements, this);
         }

         if (var2.enableQuery) {
            LOGGER.info("Starting GS4 status listener");
            this.rconQueryThread = рь.func_242129_a(this);
         }

         if (var2.enableRcon) {
            LOGGER.info("Starting remote control listener");
            this.rconThread = 4弟.func_242130_a(this);
         }

         if (this.getMaxTickTime() > 0L) {
            Thread var9 = new Thread(new 9и(this));
            var9.setUncaughtExceptionHandler(new Йэ(LOGGER));
            var9.setName("Server Watchdog");
            var9.setDaemon(true);
            var9.start();
         }

         оТ.AIR.fillItemGroup(ЬШ.SEARCH, нп.create());
         if (var2.field_241079_P_) {
            Ы8.func_233490_a_(this);
         }

         return true;
      }
   }
}
