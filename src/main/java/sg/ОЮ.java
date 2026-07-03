package sg;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.datafixers.DataFixer;
import de.maxhenkel.voicechat.events.ServerLifecycleEvents;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.longs.LongIterator;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.net.Proxy;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.imageio.ImageIO;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.ОЮ.西;

public abstract class ОЮ extends 诶В implements AutoCloseable, Executor, Г9, ЭФ, Чй {
   static Logger LOGGER;
   long serverTime;
   Map worlds;
   9Э resourcePacks;
   boolean isDemo;
   诶Л customBossEvents;
   KeyPair serverKeyPair;
   l3 playerList;
   Б衣$西 anvilConverterForAnvilFile;
   boolean isRunningScheduledTasks;
   int tickCounter;
   File USER_CACHE_FILE;
   ап DEMO_WORLD_SETTINGS;
   String serverId;
   Executor backgroundExecutor;
   Thread serverThread;
   п1$ф field_240767_f_;
   ЗЦ resourceManager;
   М playerDataManager;
   boolean onlineMode;
   long[] tickTimeArray;
   ьа field_240768_i_;
   int buildLimit;
   нO snooper = new нO("server", this, 诶У.milliTime());
   List tickables = Lists.newArrayList();
   вх timeTracker = new вх(诶У.nanoTimeSupplier, this::getTickCounter);
   Эъ profiler = 衣ь.INSTANCE;
   _Я statusResponse = new _Я();
   Random random = new Random();
   int serverPort = -1;
   boolean serverRunning;
   String resourcePackUrl;
   String resourcePackHash;
   lп scoreboard;
   КА frameTimer;
   Proxy serverProxy;
   MinecraftSessionService sessionService;
   GameProfileRepository profileRepo;
   цШ profileCache;
   ъЩ networkSystem;
   Хф chunkStatusListenerFactory;
   DataFixer dataFixer;
   эБ functionManager;
   ЗД field_240765_ak_;
   boolean allowFlight;
   boolean pvpEnabled;
   int maxPlayerIdleMinutes;
   String hostname;
   String serverOwner;
   boolean worldIconSet;
   boolean serverStopped;
   boolean startProfiling;
   long nanoTimeSinceStatusRefresh;
   boolean isGamemodeForced;
   boolean serverIsRunning;
   String motd;
   long timeOfLastWarning;
   long runTasksUntil;
   boolean whitelistEnabled;
   float tickTime;
   ые field_229733_al_;
   boolean preventProxyConnections;

   private void loadInitialChunks(цЭ var1) {
      Oм var2 = this.func_241755_D_();
      LOGGER.info("Preparing start region for dimension {}", var2.getDimensionKey().getLocation());
      цМ var3 = var2.getSpawnPoint();
      var1.start(new ъС(var3));
      л必 var4 = var2.getChunkProvider();
      var4.getLightManager().func_215598_a(500);
      this.serverTime = 诶У.milliTime();
      var4.registerTicket(бв.START, new ъС(var3), 11, фг.INSTANCE);

      while (var4.getLoadedChunksCount() != 441) {
         this.serverTime = 诶У.milliTime() + 10L;
         this.runScheduledTasks();
      }

      this.serverTime = 诶У.milliTime() + 10L;
      this.runScheduledTasks();

      for (Oм var6 : this.worlds.values()) {
         1 var7 = (1)var6.getSavedData().get(1::new, "chunks");
         if (var7 != null) {
            LongIterator var8 = var7.getChunks().iterator();

            while (var8.hasNext()) {
               long var9 = var8.nextLong();
               ъС var11 = new ъС(var9);
               var6.getChunkProvider().forceChunk(var11, true);
            }
         }
      }

      this.serverTime = 诶У.milliTime() + 10L;
      this.runScheduledTasks();
      var1.stop();
      var4.getLightManager().func_215598_a(5);
      this.func_240794_aZ_();
   }

   public Set func_240770_D_() {
      return this.worlds.keySet();
   }

   public abstract boolean shouldUseNativeTransport();

   public boolean func_230541_aj_() {
      return true;
   }

   public void setDemo(boolean var1) {
      this.isDemo = var1;
   }

   public 诶Л getCustomBossEvents() {
      return this.customBossEvents;
   }

   public int getPermissionLevel(GameProfile var1) {
      if (this.getPlayerList().canSendCommands(var1)) {
         ф3 var2 = (ф3)this.getPlayerList().getOppedPlayers().getEntry(var1);
         if (var2 != null) {
            return var2.getPermissionLevel();
         } else if (this.isServerOwner(var1)) {
            return 4;
         } else if (this.isSinglePlayer()) {
            return this.getPlayerList().commandsAllowedForAll() ? 4 : 0;
         } else {
            return this.getOpPermissionLevel();
         }
      } else {
         return 0;
      }
   }

   protected void func_244801_P() {
      LOGGER.info("Generating keypair");
      this.serverKeyPair = ФД.generateKeyPair();
   }

   protected void func_230543_p_() {
   }

   public void setPlayerList(l3 var1) {
      this.playerList = var1;
   }

   public File getWorldIconFile() {
      return this.anvilConverterForAnvilFile.getIconFile();
   }

   @Override
   public boolean driveOne() {
      boolean var1 = this.driveOneInternal();
      this.isRunningScheduledTasks = var1;
      return var1;
   }

   @Override
   public boolean shouldReceiveErrors() {
      return true;
   }

   public long getServerTime() {
      return this.serverTime;
   }

   protected Мл wrapTask(Runnable var1) {
      return new Мл(this.tickCounter, var1);
   }

   @Override
   public void sendMessage(щЖ var1, UUID var2) {
      LOGGER.info(var1.getString());
   }

   public static void эй() {
      LOGGER = LogManager.getLogger();
      USER_CACHE_FILE = new File("usercache.json");
      DEMO_WORLD_SETTINGS = new ап("Demo World", ТШ.SURVIVAL, false, яl.NORMAL, false, new вЯ(), мц.VANILLA_CODEC);
   }

   public НЙ addServerInfoToCrashReport(НЙ var1) {
      if (this.playerList != null) {
         var1.getCategory()
            .addDetail(
               "Player Count", () -> this.playerList.getCurrentPlayerCount() + " / " + this.playerList.getMaxPlayers() + "; " + this.playerList.getPlayers()
            );
      }

      var1.getCategory().addDetail("Data Packs", () -> {
         StringBuilder var1x = new StringBuilder();

         for (эд var3 : this.resourcePacks.getEnabledPacks()) {
            if (var1x.length() > 0) {
               var1x.append(", ");
            }

            var1x.append(var3.getName());
            if (!var3.getCompatibility().isCompatible()) {
               var1x.append(" (incompatible)");
            }
         }

         return var1x.toString();
      });
      if (this.serverId != null) {
         var1.getCategory().addDetail("Server Id", () -> this.serverId);
      }

      return var1;
   }

   private void func_240778_a_(ьа var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 00: aload 1
      // 01: getstatic sg/яl.PEACEFUL Lsg/яl;
      // 04: invokeinterface sg/ьа.setDifficulty (Lsg/яl;)V 2
      // 09: aload 1
      // 0a: bipush 1
      // 0b: invokeinterface sg/ьа.setDifficultyLocked (Z)V 2
      // 10: aload 1
      // 11: invokeinterface sg/ьа.getServerWorldInfo ()Lsg/5р; 1
      // 16: astore 2
      // 17: aload 2
      // 18: bipush 0
      // 19: invokeinterface sg/5р.setRaining (Z)V 2
      // 1e: aload 2
      // 1f: bipush 0
      // 20: invokeinterface sg/5р.setThundering (Z)V 2
      // 25: aload 2
      // 26: ldc_w 1000000000
      // 29: invokeinterface sg/5р.setClearWeatherTime (I)V 2
      // 2e: aload 2
      // 2f: ldc2_w 6000
      // 32: invokeinterface sg/5р.setDayTime (J)V 3
      // 37: aload 2
      // 38: getstatic sg/ТШ.SPECTATOR Lsg/ТШ;
      // 3b: invokeinterface sg/5р.setGameType (Lsg/ТШ;)V 2
      // 40: return
   }

