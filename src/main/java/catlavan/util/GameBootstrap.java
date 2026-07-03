package catlavan.util;

import catlavan.event.EventBusImpl;
import catlavan.render.RenderSystem;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.properties.PropertyMap.Serializer;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.List;
import java.util.OptionalInt;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.NonOptionArgumentSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg._О;
import sg.Бв;
import sg.ЖП;
import sg.ЗУ;
import sg.КЯ;
import sg.М3;
import sg.НЙ;
import sg.Эц;
import sg.з8;
import sg.йш;
import sg.рю;
import sg.必Ь;
import sg.西$Л;
import sg.西ж;
import sg.诶У;
import sg.西.ф;
import sg.西.西;

public class GameBootstrap {
   static String field_String = "demo";
   static String ARG_DEMO = "disableMultiplayer";
   static String ARG_DISABLE_MULTIPLAYER = "disableChat";
   static String ARG_DISABLE_CHAT = "fullscreen";
   static String ARG_FULLSCREEN = "checkGlErrors";
   static String field_String2;
   static String ARG_CHECK_GL_ERRORS;
   static String field_String3;
   static String ARG_SERVER = ".";
   static String field_String4;
   static String ARG_PORT = "resourcePackDir";
   static String ARG_GAME_DIR = "dataPackDir";
   static String ARG_ASSET_DIR;
   static String field_String5 = "proxyPort";
   static String ARG_RESOURCE_PACK_DIR = "8080";
   static String ARG_DATA_PACK_DIR;
   static String ARG_PROXY_HOST;
   static String ARG_PROXY_PORT;
   static String ARG_PROXY_USER = "kiberultra";
   static String field_String6 = "uuid";
   static String ARG_PROXY_PASS;
   static String ARG_USERNAME;
   static String ARG_UUID;
   static String ARG_ACCESS_TOKEN;
   static String field_String7;
   static String ARG_CLIENT_ID;
   static String ARG_WIDTH;
   static String field_String8 = "{}";
   static String field_String9;
   static String ARG_HEIGHT = "{}";
   static String ARG_FULLSCREEN_WIDTH;
   static String ARG_FULLSCREEN_HEIGHT;
   static String field_String10;
   static String field_String11;
   static String ARG_USER_PROPERTIES = "release";
   static String ARG_PROFILE_PROPERTIES;
   static String ARG_LAUNCH_TARGET;
   static String ARG_RESOURCE_PACK;
   static String DEFAULT_GAME_DIR;
   String DEFAULT_PROXY_PORT;
   static String DEFAULT_PROXY_TYPE = "resourcepacks/";
   static String DEFAULT_ASSETS_SUBDIR = "Client Shutdown Thread";
   static Logger LOGGER;
   static String DEFAULT_RESOURCE_PACKS_SUBDIR = "Render thread";
   String SHUTDOWN_THREAD_NAME;
   String RENDER_THREAD_NAME;
   String GAME_THREAD_NAME;
   String instanceAssetDir;
   String instanceResourcePackDir;
   String instanceAccessibilityPngPath;
   String logPropertyKey;
   String logPropertyValue;

   private static OptionalInt toOptionalInt(Integer var0) {
      return var0 != null ? OptionalInt.of(var0) : OptionalInt.empty();
   }

