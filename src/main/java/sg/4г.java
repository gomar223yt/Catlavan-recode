package sg;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import de.maxhenkel.voicechat.events.PublishServerEvents;
import java.io.File;
import java.net.InetAddress;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 4г extends ОЮ implements AutoCloseable, Executor, Г9, ЭФ, Чй {
   щЦ lanServerPing;
   西ж mc;
   Вг difficultyUpdateWorld;
   цМ difficultyUpdatePos;
   жД difficultyLast;
   UUID playerUuid;
   int serverPort = -1;
   long ticksSaveLast = 0L;
   п1$ф field_240767_f_;
   М playerDataManager;
   boolean isGamePaused;
   static Logger LOGGER;

   @Override
   public void stopServer() {
      super.stopServer();
      if (this.lanServerPing != null) {
         this.lanServerPing.interrupt();
         this.lanServerPing = null;
      }
   }

   @Override
   public File getDataDirectory() {
      return this.mc.gameDir;
   }

   private void onTick(Oм var1) {
      if (!Config.isTimeDay()) {
         this.fixWorldTime(var1);
      }

      if (!Config.isWeather()) {
         this.fixWorldWeather(var1);
      }

      if (this.difficultyUpdateWorld == var1 && this.difficultyUpdatePos != null) {
         this.difficultyLast = var1.getDifficultyForLocation(this.difficultyUpdatePos);
         this.difficultyUpdateWorld = null;
         this.difficultyUpdatePos = null;
      }
   }

   @Override
   public void initiateShutdown(boolean var1) {
      if (!Reflector.minecraftForgeClass.isResolved() || this.isServerRunning()) {
         this.runImmediately(() -> {
            for (ГЕ var2 : Lists.newArrayList(this.getPlayerList().getPlayers())) {
               if (!var2.getUniqueID().equals(this.playerUuid)) {
                  this.getPlayerList().playerLoggedOut(var2);
               }
            }
         });
      }

      super.initiateShutdown(var1);
      if (this.lanServerPing != null) {
         this.lanServerPing.interrupt();
         this.lanServerPing = null;
      }
   }

   @Override
   public boolean allowLogging() {
      return true;
   }

   @Override
   public int getFunctionLevel() {
      return 2;
   }

   public жД getDifficultyAsync(Вг var1, цМ var2) {
      this.difficultyUpdateWorld = var1;
      this.difficultyUpdatePos = var2;
      return this.difficultyLast;
   }

   public _г/* $VF was: 4г*/(
      Thread var1, 西ж var2, п1$ф var3, Б衣$西 var4, 9Э var5, ЗЦ var6, ьа var7, MinecraftSessionService var8, GameProfileRepository var9, цШ var10, Хф var11
   ) {
      super(var1, var3, var4, var7, var5, var2.getProxy(), var2.getDataFixer(), var6, var8, var9, var10, var11);
      this.difficultyUpdateWorld = null;
      this.difficultyUpdatePos = null;
      this.difficultyLast = null;
      this.setServerOwner(var2.getSession().getUsername());
      this.setDemo(var2.isDemo());
      this.setBuildLimit(256);
      this.setPlayerList(new 8м(this, this.field_240767_f_, this.playerDataManager));
      this.mc = var2;
   }

   @Override
   public НЙ addServerInfoToCrashReport(НЙ var1) {
      var1 = super.addServerInfoToCrashReport(var1);
      var1.getCategory().addDetail("Type", "Integrated Server (map_client.txt)");
      var1.getCategory()
         .addDetail("Is Modded", () -> this.func_230045_q_().orElse("Probably not. Jar signature remains and both client + server brands are untouched."));
      return var1;
   }

   @Override
   public int func_230512_b_(int var1) {
      return (int)(this.mc.gameSettings.entityDistanceScaling * (float)var1);
   }

   @Override
   public boolean isCommandBlockEnabled() {
      return true;
   }

   @Override
   public int func_241871_k() {
      return 0;
   }

   @Override
   public int getServerPort() {
      return this.serverPort;
   }

   @Override
   public void tick(BooleanSupplier var1) {
      this.onTick();
      boolean var2 = this.isGamePaused;
      this.isGamePaused = 西ж.getInstance().getConnection() != null && 西ж.getInstance().isGamePaused();
      Эъ var3 = this.getProfiler();
      if (!var2 && this.isGamePaused) {
         var3.startSection("autoSave");
         LOGGER.info("Saving and pausing game...");
         this.getPlayerList().saveAllPlayerData();
         this.save(false, false, false);
         var3.endSection();
      }

      if (!this.isGamePaused) {
         super.tick(var1);
         int var4 = Math.max(2, this.mc.gameSettings.renderDistanceChunks + -1);
         if (var4 != this.getPlayerList().getViewDistance()) {
            LOGGER.info("Changing view distance to {}, from {}", var4, this.getPlayerList().getViewDistance());
            this.getPlayerList().setViewDistance(var4);
         }
      }
   }

   @Override
   public boolean allowLoggingRcon() {
      return true;
   }

   @Override
   public int getOpPermissionLevel() {
      return 2;
   }

   @Override
   public boolean isServerOwner(GameProfile var1) {
      return var1.getName().equalsIgnoreCase(this.getServerOwner());
   }

   @Override
   public boolean func_230540_aS_() {
      return this.mc.gameSettings.syncChunkWrites;
   }

   private void fixWorldTime(Oм var1) {
      if (this.getGameType() == ТШ.CREATIVE) {
         long var2 = var1.getDayTime();
         long var4 = var2 % 24000L;
         if (Config.isTimeNight()) {
            if (var4 <= 1000L) {
               var1.func_241114_a_(var2 - var4 + 1001L);
            }

            if (var4 >= 11000L) {
               var1.func_241114_a_(var2 - var4 + 24001L);
            }
         }

         if (Config.isTimeDefault()) {
            if (var4 <= 14000L) {
               var1.func_241114_a_(var2 - var4 + 14001L);
            }

            if (var4 >= 22000L) {
               var1.func_241114_a_(var2 - var4 + 24000L + 14001L);
            }
         }
      }
   }

   @Override
   public void setGameType(ТШ var1) {
      super.setGameType(var1);
      this.getPlayerList().setGameType(var1);
   }

   @Override
   public boolean shouldUseNativeTransport() {
      return false;
   }

   private void onTick() {
      for (Oм var2 : this.getWorlds()) {
         this.onTick(var2);
      }
   }

   @Override
   public void finalTick(НЙ var1) {
      this.mc.crashed(var1);
   }

   public void setPlayerUuid(UUID var1) {
      this.playerUuid = var1;
   }

   @Override
   public boolean shareToLAN(ТШ var1, boolean var2, int var3) {
      this.getNetworkSystem().addEndpoint((InetAddress)null, var3);
      LOGGER.info("Started serving on {}", var3);
      this.serverPort = var3;
      this.lanServerPing = new щЦ(this.getMOTD(), var3 + "");
      this.lanServerPing.start();
      this.getPlayerList().setGameType(var1);
      this.getPlayerList().setCommandsAllowedForAll(var2);
      int var4 = this.getPermissionLevel(this.mc.player.getGameProfile());
      this.mc.player.setPermissionLevel(var4);

      for (ГЕ var6 : this.getPlayerList().getPlayers()) {
         this.getCommandManager().send(var6);
      }

      ((Consumer)PublishServerEvents.SERVER_PUBLISHED.getHandler()).accept(var3);
      return true;
   }

   @Override
   public void fillSnooper(нO var1) {
      super.fillSnooper(var1);
      var1.addClientStat("snooper_partner", this.mc.getSnooper().getUniqueID());
   }

   @Override
   public boolean getPublic() {
      return this.serverPort > -1;
   }

   @Override
   public boolean save(boolean var1, boolean var2, boolean var3) {
      if (var1) {
         int var4 = this.getTickCounter();
         int var5 = this.mc.gameSettings.ofAutoSaveTicks;
         if ((long)var4 < this.ticksSaveLast + (long)var5) {
            return false;
         }

         this.ticksSaveLast = (long)var4;
      }

      return super.save(var1, var2, var3);
   }

   @Override
   public Optional func_230045_q_() {
      String var1 = ик.getClientModName();
      if (!var1.equals("vanilla")) {
         return Optional.of("Definitely; Client brand changed to '" + var1 + "'");
      } else {
         var1 = this.getServerModName();
         if (!"vanilla".equals(var1)) {
            return Optional.of("Definitely; Server brand changed to '" + var1 + "'");
         } else {
            return 西ж.class.getSigners() == null ? Optional.of("Very likely; Jar signature invalidated") : Optional.empty();
         }
      }
   }

   @Override
   public boolean isDedicatedServer() {
      return false;
   }

   @Override
   public boolean init() {
      LOGGER.info("Starting integrated minecraft server version " + Тщ.getVersion().getName());
      this.setOnlineMode(true);
      this.setAllowPvp(true);
      this.setAllowFlight(true);
      this.func_244801_P();
      if (Reflector.serverLifecycleHooksHandleAboutToStart.3ч() && !Reflector.invokeStaticBoolean(Reflector.serverLifecycleHooksHandleAboutToStart, this)) {
         return false;
      } else {
         this.func_240800_l__();
         this.setMOTD(this.getServerOwner() + " - " + this.func_240793_aU_().getWorldName());
         return Reflector.serverLifecycleHooksHandleStarting.3ч() ? Reflector.invokeStaticBoolean(Reflector.serverLifecycleHooksHandleStarting, this) : true;
      }
   }

   public static void лЪ() {
      LOGGER = LogManager.getLogger();
   }

   private void fixWorldWeather(Oм var1) {
      if (var1.getRainStrength(1.0F) > 0.0F || var1.isThundering()) {
         var1.func_241113_a_(6000, 0, false, false);
      }
   }
}
