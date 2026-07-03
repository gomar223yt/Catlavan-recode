package catlavan.config;

import catlavan.lib.optifine.Config;
import catlavan.render.CtmProperties;
import catlavan.util.BiomeRegistry;
import catlavan.util.BlockFilter;
import catlavan.util.EnumNameFormatter;
import catlavan.util.ResourceKey;
import catlavan.util.StringSerializer;
import catlavan.util.Stringifier;
import java.lang.constant.Constable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import sg.1Х;
import sg.2У;
import sg.2衣;
import sg.4Ф;
import sg.Аж;
import sg.Гп;
import sg.Лм;
import sg.НO;
import sg.СХ;
import sg.ЩФ;
import sg.Ыъ;
import sg.до;
import sg.жж;
import sg.йщ;
import sg.ки;
import sg.лЗ;
import sg.нш;
import sg.ул;
import sg.ф9;
import sg.弟l;
import sg.衣必;

public class PropertyValueParser implements Constable, Comparable {
   Stringifier nameProvider;
   Stringifier altNameProvider;
   Map blockResourceCache;
   String sectionName = null;
   ResourceKey[] emptyProfessions;
   лЗ[] emptyEnumValues;

   public String getParentPath(String var1) {
      int var2 = var1.lastIndexOf(47);
      return var2 < 0 ? "" : var1.substring(0, var2);
   }