   public static void fZoq(String[] var0) {
      OptionParser var1 = new OptionParser();
      var1.allowsUnrecognizedOptions();
      var1.accepts(field_String);
      var1.accepts(ARG_DEMO);
      var1.accepts(ARG_DISABLE_MULTIPLAYER);
      var1.accepts(ARG_DISABLE_CHAT);
      var1.accepts(ARG_FULLSCREEN);
      ArgumentAcceptingOptionSpec var2 = var1.accepts(field_String2).withRequiredArg();
      ArgumentAcceptingOptionSpec var3 = var1.accepts(ARG_CHECK_GL_ERRORS).withRequiredArg().ofType(Integer.class).defaultsTo(25565, new Integer[0]);
      ArgumentAcceptingOptionSpec var4 = var1.accepts(field_String3).withRequiredArg().ofType(File.class).defaultsTo(new File(ARG_SERVER), new File[0]);
      ArgumentAcceptingOptionSpec var5 = var1.accepts(field_String4).withRequiredArg().ofType(File.class);
      ArgumentAcceptingOptionSpec var6 = var1.accepts(ARG_PORT).withRequiredArg().ofType(File.class);
      ArgumentAcceptingOptionSpec var7 = var1.accepts(ARG_GAME_DIR).withRequiredArg().ofType(File.class);
      ArgumentAcceptingOptionSpec var8 = var1.accepts(ARG_ASSET_DIR).withRequiredArg();
      ArgumentAcceptingOptionSpec var9 = var1.accepts(field_String5).withRequiredArg().defaultsTo(ARG_RESOURCE_PACK_DIR, new String[0]).ofType(Integer.class);
      ArgumentAcceptingOptionSpec var10 = var1.accepts(ARG_DATA_PACK_DIR).withRequiredArg();
      ArgumentAcceptingOptionSpec var11 = var1.accepts(ARG_PROXY_HOST).withRequiredArg();
      ArgumentAcceptingOptionSpec var12 = var1.accepts(ARG_PROXY_PORT).withRequiredArg().defaultsTo(ARG_PROXY_USER, new String[0]);
      ArgumentAcceptingOptionSpec var13 = var1.accepts(field_String6).withRequiredArg();
      ArgumentAcceptingOptionSpec var14 = var1.accepts(ARG_PROXY_PASS).withRequiredArg().required();
      ArgumentAcceptingOptionSpec var15 = var1.accepts(ARG_USERNAME).withRequiredArg().required();
      ArgumentAcceptingOptionSpec var16 = var1.accepts(ARG_UUID).withRequiredArg().ofType(Integer.class).defaultsTo(854, new Integer[0]);
      ArgumentAcceptingOptionSpec var17 = var1.accepts(ARG_ACCESS_TOKEN).withRequiredArg().ofType(Integer.class).defaultsTo(480, new Integer[0]);
      ArgumentAcceptingOptionSpec var18 = var1.accepts(field_String7).withRequiredArg().ofType(Integer.class);
      ArgumentAcceptingOptionSpec var19 = var1.accepts(ARG_CLIENT_ID).withRequiredArg().ofType(Integer.class);
      ArgumentAcceptingOptionSpec var20 = var1.accepts(ARG_WIDTH).withRequiredArg().defaultsTo(field_String8, new String[0]);
      ArgumentAcceptingOptionSpec var21 = var1.accepts(field_String9).withRequiredArg().defaultsTo(ARG_HEIGHT, new String[0]);
      ArgumentAcceptingOptionSpec var22 = var1.accepts(ARG_FULLSCREEN_WIDTH).withRequiredArg();
      ArgumentAcceptingOptionSpec var23 = var1.accepts(ARG_FULLSCREEN_HEIGHT).withRequiredArg().defaultsTo(field_String10, new String[0]);
      ArgumentAcceptingOptionSpec var24 = var1.accepts(field_String11).withRequiredArg().defaultsTo(ARG_USER_PROPERTIES, new String[0]);
      NonOptionArgumentSpec var25 = var1.nonOptions();
      OptionSet var26 = var1.parse(var0);
      List var27 = var26.valuesOf(var25);
      if (!var27.isEmpty()) {
         System.out.println(var27 + "");
      }

      String var28 = (String)getValue(var26, var8);
      Proxy var29 = Proxy.NO_PROXY;
      if (var28 != null) {
         var29 = new Proxy(Type.SOCKS, new InetSocketAddress(var28, (Integer)getValue(var26, var9)));
      }

      String var30 = (String)getValue(var26, var10);
      String var31 = (String)getValue(var26, var11);
      if (!var29.equals(Proxy.NO_PROXY) && isNotEmpty(var30) && isNotEmpty(var31)) {
         Authenticator.setDefault(new ф(var30, var31));
      }

      int var32 = (Integer)getValue(var26, var16);
      int var33 = (Integer)getValue(var26, var17);
      OptionalInt var34 = toOptionalInt((Integer)getValue(var26, var18));
      OptionalInt var35 = toOptionalInt((Integer)getValue(var26, var19));
      boolean var36 = var26.has(ARG_PROFILE_PROPERTIES);
      boolean var37 = var26.has(ARG_LAUNCH_TARGET);
      boolean var38 = var26.has(ARG_RESOURCE_PACK);
      boolean var39 = var26.has(DEFAULT_GAME_DIR);
      String var40 = (String)getValue(var26, var15);
      Gson var41 = new GsonBuilder().registerTypeAdapter(PropertyMap.class, new Serializer()).create();
      PropertyMap var42 = (PropertyMap)必Ь.fromJson(var41, (String)getValue(var26, var20), PropertyMap.class);
      PropertyMap var43 = (PropertyMap)必Ь.fromJson(var41, (String)getValue(var26, var21), PropertyMap.class);
      String var44 = (String)getValue(var26, var24);
      File var45 = (File)getValue(var26, var4);
      File var46 = var26.has(var5) ? (File)getValue(var26, var5) : new File(var45, DEFAULT_PROXY_PORT);
      File var47 = var26.has(var6) ? (File)getValue(var26, var6) : new File(var45, DEFAULT_PROXY_TYPE);
      String var48 = var26.has(var13) ? (String)var13.value(var26) : М3.getOfflineUUID((String)var12.value(var26)).toString();
      String var49 = var26.has(var22) ? (String)var22.value(var26) : null;
      String var50 = (String)getValue(var26, var2);
      Integer var51 = (Integer)getValue(var26, var3);
      НЙ.crash();
      з8.register();
      з8.checkTranslations();
      诶У.func_240994_l_();
      ЖП var52 = new ЖП((String)var12.value(var26), var48, (String)var14.value(var26), (String)var23.value(var26));
      йш var53 = new йш(
         new _О(var52, var42, var43, var29),
         new Бв(var32, var33, var34, var35, var36),
         new ЗУ(var45, var47, var46, var49),
         new КЯ(var37, var40, var44, var38, var39),
         new рю(var50, var51)
      );
      西$Л var54 = new 西$Л(DEFAULT_ASSETS_SUBDIR);
      var54.setUncaughtExceptionHandler(new Эц(LOGGER));
      Runtime.getRuntime().addShutdownHook(var54);
      new EventBusImpl();
      Thread.currentThread().setName(DEFAULT_RESOURCE_PACKS_SUBDIR);
      RenderSystem.disableAlphaTest();
      RenderSystem.setInitializing();
      西ж var55 = new 西ж(var53);
      RenderSystem.disableLighting();
      西 var56;
      if (var55.isRenderOnThread()) {
         var56 = new 西(instanceAssetDir, var55);
         var56.start();

         while (var55.isRunning()) {
         }
      } else {
         var56 = null;
         RenderSystem.setPolygonOffsetEnabled(false);
         var55.run();
      }

      var55.shutdown();
      if (var56 != null) {
         var56.join();
      }

      var55.shutdownMinecraftApplet();
   }

   private static Object getValue(OptionSet var0, OptionSpec var1) {
      return var0.valueOf(var1);
   }

   private static boolean isNotEmpty(String var0) {
      return var0 != null && !var0.isEmpty();
   }

   public static void init() {
      LOGGER = LogManager.getLogger();
      System.setProperty(logPropertyKey, logPropertyValue);
   }

   static {
      2щ = "Completely ignored arguments: \u0001";
   }
}
