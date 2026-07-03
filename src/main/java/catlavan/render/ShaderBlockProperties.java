package catlavan.render;

import catlavan.config.PropertyValueParser;
import catlavan.lib.optifine.Config;
import catlavan.util.BlockFilter;
import catlavan.util.NullResourceProvider;
import catlavan.util.OptiFineForgeCompat;
import catlavan.util.Reflector;
import catlavan.util.ResourcePackAccessor;
import catlavan.util.StringUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import sg.2У;
import sg.63;
import sg.Лм;
import sg.СС;
import sg.ЩФ;
import sg.ЪН;
import sg.до;
import sg.йщ;
import sg.ки;
import sg.西ж;
import sg.诶Ч;
import sg.诶ы;

public class ShaderBlockProperties implements Constable, Comparable {
   static boolean useLegacyAliases = false;
   static СС[][] blockMappings;
   static 诶ы layerMappings;
   List legacyAliasList;
   boolean pendingLoad;

   private static void method5332(List var0) {
      String[] var1 = OptiFineForgeCompat.getForgeModIds();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         до var4 = new до(var3, "shaders/block.properties");
         InputStream var5 = Config.openResourceStream(var4);
         parseBlockProperties(var5, var4.toString(), var0);
      }
   }

   public static int getRenderLayer(йщ var0) {
      if (useLegacyAliases) {
         Лм var1 = var0.getBlock();
         if (var1 instanceof 63) {
            return 1;
         } else {
            ЪН var2 = var0.getRenderType();
            return var2 != ЪН.ENTITYBLOCK_ANIMATED && var2 != ЪН.MODEL ? var2.ordinal() : var2.ordinal() + 1;
         }
      } else {
         return var0.getRenderType().ordinal();
      }
   }

   public static int getBlockShaderId(йщ var0) {
      int var1 = var0.getBlockId();
      int var2 = var0.getMetadata();
      СС var3 = method1909(var1, var2);
      return var3 != null ? var3.кЫ() : -1;
   }

   public static СС method1909(int var0, int var1) {
      if (blockMappings == null) {
         return null;
      } else if (var0 >= 0 && var0 < blockMappings.length) {
         СС[] var2 = blockMappings[var0];
         if (var2 == null) {
            return null;
         } else {
            for (int var3 = 0; var3 < var2.length; var3++) {
               СС var4 = var2[var3];
               if (var4.O(var0, var1)) {
                  return var4;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private static void parseBlockProperties(InputStream var0, String var1, List var2) {
      if (var0 != null) {
         var0 = 诶Ч.ь(var0, var1, true);
         诶ы var3 = new 诶ы();
         var3.load(var0);
         var0.close();
         Config.log("[Shaders] Parsing block mappings: " + var1);
         PropertyValueParser var4 = new PropertyValueParser("Shaders");

         for (String var6 : var3.keySet()) {
            String var7 = var3.getProperty(var6);
            if (var6.startsWith("layer.")) {
               if (layerMappings == null) {
                  layerMappings = new 诶ы();
               }

               layerMappings.put(var6, var7);
            } else {
               String var8 = "block.";
               if (!var6.startsWith(var8)) {
                  Config.warn("[Shaders] Invalid block ID: " + var6);
               } else {
                  String var9 = StringUtil.removePrefix(var6, var8);
                  int var10 = Config.parseInt(var9, -1);
                  if (var10 < 0) {
                     Config.warn("[Shaders] Invalid block ID: " + var6);
                  } else {
                     BlockFilter[] var11 = var4.parseBlockEntries(var7);
                     if (var11 != null && var11.length >= 1) {
                        СС var12 = new СС(var10, var11);
                        method2522(var2, var12);
                     } else {
                        Config.warn("[Shaders] Invalid block ID mapping: " + var6 + "=" + var7);
                     }
                  }
               }
            }
         }
      }
   }

   private static List getLegacyAliasList() {
      String var0 = "flattening_ids.txt";
      Config.log("Using legacy block aliases: " + var0);
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      int var3 = 0;
      InputStream var4 = Config.getResourceStream("/" + var0);
      if (var4 == null) {
         return var1;
      } else {
         String[] var5 = Config.readStreamLines(var4);

         for (int var6 = 0; var6 < var5.length; var6++) {
            int var7 = var6 + 1;
            String var8 = var5[var6];
            if (var8.trim().length() > 0) {
               var2.add(var8);
               if (!var8.startsWith("#")) {
                  if (var8.startsWith("alias")) {
                     String[] var9 = Config.tokenize(var8, " ");
                     String var10 = var9[1];
                     String var11 = var9[2];
                     String var12 = "{Name:'" + var11 + "'";
                     List var13 = var2.stream().filter(var1x -> var1x.startsWith(var12)).collect(Collectors.toList());
                     if (var13.size() <= 0) {
                        Config.warn("Block not processed: " + var8);
                     } else {
                        for (String var15 : var13) {
                           String var16 = "{Name:'" + var10 + "'";
                           String var17 = var15.replace(var12, var16);
                           var2.add(var17);
                           method5566(var17, var7, var1);
                           var3++;
                        }
                     }
                  } else {
                     method5566(var8, var7, var1);
                     var3++;
                  }
               }
            }
         }

         Config.log("Legacy block aliases: " + var3);
         return var1;
      }
   }

   public static int getBlockMetadata(йщ var0) {
      if (!useLegacyAliases) {
         return 0;
      } else {
         int var1 = var0.getBlockId();
         int var2 = var0.getMetadata();
         СС var3 = method1909(var1, var2);
         return var3 != null ? var3.нЯ() : 0;
      }
   }

   public static boolean isLegacyAliases() {
      return useLegacyAliases;
   }

   private static BlockFilter method2140(Лм var0, int var1, Map var2) {
      ArrayList var3 = new ArrayList();
      Set var4 = var2.keySet();

      for (йщ var6 : ки.1(var0)) {
         boolean var7 = true;

         for (ЩФ var9 : var4) {
            if (!var6.hasProperty(var9)) {
               var7 = false;
               break;
            }

            Comparable var10 = (Comparable)var2.get(var9);
            Comparable var11 = var6.get(var9);
            if (!var10.equals(var11)) {
               var7 = false;
               break;
            }
         }

         if (var7) {
            var3.add(var6);
         }
      }

      LinkedHashSet var12 = new LinkedHashSet();

      for (йщ var15 : var3) {
         var12.add(var15.getMetadata());
      }

      Integer[] var14 = var12.toArray(new Integer[var12.size()]);
      int[] var16 = Config.integerArrayToIntArray(var14);
      return new BlockFilter(var1, var16);
   }

   public static void reset() {
      blockMappings = (СС[][])null;
      useLegacyAliases = false;
      layerMappings = null;
   }

   private static List getOrLoadAliasList() {
      if (legacyAliasList == null) {
         legacyAliasList = getLegacyAliasList();
      }

      return legacyAliasList;
   }

   public static СС[] method5398(int var0) {
      if (blockMappings == null) {
         return null;
      } else {
         return var0 >= 0 && var0 < blockMappings.length ? blockMappings[var0] : null;
      }
   }

   private static void method5566(String var0, int var1, List var2) {
      String[] var3 = Config.tokenize(var0, " ");
      if (var3.length != 4) {
         Config.warn("Invalid flattening line: " + var0);
      } else {
         String var4 = var3[0];
         String var5 = var3[1];
         int var6 = Config.parseInt(var3[2], Integer.MIN_VALUE);
         int var7 = Config.parseInt(var3[3], Integer.MIN_VALUE);
         if (var6 >= 0 && var7 >= 0) {
            JsonParser var8 = new JsonParser();
            JsonObject var9 = var8.parse(var4).getAsJsonObject();
            String var10 = var9.get("Name").getAsString();
            до var11 = new до(var10);
            Лм var12 = ки.1(var11);
            if (var12 == null) {
               Config.warn("Invalid block name (" + var1 + "): " + var10);
               return;
            }

            йщ var13 = var12.getDefaultState();
            Collection var14 = var13.getProperties();
            LinkedHashMap var15 = new LinkedHashMap();
            JsonObject var16 = (JsonObject)var9.get("Properties");
            if (var16 != null) {
               for (Entry var18 : var16.entrySet()) {
                  String var19 = (String)var18.getKey();
                  String var20 = ((JsonElement)var18.getValue()).getAsString();
                  ЩФ var21 = CtmProperties.findByName(var19, var14);
                  if (var21 == null) {
                     Config.warn("Invalid property (" + var1 + "): " + var19);
                  } else {
                     Comparable var22 = PropertyValueParser.parsePropertyValue(var21, var20);
                     if (var22 == null) {
                        Config.warn("Invalid property value (" + var1 + "): " + var20);
                     } else {
                        var15.put(var21, var22);
                     }
                  }
               }
            }

            int var23 = var13.getBlockId();

            while (var2.size() <= var23) {
               var2.add((List)null);
            }

            Object var24 = (List)var2.get(var23);
            if (var24 == null) {
               var24 = new ArrayList(ки.3(var12));
               var2.set(var23, var24);
            }

            BlockFilter var25 = method2140(var13.getBlock(), var13.getBlockId(), var15);
            method8498((List)var24, var6, var7, var25);
         } else {
            Config.warn("Invalid blockID or metadata (" + var1 + "): " + var6 + ":" + var7);
         }
      }
   }

   public static void resetAll() {
      blockMappings = (СС[][])null;
      useLegacyAliases = false;
      layerMappings = null;
   }

   public static 诶ы method3199() {
      return layerMappings;
   }

   public static void reloadIfPending() {
      if (pendingLoad) {
         pendingLoad = false;
         loadBlockMappings(ShadersRender.getCurrentShaderPack());
      }
   }

   private static void method2522(List var0, СС var1) {
      int[] var2 = var1.т();

      for (int var3 = 0; var3 < var2.length; var3++) {
         int var4 = var2[var3];

         while (var4 >= var0.size()) {
            var0.add((List)null);
         }

         Object var5 = (List)var0.get(var4);
         if (var5 == null) {
            var5 = new ArrayList();
            var0.set(var4, var5);
         }

         СС var6 = new СС(var1.кЫ(), var1.Ч(var4));
         var5.add(var6);
      }
   }

   private static СС[][] method8923(List var0) {
      СС[][] var1 = new СС[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            var1[var2] = var3.toArray(new СС[var3.size()]);
         }
      }

      return var1;
   }

   private static void method8498(List var0, int var1, int var2, BlockFilter var3) {
      for (СС var5 : var0) {
         if (var5.кЫ() == var1 && var5.нЯ() == var2) {
            BlockFilter[] var6 = var5.к();

            for (int var7 = 0; var7 < var6.length; var7++) {
               BlockFilter var8 = var6[var7];
               if (var8.getBlockId() == var3.getBlockId()) {
                  var8.addMetadataValues(var3.getMetadataValues());
                  return;
               }
            }
         }
      }

      СС var9 = new СС(var1, var2, new BlockFilter[]{var3});
      var0.add(var9);
   }

   private static void validateBlockAliases() {
      for (до var1 : 2У.BLOCK.keySet()) {
         Лм var2 = (Лм)2У.BLOCK.getOrDefault(var1);
         int var3 = var2.getDefaultState().getBlockId();
         СС[] var4 = method5398(var3);
         if (var4 == null) {
            Config.warn("Block has no alias: " + var2);
         } else {
            for (йщ var6 : ки.1(var2)) {
               int var7 = var6.getMetadata();
               СС var8 = method1909(var3, var7);
               if (var8 == null) {
                  Config.warn("State has no alias: " + var6);
               }
            }
         }
      }
   }

   public static void loadBlockMappings(ResourcePackAccessor var0) {
      reset();
      if (var0 != null && !(var0 instanceof NullResourceProvider)) {
         if (Reflector.loaderGetActiveModList.3ч() && 西ж.getInstance().getResourceManager() == null) {
            Config.log("[Shaders] Delayed loading of block mappings after resources are loaded");
            pendingLoad = true;
         } else {
            Object var1 = new ArrayList();
            String var2 = "/shaders/block.properties";
            InputStream var3 = var0.openStream(var2);
            if (var3 != null) {
               parseBlockProperties(var3, var2, (List)var1);
            }

            method5332((List)var1);
            if (var1.size() <= 0) {
               var1 = getOrLoadAliasList();
               useLegacyAliases = true;
            }

            blockMappings = method8923((List)var1);
         }
      }
   }
}
