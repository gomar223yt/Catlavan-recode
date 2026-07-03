package catlavan.lib.optifine;

import catlavan.config.PropertyValueParser;
import catlavan.render.CustomColors;
import catlavan.render.RenderSorterInterface;
import catlavan.render.ShaderRenderFilter;
import catlavan.util.BiomeRegistry;
import catlavan.util.BlockFilter;
import catlavan.util.MutableBlockPos;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.1У;
import sg.2У;
import sg.В8;
import sg.Лм;
import sg.УХ;
import sg.до;
import sg.йщ;
import sg.ки;
import sg.цМ;

public class CustomColormapEntry implements RenderSorterInterface {
   int format;
   int width;
   int height;
   BlockFilter[] matchBlocks;
   String source = null;
   int[] paletteData;
   String[] FORMAT_NAMES;
   int yOffset;
   int yVariance;
   String namespace = null;
   String path;
   float[][] paletteFloats;
   int defaultColor;

   @Override
   public boolean isColorMapAbsent() {
      return this.format == 2;
   }

   private int getVanillaColor(1У var1, цМ var2) {
      double var3 = (double)УХ.clamp(var1.getTemperature(var2), 0.0F, 1.0F);
      double var5 = (double)УХ.clamp(var1.getDownfall(), 0.0F, 1.0F);
      var5 *= var3;
      int var7 = (int)((1.0 - var3) * (double)(this.width - 1));
      int var8 = (int)((1.0 - var5) * (double)(this.height - 1));
      return this.lookupPaletteColor(var7, var8);
   }

   public boolean matchesBlock(йщ var1) {
      return ShaderRenderFilter.matchesBlockStateArray(var1, this.matchBlocks);
   }

   @Override
   public int getColor(йщ var1, В8 var2, цМ var3) {
      return this.getColorForBiomePos(var2, var3);
   }

   private BlockFilter[] resolveMatchBlocks() {
      до var1 = new до(this.source);
      if (2У.BLOCK.containsKey(var1)) {
         Лм var6 = (Лм)2У.BLOCK.getOrDefault(var1);
         return new BlockFilter[]{new BlockFilter(ки.1(var6))};
      } else {
         Pattern var2 = Pattern.compile("^block([0-9]+).*$");
         Matcher var3 = var2.matcher(this.source);
         if (var3.matches()) {
            String var4 = var3.group(1);
            int var5 = Config.parseInt(var4, -1);
            if (var5 >= 0) {
               return new BlockFilter[]{new BlockFilter(var5)};
            }
         }

         PropertyValueParser var7 = new PropertyValueParser("Colormap");
         BlockFilter[] var8 = var7.parseBlockStateEntries(this.source);
         return var8 != null ? var8 : null;
      }
   }

   public int getHeight() {
      return this.height;
   }

   public int getColorForBiomePos(В8 var1, цМ var2) {
      1У var3 = CustomColors.getFluidType(var1, var2);
      return this.getColorForMode(var3, var2);
   }

   public int getFixedColor(int var1) {
      var1 = Config.clampInt(var1, 0, this.paletteData.length - 1);
      return this.paletteData[var1] & 16777215;
   }

   private static String normalizeSourcePath(String var0, String var1) {
      var0 = TextureUtils.resolveRelativePath(var0, var1);
      if (!var0.startsWith(var1) && !var0.startsWith("textures/") && !var0.startsWith("optifine/")) {
         var0 = var1 + "/" + var0;
      }

      if (var0.endsWith(".png")) {
         var0 = var0.substring(0, var0.length() - 4);
      }

      String var2 = "textures/block/";
      if (var0.startsWith(var2)) {
         var0 = var0.substring(var2.length());
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   public void addMatchBlock(BlockFilter var1) {
      if (this.matchBlocks == null) {
         this.matchBlocks = new BlockFilter[0];
      }

      this.matchBlocks = (BlockFilter[])Config.arrayAppend(this.matchBlocks, var1);
   }

   public static void initFormatNames() {
      FORMAT_NAMES = new String[]{"vanilla", "grid", "fixed"};
   }

   public int[] getBlockIds() {
      if (this.matchBlocks == null) {
         return null;
      } else {
         HashSet var1 = new HashSet();

         for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
            BlockFilter var3 = this.matchBlocks[var2];
            if (var3.getBlockId() >= 0) {
               var1.add(var3.getBlockId());
            }
         }

         Integer[] var5 = var1.toArray(new Integer[var1.size()]);
         int[] var6 = new int[var5.length];

         for (int var4 = 0; var4 < var5.length; var4++) {
            var6[var4] = var5[var4];
         }

         return var6;
      }
   }

   private int getGridColor(1У var1, цМ var2) {
      int var3 = BiomeRegistry.getIdForBiome(var1);
      int var4 = var2.getY() - this.yOffset;
      if (this.yVariance > 0) {
         int var5 = var2.getX() << 16 + var2.getZ();
         int var6 = Config.hash(var5);
         int var7 = this.yVariance * 2 + 1;
         int var8 = (var6 & 0xFF) % var7 - this.yVariance;
         var4 += var8;
      }

      return this.lookupPaletteColor(var3, var4);
   }

   private BlockFilter findMatchBlockById(int var1) {
      if (this.matchBlocks == null) {
         return null;
      } else {
         for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
            BlockFilter var3 = this.matchBlocks[var2];
            if (var3.getBlockId() == var1) {
               return var3;
            }
         }

         return null;
      }
   }