   public static int parseHexLong(String var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         var0 = var0.trim();
         return (int)(Long.parseLong(var0, 16) & -1L);
      }
   }

   public static Comparable parsePropertyValue(ЩФ var0, String var1) {
      Class var2 = var0.getValueClass();
      Comparable var3 = parseValueByClass(var1, var2);
      if (var3 == null) {
         Collection var4 = var0.getAllowedValues();
         var3 = findInCollection(var1, var4);
      }

      return var3;
   }

   public int[] parseItemIds(String var1) {
      var1 = var1.trim();
      TreeSet var2 = new TreeSet();
      String[] var3 = Config.tokenize(var1, " ");

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         до var6 = new до(var5);
         ф9 var7 = ул.Щ(var6);
         if (var7 == null) {
            this.logWarning("Item not found: " + var5);
         } else {
            int var8 = ул.Г(var7);
            if (var8 < 0) {
               this.logWarning("Item has no ID: " + var7 + ", name: " + var5);
            } else {
               var2.add(new Integer(var8));
            }
         }
      }

      Integer[] var10 = var2.toArray(new Integer[var2.size()]);
      return Config.integerArrayToIntArray(var10);
   }

   public Enum parseEnum(String var1, Enum[] var2, String var3) {
      return (Enum)this.findByName(var1, var2, nameProvider, var3);
   }

   public Аж parseChunkRenderType(String var1, Аж var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.toLowerCase().trim();
         Аж[] var3 = Аж.CHUNK_RENDER_TYPES;

         for (int var4 = 0; var4 < var3.length; var4++) {
            Аж var5 = var3[var4];
            if (var1.equals(var5.getName().toLowerCase())) {
               return var5;
            }
         }

         return var2;
      }
   }

   public Boolean parseBooleanBoxed(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.toLowerCase().trim();
         if (var2.equals("true")) {
            return Boolean.TRUE;
         } else if (var2.equals("false")) {
            return Boolean.FALSE;
         } else {
            this.logWarning("Invalid boolean: " + var1);
            return null;
         }
      }
   }

   private ResourceKey parseVillagerProfessionEntry(String var1) {
      String var2 = var1;
      String var3 = null;
      int var4 = var1.lastIndexOf(58);
      if (var4 >= 0) {
         String var5 = var1.substring(0, var4);
         String var6 = var1.substring(var4 + 1);
         if (var6.isEmpty() || var6.matches("[0-9].*")) {
            var2 = var5;
            var3 = var6;
         }
      }

      СХ var7 = this.parseVillagerProfession(var2);
      if (var7 == null) {
         return null;
      } else {
         int[] var8 = this.parseIntIntervals(var3);
         return new ResourceKey(var7, var8);
      }
   }

   public BlockFilter[] parseBlockEntries(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         String[] var3 = Config.tokenize(var1, " ");

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            BlockFilter[] var6 = this.parseBlockStateEntries(var5);
            if (var6 != null) {
               var2.addAll(Arrays.asList(var6));
            }
         }

         return var2.toArray(new BlockFilter[var2.size()]);
      }
   }

   public String getBaseName(String var1) {
      String var2 = var1;
      int var3 = var1.lastIndexOf(47);
      if (var3 >= 0) {
         var2 = var1.substring(var3 + 1);
      }

      int var4 = var2.lastIndexOf(46);
      if (var4 >= 0) {
         var2 = var2.substring(0, var4);
      }

      return var2;
   }

   public лЗ[] parseEnumValues(String var1, String var2, лЗ[] var3) {
      return (лЗ[])this.parseNamedObjectArray(var1, лЗ.values(), altNameProvider, var2, var3);
   }

   public int parseIntDefault(String var1, int var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         int var3 = Config.parseInt(var1, -1);
         if (var3 < 0) {
            this.logWarning("Invalid number: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   public 2衣 parseBiome(String var1) {
      var1 = var1.toLowerCase();
      до var2 = new до(var1);
      2衣 var3 = BiomeRegistry.getEntryForKey(var2);
      if (var3 != null) {
         return var3;
      } else {
         String var4 = var1.replace(" ", "").replace("_", "");
         до var5 = new до(var4);
         if (blockResourceCache == null) {
            blockResourceCache = new HashMap();

            for (до var7 : BiomeRegistry.getAllBiomeKeys()) {
               2衣 var8 = BiomeRegistry.getEntryForKey(var7);
               if (var8 != null) {
                  String var9 = var7.getPath().replace(" ", "").replace("_", "").toLowerCase();
                  до var10 = new до(var7.getNamespace(), var9);
                  blockResourceCache.put(var10, var8);
               }
            }
         }

         var3 = (2衣)blockResourceCache.get(var5);
         return var3 != null ? var3 : null;
      }
   }

   public static Comparable findInCollection(String var0, Collection var1) {
      for (Comparable var3 : (Set)var1) {
         if (comparableToString(var3).equals(var0)) {
            return var3;
         }
      }

      return null;
   }

   public 4Ф parseIntRangeSet(String var1) {
      if (var1 == null) {
         return null;
      } else {
         4Ф var2 = new 4Ф();
         String[] var3 = Config.tokenize(var1, " ,");

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            Гп var6 = this.parseIntRange(var5);
            if (var6 == null) {
               return null;
            }

            var2.5(var6);
         }

         return var2;
      }
   }

   public boolean parseBooleanDefault(String var1, boolean var2) {
      if (var1 == null) {
         return var2;
      } else {
         String var3 = var1.toLowerCase().trim();
         if (var3.equals("true")) {
            return true;
         } else if (var3.equals("false")) {
            return false;
         } else {
            this.logWarning("Invalid boolean: " + var1);
            return var2;
         }
      }
   }

   public boolean hasNamespacePrefix(String[] var1) {
      if (var1.length <= 1) {
         return false;
      } else {
         String var2 = var1[1];
         return var2.length() < 1 ? false : !var2.contains("=");
      }
   }

   public Enum[] parseEnumArray(String var1, Enum[] var2, String var3, Enum[] var4) {
      return (Enum[])this.parseNamedObjectArray(var1, var2, nameProvider, var3, var4);
   }

   public int[] method1034(Лм var1, String[] var2) {
      if (var2.length <= 0) {
         return null;
      } else {
         йщ var3 = var1.getDefaultState();
         Collection var4 = var3.getProperties();
         HashMap var5 = new HashMap();

         for (int var6 = 0; var6 < var2.length; var6++) {
            String var7 = var2[var6];
            if (var7.length() > 0) {
               String[] var8 = Config.tokenize(var7, "=");
               if (var8.length != 2) {
                  this.logWarning("Invalid block property: " + var7);
                  return null;
               }

               String var9 = var8[0];
               String var10 = var8[1];
               ЩФ var11 = CtmProperties.findByName(var9, var4);
               if (var11 == null) {
                  this.logWarning("Property not found: " + var9 + ", block: " + var1);
                  return null;
               }

               Object var12 = (List)var5.get(var9);
               if (var12 == null) {
                  var12 = new ArrayList();
                  var5.put(var11, var12);
               }

               String[] var13 = Config.tokenize(var10, ",");

               for (int var14 = 0; var14 < var13.length; var14++) {
                  String var15 = var13[var14];
                  Comparable var16 = parsePropertyValue(var11, var15);
                  if (var16 == null) {
                     this.logWarning("Property value not found: " + var15 + ", property: " + var9 + ", block: " + var1);
                     return null;
                  }

                  var12.add(var16);
               }
            }
         }

         if (var5.isEmpty()) {
            return null;
         } else {
            ArrayList var17 = new ArrayList();
            int var18 = ки.3(var1);

            for (int var19 = 0; var19 < var18; var19++) {
               йщ var21 = ки.1(var1, var19);
               if (this.blockStateMatchesProperties(var21, var5)) {
                  var17.add(var19);
               }
            }

            if (var17.size() == var18) {
               return null;
            } else {
               int[] var20 = new int[var17.size()];

               for (int var22 = 0; var22 < var20.length; var22++) {
                  var20[var22] = (Integer)var17.get(var22);
               }

               return var20;
            }
         }
      }
   }

   public 衣必 parseNamespacedPair(String var1, String var2) {
      return var1 != null && var2 != null ? new 衣必(var1, var2) : null;
   }

   public void logInfo(String var1) {
      Config.log(this.sectionName + ": " + var1);
   }

   public void logWarning(String var1) {
      Config.warn(this.sectionName + ": " + var1);
   }

   public йщ parseBlockState(String var1, йщ var2) {
      BlockFilter[] var3 = this.parseBlockStateEntries(var1);
      if (var3 == null) {
         return var2;
      } else if (var3.length != 1) {
         return var2;
      } else {
         BlockFilter var4 = var3[0];
         int var5 = var4.getBlockId();
         Лм var6 = (Лм)2У.BLOCK.getByValue(var5);
         return var6.getDefaultState();
      }
   }

   public Object findByName(String var1, Object[] var2, Stringifier var3, String var4) {
      if (var1 == null) {
         return null;
      } else {
         String var5 = var1.toLowerCase().trim();

         for (int var6 = 0; var6 < var2.length; var6++) {
            Object var7 = var2[var6];
            String var8 = var3.toString(var7);
            if (var8 != null && var8.toLowerCase().equals(var5)) {
               return var7;
            }
         }

         this.logWarning("Invalid " + var4 + ": " + var1);
         return null;
      }
   }

   public 弟l parseFacing(String var1) {
      var1 = var1.toLowerCase();
      if (var1.equals("bottom") || var1.equals("down")) {
         return 弟l.DOWN;
      } else if (var1.equals("top") || var1.equals("up")) {
         return 弟l.UP;
      } else if (var1.equals("north")) {
         return 弟l.NORTH;
      } else if (var1.equals("south")) {
         return 弟l.SOUTH;
      } else if (var1.equals("east")) {
         return 弟l.EAST;
      } else if (var1.equals("west")) {
         return 弟l.WEST;
      } else {
         Config.warn("Unknown face: " + var1);
         return null;
      }
   }

   public boolean startsWithDigit(String var1) {
      if (var1 == null) {
         return false;
      } else if (var1.length() < 1) {
         return false;
      } else {
         char var2 = var1.charAt(0);
         return Character.isDigit(var2);
      }
   }

   public boolean blockStateMatchesProperties(йщ var1, Map var2) {
      for (ЩФ var4 : var2.keySet()) {
         List var5 = (List)var2.get(var4);
         Comparable var6 = var1.get(var4);
         if (var6 == null) {
            return false;
         }

         if (!var5.contains(var6)) {
            return false;
         }
      }

      return true;
   }

   public PropertyValueParser(String var1) {
      this.sectionName = var1;
   }

   public static Comparable parseValueByClass(String var0, Class var1) {
      if (var1 == String.class) {
         return var0;
      } else if (var1 == Boolean.class) {
         return Boolean.valueOf(var0);
      } else if (var1 == Float.class) {
         return Float.valueOf(var0);
      } else if (var1 == Double.class) {
         return Double.valueOf(var0);
      } else if (var1 == Integer.class) {
         return Integer.valueOf(var0);
      } else {
         return var1 == Long.class ? Long.valueOf(var0) : null;
      }
   }

   public 2衣[] parseBiomeArray(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         boolean var2 = false;
         if (var1.startsWith("!")) {
            var2 = true;
            var1 = var1.substring(1);
         }

         String[] var3 = Config.tokenize(var1, " ");
         Object var4 = new ArrayList();

         for (int var5 = 0; var5 < var3.length; var5++) {
            String var6 = var3[var5];
            2衣 var7 = this.parseBiome(var6);
            if (var7 == null) {
               this.logWarning("Biome not found: " + var6);
            } else {
               var4.add(var7);
            }
         }

         if (var2) {
            HashSet var9 = new HashSet(BiomeRegistry.getAllBiomeKeys());

            for (2衣 var11 : var4) {
               var9.remove(var11.л());
            }

            var4 = BiomeRegistry.toResourceLocationList(var9);
         }

         return var4.toArray(new 2衣[var4.size()]);
      }
   }

   public static int parseHexRgb(String var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         var0 = var0.trim();
         return Integer.parseInt(var0, 16) & 16777215;
      }
   }

   public int[] method1747(String var1) {
      var1 = var1.trim();
      TreeSet var2 = new TreeSet();
      String[] var3 = Config.tokenize(var1, " ");

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         до var6 = new до(var5);
         1Х var7 = жж.l(var6);
         if (var7 == null) {
            this.logWarning("Entity not found: " + var5);
         } else {
            int var8 = 2У.ENTITY_TYPE.getId(var7);
            if (var8 < 0) {
               this.logWarning("Entity has no ID: " + var7 + ", name: " + var5);
            } else {
               var2.add(new Integer(var8));
            }
         }
      }

      Integer[] var10 = var2.toArray(new Integer[var2.size()]);
      return Config.integerArrayToIntArray(var10);
   }

   public boolean[] parseFaceFlags(String var1, boolean[] var2) {
      if (var1 == null) {
         return var2;
      } else {
         EnumSet var3 = EnumSet.allOf(弟l.class);
         String[] var4 = Config.tokenize(var1, " ,");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            if (var6.equals("sides")) {
               var3.add(弟l.NORTH);
               var3.add(弟l.SOUTH);
               var3.add(弟l.WEST);
               var3.add(弟l.EAST);
            } else if (var6.equals("all")) {
               var3.addAll(Arrays.asList(弟l.VALUES));
            } else {
               弟l var7 = this.parseFacing(var6);
               if (var7 != null) {
                  var3.add(var7);
               }
            }
         }

         boolean[] var8 = new boolean[弟l.VALUES.length];

         for (int var9 = 0; var9 < var8.length; var9++) {
            var8[var9] = var3.contains(弟l.VALUES[var9]);
         }

         return var8;
      }
   }

   public Лм[] parseBlocks(String var1, String var2) {
      String var3 = var1 + ":" + var2;
      до var4 = new до(var3);
      Лм var5 = ки.1(var4);
      if (var5 == null) {
         this.logWarning("Block not found for name: " + var3);
         return null;
      } else {
         return new Лм[]{var5};
      }
   }

   private СХ parseVillagerProfession(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.toLowerCase();
         до var2 = new до(var1);
         Ыъ var3 = 2У.VILLAGER_PROFESSION;
         return !var3.containsKey(var2) ? null : (СХ)var3.getOrDefault(var2);
      }
   }

   public Object[] parseNamedObjectArray(String var1, Object[] var2, Stringifier var3, String var4, Object[] var5) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.toLowerCase().trim();
         String[] var6 = Config.tokenize(var1, " ");
         Object[] var7 = (Object[])Array.newInstance(var2.getClass().getComponentType(), var6.length);

         for (int var8 = 0; var8 < var6.length; var8++) {
            String var9 = var6[var8];
            Object var10 = this.findByName(var9, var2, var3, var4);
            if (var10 == null) {
               return var5;
            }

            var7[var8] = var10;
         }

         return var7;
      }
   }

   public static void resetCaches() {
      emptyProfessions = new ResourceKey[0];
      emptyEnumValues = new лЗ[0];
      blockResourceCache = null;
      nameProvider = new EnumNameFormatter();
      altNameProvider = new StringSerializer();
   }

   public int[] parseIntIntervals(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         String[] var3 = Config.tokenize(var1, " ,");

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            if (var5.contains("-")) {
               String[] var12 = Config.tokenize(var5, "-");
               if (var12.length != 2) {
                  this.logWarning("Invalid interval: " + var5 + ", when parsing: " + var1);
               } else {
                  int var7 = Config.parseInt(var12[0], -1);
                  int var8 = Config.parseInt(var12[1], -1);
                  if (var7 >= 0 && var8 >= 0 && var7 <= var8) {
                     for (int var9 = var7; var9 <= var8; var9++) {
                        var2.add(var9);
                     }
                  } else {
                     this.logWarning("Invalid interval: " + var5 + ", when parsing: " + var1);
                  }
               }
            } else {
               int var6 = Config.parseInt(var5, -1);
               if (var6 < 0) {
                  this.logWarning("Invalid number: " + var5 + ", when parsing: " + var1);
               } else {
                  var2.add(var6);
               }
            }
         }

         int[] var10 = new int[var2.size()];

         for (int var11 = 0; var11 < var10.length; var11++) {
            var10[var11] = (Integer)var2.get(var11);
         }

         return var10;
      }
   }

   private Гп parseIntRange(String var1) {
      if (var1 == null) {
         return null;
      } else if (var1.indexOf(45) >= 0) {
         String[] var5 = Config.tokenize(var1, "-");
         if (var5.length != 2) {
            this.logWarning("Invalid range: " + var1);
            return null;
         } else {
            int var3 = Config.parseInt(var5[0], -1);
            int var4 = Config.parseInt(var5[1], -1);
            if (var3 >= 0 && var4 >= 0) {
               return new Гп(var3, var4);
            } else {
               this.logWarning("Invalid range: " + var1);
               return null;
            }
         }
      } else {
         int var2 = Config.parseInt(var1, -1);
         if (var2 < 0) {
            this.logWarning("Invalid integer: " + var1);
            return null;
         } else {
            return new Гп(var2, var2);
         }
      }
   }

   public BlockFilter[] parseBlockStateEntries(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         if (var1.length() <= 0) {
            return null;
         } else {
            String[] var2 = Config.tokenize(var1, ":");
            String var3 = "minecraft";
            byte var4 = 0;
            if (var2.length > 1 && this.hasNamespacePrefix(var2)) {
               var3 = var2[0];
               var4 = 1;
            } else {
               var3 = "minecraft";
               var4 = 0;
            }

            String var5 = var2[var4];
            String[] var6 = Arrays.copyOfRange(var2, var4 + 1, var2.length);
            Лм[] var7 = this.parseBlocks(var3, var5);
            if (var7 == null) {
               return null;
            } else {
               BlockFilter[] var8 = new BlockFilter[var7.length];

               for (int var9 = 0; var9 < var7.length; var9++) {
                  Лм var10 = var7[var9];
                  int var11 = 2У.BLOCK.getId(var10);
                  int[] var12 = null;
                  if (var6.length > 0) {
                     var12 = this.method1034(var10, var6);
                     if (var12 == null) {
                        return null;
                     }
                  }

                  BlockFilter var13 = new BlockFilter(var11, var12);
                  var8[var9] = var13;
               }

               return var8;
            }
         }
      }
   }

   public нш[] parseLayerValues(String var1, String var2, нш[] var3) {
      return (нш[])this.parseNamedObjectArray(var1, нш.values(), nameProvider, var2, var3);
   }

   private static Object comparableToString(Comparable var0) {
      if (var0 instanceof НO) {
         НO var1 = (НO)var0;
         return var1.getString();
      } else {
         return var0.toString();
      }
   }

   public ResourceKey[] parseVillagerProfessions(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         String[] var3 = Config.tokenize(var1, " ");

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            ResourceKey var6 = this.parseVillagerProfessionEntry(var5);
            if (var6 == null) {
               this.logWarning("Invalid profession: " + var5);
               return emptyProfessions;
            }

            var2.add(var6);
         }

         return var2.isEmpty() ? null : var2.toArray(new ResourceKey[var2.size()]);
      }
   }
}
