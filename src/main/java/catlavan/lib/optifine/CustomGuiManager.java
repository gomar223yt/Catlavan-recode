package catlavan.lib.optifine;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.function.Supplier;
import sg.Oз;
import sg.ГН;
import sg.Д5;
import sg.ЖЖ;
import sg.Ж诶;
import sg.Й;
import sg.ЛР;
import sg.П西;
import sg.УЧ;
import sg.УЭ;
import sg.Ц6;
import sg.Ц西;
import sg.ЩС;
import sg.ЪЮ;
import sg.Э诶;
import sg.да;
import sg.до;
import sg.м5;
import sg.мн;
import sg.нЮ;
import sg.ср;
import sg.фБ;
import sg.цМ;
import sg.ъУ;
import sg.юп;
import sg.яА;
import sg.яН;
import sg.西ж;
import sg.诶ы;

public class CustomGuiManager implements Supplier {
   static ЖЖ[][] customGuiEntries;
   西ж mc;
   static Ц6 currentCustomGui;
   boolean isChristmasEnabled;

   private static void logError(String var0) {
      Config.warn("[CustomGuis] " + var0);
   }

   public static до getCustomTexture(до var0) {
      if (customGuiEntries == null) {
         return var0;
      } else {
         мн var1 = mc.currentScreen;
         if (!(var1 instanceof фБ)) {
            return var0;
         } else if (!var0.getNamespace().equals("minecraft") || !var0.getPath().startsWith("textures/gui/")) {
            return var0;
         } else if (currentCustomGui == null) {
            return var0;
         } else {
            Э诶 var2 = mc.world;
            if (var2 == null) {
               return var0;
            } else if (var1 instanceof м5) {
               return resolveTextureByBlockPos(ГН.CREATIVE, mc.player.getPosition(), var2, var0, var1);
            } else if (var1 instanceof Д5) {
               return resolveTextureByBlockPos(ГН.INVENTORY, mc.player.getPosition(), var2, var0, var1);
            } else {
               цМ var3 = currentCustomGui.8();
               if (var3 != null) {
                  if (var1 instanceof ср) {
                     return resolveTextureByBlockPos(ГН.ANVIL, var3, var2, var0, var1);
                  }

                  if (var1 instanceof яА) {
                     return resolveTextureByBlockPos(ГН.BEACON, var3, var2, var0, var1);
                  }

                  if (var1 instanceof УЭ) {
                     return resolveTextureByBlockPos(ГН.BREWING_STAND, var3, var2, var0, var1);
                  }

                  if (var1 instanceof яН) {
                     return resolveTextureByBlockPos(ГН.CHEST, var3, var2, var0, var1);
                  }

                  if (var1 instanceof Й) {
                     return resolveTextureByBlockPos(ГН.CRAFTING, var3, var2, var0, var1);
                  }

                  if (var1 instanceof Ц西) {
                     return resolveTextureByBlockPos(ГН.DISPENSER, var3, var2, var0, var1);
                  }

                  if (var1 instanceof УЧ) {
                     return resolveTextureByBlockPos(ГН.ENCHANTMENT, var3, var2, var0, var1);
                  }

                  if (var1 instanceof ъУ) {
                     return resolveTextureByBlockPos(ГН.FURNACE, var3, var2, var0, var1);
                  }

                  if (var1 instanceof Oз) {
                     return resolveTextureByBlockPos(ГН.HOPPER, var3, var2, var0, var1);
                  }

                  if (var1 instanceof П西) {
                     return resolveTextureByBlockPos(ГН.SHULKER_BOX, var3, var2, var0, var1);
                  }
               }

               ЪЮ var4 = currentCustomGui.Л();
               if (var4 != null) {
                  if (var1 instanceof нЮ) {
                     return resolveTextureByEntity(ГН.HORSE, var4, var2, var0);
                  }

                  if (var1 instanceof ЛР) {
                     return resolveTextureByEntity(ГН.VILLAGER, var4, var2, var0);
                  }
               }

               return var0;
            }
         }
      }
   }