   private void func_240794_aZ_() {
      for (Oм var2 : this.getWorlds()) {
         var2.setAllowedSpawnTypes(this.func_230536_N_(), this.func_230537_U_());
      }
   }

   public boolean isThreadAlive() {
      return !this.serverThread.isAlive();
   }

   public п1 func_244267_aX() {
      return this.field_240767_f_;
   }

   public ца func_244266_aF() {
      return this.resourceManager.func_244358_d();
   }

   public 3В getAdvancementManager() {
      return this.resourceManager.getAdvancementManager();
   }

   @Override
   public void fillSnooper(нO var1) {
      var1.addClientStat("whitelist_enabled", false);
      var1.addClientStat("whitelist_count", 0);
      if (this.playerList != null) {
         var1.addClientStat("players_current", this.getCurrentPlayerCount());
         var1.addClientStat("players_max", this.getMaxPlayers());
         var1.addClientStat("players_seen", this.playerDataManager.getSeenPlayerUUIDs().length);
      }

      var1.addClientStat("uses_auth", this.onlineMode);
      var1.addClientStat("gui_state", this.getGuiEnabled() ? "enabled" : "disabled");
      var1.addClientStat("run_time", (诶У.milliTime() - var1.getMinecraftStartTimeMillis()) / 60L * 1000L);
      var1.addClientStat("avg_tick_ms", (int)(УХ.average(this.tickTimeArray) * 1.0E-6));
      int var2 = 0;

      for (Oм var4 : this.getWorlds()) {
         if (var4 != null) {
            var1.addClientStat("world[" + var2 + "][dimension]", var4.getDimensionKey().getLocation());
            var1.addClientStat("world[" + var2 + "][mode]", this.field_240768_i_.getGameType());
            var1.addClientStat("world[" + var2 + "][difficulty]", var4.getDifficulty());
            var1.addClientStat("world[" + var2 + "][hardcore]", this.field_240768_i_.isHardcore());
            var1.addClientStat("world[" + var2 + "][height]", this.buildLimit);
            var1.addClientStat("world[" + var2 + "][chunks_loaded]", var4.getChunkProvider().getLoadedChunkCount());
            var2++;
         }
      }

      var1.addClientStat("worlds", var2);
   }

   public ОЮ(
      Thread var1,
      п1$ф var2,
      Б衣$西 var3,
      ьа var4,
      9Э var5,
      Proxy var6,
      DataFixer var7,
      ЗЦ var8,
      MinecraftSessionService var9,
      GameProfileRepository var10,
      цШ var11,
      Хф var12
   ) {
      super("Server");
      this.worlds = Maps.newLinkedHashMap();
      this.serverRunning = true;
      this.tickTimeArray = new long[100];
      this.resourcePackUrl = "";
      this.resourcePackHash = "";
      this.serverTime = 诶У.milliTime();
      this.scoreboard = new lп(this);
      this.customBossEvents = new 诶Л();
      this.frameTimer = new КА();
      this.field_240767_f_ = var2;
      this.field_240768_i_ = var4;
      this.serverProxy = var6;
      this.resourcePacks = var5;
      this.resourceManager = var8;
      this.sessionService = var9;
      this.profileRepo = var10;
      this.profileCache = var11;
      this.networkSystem = new ъЩ(this);
      this.chunkStatusListenerFactory = var12;
      this.anvilConverterForAnvilFile = var3;
      this.playerDataManager = var3.getPlayerDataManager();
      this.dataFixer = var7;
      this.functionManager = new эБ(this, var8.getFunctionReloader());
      this.field_240765_ak_ = new ЗД(var8.getResourceManager(), var3, var7);
      this.serverThread = var1;
      this.backgroundExecutor = 诶У.getServerExecutor();
   }

   public _Я getServerStatusResponse() {
      return this.statusResponse;
   }

   protected void updateTimeLightAndEntities(BooleanSupplier var1) {
      this.profiler.startSection("commandFunctions");
      this.getFunctionManager().tick();
      this.profiler.endStartSection("levels");

      for (Oм var3 : this.getWorlds()) {
         this.profiler.startSection(() -> var3 + " " + var3.getDimensionKey().getLocation());
         if (this.tickCounter % 20 == 0) {
            this.profiler.startSection("timeSync");
            this.playerList
               .func_232642_a_(new нП(var3.getGameTime(), var3.getDayTime(), var3.getGameRules().getBoolean(вЯ.DO_DAYLIGHT_CYCLE)), var3.getDimensionKey());
            this.profiler.endSection();
         }

         this.profiler.startSection("tick");
         var3.tick(var1);
         this.profiler.endSection();
         this.profiler.endSection();
      }

      this.profiler.endStartSection("connection");
      this.getNetworkSystem().tick();
      this.profiler.endStartSection("players");
      this.playerList.tick();
      if (Тщ.developmentMode) {
         гШ.field_229570_a_.func_229574_b_();
      }

      this.profiler.endStartSection("server gui refresh");

      for (int var6 = 0; var6 < this.tickables.size(); var6++) {
         ((Runnable)this.tickables.get(var6)).run();
      }

      this.profiler.endSection();
   }

   public void setAllowFlight(boolean var1) {
      this.allowFlight = var1;
   }

   public void setAllowPvp(boolean var1) {
      this.pvpEnabled = var1;
   }

   public void setPlayerIdleTimeout(int var1) {
      this.maxPlayerIdleMinutes = var1;
   }

   public boolean func_230540_aS_() {
      return true;
   }

   public void registerTickable(Runnable var1) {
      this.tickables.add(var1);
   }

   public String getServerHostname() {
      return this.hostname;
   }

   public эБ getFunctionManager() {
      return this.functionManager;
   }

   public boolean isSinglePlayer() {
      return this.serverOwner != null;
   }

   public int getSpawnProtectionSize() {
      return 16;
   }

   public ЗД func_240792_aT_() {
      return this.field_240765_ak_;
   }

   public MinecraftSessionService getMinecraftSessionService() {
      return this.sessionService;
   }

   protected void setServerId(String var1) {
      this.serverId = var1;
   }

   public Эъ getProfiler() {
      return this.profiler;
   }

   public int getMaxPlayers() {
      return this.playerList.getMaxPlayers();
   }

   public void setServerPort(int var1) {
      this.serverPort = var1;
   }

   public static мц func_240772_a_(9Э var0, мц var1, boolean var2) {
      var0.reloadPacksFromFinders();
      if (var2) {
         var0.setEnabledPacks(Collections.singleton("vanilla"));
         return new мц(ImmutableList.of("vanilla"), ImmutableList.of());
      } else {
         LinkedHashSet var3 = Sets.newLinkedHashSet();

         for (String var5 : var1.getEnabled()) {
            if (var0.func_232617_b_(var5)) {
               var3.add(var5);
            } else {
               LOGGER.warn("Missing data pack {}", var5);
            }
         }

         for (эд var8 : var0.getAllPacks()) {
            String var6 = var8.getName();
            if (!var1.getDisabled().contains(var6) && !var3.contains(var6)) {
               LOGGER.info("Found new data pack {}, loading it automatically", var6);
               var3.add(var6);
            }
         }

         if (var3.isEmpty()) {
            LOGGER.info("No datapacks selected, forcing vanilla");
            var3.add("vanilla");
         }

         var0.setEnabledPacks(var3);
         return func_240771_a_(var0);
      }
   }

   public boolean isPVPEnabled() {
      return this.pvpEnabled;
   }

   public String getResourcePackUrl() {
      return this.resourcePackUrl;
   }

   public boolean isWorldIconSet() {
      this.worldIconSet = this.worldIconSet || this.getWorldIconFile().isFile();
      return this.worldIconSet;
   }