   @Override
   public String toString() {
      return this.namespace + "/" + this.source + ", blocks: " + Config.joinObjects(this.matchBlocks) + ", source: " + this.path;
   }

   public boolean validateBlocks(String var1) {
      if (this.matchBlocks == null) {
         this.matchBlocks = this.resolveMatchBlocks();
         if (this.matchBlocks == null) {
            logInfo("Match blocks not defined: " + var1);
            return false;
         }
      }

      return true;
   }

   private int method5083(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1 = var1.trim();
         if (var1.equals("vanilla")) {
            return 0;
         } else if (var1.equals("grid")) {
            return 1;
         } else if (var1.equals("fixed")) {
            return 2;
         } else {
            logInfo("Unknown format: " + var1);
            return -1;
         }
      }
   }

   private static void logWarning(String var0) {
      Config.log("CustomColors: " + var0);
   }

   public int lookupPaletteColor(int var1, int var2) {
      var1 = Config.clampInt(var1, 0, this.width - 1);
      var2 = Config.clampInt(var2, 0, this.height - 1);
      return this.paletteData[var2 * this.width + var1] & 16777215;
   }

   public int getPaletteSize() {
      return this.format == 2 ? 1 : this.paletteData.length;
   }

   public float[][] getPaletteFloats() {
      if (this.paletteFloats == null) {
         this.paletteFloats = convertIntToFloatPalette(this.paletteData);
      }

      return this.paletteFloats;
   }

   private static void logInfo(String var0) {
      Config.warn("CustomColors: " + var0);
   }

   public int getRandomColor() {
      if (this.format == 2) {
         return this.defaultColor;
      } else {
         int var1 = CustomColors.random.nextInt(this.paletteData.length);
         return this.paletteData[var1];
      }
   }

   private static String resolveSourceName(String var0, String var1, String var2) {
      if (var0 != null) {
         var0 = var0.trim();
         String var7 = ".png";
         if (var0.endsWith(var7)) {
            var0 = var0.substring(0, var0.length() - var7.length());
         }

         return normalizeSourcePath(var0, var2);
      } else {
         String var3 = var1;
         int var4 = var1.lastIndexOf(47);
         if (var4 >= 0) {
            var3 = var1.substring(var4 + 1);
         }

         int var5 = var3.lastIndexOf(46);
         if (var5 >= 0) {
            var3 = var3.substring(0, var5);
         }

         return normalizeSourcePath(var3, var2);
      }
   }

   public void setBlockColorOverride(int var1, int var2) {
      BlockFilter var3 = this.findMatchBlockById(var1);
      if (var3 != null) {
         if (var2 >= 0) {
            var3.addMetadata(var2);
         }
      } else {
         this.addMatchBlock(new BlockFilter(var1, var2));
      }
   }

   public CustomColormapEntry(Properties var1, String var2, int var3, int var4, String var5) {
      this.format = -1;
      this.matchBlocks = null;
      this.path = null;
      this.defaultColor = -1;
      this.yVariance = 0;
      this.yOffset = 0;
      this.width = 0;
      this.height = 0;
      this.paletteData = null;
      this.paletteFloats = (float[][])null;
      PropertyValueParser var6 = new PropertyValueParser("Colormap");
      this.source = var6.getBaseName(var2);
      this.namespace = var6.getParentPath(var2);
      this.format = this.method5083(var1.getProperty("format", var5));
      this.matchBlocks = var6.parseBlockEntries(var1.getProperty("blocks"));
      this.path = resolveSourceName(var1.getProperty("source"), var2, this.namespace);
      this.defaultColor = PropertyValueParser.parseHexRgb(var1.getProperty("color"), -1);
      this.yVariance = var6.parseIntDefault(var1.getProperty("yVariance"), 0);
      this.yOffset = var6.parseIntDefault(var1.getProperty("yOffset"), 0);
      this.width = var3;
      this.height = var4;
   }

   public boolean validateSource(String var1) {
      if (this.format != 0 && this.format != 1) {
         if (this.format != 2) {
            return false;
         }

         if (this.defaultColor < 0) {
            this.defaultColor = 16777215;
         }
      } else {
         if (this.path == null) {
            logInfo("Source not defined: " + var1);
            return false;
         }

         this.loadPaletteImage();
         if (this.paletteData == null) {
            return false;
         }

         if (this.defaultColor < 0) {
            if (this.format == 0) {
               this.defaultColor = this.lookupPaletteColor(127, 127);
            }

            if (this.format == 1) {
               this.defaultColor = this.getGridColor(BiomeRegistry.defaultBiome, new цМ(0, 64, 0));
            }
         }
      }

      return true;
   }

   public int getAveragedColor(В8 var1, double var2, double var4, double var6, int var8) {
      if (this.format == 2) {
         return this.defaultColor;
      } else {
         int var9 = УХ.floor(var2);
         int var10 = УХ.floor(var4);
         int var11 = УХ.floor(var6);
         int var12 = 0;
         int var13 = 0;
         int var14 = 0;
         int var15 = 0;
         MutableBlockPos var16 = new MutableBlockPos(0, 0, 0);

         for (int var17 = var9 - var8; var17 <= var9 + var8; var17++) {
            for (int var18 = var11 - var8; var18 <= var11 + var8; var18++) {
               var16.method1687(var17, var10, var18);
               int var19 = this.getColorForBiomePos(var1, var16);
               var12 += var19 >> 16 & 0xFF;
               var13 += var19 >> 8 & 0xFF;
               var14 += var19 & 0xFF;
               var15++;
            }
         }

         int var20 = var12 / var15;
         int var21 = var13 / var15;
         int var22 = var14 / var15;
         return var20 << 16 | var21 << 8 | var22;
      }
   }

   public int getColorForMode(1У var1, цМ var2) {
      if (this.format == 0) {
         return this.getVanillaColor(var1, var2);
      } else {
         return this.format == 1 ? this.getGridColor(var1, var2) : this.defaultColor;
      }
   }

   private static float[][] convertIntToFloatPalette(int[] var0) {
      float[][] var1 = new float[var0.length][3];

      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2];
         float var4 = (float)(var3 >> 16 & 0xFF) / 255.0F;
         float var5 = (float)(var3 >> 8 & 0xFF) / 255.0F;
         float var6 = (float)(var3 & 0xFF) / 255.0F;
         float[] var7 = var1[var2];
         var7[0] = var4;
         var7[1] = var5;
         var7[2] = var6;
      }

      return var1;
   }

   public int getWidth() {
      return this.width;
   }

   private void loadPaletteImage() {
      this.paletteData = null;
      if (this.path != null) {
         String var1 = this.path + ".png";
         до var2 = new до(var1);
         InputStream var3 = Config.openResourceStream(var2);
         if (var3 != null) {
            BufferedImage var4 = TextureUtils.readImage(var3);
            if (var4 != null) {
               int var5 = var4.getWidth();
               int var6 = var4.getHeight();
               boolean var7 = this.width < 0 || this.width == var5;
               boolean var8 = this.height < 0 || this.height == var6;
               if (!var7 || !var8) {
                  logWarning("Non-standard palette size: " + var5 + "x" + var6 + ", should be: " + this.width + "x" + this.height + ", path: " + var1);
               }

               this.width = var5;
               this.height = var6;
               if (this.width > 0 && this.height > 0) {
                  this.paletteData = new int[var5 * var6];
                  var4.getRGB(0, 0, var5, var6, this.paletteData, 0, var5);
               } else {
                  logInfo("Invalid palette size: " + var5 + "x" + var6 + ", path: " + var1);
               }
            }
         }
      }
   }

   static {
      АИ = 0;
      Ащ = 0;
      АЙ = 0;
      А诶 = 0;
   }
}
