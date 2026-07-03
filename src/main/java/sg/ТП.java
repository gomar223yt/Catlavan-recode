package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ТП implements Supplier {
   File OLD_OPS_FILE;
   Logger LOGGER;
   File OLD_IPBAN_FILE;
   File OLD_PLAYERBAN_FILE;
   File OLD_WHITELIST_FILE;

   public static boolean convertOplist(ОЮ var0) {
      Яг var1 = new Яг(l3.FILE_OPS);
      if (OLD_OPS_FILE.exists() && OLD_OPS_FILE.isFile()) {
         if (var1.getSaveFile().exists()) {
            var1.readSavedFile();
         }

         List var2 = Files.readLines(OLD_OPS_FILE, StandardCharsets.UTF_8);
         И必 var3 = new И必(var0, var1);
         lookupNames(var0, var2, var3);
         var1.writeChanges();
         backupConverted(OLD_OPS_FILE);
         return true;
      } else {
         return true;
      }
   }

   public static boolean convertIpBanlist(ОЮ var0) {
      2и var1 = new 2и(l3.FILE_IPBANS);
      if (OLD_IPBAN_FILE.exists() && OLD_IPBAN_FILE.isFile()) {
         if (var1.getSaveFile().exists()) {
            var1.readSavedFile();
         }

         HashMap var2 = Maps.newHashMap();
         readFile(OLD_IPBAN_FILE, var2);

         for (String var4 : var2.keySet()) {
            String[] var5 = (String[])var2.get(var4);
            Date var6 = var5.length > 1 ? parseDate(var5[1], (Date)null) : null;
            String var7 = var5.length > 2 ? var5[2] : null;
            Date var8 = var5.length > 3 ? parseDate(var5[3], (Date)null) : null;
            String var9 = var5.length > 4 ? var5[4] : null;
            var1.addEntry(new Пг(var4, var6, var7, var8, var9));
         }

         var1.writeChanges();
         backupConverted(OLD_IPBAN_FILE);
         return true;
      } else {
         return true;
      }
   }

   private static void lookupNames(ОЮ var0, Collection var1, ProfileLookupCallback var2) {
      String[] var3 = var1.stream().filter(var0x -> !ЕУ.isNullOrEmpty(var0x)).toArray(String[]::new);
      if (var0.isServerInOnlineMode()) {
         var0.getGameProfileRepository().findProfilesByNames(var3, Agent.MINECRAFT, var2);
      } else {
         for (String var7 : var3) {
            UUID var8 = М3.getUUID(new GameProfile((UUID)null, var7));
            GameProfile var9 = new GameProfile(var8, var7);
            var2.onProfileLookupSucceeded(var9);
         }
      }
   }

   private static File func_219585_g(ОЮ var0) {
      return var0.func_240776_a_(и1.PLAYERS).toFile();
   }

   private static boolean func_219589_f(ОЮ var0) {
      File var1 = func_219585_g(var0);
      if (var1.exists() && var1.isDirectory() && (var1.list().length > 0 || !var1.delete())) {
         LOGGER.warn("**** DETECTED OLD PLAYER DIRECTORY IN THE WORLD SAVE");
         LOGGER.warn("**** THIS USUALLY HAPPENS WHEN THE AUTOMATIC CONVERSION FAILED IN SOME WAY");
         LOGGER.warn("** please restart the server and if the problem persists, remove the directory '{}'", var1.getPath());
         return false;
      } else {
         return true;
      }
   }

   public static boolean convertSaveFiles(衣I var0) {
      File var1 = func_219585_g(var0);
      File var2 = new File(var1.getParentFile(), "playerdata");
      File var3 = new File(var1.getParentFile(), "unknownplayers");
      if (var1.exists() && var1.isDirectory()) {
         File[] var4 = var1.listFiles();
         ArrayList var5 = Lists.newArrayList();

         for (File var9 : var4) {
            String var10 = var9.getName();
            if (var10.toLowerCase(Locale.ROOT).endsWith(".dat")) {
               String var11 = var10.substring(0, var10.length() - ".dat".length());
               if (!var11.isEmpty()) {
                  var5.add(var11);
               }
            }
         }

         String[] var12 = var5.toArray(new String[var5.size()]);
         1о var13 = new 1о(var0, var2, var3, var1, var12);
         lookupNames(var0, Lists.newArrayList(var12), var13);
         return true;
      } else {
         return true;
      }
   }

   public static boolean func_219587_e(ОЮ var0) {
      boolean var1 = hasUnconvertableFiles();
      return var1 && func_219589_f(var0);
   }

   private static void backupConverted(File var0) {
      File var1 = new File(var0.getName() + ".converted");
      var0.renameTo(var1);
   }

   public static void ЧД() {
      LOGGER = LogManager.getLogger();
      OLD_IPBAN_FILE = new File("banned-ips.txt");
      OLD_PLAYERBAN_FILE = new File("banned-players.txt");
      OLD_OPS_FILE = new File("ops.txt");
      OLD_WHITELIST_FILE = new File("white-list.txt");
   }

   static List readFile(File var0, Map var1) {
      List var2 = Files.readLines(var0, StandardCharsets.UTF_8);

      for (String var4 : var2) {
         var4 = var4.trim();
         if (!var4.startsWith("#") && var4.length() >= 1) {
            String[] var5 = var4.split("\\|");
            var1.put(var5[0].toLowerCase(Locale.ROOT), var5);
         }
      }

      return var2;
   }

   private static void mkdir(File var0) {
      if (var0.exists()) {
         if (!var0.isDirectory()) {
            throw new щ5("Can't create directory " + var0.getName() + " in world save directory.");
         }
      } else if (!var0.mkdirs()) {
         throw new щ5("Can't create directory " + var0.getName() + " in world save directory.");
      }
   }

   public static boolean convertWhitelist(ОЮ var0) {
      гЮ var1 = new гЮ(l3.FILE_WHITELIST);
      if (OLD_WHITELIST_FILE.exists() && OLD_WHITELIST_FILE.isFile()) {
         if (var1.getSaveFile().exists()) {
            var1.readSavedFile();
         }

         List var2 = Files.readLines(OLD_WHITELIST_FILE, StandardCharsets.UTF_8);
         ЙБ var3 = new ЙБ(var0, var1);
         lookupNames(var0, var2, var3);
         var1.writeChanges();
         backupConverted(OLD_WHITELIST_FILE);
         return true;
      } else {
         return true;
      }
   }

   public static UUID convertMobOwnerIfNeeded(ОЮ var0, String var1) {
      if (!ЕУ.isNullOrEmpty(var1) && var1.length() <= 16) {
         GameProfile var2 = var0.getPlayerProfileCache().getGameProfileForUsername(var1);
         if (var2 != null && var2.getId() != null) {
            return var2.getId();
         } else if (!var0.isSinglePlayer() && var0.isServerInOnlineMode()) {
            ArrayList var3 = Lists.newArrayList();
            95 var4 = new 95(var0, var3);
            lookupNames(var0, Lists.newArrayList(new String[]{var1}), var4);
            return !var3.isEmpty() && ((GameProfile)var3.get(0)).getId() != null ? ((GameProfile)var3.get(0)).getId() : null;
         } else {
            return М3.getUUID(new GameProfile((UUID)null, var1));
         }
      } else {
         return UUID.fromString(var1);
      }
   }

   private static boolean hasUnconvertableFiles() {
      boolean var0 = false;
      if (OLD_PLAYERBAN_FILE.exists() && OLD_PLAYERBAN_FILE.isFile()) {
         var0 = true;
      }

      boolean var1 = false;
      if (OLD_IPBAN_FILE.exists() && OLD_IPBAN_FILE.isFile()) {
         var1 = true;
      }

      boolean var2 = false;
      if (OLD_OPS_FILE.exists() && OLD_OPS_FILE.isFile()) {
         var2 = true;
      }

      boolean var3 = false;
      if (OLD_WHITELIST_FILE.exists() && OLD_WHITELIST_FILE.isFile()) {
         var3 = true;
      }

      if (!var0 && !var1 && !var2 && !var3) {
         return true;
      } else {
         LOGGER.warn("**** FAILED TO START THE SERVER AFTER ACCOUNT CONVERSION!");
         LOGGER.warn("** please remove the following files and restart the server:");
         if (var0) {
            LOGGER.warn("* {}", OLD_PLAYERBAN_FILE.getName());
         }

         if (var1) {
            LOGGER.warn("* {}", OLD_IPBAN_FILE.getName());
         }

         if (var2) {
            LOGGER.warn("* {}", OLD_OPS_FILE.getName());
         }

         if (var3) {
            LOGGER.warn("* {}", OLD_WHITELIST_FILE.getName());
         }

         return false;
      }
   }

   private static Date parseDate(String var0, Date var1) {
      return эП.DATE_FORMAT.parse(var0);
   }

   public static boolean convertUserBanlist(ОЮ var0) {
      яи var1 = new яи(l3.FILE_PLAYERBANS);
      if (OLD_PLAYERBAN_FILE.exists() && OLD_PLAYERBAN_FILE.isFile()) {
         if (var1.getSaveFile().exists()) {
            var1.readSavedFile();
         }

         HashMap var2 = Maps.newHashMap();
         readFile(OLD_PLAYERBAN_FILE, var2);
         1Ч var3 = new 1Ч(var0, var2, var1);
         lookupNames(var0, var2.keySet(), var3);
         var1.writeChanges();
         backupConverted(OLD_PLAYERBAN_FILE);
         return true;
      } else {
         return true;
      }
   }
}