   public CompletableFuture func_240780_a_(Collection var1) {
      CompletableFuture var2 = CompletableFuture.<ImmutableList>supplyAsync(
            () -> var1.stream().map(this.resourcePacks::getPackInfo).filter(Objects::nonNull).map(эд::getResourcePack).collect(ImmutableList.toImmutableList()),
            this
         )
         .thenCompose(
            var1x -> ЗЦ.func_240961_a_(
                  var1x, this.isDedicatedServer() ? Ез$西.DEDICATED : Ез$西.INTEGRATED, this.getFunctionLevel(), this.backgroundExecutor, this
               )
         )
         .thenAcceptAsync(var2x -> {
            this.resourceManager.close();
            this.resourceManager = var2x;
            this.resourcePacks.setEnabledPacks(var1);
            this.field_240768_i_.setDatapackCodec(func_240771_a_(this.resourcePacks));
            var2x.updateTags();
            this.getPlayerList().saveAllPlayerData();
            this.getPlayerList().reloadResources();
            this.functionManager.setFunctionReloader(this.resourceManager.getFunctionReloader());
            this.field_240765_ak_.onResourceManagerReload(this.resourceManager.getResourceManager());
         }, this);
      if (this.isOnExecutionThread()) {
         this.driveUntil(var2::isDone);
      }

      return var2;
   }

   public File getFile(String var1) {
      return new File(this.getDataDirectory(), var1);
   }

   public static ОЮ func_240784_a_(Function var0) {
      AtomicReference var1 = new AtomicReference();
      Thread var2 = new Thread(() -> ((ОЮ)var1.get()).func_240802_v_(), "Server thread");
      var2.setUncaughtExceptionHandler((var0x, var1x) -> LOGGER.error(var1x));
      ОЮ var3 = (ОЮ)var0.apply(var2);
      var1.set(var3);
      var2.start();
      return var3;
   }

   private void func_240795_b_(тр var1) {
      if (var1 != null) {
         var1.func_233525_b_();
      }

      this.profiler = this.timeTracker.func_233508_d_();
   }

   public abstract boolean isDedicatedServer();

   public abstract boolean shareToLAN(ТШ var1, boolean var2, int var3);

   public GameProfileRepository getGameProfileRepository() {
      return this.profileRepo;
   }

   public void setDifficultyForAllWorlds(яl var1, boolean var2) {
      if (var2 || !this.field_240768_i_.isDifficultyLocked()) {
         this.field_240768_i_.setDifficulty(this.field_240768_i_.isHardcore() ? яl.HARD : var1);
         this.func_240794_aZ_();
         this.getPlayerList().getPlayers().forEach(this::sendDifficultyToPlayer);
      }
   }

   public String getResourcePackHash() {
      return this.resourcePackHash;
   }

   public boolean isServerStopped() {
      return this.serverStopped;
   }

   private static void func_240786_a_(Oм var0, 5р var1, boolean var2, boolean var3, boolean var4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual sg/Oм.getChunkProvider ()Lsg/л必;
      // 004: invokevirtual sg/л必.getChunkGenerator ()Lsg/Га;
      // 007: astore 5
      // 009: iload 4
      // 00b: ifne 023
      // 00e: aload 1
      // 00f: getstatic sg/цМ.ZERO Lsg/цМ;
      // 012: aload 5
      // 014: invokevirtual sg/Га.getGroundHeight ()I
      // 017: invokevirtual sg/цМ.up (I)Lsg/цМ;
      // 01a: fconst_0
      // 01b: invokeinterface sg/5р.setSpawn (Lsg/цМ;F)V 3
      // 020: goto 1c2
      // 023: iload 3
      // 024: ifeq 037
      // 027: aload 1
      // 028: getstatic sg/цМ.ZERO Lsg/цМ;
      // 02b: invokevirtual sg/цМ.up ()Lsg/цМ;
      // 02e: fconst_0
      // 02f: invokeinterface sg/5р.setSpawn (Lsg/цМ;F)V 3
      // 034: goto 1c2
      // 037: aload 5
      // 039: invokevirtual sg/Га.getBiomeProvider ()Lsg/Чщ;
      // 03c: astore 6
      // 03e: new java/util/Random
      // 041: dup
      // 042: aload 0
      // 043: invokevirtual sg/Oм.getSeed ()J
      // 046: invokespecial java/util/Random.<init> (J)V
      // 049: astore 7
      // 04b: aload 6
      // 04d: bipush 0
      // 04e: aload 0
      // 04f: invokevirtual sg/Oм.getSeaLevel ()I
      // 052: bipush 0
      // 053: sipush 256
      // 056: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, sg/ОЮ.lambda$func_240786_a_$2 (Lsg/1У;)Z, (Lsg/1У;)Z ]
      // 05b: aload 7
      // 05d: invokevirtual sg/Чщ.findBiomePosition (IIIILjava/util/function/Predicate;Ljava/util/Random;)Lsg/цМ;
      // 060: astore 8
      // 062: aload 8
      // 064: ifnonnull 073
      // 067: new sg/ъС
      // 06a: dup
      // 06b: bipush 0
      // 06c: bipush 0
      // 06d: invokespecial sg/ъС.<init> (II)V
      // 070: goto 07c
      // 073: new sg/ъС
      // 076: dup
      // 077: aload 8
      // 079: invokespecial sg/ъС.<init> (Lsg/цМ;)V
      // 07c: astore 9
      // 07e: aload 8
      // 080: ifnonnull 08e
      // 083: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // 086: ldc_w "Unable to find spawn biome"
      // 089: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
      // 08e: bipush 0
      // 08f: istore 10
      // 091: getstatic sg/Еи.VALID_SPAWN Lsg/еъ$ы;
      // 094: invokeinterface sg/еъ$ы.getAllElements ()Ljava/util/List; 1
      // 099: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09e: astore 11
      // 0a0: aload 11
      // 0a2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a7: ifeq 0d1
      // 0aa: aload 11
      // 0ac: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b1: checkcast sg/Лм
      // 0b4: astore 12
      // 0b6: aload 6
      // 0b8: invokevirtual sg/Чщ.getSurfaceBlocks ()Ljava/util/Set;
      // 0bb: aload 12
      // 0bd: invokevirtual sg/Лм.getDefaultState ()Lsg/йщ;
      // 0c0: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0c5: ifeq 0ce
      // 0c8: bipush 1
      // 0c9: istore 10
      // 0cb: goto 0d1
      // 0ce: goto 0a0
      // 0d1: aload 1
      // 0d2: aload 9
      // 0d4: invokevirtual sg/ъС.asBlockPos ()Lsg/цМ;
      // 0d7: bipush 8
      // 0d9: aload 5
      // 0db: invokevirtual sg/Га.getGroundHeight ()I
      // 0de: bipush 8
      // 0e0: invokevirtual sg/цМ.add (III)Lsg/цМ;
      // 0e3: fconst_0
      // 0e4: invokeinterface sg/5р.setSpawn (Lsg/цМ;F)V 3
      // 0e9: bipush 0
      // 0ea: istore 11
      // 0ec: bipush 0
      // 0ed: istore 12
      // 0ef: bipush 0
      // 0f0: istore 13
      // 0f2: bipush -1
      // 0f3: istore 14
      // 0f5: bipush 32
      // 0f7: istore 15
      // 0f9: bipush 0
      // 0fa: istore 16
      // 0fc: iload 16
      // 0fe: sipush 1024
      // 101: if_icmpge 193
      // 104: iload 11
      // 106: bipush -16
      // 108: if_icmple 150
      // 10b: iload 11
      // 10d: bipush 16
      // 10f: if_icmpgt 150
      // 112: iload 12
      // 114: bipush -16
      // 116: if_icmple 150
      // 119: iload 12
      // 11b: bipush 16
      // 11d: if_icmpgt 150
      // 120: aload 0
      // 121: new sg/ъС
      // 124: dup
      // 125: aload 9
      // 127: getfield sg/ъС.x I
      // 12a: iload 11
      // 12c: iadd
      // 12d: aload 9
      // 12f: getfield sg/ъС.z I
      // 132: iload 12
      // 134: iadd
      // 135: invokespecial sg/ъС.<init> (II)V
      // 138: iload 10
      // 13a: invokestatic sg/вl.func_241094_a_ (Lsg/Oм;Lsg/ъС;Z)Lsg/цМ;
      // 13d: astore 17
      // 13f: aload 17
      // 141: ifnull 150
      // 144: aload 1
      // 145: aload 17
      // 147: fconst_0
      // 148: invokeinterface sg/5р.setSpawn (Lsg/цМ;F)V 3
      // 14d: goto 193
      // 150: iload 11
      // 152: iload 12
      // 154: if_icmpeq 172
      // 157: iload 11
      // 159: ifge 164
      // 15c: iload 11
      // 15e: iload 12
      // 160: ineg
      // 161: if_icmpeq 172
      // 164: iload 11
      // 166: ifle 17f
      // 169: iload 11
      // 16b: bipush 1
      // 16c: iload 12
      // 16e: isub
      // 16f: if_icmpne 17f
      // 172: iload 13
      // 174: istore 17
      // 176: iload 14
      // 178: ineg
      // 179: istore 13
      // 17b: iload 17
      // 17d: istore 14
      // 17f: iload 11
      // 181: iload 13
      // 183: iadd
      // 184: istore 11
      // 186: iload 12
      // 188: iload 14
      // 18a: iadd
      // 18b: istore 12
      // 18d: iinc 16 1
      // 190: goto 0fc
      // 193: iload 2
      // 194: ifeq 1c2
      // 197: getstatic sg/西С.BONUS_CHEST Lsg/ьу;
      // 19a: astore 16
      // 19c: aload 16
      // 19e: aload 0
      // 19f: aload 5
      // 1a1: aload 0
      // 1a2: getfield sg/Oм.rand Ljava/util/Random;
      // 1a5: new sg/цМ
      // 1a8: dup
      // 1a9: aload 1
      // 1aa: invokeinterface sg/5р.getSpawnX ()I 1
      // 1af: aload 1
      // 1b0: invokeinterface sg/5р.getSpawnY ()I 1
      // 1b5: aload 1
      // 1b6: invokeinterface sg/5р.getSpawnZ ()I 1
      // 1bb: invokespecial sg/цМ.<init> (III)V
      // 1be: invokevirtual sg/ьу.func_242765_a (Lsg/Яу;Lsg/Га;Ljava/util/Random;Lsg/цМ;)Z
      // 1c1: pop
      // 1c2: return
   }

