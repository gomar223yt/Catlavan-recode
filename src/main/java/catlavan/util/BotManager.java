package catlavan.util;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.0е;
import sg.Iн;
import sg.МЙ;
import sg.Цс;
import sg.гI;

public class BotManager implements ThreadFactory {
   String masterName;
   static List botList;
   Map nameToPlayerMap;
   static boolean movementEnabled = false;
   long lastMoveTime;
   boolean moveDirection;
   ScheduledExecutorService scheduler;
   Pattern balancePattern;
   String spawnCommand;
   List pendingList;
   List activeList;
   Map pendingPayMap;
   Map balanceMap;
   Map lastCommandTimeMap;
   Set processedSet;
   static boolean autoSpawnEnabled = false;
   long respawnInterval;

   public static void setMasterName(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         masterName = var0;
      }
   }

   public static void addBot(Iн var0) {
      if (var0 != null) {
         botList.add(var0);
         String var1 = getBotName(var0);
         if (var1 != null && !var1.isEmpty()) {
            nameToPlayerMap.put(normalizeName(var1), var0);
         }

         applyPendingData(var0);
      }
   }

   public static void tickMovement() {
      if (movementEnabled) {
         if (!botList.isEmpty()) {
            long var0 = System.currentTimeMillis();
            if (var0 - lastMoveTime >= 180000L) {
               lastMoveTime = var0;

               for (Iн var3 : botList) {
                  if (var3 != null && var3.ы != null && var3.ы.й != null) {
                     if (moveDirection) {
                        var3.ы.й.moveForward = 1.0F;
                     } else {
                        var3.ы.й.moveForward = -1.0F;
                     }

                     scheduler.schedule(() -> var3.ы.й.moveForward = 0.0F, 500L, TimeUnit.MILLISECONDS);
                  }
               }

               moveDirection = !moveDirection;
            }
         }
      }
   }

   private static Long parseBalance(String var0) {
      Matcher var1 = balancePattern.matcher(var0);
      if (!var1.find()) {
         return null;
      } else {
         String var2 = var1.group(1);
         if (var2 == null) {
            return null;
         } else {
            var2 = var2.replaceAll("[^0-9]", "");
            return var2.isEmpty() ? null : Long.parseLong(var2);
         }
      }
   }

   private static String normalizeName(String var0) {
      return var0 == null ? null : var0.trim().toLowerCase(Locale.ROOT);
   }

   public static String getSpawnCommand() {
      return spawnCommand;
   }

   public static void init() {
      botList = new CopyOnWriteArrayList();
      pendingList = new CopyOnWriteArrayList();
      activeList = new CopyOnWriteArrayList();
      movementEnabled = false;
      lastMoveTime = 0L;
      moveDirection = true;
      masterName = "Rick123";
      pendingPayMap = new ConcurrentHashMap();
      balanceMap = new ConcurrentHashMap();
      balancePattern = Pattern.compile("(?:(?:Р±Р°Р»Р°РЅСЃ)|balance)\\s*[:=]?\\s*\\$?\\s*([\\d\\s.,]+)", 66);
      lastCommandTimeMap = new ConcurrentHashMap();
      nameToPlayerMap = new ConcurrentHashMap();
      processedSet = ConcurrentHashMap.newKeySet();
      scheduler = Executors.newScheduledThreadPool(2, new Цс());
      autoSpawnEnabled = false;
      spawnCommand = "/spanw";
      respawnInterval = 180000L;
   }

   public static Iн findBotByName(String var0) {
      String var1 = normalizeName(var0);
      if (var1 != null && !var1.isEmpty()) {
         Iн var2 = (Iн)nameToPlayerMap.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            for (Iн var4 : botList) {
               String var5 = getBotName(var4);
               if (var5 != null && normalizeName(var5).equals(var1)) {
                  nameToPlayerMap.put(var1, var4);
                  return var4;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static void tickAutoSpawn() {
      if (autoSpawnEnabled) {
         long var0 = System.currentTimeMillis();

         for (Iн var3 : botList) {
            if (var3 != null && var3.ы != null && var3.ы.й != null) {
               String var4 = var3.ы.й.гР();
               String var5 = normalizeName(var4);
               Long var6 = (Long)lastCommandTimeMap.get(var5);
               if (var6 == null || var0 - var6 >= respawnInterval) {
                  var3.ы.й.М(spawnCommand);
                  lastCommandTimeMap.put(var5, var0);
               }
            }
         }
      }
   }

   public static void setSpawnCommand(String var0) {
      spawnCommand = var0;
   }

   public static boolean isTrackedPlayer(String var0) {
      return balanceMap.containsKey(normalizeName(var0));
   }

   public static boolean isMovementEnabled() {
      return movementEnabled;
   }

   public static void tickAll() {
      for (Iн var1 : botList) {
         if (var1 != null) {
            var1.Ус();
         }
      }

      tickAutoSpawn();
   }

   private static String getBotName(Iн var0) {
      if (var0 == null) {
         return null;
      } else if (var0.ыТ != null && !var0.ыТ.isEmpty()) {
         return var0.ыТ;
      } else if (var0.я != null && var0.я.getName() != null) {
         return var0.я.getName().getString();
      } else {
         return var0.ы != null && var0.ы.й != null ? var0.ы.й.гР() : null;
      }
   }

   public static int getRespawnIntervalSeconds() {
      return (int)respawnInterval;
   }

   public static void method446(String var0, String var1) {
      String var2 = normalizeName(var0);
      if (var2 != null && !var2.isEmpty()) {
         balanceMap.put(var2, new гI(var0, var1));
      }
   }

   public static void setRespawnInterval(long var0) {
      respawnInterval = var0;
   }

   public static void setMovementEnabled(boolean var0) {
      movementEnabled = var0;
      if (var0) {
         lastMoveTime = System.currentTimeMillis();
         moveDirection = true;
      }
   }

   public static boolean isAutoSpawnEnabled() {
      return autoSpawnEnabled;
   }

   public static void setAutoSpawnEnabled(boolean var0) {
      autoSpawnEnabled = var0;
   }

   public static String getMasterName() {
      return masterName;
   }

   public static boolean checkBalance(Iн var0, String var1) {
      if (var0 != null && var0.ы != null && var0.ы.й != null && var1 != null) {
         String var2 = var0.ы.й.гР();
         гI var3 = (гI)balanceMap.get(normalizeName(var2));
         if (var3 == null) {
            return false;
         } else {
            Long var4 = parseBalance(var1);
            if (var4 == null) {
               return false;
            } else {
               balanceMap.remove(normalizeName(var2));
               if (var4 <= 0L) {
                  return true;
               } else if (var3.Ф6 == null || var3.Ф6.isEmpty()) {
                  return true;
               } else if (var3.Ф6.equalsIgnoreCase(var2)) {
                  return true;
               } else {
                  String var5 = var3.Ф6;
                  long var6 = var4;
                  scheduler.schedule(() -> {
                     if (var0.ы != null && var0.ы.й != null) {
                        var0.ы.й.М("/pay " + var5 + " " + var6);
                     }
                  }, 5000L, TimeUnit.MILLISECONDS);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   public static void applyPendingData(Iн var0) {
      if (var0 != null && var0.я != null) {
         String var1 = var0.я.getName().getString();
         МЙ var2 = (МЙ)pendingPayMap.remove(var1);
         if (var2 != null) {
            var0.3(var2);
         } else {
            var0.3(new 0е());
         }
      }
   }

   static {
      юФ = 0L;
      юк = 0L;
   }
}
