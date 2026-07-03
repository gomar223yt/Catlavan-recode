package catlavan.render;

import catlavan.config.PropertyValueParser;
import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.ConnectedTextureManager;
import catlavan.lib.optifine.TextureUtils;
import catlavan.util.BlockFilter;
import catlavan.util.MathUtil2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Properties;
import java.util.function.Function;
import sg.1У;
import sg.2衣;
import sg.4Ф;
import sg.Аж;
import sg.Гп;
import sg.Лм;
import sg.Рщ;
import sg.Фн;
import sg.ХЕ;
import sg.ЩФ;
import sg.до;
import sg.йБ;
import sg.йщ;
import sg.ки;
import sg.衣必;

public class CtmProperties implements Function {
   String basePath;
   String[] tileNames;
   String name = null;
   2衣[] matchBlockStates;
   Фн[] matchTileSprites;
   BlockFilter[] matchBlocks;
   String[] matchTileNames;
   Аж layer;
   int[] metadata;
   int field_I;
   int method;
   int connectType;
   4Ф heights;
   int renderPass;
   boolean innerSeams;
   int[] ctmIndexMap;
   int field_I2;
   int width;
   int[] weights;
   int randomLoops;
   int symmetry;
   boolean linked;
   衣必 nameSprite;
   int[] weightCumulative;
   int weightTotal;
   Фн[] tileSprites;
   BlockFilter[] connectBlocks;
   String[] field_String;
   Фн[] connectTileSprites;
   int tintIndex;
   йщ tintBlock;

   private String[] parseTileList(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         String[] var3 = Config.tokenize(var1, " ,");

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            if (var5.contains("-")) {
               String[] var6 = Config.tokenize(var5, "-");
               if (var6.length == 2) {
                  int var7 = Config.parseInt(var6[0], -1);
                  int var8 = Config.parseInt(var6[1], -1);
                  if (var7 >= 0 && var8 >= 0) {
                     if (var7 > var8) {
                        Config.warn("Invalid interval: " + var5 + ", when parsing: " + var1);
                        continue;
                     }

                     for (int var9 = var7; var9 <= var8; var9++) {
                        var2.add(String.valueOf(var9));
                     }
                     continue;
                  }
               }
            }

            var2.add(var5);
         }

         String[] var10 = var2.toArray(new String[var2.size()]);

         for (int var11 = 0; var11 < var10.length; var11++) {
            String var12 = var10[var11];
            var12 = TextureUtils.resolveRelativePath(var12, this.basePath);
            if (!var12.startsWith(this.basePath) && !var12.startsWith("textures/") && !var12.startsWith("optifine/")) {
               var12 = this.basePath + "/" + var12;
            }

            if (var12.endsWith(".png")) {
               var12 = var12.substring(0, var12.length() - 4);
            }

            if (var12.startsWith("/")) {
               var12 = var12.substring(1);
            }

            var10[var11] = var12;
         }