   public boolean isDemo() {
      return this.isDemo;
   }

   public КА getFrameTimer() {
      return this.frameTimer;
   }

   private void dumpDummyCrashReport(Path var1) {
      НЙ var2 = new НЙ("Server dump", new Exception("dummy"));
      this.addServerInfoToCrashReport(var2);
      BufferedWriter var3 = Files.newBufferedWriter(var1);
      var3.write(var2.getCompleteReport());
      if (var3 != null) {
         var3.close();
      }
   }

   public void setDifficultyLocked(boolean var1) {
      this.field_240768_i_.setDifficultyLocked(var1);
      this.getPlayerList().getPlayers().forEach(this::sendDifficultyToPlayer);
   }

   public boolean func_230538_V_() {
      return true;
   }

   public Ез getCommandManager() {
      return this.resourceManager.getCommandManager();
   }

   public void setGameType(ТШ var1) {
      this.field_240768_i_.setGameType(var1);
   }

   public цШ getPlayerProfileCache() {
      return this.profileCache;
   }

   public void dumpDebugInfo(Path var1) {
      Path var2 = var1.resolve("levels");

      for (Entry var4 : this.worlds.entrySet()) {
         до var5 = ((мд)var4.getKey()).getLocation();
         Path var6 = var2.resolve(var5.getNamespace()).resolve(var5.getPath());
         Files.createDirectories(var6);
         ((Oм)var4.getValue()).writeDebugInfo(var6);
      }

      this.dumpGameRules(var1.resolve("gamerules.txt"));
      this.dumpClasspath(var1.resolve("classpath.txt"));
      this.dumpDummyCrashReport(var1.resolve("example_crash.txt"));
      this.dumpStats(var1.resolve("stats.txt"));
      this.dumpThreads(var1.resolve("threads.txt"));
   }

   public void kickPlayersNotWhitelisted(Эп var1) {
      if (this.isWhitelistEnabled()) {
         l3 var2 = var1.getServer().getPlayerList();
         гЮ var3 = var2.getWhitelistedPlayers();

         for (ГЕ var5 : Lists.newArrayList(var2.getPlayers())) {
            if (!var3.isWhitelisted(var5.getGameProfile())) {
               var5.connection.disconnect(new йа("multiplayer.disconnect.not_whitelisted"));
            }
         }
      }
   }

