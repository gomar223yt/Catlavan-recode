package catlavan.util;

import S5iauy.Xe8;
import club.minnced.discord.rpc.DiscordEventHandlers;
import club.minnced.discord.rpc.DiscordRPC;
import club.minnced.discord.rpc.DiscordRichPresence;

public class DiscordRpcManager implements Runnable {
   static DiscordRPC discordRpc;
   static DiscordRichPresence presence;
   static long updateIntervalMs = 2000L;
   static String appId = "1493972833661878354";
   static String versionPrefix = "gena7";
   String defaultVersion;
   static long timestampDivisor = 1000L;
   static String largeImageKey = "https://imgbob.net/ib/Nl8MBS8lGWn2qwx_1776873007.gif";
   static String defaultState = "Build » Recode (1.16.5)";

   public static void shutdown() {
      discordRpc.Discord_Shutdown();
      discordRpc.Discord_ClearPresence();
   }

   public static void setState(String var0) {
      presence.state = Xe8.ЕЫ<"makeConcatWithConstants">(var0);
   }

   public static void setLargeImageText(String var0) {
      presence.largeImageText = var0;
   }

   public static void startPresenceThread() {
      DiscordEventHandlers var0 = new DiscordEventHandlers();
      discordRpc.Discord_Initialize(appId, var0, true, null);
      String var1 = ClientInitializer.getUserId();
      String var2 = ClientInitializer.getUsername();
      if (var2.startsWith(versionPrefix)) {
         var2 = defaultVersion;
      }

      presence.startTimestamp = System.currentTimeMillis() / timestampDivisor;
      presence.largeImageKey = largeImageKey;
      presence.largeImageText = var2;
      presence.details = Xe8.ЕИ<"makeConcatWithConstants">(var1);
      presence.state = defaultState;
      new Thread(() -> {
         while (true) {
            discordRpc.Discord_UpdatePresence(presence);
            Thread.sleep(updateIntervalMs);
         }
      }).start();
   }

   public static void createInstances() {
      presence = new DiscordRichPresence();
      discordRpc = DiscordRPC.INSTANCE;
   }

   static {
      юхВ = "UID » \u0001";
      юх弟 = "Build: \u0001";
   }
}