         return var10;
      }
   }

   public static ЩФ findByName(String var0, Collection var1) {
      for (ЩФ var3 : var1) {
         if (var0.equals(var3.getName())) {
            return var3;
         }
      }

      return null;
   }

   private boolean validateCtmCompact(String var1) {
      if (this.tileNames == null) {
         this.tileNames = this.parseTileList("0-4");
      }

      if (this.tileNames.length < 5) {
         Config.warn("Invalid tiles, must be at least 5: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private String[] getDefaultMatchTileNames() {
      Фн var1 = findRegisteredSprite(this.name);
      return var1 == null ? null : new String[]{this.name};
   }

   private String[] parseTileNamesSpaced(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String[] var2 = Config.tokenize(var1, " ");

         for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (var4.endsWith(".png")) {
               var4 = var4.substring(0, var4.length() - 4);
            }

            var4 = TextureUtils.resolveRelativePath(var4, this.basePath);
            var2[var3] = var4;
         }

         return var2;
      }
   }

   public boolean matchesBlockState(1У var1) {
      return ShaderRenderFilter.matchesEntityTypeArray(var1, this.matchBlockStates);
   }

   public boolean matchesTile(Фн var1) {
      return ShaderRenderFilter.matchesFormatArray(var1, this.matchTileSprites);
   }

   private int[] method33() {
      String var1 = "block_";
      if (!this.name.startsWith(var1)) {
         return null;
      } else {
         String var2 = this.name.substring(var1.length());
         до var3 = new до(var2);
         Лм var4 = ки.1(var3);
         if (var4 == null) {
            return null;
         } else {
            int var5 = ки.1(var4);
            return new int[]{var5};
         }
      }
   }

   private int getDefaultConnectType() {
      if (this.matchBlocks != null) {
         return 1;
      } else {
         return this.matchTileNames != null ? 2 : 128;
      }
   }

   private boolean method2197(String var1) {
      if (this.tileNames == null) {
         Config.warn("No tiles defined for vertical+horizontal: " + var1);
         return false;
      } else if (this.tileNames.length != 7) {
         Config.warn("Invalid tiles, must be exactly 7: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private void resolveSprites(Фн[] var1, ХЕ var2) {
      if (var1 != null) {
         for (int var3 = 0; var3 < var1.length; var3++) {
            Фн var4 = var1[var3];
            if (var4 != null) {
               до var5 = var4.getName();
               Фн var6 = var2.getSprite(var5);
               if (var6 == null || var6 instanceof йБ) {
                  Config.warn("Missing CTM sprite: " + var5 + ", properties: " + this.basePath);
               }

               var1[var3] = var6;
            }
         }
      }
   }

   private static boolean isOverlayMethod(int var0) {
      switch (var0) {
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
            return true;
         default:
            return false;
      }
   }

   @Override
   public String toString() {
      return "CTM name: "
         + this.name
         + ", basePath: "
         + this.basePath
         + ", matchBlocks: "
         + Config.joinObjects(this.matchBlocks)
         + ", matchTiles: "
         + Config.joinObjects(this.matchTileNames);
   }

   private int[] parseCtmIndexMap(Properties var1) {
      if (this.tileNames == null) {
         return null;
      } else {
         HashMap var2 = new HashMap();

         for (Object var4 : var1.keySet()) {
            if (var4 instanceof String) {
               String var5 = (String)var4;
               String var6 = "ctm.";
               if (var5.startsWith(var6)) {
                  String var7 = var5.substring(var6.length());
                  String var8 = var1.getProperty(var5);
                  if (var8 != null) {
                     var8 = var8.trim();
                     int var9 = Config.parseInt(var7, -1);
                     if (var9 >= 0 && var9 <= 46) {
                        int var10 = Config.parseInt(var8, -1);
                        if (var10 >= 0 && var10 < this.tileNames.length) {
                           var2.put(var9, var10);
                        } else {
                           Config.warn("Invalid CTM tile index: " + var8);
                        }
                     } else {
                        Config.warn("Invalid CTM index: " + var7);
                     }
                  }
               }
            }
         }

         if (var2.isEmpty()) {
            return null;
         } else {
            int[] var11 = new int[47];

            for (int var12 = 0; var12 < var11.length; var12++) {
               var11[var12] = -1;
               if (var2.containsKey(var12)) {
                  var11[var12] = (Integer)var2.get(var12);
               }
            }

            return var11;
         }
      }
   }

   public boolean matchesBlockId(int var1) {
      return ShaderRenderFilter.matchesBlockIdArray(var1, this.matchBlocks);
   }

   private boolean validateOverlayCTM(String var1) {
      if (!this.validateCtm(var1)) {
         return false;
      } else if (this.layer != null && this.layer != RenderLayerCache.solid) {
         return true;
      } else {
         Config.warn("Invalid overlay layer: " + this.layer);
         return false;
      }
   }

   private boolean validateFixed(String var1) {
      if (this.tileNames == null) {
         Config.warn("Tiles not defined: " + var1);
         return false;
      } else if (this.tileNames.length != 1) {
         Config.warn("Number of tiles should be 1 for method: fixed.");
         return false;
      } else {
         return true;
      }
   }

   private static int parseSymmetry(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.trim();
         if (var0.equals("opposite")) {
            return 2;
         } else if (var0.equals("all")) {
            return 6;
         } else {
            Config.warn("Unknown symmetry: " + var0);
            return 1;
         }
      }
   }

   private boolean validateHorizontalVertical(String var1) {
      if (this.tileNames == null) {
         Config.warn("No tiles defined for horizontal+vertical: " + var1);
         return false;
      } else if (this.tileNames.length != 7) {
         Config.warn("Invalid tiles, must be exactly 7: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean validateCtm(String var1) {
      if (this.tileNames == null) {
         this.tileNames = this.parseTileList("0-11 16-27 32-43 48-58");
      }

      if (this.tileNames.length < 47) {
         Config.warn("Invalid tiles, must be at least 47: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean validateOverlayRepeat(String var1) {
      if (!this.validateRepeat(var1)) {
         return false;
      } else if (this.layer != null && this.layer != RenderLayerCache.solid) {
         return true;
      } else {
         Config.warn("Invalid overlay layer: " + this.layer);
         return false;
      }
   }

   private boolean validateOverlayFixed(String var1) {
      if (this.tileNames == null) {
         this.tileNames = this.parseTileList("66");
      }

      if (this.tileNames.length != 1) {
         Config.warn("Invalid tiles, must be exactly 1: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean method1198(String var1) {
      if (this.tileNames == null) {
         Config.warn("No tiles defined for vertical: " + var1);
         return false;
      } else if (this.tileNames.length != 4) {
         Config.warn("Invalid tiles, must be exactly 4: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private static int parseConnectType(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         var0 = var0.trim();
         if (var0.equals("block")) {
            return 1;
         } else if (var0.equals("tile")) {
            return 2;
         } else if (var0.equals("material")) {
            return 3;
         } else if (var0.equals("state")) {
            return 4;
         } else {
            Config.warn("Unknown connect: " + var0);
            return 128;
         }
      }
   }

   public CtmProperties(Properties var1, String var2) {
      this.basePath = null;
      this.matchBlocks = null;
      this.metadata = null;
      this.matchTileNames = null;
      this.field_I = 0;
      this.tileNames = null;
      this.method = 0;
      this.connectType = 63;
      this.matchBlockStates = null;
      this.heights = null;
      this.renderPass = 0;
      this.innerSeams = false;
      this.ctmIndexMap = null;
      this.field_I2 = 0;
      this.width = 0;
      this.weights = null;
      this.randomLoops = 0;
      this.symmetry = 1;
      this.linked = false;
      this.nameSprite = null;
      this.weightCumulative = null;
      this.weightTotal = 1;
      this.matchTileSprites = null;
      this.tileSprites = null;
      this.connectBlocks = null;
      this.field_String = null;
      this.connectTileSprites = null;
      this.tintIndex = -1;
      this.tintBlock = Рщ.AIR.getDefaultState();
      this.layer = null;
      PropertyValueParser var3 = new PropertyValueParser("ConnectedTextures");
      this.name = var3.getBaseName(var2);
      this.basePath = var3.getParentPath(var2);
      this.matchBlocks = var3.parseBlockEntries(var1.getProperty("matchBlocks"));
      this.metadata = var3.parseIntIntervals(var1.getProperty("metadata"));
      this.matchTileNames = this.parseTileNamesSpaced(var1.getProperty("matchTiles"));
      this.field_I = parseMethod(var1.getProperty("method"));
      this.tileNames = this.parseTileList(var1.getProperty("tiles"));
      this.method = parseConnectType(var1.getProperty("connect"));
      this.connectType = parseFaces(var1.getProperty("faces"));
      this.matchBlockStates = var3.parseBiomeArray(var1.getProperty("biomes"));
      this.heights = var3.parseIntRangeSet(var1.getProperty("heights"));
      if (this.heights == null) {
         int var4 = var3.parseIntDefault(var1.getProperty("minHeight"), -1);
         int var5 = var3.parseIntDefault(var1.getProperty("maxHeight"), 1024);
         if (var4 != -1 || var5 != 1024) {
            this.heights = new 4Ф(new Гп(var4, var5));
         }
      }

      this.renderPass = var3.parseIntDefault(var1.getProperty("renderPass"), -1);
      this.innerSeams = var3.parseBooleanDefault(var1.getProperty("innerSeams"), false);
      this.ctmIndexMap = this.parseCtmIndexMap(var1);
      this.field_I2 = var3.parseIntDefault(var1.getProperty("width"), -1);
      this.width = var3.parseIntDefault(var1.getProperty("height"), -1);
      this.weights = var3.parseIntIntervals(var1.getProperty("weights"));
      this.randomLoops = var3.parseIntDefault(var1.getProperty("randomLoops"), 0);
      this.symmetry = parseSymmetry(var1.getProperty("symmetry"));
      this.linked = var3.parseBooleanDefault(var1.getProperty("linked"), false);
      this.nameSprite = var3.parseNamespacedPair("name", var1.getProperty("name"));
      this.connectBlocks = var3.parseBlockEntries(var1.getProperty("connectBlocks"));
      this.field_String = this.parseTileNamesSpaced(var1.getProperty("connectTiles"));
      this.tintIndex = var3.parseIntDefault(var1.getProperty("tintIndex"), -1);
      this.tintBlock = var3.parseBlockState(var1.getProperty("tintBlock"), Рщ.AIR.getDefaultState());
      this.layer = var3.parseChunkRenderType(var1.getProperty("layer"), RenderLayerCache.cutoutMipped);
   }

   private static int parseFaces(String var0) {
      if (var0 == null) {
         return 63;
      } else {
         String[] var1 = Config.tokenize(var0, " ,");
         int var2 = 0;

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            int var5 = parseFaceBit(var4);
            var2 |= var5;
         }

         return var2;
      }
   }

   private static Фн findRegisteredSprite(String var0) {
      ХЕ var1 = Config.getAtlasTexture();
      Фн var2 = var1.getRegisteredSprite(var0);
      return var2 != null ? var2 : var1.getRegisteredSprite("block/" + var0);
   }

   private static Фн[] loadTileSprites(String[] var0, ХЕ var1, boolean var2, boolean var3) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var0.length; var5++) {
            String var6 = var0[var5];
            до var7 = new до(var6);
            String var8 = var7.getNamespace();
            String var9 = var7.getPath();
            if (!var9.contains("/")) {
               var9 = "textures/block/" + var9;
            }

            String var10 = var9 + ".png";
            if (var2 && var10.endsWith("<skip>.png")) {
               var4.add(null);
            } else if (var3 && var10.endsWith("<default>.png")) {
               var4.add(ConnectedTextureManager.DEFAULT_SPRITE);
            } else {
               до var11 = new до(var8, var10);
               boolean var12 = Config.hasResource(var11);
               if (!var12) {
                  Config.warn("File not found: " + var10);
               }

               String var13 = "textures/";
               String var14 = var9;
               if (var9.startsWith(var13)) {
                  var14 = var9.substring(var13.length());
               }

               до var15 = new до(var8, var14);
               Фн var16 = var1.registerSprite(var15);
               var4.add(var16);
            }
         }

         return var4.toArray(new Фн[var4.size()]);
      }
   }

   private static int getMaxWeightValue(int[] var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         for (int var2 = 0; var2 < var0.length; var2++) {
            int var3 = var0[var2];
            if (var3 > var1) {
               var1 = var3;
            }
         }

         return var1;
      }
   }

   private static String getParentPath(String var0) {
      int var1 = var0.lastIndexOf(47);
      return var1 < 0 ? "" : var0.substring(0, var1);
   }

   public boolean matchesBlockAndMeta(int var1, int var2) {
      return ShaderRenderFilter.matchesBlockMetaArray(var1, var2, this.matchBlocks);
   }

   private boolean validateOverlay(String var1) {
      if (this.tileNames == null) {
         this.tileNames = this.parseTileList("0-16");
      }

      if (this.tileNames.length < 17) {
         Config.warn("Invalid tiles, must be at least 17: " + var1);
         return false;
      } else if (this.layer != null && this.layer != RenderLayerCache.solid) {
         return true;
      } else {
         Config.warn("Invalid overlay layer: " + this.layer);
         return false;
      }
   }

   private boolean validateRepeat(String var1) {
      if (this.tileNames == null) {
         Config.warn("Tiles not defined: " + var1);
         return false;
      } else if (this.field_I2 <= 0) {
         Config.warn("Invalid width: " + var1);
         return false;
      } else if (this.width <= 0) {
         Config.warn("Invalid height: " + var1);
         return false;
      } else if (this.tileNames.length != this.field_I2 * this.width) {
         Config.warn("Number of tiles does not equal width x height: " + var1);
         return false;
      } else {
         return true;
      }
   }

   public void postLoadSprites(ХЕ var1) {
      this.resolveSprites(this.matchTileSprites, var1);
      this.resolveSprites(this.connectTileSprites, var1);
      this.resolveSprites(this.tileSprites, var1);
   }

   private boolean validateRandom(String var1) {
      if (this.tileNames == null) {
         this.tileNames = this.parseTileList("12-15");
      }

      if (this.tileNames.length != 4) {
         Config.warn("Invalid tiles, must be exactly 4: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private static int parseFaceBit(String var0) {
      var0 = var0.toLowerCase();
      if (var0.equals("bottom") || var0.equals("down")) {
         return 1;
      } else if (var0.equals("top") || var0.equals("up")) {
         return 2;
      } else if (var0.equals("north")) {
         return 4;
      } else if (var0.equals("south")) {
         return 8;
      } else if (var0.equals("east")) {
         return 32;
      } else if (var0.equals("west")) {
         return 16;
      } else if (var0.equals("sides")) {
         return 60;
      } else if (var0.equals("all")) {
         return 63;
      } else {
         Config.warn("Unknown face: " + var0);
         return 128;
      }
   }

   private boolean validateOverlayRandom(String var1) {
      if (!this.validateFixed(var1)) {
         return false;
      } else if (this.layer != null && this.layer != RenderLayerCache.solid) {
         return true;
      } else {
         Config.warn("Invalid overlay layer: " + this.layer);
         return false;
      }
   }

   private static int parseMethod(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.trim();
         if (var0.equals("ctm") || var0.equals("glass")) {
            return 1;
         } else if (var0.equals("ctm_compact")) {
            return 10;
         } else if (var0.equals("horizontal") || var0.equals("bookshelf")) {
            return 2;
         } else if (var0.equals("vertical")) {
            return 6;
         } else if (var0.equals("top")) {
            return 3;
         } else if (var0.equals("random")) {
            return 4;
         } else if (var0.equals("repeat")) {
            return 5;
         } else if (var0.equals("fixed")) {
            return 7;
         } else if (var0.equals("horizontal+vertical") || var0.equals("h+v")) {
            return 8;
         } else if (var0.equals("vertical+horizontal") || var0.equals("v+h")) {
            return 9;
         } else if (var0.equals("overlay")) {
            return 11;
         } else if (var0.equals("overlay_fixed")) {
            return 12;
         } else if (var0.equals("overlay_random")) {
            return 13;
         } else if (var0.equals("overlay_repeat")) {
            return 14;
         } else if (var0.equals("overlay_ctm")) {
            return 15;
         } else {
            Config.warn("Unknown method: " + var0);
            return 0;
         }
      }
   }

   private static String method131(String var0) {
      String var1 = var0;
      int var2 = var0.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var0.substring(var2 + 1);
      }

      int var3 = var1.lastIndexOf(46);
      if (var3 >= 0) {
         var1 = var1.substring(0, var3);
      }

      return var1;
   }

   private boolean validateVertical(String var1) {
      if (this.tileNames != null && this.tileNames.length > 0) {
         if (this.weights != null) {
            if (this.weights.length > this.tileNames.length) {
               Config.warn("More weights defined than tiles, trimming weights: " + var1);
               int[] var2 = new int[this.tileNames.length];
               System.arraycopy(this.weights, 0, var2, 0, var2.length);
               this.weights = var2;
            }

            if (this.weights.length < this.tileNames.length) {
               Config.warn("Less weights defined than tiles, expanding weights: " + var1);
               int[] var5 = new int[this.tileNames.length];
               System.arraycopy(this.weights, 0, var5, 0, this.weights.length);
               int var3 = MathUtil2.average(this.weights);

               for (int var4 = this.weights.length; var4 < var5.length; var4++) {
                  var5[var4] = var3;
               }

               this.weights = var5;
            }

            this.weightCumulative = new int[this.weights.length];
            int var6 = 0;

            for (int var7 = 0; var7 < this.weights.length; var7++) {
               var6 += this.weights[var7];
               this.weightCumulative[var7] = var6;
            }

            this.weightTotal = var6;
            if (this.weightTotal <= 0) {
               Config.warn("Invalid sum of all weights: " + var6);
               this.weightTotal = 1;
            }
         }

         if (this.randomLoops >= 0 && this.randomLoops <= 9) {
            return true;
         } else {
            Config.warn("Invalid randomLoops: " + this.randomLoops);
            return false;
         }
      } else {
         Config.warn("Tiles not defined: " + var1);
         return false;
      }
   }

   private boolean validateVerticalHorizontal(String var1) {
      if (!this.validateVertical(var1)) {
         return false;
      } else if (this.layer != null && this.layer != RenderLayerCache.solid) {
         return true;
      } else {
         Config.warn("Invalid overlay layer: " + this.layer);
         return false;
      }
   }

   public boolean validate(String var1) {
      if (this.name == null || this.name.length() <= 0) {
         Config.warn("No name found: " + var1);
         return false;
      } else if (this.basePath == null) {
         Config.warn("No base path found: " + var1);
         return false;
      } else {
         if (this.matchBlocks == null) {
            this.matchBlocks = this.getMatchBlocksFromName();
         }

         if (this.matchTileNames == null && this.matchBlocks == null) {
            this.matchTileNames = this.getDefaultMatchTileNames();
         }

         if (this.matchBlocks == null && this.matchTileNames == null) {
            Config.warn("No matchBlocks or matchTiles specified: " + var1);
            return false;
         } else if (this.metadata != null) {
            Config.warn("Metadata is not supported: " + Config.joinIntArray(this.metadata));
            return false;
         } else if (this.field_I == 0) {
            Config.warn("No method: " + var1);
            return false;
         } else if (this.tileNames != null && this.tileNames.length > 0) {
            if (this.method == 0) {
               this.method = this.getDefaultConnectType();
            }

            if (this.method == 128) {
               Config.warn("Invalid connect in: " + var1);
               return false;
            } else if (this.renderPass > 0) {
               Config.warn("Render pass not supported: " + this.renderPass);
               return false;
            } else if ((this.connectType & 128) != 0) {
               Config.warn("Invalid faces in: " + var1);
               return false;
            } else if ((this.symmetry & 128) != 0) {
               Config.warn("Invalid symmetry in: " + var1);
               return false;
            } else {
               switch (this.field_I) {
                  case 1:
                     return this.validateCtm(var1);
                  case 2:
                     return this.validateRandom(var1);
                  case 3:
                     return this.validateOverlayFixed(var1);
                  case 4:
                     return this.validateVertical(var1);
                  case 5:
                     return this.validateRepeat(var1);
                  case 6:
                     return this.method1198(var1);
                  case 7:
                     return this.validateFixed(var1);
                  case 8:
                     return this.validateHorizontalVertical(var1);
                  case 9:
                     return this.method2197(var1);
                  case 10:
                     return this.validateCtmCompact(var1);
                  case 11:
                     return this.validateOverlay(var1);
                  case 12:
                     return this.validateOverlayRandom(var1);
                  case 13:
                     return this.validateVerticalHorizontal(var1);
                  case 14:
                     return this.validateOverlayRepeat(var1);
                  case 15:
                     return this.validateOverlayCTM(var1);
                  default:
                     Config.warn("Unknown method: " + var1);
                     return false;
               }
            }
         } else {
            Config.warn("No tiles specified: " + var1);
            return false;
         }
      }
   }

   private BlockFilter[] getMatchBlocksFromName() {
      int[] var1 = this.method33();
      if (var1 == null) {
         return null;
      } else {
         BlockFilter[] var2 = new BlockFilter[var1.length];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new BlockFilter(var1[var3]);
         }

         return var2;
      }
   }

   public void registerTileSprites(ХЕ var1) {
      if (this.matchTileNames != null) {
         this.matchTileSprites = loadTileSprites(this.matchTileNames, var1, false, false);
      }

      if (this.field_String != null) {
         this.connectTileSprites = loadTileSprites(this.field_String, var1, false, false);
      }

      if (this.tileNames != null) {
         this.tileSprites = loadTileSprites(this.tileNames, var1, true, !isOverlayMethod(this.field_I));
      }
   }

   static {
      32 = 0;
      3и = 0;
      3Ч = 0;
      3п = 0;
      3Ь = 0;
      37 = 0;
      3ъ = 0;
      3Т = 0;
      35 = 0;
      36 = 0;
      3Я = 0;
      3Ы = 0;
      3П = 0;
      3l = 0;
      31 = 0;
      3И = 0;
      3щ = 0;
      3Й = 0;
      3诶 = 0;
      3з = 0;
      3О = 0;
      3Ю = 0;
      3М = 0;
      3с = 0;
      3Р = 0;
      3м = 0;
      3л = 0;
      3必 = 0;
      3Е = 0;
      3у = 0;
      3西 = 0;
      3ц = 0;
      3Ш = 0;
      3З = 0;
      3ь = 0;
   }
}