   private boolean driveOneInternal() {
      if (super.driveOne()) {
         return true;
      } else {
         if (this.isAheadOfTime()) {
            for (Oм var2 : this.getWorlds()) {
               if (var2.getChunkProvider().driveOneTask()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   protected void runScheduledTasks() {
      this.drainTasks();
      this.driveUntil(() -> !this.isAheadOfTime());
   }

   public abstract boolean isCommandBlockEnabled();

   public boolean func_240789_aP_() {
      return this.timeTracker.func_233505_a_();
   }

   private void dumpThreads(Path var1) {
      ThreadMXBean var2 = ManagementFactory.getThreadMXBean();
      ThreadInfo[] var3 = var2.dumpAllThreads(true, true);
      Arrays.sort(var3, Comparator.comparing(ThreadInfo::getThreadName));
      BufferedWriter var4 = Files.newBufferedWriter(var1);

      for (ThreadInfo var8 : var3) {
         var4.write(var8.toString());
         var4.write(10);
      }

      if (var4 != null) {
         var4.close();
      }
   }

   public boolean save(boolean var1, boolean var2, boolean var3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 4
      // 03: aload 0
      // 04: invokevirtual sg/ОЮ.getWorlds ()Ljava/lang/Iterable;
      // 07: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0c: astore 5
      // 0e: aload 5
      // 10: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 15: ifeq 5e
      // 18: aload 5
      // 1a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1f: checkcast sg/Oм
      // 22: astore 6
      // 24: iload 1
      // 25: ifne 3d
      // 28: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // 2b: ldc_w "Saving chunks for level '{}'/{}"
      // 2e: aload 6
      // 30: aload 6
      // 32: invokevirtual sg/Oм.getDimensionKey ()Lsg/мд;
      // 35: invokevirtual sg/мд.getLocation ()Lsg/до;
      // 38: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // 3d: aload 6
      // 3f: aconst_null
      // 40: checkcast sg/гН
      // 43: iload 2
      // 44: aload 6
      // 46: getfield sg/Oм.disableLevelSaving Z
      // 49: ifeq 54
      // 4c: iload 3
      // 4d: ifne 54
      // 50: bipush 1
      // 51: goto 55
      // 54: bipush 0
      // 55: invokevirtual sg/Oм.save (Lsg/гН;ZZ)V
      // 58: bipush 1
      // 59: istore 4
      // 5b: goto 0e
      // 5e: aload 0
      // 5f: invokevirtual sg/ОЮ.func_241755_D_ ()Lsg/Oм;
      // 62: astore 5
      // 64: aload 0
      // 65: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 68: invokeinterface sg/ьа.getServerWorldInfo ()Lsg/5р; 1
      // 6d: astore 6
      // 6f: aload 6
      // 71: aload 5
      // 73: invokevirtual sg/Oм.getWorldBorder ()Lsg/пг;
      // 76: invokevirtual sg/пг.getSerializer ()Lsg/пг$西;
      // 79: invokeinterface sg/5р.setWorldBorderSerializer (Lsg/пг$西;)V 2
      // 7e: aload 0
      // 7f: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 82: aload 0
      // 83: invokevirtual sg/ОЮ.getCustomBossEvents ()Lsg/诶Л;
      // 86: invokevirtual sg/诶Л.write ()Lsg/ЛЛ;
      // 89: invokeinterface sg/ьа.setCustomBossEventData (Lsg/ЛЛ;)V 2
      // 8e: aload 0
      // 8f: getfield sg/ОЮ.anvilConverterForAnvilFile Lsg/Б衣$西;
      // 92: aload 0
      // 93: getfield sg/ОЮ.field_240767_f_ Lsg/п1$ф;
      // 96: aload 0
      // 97: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 9a: aload 0
      // 9b: invokevirtual sg/ОЮ.getPlayerList ()Lsg/l3;
      // 9e: invokevirtual sg/l3.getHostPlayerData ()Lsg/ЛЛ;
      // a1: invokevirtual sg/Б衣$西.saveLevel (Lsg/п1;Lsg/ьа;Lsg/ЛЛ;)V
      // a4: iload 4
      // a6: ireturn
   }

   public boolean func_230537_U_() {
      return true;
   }

   public KeyPair getKeyPair() {
      return this.serverKeyPair;
   }

   public Зl func_229736_aP_() {
      return this.resourceManager.getLootPredicateManager();
   }

   public abstract Optional func_230045_q_();

   public Path func_240776_a_(и1 var1) {
      return this.anvilConverterForAnvilFile.resolveFilePath(var1);
   }

   private void func_240773_a_(тр var1) {
      if (this.startProfiling) {
         this.startProfiling = false;
         this.timeTracker.func_233507_c_();
      }

      this.profiler = тр.func_233523_a_(this.timeTracker.func_233508_d_(), var1);
   }

   public l3 getPlayerList() {
      return this.playerList;
   }

   public final Oм func_241755_D_() {
      return (Oм)this.worlds.get(Вг.OVERWORLD);
   }

   public Oм getWorld(мд var1) {
      return (Oм)this.worlds.get(var1);
   }

   public boolean isFlightAllowed() {
      return this.allowFlight;
   }

   public abstract int func_241871_k();

   public boolean isServerRunning() {
      return this.serverRunning;
   }

   protected abstract boolean init();

   @Override
   public void close() {
      this.stopServer();
   }

   private void dumpGameRules(Path var1) {
      BufferedWriter var2 = Files.newBufferedWriter(var1);
      ArrayList var3 = Lists.newArrayList();
      вЯ var4 = this.getGameRules();
      вЯ.visitAll(new sg.ОЮ.ф(this, var3, var4));

      for (String var6 : var3) {
         var2.write(var6);
      }

      if (var2 != null) {
         var2.close();
      }
   }

   public void refreshStatusNextTick() {
      this.nanoTimeSinceStatusRefresh = 0L;
   }

   public boolean getGuiEnabled() {
      return false;
   }

   private void dumpStats(Path var1) {
      BufferedWriter var2 = Files.newBufferedWriter(var1);
      var2.write(String.format("pending_tasks: %d\n", this.getQueueSize()));
      var2.write(String.format("average_tick_time: %f\n", this.getTickTime()));
      var2.write(String.format("tick_times: %s\n", Arrays.toString(this.tickTimeArray)));
      var2.write(String.format("queue: %s\n", 诶У.getServerExecutor()));
      if (var2 != null) {
         var2.close();
      }
   }

   public static void func_240777_a_(Б衣$西 var0) {
      if (var0.isSaveFormatOutdated()) {
         LOGGER.info("Converting map!");
         var0.convertRegions(new 西());
      }
   }

   public void setResourcePack(String var1, String var2) {
      this.resourcePackUrl = var1;
      this.resourcePackHash = var2;
   }

   public abstract boolean isServerOwner(GameProfile var1);

   public void setBuildLimit(int var1) {
      this.buildLimit = var1;
   }

   public нO getSnooper() {
      return this.snooper;
   }

   public void setOnlineMode(boolean var1) {
      this.onlineMode = var1;
   }

   public boolean getForceGamemode() {
      return this.isGamemodeForced;
   }

   public boolean isBlockProtected(Oм var1, цМ var2, М3 var3) {
      return false;
   }

   public boolean serverIsInRunLoop() {
      return this.serverIsRunning;
   }

   public String getMinecraftVersion() {
      return Тщ.getVersion().getName();
   }

   public boolean getAllowNether() {
      return true;
   }

   public void setServerOwner(String var1) {
      this.serverOwner = var1;
   }

   public int getMaxPlayerIdleMinutes() {
      return this.maxPlayerIdleMinutes;
   }

   public String[] getOnlinePlayerNames() {
      return this.playerList.getOnlinePlayerNames();
   }

   protected void func_240802_v_() {
      if (this.init()) {
         this.serverTime = 诶У.milliTime();
         this.statusResponse.setServerDescription(new аЖ(this.motd));
         this.statusResponse.setVersion(new _Я$И(Тщ.getVersion().getName(), Тщ.getVersion().getProtocolVersion()));
         this.applyServerIconToResponse(this.statusResponse);
         ((Consumer)ServerLifecycleEvents.SERVER_STARTING.getHandler()).accept(this);

         while (this.serverRunning) {
            long var1 = 诶У.milliTime() - this.serverTime;
            if (var1 > 2000L && this.serverTime - this.timeOfLastWarning >= 15000L) {
               long var3 = var1 / 50L;
               LOGGER.warn("Can't keep up! Is the server overloaded? Running {}ms or {} ticks behind", var1, var3);
               this.serverTime += var3 * 50L;
               this.timeOfLastWarning = this.serverTime;
            }

            this.serverTime += 50L;
            тр var10 = тр.func_233524_a_("Server");
            this.func_240773_a_(var10);
            this.profiler.startTick();
            this.profiler.startSection("tick");
            this.tick(this::isAheadOfTime);
            this.profiler.endStartSection("nextTickWait");
            this.isRunningScheduledTasks = true;
            this.runTasksUntil = Math.max(诶У.milliTime() + 50L, this.serverTime);
            this.runScheduledTasks();
            this.profiler.endSection();
            this.profiler.endTick();
            this.func_240795_b_(var10);
            this.serverIsRunning = true;
         }
      } else {
         this.finalTick((НЙ)null);
      }

      ((Consumer)ServerLifecycleEvents.SERVER_STOPPING.getHandler()).accept(this);
      this.serverStopped = true;
      this.stopServer();
      this.systemExitNow();
   }

   protected void setResourcePackFromWorld() {
      File var1 = this.anvilConverterForAnvilFile.resolveFilePath(и1.RESOURCES_ZIP).toFile();
      if (var1.isFile()) {
         String var2 = this.anvilConverterForAnvilFile.getSaveName();
         this.setResourcePack("level://" + URLEncoder.encode(var2, StandardCharsets.UTF_8.toString()) + "/resources.zip", "");
      }
   }

   protected boolean canRun(Мл var1) {
      return var1.getScheduledTime() + 3 < this.tickCounter || this.isAheadOfTime();
   }

   public DataFixer getDataFixer() {
      return this.dataFixer;
   }

   public Эп getCommandSource() {
      Oм var1 = this.func_241755_D_();
      return new Эп(this, var1 == null ? Ды.ZERO : Ды.copy(var1.getSpawnPoint()), 衣х.ZERO, var1, 4, "Server", new аЖ("Server"), this, (ЪЮ)null);
   }

   public void setWhitelistEnabled(boolean var1) {
      this.whitelistEnabled = var1;
   }

   public int getTickCounter() {
      return this.tickCounter;
   }

   public void setHostname(String var1) {
      this.hostname = var1;
   }

   public Iterable getWorlds() {
      return this.worlds.values();
   }

   public int getServerPort() {
      return this.serverPort;
   }

   public мХ func_244435_a(ГЕ var1) {
      return null;
   }

   protected void finalTick(НЙ var1) {
   }

   public int getBuildLimit() {
      return this.buildLimit;
   }

   public ЮЭ func_240791_aR_() {
      ЮЭ var1 = this.timeTracker.func_233509_e_();
      this.timeTracker.func_233506_b_();
      return var1;
   }

   public int getCurrentPlayerCount() {
      return this.playerList.getCurrentPlayerCount();
   }

   public void initiateShutdown(boolean var1) {
      this.serverRunning = false;
      if (var1) {
         this.serverThread.join();
      }
   }

   public int getMaxWorldSize() {
      return 29999984;
   }

   public abstract boolean getPublic();

   private void dumpClasspath(Path var1) {
      BufferedWriter var2 = Files.newBufferedWriter(var1);
      String var3 = System.getProperty("java.class.path");
      String var4 = System.getProperty("path.separator");

      for (String var6 : Splitter.on(var4).split(var3)) {
         var2.write(var6);
         var2.write("\n");
      }

      if (var2 != null) {
         var2.close();
      }
   }

   public фП getRecipeManager() {
      return this.resourceManager.getRecipeManager();
   }

   protected void stopServer() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 00: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // 03: ldc_w "Stopping server"
      // 06: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
      // 0b: aload 0
      // 0c: invokevirtual sg/ОЮ.getNetworkSystem ()Lsg/ъЩ;
      // 0f: ifnull 19
      // 12: aload 0
      // 13: invokevirtual sg/ОЮ.getNetworkSystem ()Lsg/ъЩ;
      // 16: invokevirtual sg/ъЩ.terminateEndpoints ()V
      // 19: aload 0
      // 1a: getfield sg/ОЮ.playerList Lsg/l3;
      // 1d: ifnull 39
      // 20: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // 23: ldc_w "Saving players"
      // 26: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
      // 2b: aload 0
      // 2c: getfield sg/ОЮ.playerList Lsg/l3;
      // 2f: invokevirtual sg/l3.saveAllPlayerData ()V
      // 32: aload 0
      // 33: getfield sg/ОЮ.playerList Lsg/l3;
      // 36: invokevirtual sg/l3.removeAllPlayers ()V
      // 39: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // 3c: ldc_w "Saving worlds"
      // 3f: invokeinterface org/apache/logging/log4j/Logger.info (Ljava/lang/String;)V 2
      // 44: aload 0
      // 45: invokevirtual sg/ОЮ.getWorlds ()Ljava/lang/Iterable;
      // 48: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 4d: astore 1
      // 4e: aload 1
      // 4f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 54: ifeq 6d
      // 57: aload 1
      // 58: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5d: checkcast sg/Oм
      // 60: astore 2
      // 61: aload 2
      // 62: ifnull 6a
      // 65: aload 2
      // 66: bipush 0
      // 67: putfield sg/Oм.disableLevelSaving Z
      // 6a: goto 4e
      // 6d: aload 0
      // 6e: bipush 0
      // 6f: bipush 1
      // 70: bipush 0
      // 71: invokevirtual sg/ОЮ.save (ZZZ)Z
      // 74: pop
      // 75: aload 0
      // 76: invokevirtual sg/ОЮ.getWorlds ()Ljava/lang/Iterable;
      // 79: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 7e: astore 1
      // 7f: aload 1
      // 80: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 85: ifeq ad
      // 88: aload 1
      // 89: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8e: checkcast sg/Oм
      // 91: astore 2
      // 92: aload 2
      // 93: ifnull aa
      // 96: aload 2
      // 97: invokevirtual sg/Oм.close ()V
      // 9a: goto aa
      // 9d: astore 3
      // 9e: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // a1: ldc_w "Exception closing the level"
      // a4: aload 3
      // a5: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // aa: goto 7f
      // ad: aload 0
      // ae: getfield sg/ОЮ.snooper Lsg/нO;
      // b1: invokevirtual sg/нO.isSnooperRunning ()Z
      // b4: ifeq be
      // b7: aload 0
      // b8: getfield sg/ОЮ.snooper Lsg/нO;
      // bb: invokevirtual sg/нO.stop ()V
      // be: aload 0
      // bf: getfield sg/ОЮ.resourceManager Lsg/ЗЦ;
      // c2: invokevirtual sg/ЗЦ.close ()V
      // c5: aload 0
      // c6: getfield sg/ОЮ.anvilConverterForAnvilFile Lsg/Б衣$西;
      // c9: invokevirtual sg/Б衣$西.close ()V
      // cc: goto e3
      // cf: astore 1
      // d0: getstatic sg/ОЮ.LOGGER Lorg/apache/logging/log4j/Logger;
      // d3: ldc_w "Failed to unlock level {}"
      // d6: aload 0
      // d7: getfield sg/ОЮ.anvilConverterForAnvilFile Lsg/Б衣$西;
      // da: invokevirtual sg/Б衣$西.getSaveName ()Ljava/lang/String;
      // dd: aload 1
      // de: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // e3: return
   }

   public String getMOTD() {
      return this.motd;
   }

   public File getDataDirectory() {
      return new File(".");
   }

   public abstract int getOpPermissionLevel();

   public 9Э getResourcePacks() {
      return this.resourcePacks;
   }

   public boolean isServerInOnlineMode() {
      return this.onlineMode;
   }

   public вЯ getGameRules() {
      return this.func_241755_D_().getGameRules();
   }

   public void func_240790_aQ_() {
      this.startProfiling = true;
   }

   public float getTickTime() {
      return this.tickTime;
   }

   public ТШ getGameType() {
      return this.field_240768_i_.getGameType();
   }

   @Override
   public boolean shouldReceiveFeedback() {
      return true;
   }

   protected void func_240787_a_(цЭ var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 004: invokeinterface sg/ьа.getServerWorldInfo ()Lsg/5р; 1
      // 009: astore 2
      // 00a: aload 0
      // 00b: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 00e: invokeinterface sg/ьа.getDimensionGeneratorSettings ()Lsg/И2; 1
      // 013: astore 3
      // 014: aload 3
      // 015: invokevirtual sg/И2.func_236227_h_ ()Z
      // 018: istore 4
      // 01a: aload 3
      // 01b: invokevirtual sg/И2.getSeed ()J
      // 01e: lstore 5
      // 020: lload 5
      // 022: invokestatic sg/ют.getHashedSeed (J)J
      // 025: lstore 7
      // 027: new sg/чЮ
      // 02a: dup
      // 02b: invokespecial sg/чЮ.<init> ()V
      // 02e: new sg/Шк
      // 031: dup
      // 032: invokespecial sg/Шк.<init> ()V
      // 035: new sg/АД
      // 038: dup
      // 039: invokespecial sg/АД.<init> ()V
      // 03c: new sg/ОЯ
      // 03f: dup
      // 040: invokespecial sg/ОЯ.<init> ()V
      // 043: new sg/чп
      // 046: dup
      // 047: aload 2
      // 048: invokespecial sg/чп.<init> (Lsg/5р;)V
      // 04b: invokestatic com/google/common/collect/ImmutableList.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;
      // 04e: astore 9
      // 050: aload 3
      // 051: invokevirtual sg/И2.func_236224_e_ ()Lsg/弟Ш;
      // 054: astore 10
      // 056: aload 10
      // 058: getstatic sg/ф1.OVERWORLD Lsg/мд;
      // 05b: invokevirtual sg/弟Ш.getValueForKey (Lsg/мд;)Ljava/lang/Object;
      // 05e: checkcast sg/ф1
      // 061: astore 11
      // 063: aload 11
      // 065: ifnonnull 0a0
      // 068: aload 0
      // 069: getfield sg/ОЮ.field_240767_f_ Lsg/п1$ф;
      // 06c: invokevirtual sg/п1$ф.func_230520_a_ ()Lsg/2У;
      // 06f: getstatic sg/ИУ.OVERWORLD Lsg/мд;
      // 072: invokevirtual sg/2У.getOrThrow (Lsg/мд;)Ljava/lang/Object;
      // 075: checkcast sg/ИУ
      // 078: astore 13
      // 07a: aload 0
      // 07b: getfield sg/ОЮ.field_240767_f_ Lsg/п1$ф;
      // 07e: getstatic sg/2У.BIOME_KEY Lsg/мд;
      // 081: invokevirtual sg/п1$ф.getRegistry (Lsg/мд;)Lsg/ДХ;
      // 084: aload 0
      // 085: getfield sg/ОЮ.field_240767_f_ Lsg/п1$ф;
      // 088: getstatic sg/2У.NOISE_SETTINGS_KEY Lsg/мд;
      // 08b: invokevirtual sg/п1$ф.getRegistry (Lsg/мд;)Lsg/ДХ;
      // 08e: new java/util/Random
      // 091: dup
      // 092: invokespecial java/util/Random.<init> ()V
      // 095: invokevirtual java/util/Random.nextLong ()J
      // 098: invokestatic sg/И2.func_242750_a (Lsg/2У;Lsg/2У;J)Lsg/Оя;
      // 09b: astore 12
      // 09d: goto 0ae
      // 0a0: aload 11
      // 0a2: invokevirtual sg/ф1.getDimensionType ()Lsg/ИУ;
      // 0a5: astore 13
      // 0a7: aload 11
      // 0a9: invokevirtual sg/ф1.getChunkGenerator ()Lsg/Га;
      // 0ac: astore 12
      // 0ae: new sg/Oм
      // 0b1: dup
      // 0b2: aload 0
      // 0b3: aload 0
      // 0b4: getfield sg/ОЮ.backgroundExecutor Ljava/util/concurrent/Executor;
      // 0b7: aload 0
      // 0b8: getfield sg/ОЮ.anvilConverterForAnvilFile Lsg/Б衣$西;
      // 0bb: aload 2
      // 0bc: getstatic sg/Вг.OVERWORLD Lsg/мд;
      // 0bf: aload 13
      // 0c1: aload 1
      // 0c2: aload 12
      // 0c4: iload 4
      // 0c6: lload 7
      // 0c8: aload 9
      // 0ca: bipush 1
      // 0cb: invokespecial sg/Oм.<init> (Lsg/ОЮ;Ljava/util/concurrent/Executor;Lsg/Б衣$西;Lsg/5р;Lsg/мд;Lsg/ИУ;Lsg/цЭ;Lsg/Га;ZJLjava/util/List;Z)V
      // 0ce: astore 14
      // 0d0: aload 0
      // 0d1: getfield sg/ОЮ.worlds Ljava/util/Map;
      // 0d4: getstatic sg/Вг.OVERWORLD Lsg/мд;
      // 0d7: aload 14
      // 0d9: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0de: pop
      // 0df: aload 14
      // 0e1: invokevirtual sg/Oм.getSavedData ()Lsg/Еш;
      // 0e4: astore 15
      // 0e6: aload 0
      // 0e7: aload 15
      // 0e9: invokevirtual sg/ОЮ.func_213204_a (Lsg/Еш;)V
      // 0ec: aload 0
      // 0ed: new sg/ые
      // 0f0: dup
      // 0f1: aload 15
      // 0f3: invokespecial sg/ые.<init> (Lsg/Еш;)V
      // 0f6: putfield sg/ОЮ.field_229733_al_ Lsg/ые;
      // 0f9: aload 14
      // 0fb: invokevirtual sg/Oм.getWorldBorder ()Lsg/пг;
      // 0fe: astore 16
      // 100: aload 16
      // 102: aload 2
      // 103: invokeinterface sg/5р.getWorldBorderSerializer ()Lsg/пг$西; 1
      // 108: invokevirtual sg/пг.deserialize (Lsg/пг$西;)V
      // 10b: aload 2
      // 10c: invokeinterface sg/5р.isInitialized ()Z 1
      // 111: ifne 162
      // 114: aload 14
      // 116: aload 2
      // 117: aload 3
      // 118: invokevirtual sg/И2.hasBonusChest ()Z
      // 11b: iload 4
      // 11d: bipush 1
      // 11e: invokestatic sg/ОЮ.func_240786_a_ (Lsg/Oм;Lsg/5р;ZZZ)V
      // 121: aload 2
      // 122: bipush 1
      // 123: invokeinterface sg/5р.setInitialized (Z)V 2
      // 128: iload 4
      // 12a: ifeq 135
      // 12d: aload 0
      // 12e: aload 0
      // 12f: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 132: invokevirtual sg/ОЮ.func_240778_a_ (Lsg/ьа;)V
      // 135: goto 15b
      // 138: astore 17
      // 13a: aload 17
      // 13c: ldc_w "Exception initializing level"
      // 13f: invokestatic sg/НЙ.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lsg/НЙ;
      // 142: astore 18
      // 144: aload 14
      // 146: aload 18
      // 148: invokevirtual sg/Oм.fillCrashReport (Lsg/НЙ;)Lsg/西Ъ;
      // 14b: pop
      // 14c: goto 151
      // 14f: astore 19
      // 151: new sg/衣诶
      // 154: dup
      // 155: aload 18
      // 157: invokespecial sg/衣诶.<init> (Lsg/НЙ;)V
      // 15a: athrow
      // 15b: aload 2
      // 15c: bipush 1
      // 15d: invokeinterface sg/5р.setInitialized (Z)V 2
      // 162: aload 0
      // 163: invokevirtual sg/ОЮ.getPlayerList ()Lsg/l3;
      // 166: aload 14
      // 168: invokevirtual sg/l3.func_212504_a (Lsg/Oм;)V
      // 16b: aload 0
      // 16c: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 16f: invokeinterface sg/ьа.getCustomBossEventData ()Lsg/ЛЛ; 1
      // 174: ifnull 187
      // 177: aload 0
      // 178: invokevirtual sg/ОЮ.getCustomBossEvents ()Lsg/诶Л;
      // 17b: aload 0
      // 17c: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 17f: invokeinterface sg/ьа.getCustomBossEventData ()Lsg/ЛЛ; 1
      // 184: invokevirtual sg/诶Л.read (Lsg/ЛЛ;)V
      // 187: aload 10
      // 189: invokevirtual sg/弟Ш.getEntries ()Ljava/util/Set;
      // 18c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 191: astore 17
      // 193: aload 17
      // 195: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 19a: ifeq 23b
      // 19d: aload 17
      // 19f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a4: checkcast java/util/Map$Entry
      // 1a7: astore 18
      // 1a9: aload 18
      // 1ab: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1b0: checkcast sg/мд
      // 1b3: astore 19
      // 1b5: aload 19
      // 1b7: getstatic sg/ф1.OVERWORLD Lsg/мд;
      // 1ba: if_acmpeq 238
      // 1bd: getstatic sg/2У.WORLD_KEY Lsg/мд;
      // 1c0: aload 19
      // 1c2: invokevirtual sg/мд.getLocation ()Lsg/до;
      // 1c5: invokestatic sg/мд.getOrCreateKey (Lsg/мд;Lsg/до;)Lsg/мд;
      // 1c8: astore 20
      // 1ca: aload 18
      // 1cc: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1d1: checkcast sg/ф1
      // 1d4: invokevirtual sg/ф1.getDimensionType ()Lsg/ИУ;
      // 1d7: astore 21
      // 1d9: aload 18
      // 1db: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1e0: checkcast sg/ф1
      // 1e3: invokevirtual sg/ф1.getChunkGenerator ()Lsg/Га;
      // 1e6: astore 22
      // 1e8: new sg/8Б
      // 1eb: dup
      // 1ec: aload 0
      // 1ed: getfield sg/ОЮ.field_240768_i_ Lsg/ьа;
      // 1f0: aload 2
      // 1f1: invokespecial sg/8Б.<init> (Lsg/ьа;Lsg/5р;)V
      // 1f4: astore 23
      // 1f6: new sg/Oм
      // 1f9: dup
      // 1fa: aload 0
      // 1fb: aload 0
      // 1fc: getfield sg/ОЮ.backgroundExecutor Ljava/util/concurrent/Executor;
      // 1ff: aload 0
      // 200: getfield sg/ОЮ.anvilConverterForAnvilFile Lsg/Б衣$西;
      // 203: aload 23
      // 205: aload 20
      // 207: aload 21
      // 209: aload 1
      // 20a: aload 22
      // 20c: iload 4
      // 20e: lload 7
      // 210: invokestatic com/google/common/collect/ImmutableList.of ()Lcom/google/common/collect/ImmutableList;
      // 213: bipush 0
      // 214: invokespecial sg/Oм.<init> (Lsg/ОЮ;Ljava/util/concurrent/Executor;Lsg/Б衣$西;Lsg/5р;Lsg/мд;Lsg/ИУ;Lsg/цЭ;Lsg/Га;ZJLjava/util/List;Z)V
      // 217: astore 24
      // 219: aload 16
      // 21b: new sg/З9$西
      // 21e: dup
      // 21f: aload 24
      // 221: invokevirtual sg/Oм.getWorldBorder ()Lsg/пг;
      // 224: invokespecial sg/З9$西.<init> (Lsg/пг;)V
      // 227: invokevirtual sg/пг.addListener (Lsg/З9;)V
      // 22a: aload 0
      // 22b: getfield sg/ОЮ.worlds Ljava/util/Map;
      // 22e: aload 20
      // 230: aload 24
      // 232: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 237: pop
      // 238: goto 193
      // 23b: return
   }

   public void setMOTD(String var1) {
      this.motd = var1;
   }

   public boolean getPreventProxyConnections() {
      return this.preventProxyConnections;
   }

   protected void systemExitNow() {
   }

   private void sendDifficultyToPlayer(ГЕ var1) {
      Д0 var2 = var1.getServerWorld().getWorldInfo();
      var1.connection.sendPacket(new рЙ(var2.getDifficulty(), var2.isDifficultyLocked()));
   }

   public int func_230512_b_(int var1) {
      return var1;
   }

   @Override
   public Thread getExecutionThread() {
      return this.serverThread;
   }

   protected void tick(BooleanSupplier var1) {
      long var2 = 诶У.nanoTime();
      this.tickCounter++;
      this.updateTimeLightAndEntities(var1);
      if (var2 - this.nanoTimeSinceStatusRefresh >= 5000000000L) {
         this.nanoTimeSinceStatusRefresh = var2;
         this.statusResponse.setPlayers(new _Я$Л(this.getMaxPlayers(), this.getCurrentPlayerCount()));
         GameProfile[] var4 = new GameProfile[Math.min(this.getCurrentPlayerCount(), 12)];
         int var5 = УХ.nextInt(this.random, 0, this.getCurrentPlayerCount() - var4.length);

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] = ((ГЕ)this.playerList.getPlayers().get(var5 + var6)).getGameProfile();
         }

         Collections.shuffle(Arrays.asList(var4));
         this.statusResponse.getPlayers().setPlayers(var4);
      }

      if (this.tickCounter % 6000 == 0) {
         LOGGER.debug("Autosave started");
         this.profiler.startSection("save");
         this.playerList.saveAllPlayerData();
         this.save(true, false, false);
         this.profiler.endSection();
         LOGGER.debug("Autosave finished");
      }

      this.profiler.startSection("snooper");
      if (!this.snooper.isSnooperRunning() && this.tickCounter > 100) {
         this.snooper.start();
      }

      if (this.tickCounter % 6000 == 0) {
         this.snooper.addMemoryStatsToSnooper();
      }

      this.profiler.endSection();
      this.profiler.startSection("tallying");
      long var8 = this.tickTimeArray[this.tickCounter % 100] = 诶У.nanoTime() - var2;
      this.tickTime = this.tickTime * 0.8F + (float)var8 / 1000000.0F * 0.19999999F;
      long var9 = 诶У.nanoTime();
      this.frameTimer.addFrame(var9 - var2);
      this.profiler.endSection();
   }

   protected void run(Мл var1) {
      this.getProfiler().func_230035_c_("runTask");
      super.run(var1);
   }

   public void setForceGamemode(boolean var1) {
      this.isGamemodeForced = var1;
   }

   private boolean isAheadOfTime() {
      return this.isTaskRunning() || 诶У.milliTime() < (this.isRunningScheduledTasks ? this.runTasksUntil : this.serverTime);
   }

   private static мц func_240771_a_(9Э var0) {
      Collection var1 = var0.func_232621_d_();
      ImmutableList var2 = ImmutableList.copyOf(var1);
      List var3 = var0.func_232616_b_().stream().filter(var1x -> !var1.contains(var1x)).collect(ImmutableList.toImmutableList());
      return new мц(var2, var3);
   }

   public abstract int getFunctionLevel();

   public abstract boolean allowLoggingRcon();

   @Override
   public boolean shouldDeferTasks() {
      return super.shouldDeferTasks() && !this.isServerStopped();
   }

   public boolean isWhitelistEnabled() {
      return this.whitelistEnabled;
   }

   public String getServerModName() {
      return "vanilla";
   }

   public int getNetworkCompressionThreshold() {
      return 256;
   }

   protected void func_240800_l__() {
      this.setResourcePackFromWorld();
      this.field_240768_i_.addServerBranding(this.getServerModName(), this.func_230045_q_().isPresent());
      цЭ var1 = this.chunkStatusListenerFactory.create(11);
      this.func_240787_a_(var1);
      this.func_230543_p_();
      this.loadInitialChunks(var1);
   }

   public ъЩ getNetworkSystem() {
      return this.networkSystem;
   }

   private void applyServerIconToResponse(_Я var1) {
      File var2 = this.getFile("server-icon.png");
      if (!var2.exists()) {
         var2 = this.anvilConverterForAnvilFile.getIconFile();
      }

      if (var2.isFile()) {
         ByteBuf var3 = Unpooled.buffer();
         BufferedImage var4 = ImageIO.read(var2);
         Validate.validState(var4.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
         Validate.validState(var4.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
         ImageIO.write(var4, "PNG", new ByteBufOutputStream(var3));
         ByteBuffer var5 = Base64.getEncoder().encode(var3.nioBuffer());
         var1.setFavicon("data:image/png;base64," + StandardCharsets.UTF_8.decode(var5));
         var3.release();
      }
   }

   private void func_213204_a(Еш var1) {
      诶Б var2 = (诶Б)var1.getOrCreate(诶Б::new, "scoreboard");
      var2.setScoreboard(this.getScoreboard());
      this.getScoreboard().addDirtyRunnable(new Рк(var2));
   }

   public lп getScoreboard() {
      return this.scoreboard;
   }

   public ые func_229735_aN_() {
      if (this.field_229733_al_ == null) {
         throw new NullPointerException("Called before server init");
      } else {
         return this.field_229733_al_;
      }
   }

   public boolean isHardcore() {
      return this.field_240768_i_.isHardcore();
   }

   public int getSpawnRadius(Oм var1) {
      return var1 != null ? var1.getGameRules().getInt(вЯ.SPAWN_RADIUS) : 10;
   }

   public String getServerOwner() {
      return this.serverOwner;
   }

   public Эк getLootTableManager() {
      return this.resourceManager.getLootTableManager();
   }

   public ьа func_240793_aU_() {
      return this.field_240768_i_;
   }

   protected boolean func_230536_N_() {
      return this.field_240768_i_.getDifficulty() != яl.PEACEFUL;
   }

   public void setPreventProxyConnections(boolean var1) {
      this.preventProxyConnections = var1;
   }
}