   private static ЖЖ[][] buildEntryArray(List var0) {
      if (var0.isEmpty()) {
         return (ЖЖ[][])null;
      } else {
         ЖЖ[][] var1 = new ЖЖ[ГН.values().length][];

         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var0.size() > var2) {
               List var3 = (List)var0.get(var2);
               if (var3 != null) {
                  ЖЖ[] var4 = var3.toArray(new ЖЖ[var3.size()]);
                  var1[var2] = var4;
               }
            }
         }

         return var1;
      }
   }

   public static Ц6 getActiveCustomGui() {
      return currentCustomGui;
   }

   private static void loadResourcePackEntries(Ж诶 var0, List var1) {
      String[] var2 = юп.9(var0, "optifine/gui/container/", ".properties", (String[])null);
      Arrays.sort(var2);

      for (int var3 = 0; var3 < var2.length; var3++) {
         String var4 = var2[var3];
         Config.log("CustomGuis: " + var4);
         до var5 = new до(var4);
         InputStream var6 = var0.getResourceStream(ЩС.CLIENT_RESOURCES, var5);
         if (var6 == null) {
            Config.warn("CustomGuis file not found: " + var4);
         } else {
            诶ы var7 = new 诶ы();
            var7.load(var6);
            var6.close();
            ЖЖ var8 = new ЖЖ(var7, var4);
            if (var8.У(var4)) {
               addEntryToList(var8, var1);
            }
         }
      }
   }

   public static void reload() {
      customGuiEntries = (ЖЖ[][])null;
      if (Config.isCustomGuis()) {
         ArrayList var0 = new ArrayList();
         Ж诶[] var1 = Config.getEnabledResourcePacks();

         for (int var2 = var1.length - 1; var2 >= 0; var2--) {
            Ж诶 var3 = var1[var2];
            loadResourcePackEntries(var3, var0);
         }

         customGuiEntries = buildEntryArray(var0);
      }
   }

   public static void setActiveCustomGui(Ц6 var0) {
      currentCustomGui = var0;
   }

   private static до resolveTextureByBlockPos(ГН var0, цМ var1, да var2, до var3, мн var4) {
      ЖЖ[] var5 = customGuiEntries[var0.ordinal()];
      if (var5 == null) {
         return var3;
      } else {
         for (int var6 = 0; var6 < var5.length; var6++) {
            ЖЖ var7 = var5[var6];
            if (var7.у(var0, var1, var2, var4)) {
               return var7.6(var3);
            }
         }

         return var3;
      }
   }

   private static boolean isChristmasTime() {
      Calendar var0 = Calendar.getInstance();
      return var0.get(2) + 1 == 12 && var0.get(5) >= 24 && var0.get(5) <= 26;
   }

   private static void addEntryToList(ЖЖ var0, List var1) {
      if (var0.у() == null) {
         logError("Invalid container: " + var0.у());
      } else {
         int var2 = var0.у().ordinal();

         while (var1.size() <= var2) {
            var1.add((List)null);
         }

         Object var3 = (List)var1.get(var2);
         if (var3 == null) {
            var3 = new ArrayList();
            var1.set(var2, var3);
         }

         var3.add(var0);
      }
   }

   private static до resolveTextureByEntity(ГН var0, ЪЮ var1, да var2, до var3) {
      ЖЖ[] var4 = customGuiEntries[var0.ordinal()];
      if (var4 == null) {
         return var3;
      } else {
         for (int var5 = 0; var5 < var4.length; var5++) {
            ЖЖ var6 = var4[var5];
            if (var6.у(var0, var1, var2)) {
               return var6.6(var3);
            }
         }

         return var3;
      }
   }

   public static void init() {
      mc = Config.getMc();
      currentCustomGui = null;
      customGuiEntries = (ЖЖ[][])null;
      isChristmasEnabled = isChristmasTime();
   }
}
