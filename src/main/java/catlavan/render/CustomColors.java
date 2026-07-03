package catlavan.render;

import catlavan.config.PropertyValueParser;
import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.CustomColormapEntry;
import catlavan.lib.optifine.TextureUtils;
import catlavan.util.BiomeRegistry;
import catlavan.util.BlockFilter;
import catlavan.util.DimensionUtil;
import catlavan.util.MutableBlockPos;
import catlavan.util.SmoothPositionTracker;
import catlavan.util.StringUtil;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import sg.1У;
import sg.1Х;
import sg.2У;
import sg.6Х;
import sg.O0;
import sg.lЭ;
import sg.lг;
import sg.В8;
import sg.Вг;
import sg.Ды;
import sg.Лм;
import sg.Н3;
import sg.Рщ;
import sg.У5;
import sg.УХ;
import sg.Ус;
import sg.Цт;
import sg.Ч_;
import sg.Чг;
import sg.ЪЮ;
import sg.Ыл;
import sg.Э诶;
import sg.Юх;
import sg.ац;
import sg.бк;
import sg.до;
import sg.зЦ;
import sg.йщ;
import sg.лЗ;
import sg.мЕ;
import sg.уФ;
import sg.ф9;
import sg.цМ;
import sg.щЩ;
import sg.щк;
import sg.юп;
import sg.西ж;
import sg.诶ы;

public class CustomColors implements RenderSorterInterface {
   static float[][] grassColorComponents;
   static int xpOrbTime = -1;
   static String paletteFormat;
   static CustomColormapEntry waterColormap;
   static CustomColormapEntry pineColormap;
   static CustomColormapEntry birchColormap;
   static CustomColormapEntry swampGrassColormap;
   static CustomColormapEntry swampFoliageColormap;
   static CustomColormapEntry skyColormap;
   static CustomColormapEntry fogColormap;
   static CustomColormapEntry underwaterColormap;
   static CustomColormapEntry underLavaColormap;
   static CustomColormapEntry redstoneColormap;
   static CustomColormapEntry xpOrbColormap;
   static CustomColormapEntry durabilityColormap;
   static CustomColormapEntry stemColormap;
   static CustomColormapEntry field_Lsg;
   static Ус[] lightmapTextures;
   static int waterParticleColor = -1;
   static int portalParticleColor = -1;
   static int lilyPadColor = -1;
   static int xpBarTextColor = -1;
   static int bossTextColor = -1;
   static int signTextColor = -1;
   static Ды field_Lsg2;
   static Ды netherFogColor;
   static Ды endFogColor;
   static CustomColormapEntry[] blockColormaps;
   static CustomColormapEntry[][] blockColormapsByBlockId;
   static boolean useVanillaGrassColor = true;
   static int[] spawnEggShellColors;
   static int[] spawnEggSpotColors;
   static float[][] foliageColorComponents;
   static int[] textCodeColors;
   static int[] mapColors;
   static float[][] dyeColorComponents;
   static int[] potionColors;
   static CustomColormapEntry pumpkinStemColormap;
   static CustomColormapEntry melonStemColormap;
   static int lightmapDimOffset = 0;
   йщ waterBlockState;
   йщ dirtBlockState;
   RenderSorterInterface foliageProvider;
   RenderSorterInterface waterProvider;
   RenderSorterInterface pineProvider;
   RenderSorterInterface birchProvider;
   SmoothPositionTracker foliageColorFactory;
   SmoothPositionTracker waterColorFactory;
   SmoothPositionTracker pineColorFactory;
   SmoothPositionTracker birchColorFactory;
   Random random;
   static RenderSorterInterface grassProvider;

   private static int getMaxEffectId() {
      int var0 = 0;

      for (до var2 : 2У.EFFECTS.keySet()) {
         lЭ var3 = бк.Д(var2);
         int var4 = lЭ.getId(var3);
         if (var4 > var0) {
            var0 = var4;
         }
      }

      return var0;
   }

   private static float[][] loadDyeColors(Properties var0, String var1, String var2, String var3) {
      лЗ[] var4 = лЗ.values();
      HashMap var5 = new HashMap();

      for (int var6 = 0; var6 < var4.length; var6++) {
         лЗ var7 = var4[var6];
         var5.put(var7.getString(), var7);
      }

      var5.put("lightBlue", лЗ.LIGHT_BLUE);
      var5.put("silver", лЗ.LIGHT_GRAY);
      float[][] var15 = new float[var4.length][];
      int var16 = 0;

      for (String var9 : var0.keySet()) {
         String var10 = var0.getProperty(var9);
         if (var9.startsWith(var2)) {
            String var11 = StringUtil.removePrefix(var9, var2);
            лЗ var12 = (лЗ)var5.get(var11);
            int var13 = parseHexColor(var10);
            if (var12 != null && var13 >= 0) {
               float[] var14 = new float[]{(float)(var13 >> 16 & 0xFF) / 255.0F, (float)(var13 >> 8 & 0xFF) / 255.0F, (float)(var13 & 0xFF) / 255.0F};
               var15[var12.ordinal()] = var14;
               var16++;
            } else {
               logWarning("Invalid color: " + var9 + " = " + var10);
            }
         }
      }

      if (var16 <= 0) {
         return (float[][])null;
      } else {
         logInfo(var3 + " colors: " + var16);
         return var15;
      }
   }

   private static void applyMapColors(int[] var0) {
      if (var0 != null) {
         Чг[] var1 = Чг.COLORS;

         for (int var2 = 0; var2 < var1.length && var2 < var0.length; var2++) {
            Чг var3 = var1[var2];
            if (var3 != null) {
               int var4 = var0[var2];
               if (var4 >= 0 && var3.colorValue != var4) {
                  var3.colorValue = var4;
               }
            }
         }
      }
   }

   public static float[] getGrassColorComponents(лЗ var0, float[] var1) {
      return getDyeColorForEnum(var0, grassColorComponents, var1);
   }

   private static void applyDyeColors(float[][] var0) {
      if (var0 != null) {
         лЗ[] var1 = лЗ.values();

         for (int var2 = 0; var2 < var1.length && var2 < var0.length; var2++) {
            лЗ var3 = var1[var2];
            if (var3 != null) {
               float[] var4 = var0[var2];
               if (var4 != null && !var3.getColorComponentValues().equals(var4)) {
                  var3.setColorComponentValues(var4);
               }
            }
         }
      }
   }

   protected static 1У getFluidType(В8 var0, цМ var1) {
      1У var2 = BiomeRegistry.getBiomeAt(var0, var1);
      if ((var2 == BiomeRegistry.swampBiome || var2 == BiomeRegistry.swampHillsBiome) && !Config.isSwampColors()) {
         var2 = BiomeRegistry.defaultBiome;
      }

      return var2;
   }

   public static float getXpOrbTimeFactor(float var0) {
      if (xpOrbTime <= 0) {
         return var0;
      } else {
         float var1 = 628.0F / (float)xpOrbTime;
         return var0 * var1;
      }
   }

   public static Цт getBlockColors() {
      return 西ж.getInstance().getBlockColors();
   }

   public static void reset() {
      paletteFormat = "vanilla";
      waterColormap = null;
      pineColormap = null;
      birchColormap = null;
      swampGrassColormap = null;
      swampFoliageColormap = null;
      skyColormap = null;
      fogColormap = null;
      underwaterColormap = null;
      underLavaColormap = null;
      redstoneColormap = null;
      xpOrbColormap = null;
      xpOrbTime = -1;
      durabilityColormap = null;
      stemColormap = null;
      field_Lsg = null;
      lightmapTextures = null;
      waterParticleColor = -1;
      portalParticleColor = -1;
      lilyPadColor = -1;
      xpBarTextColor = -1;
      bossTextColor = -1;
      signTextColor = -1;
      field_Lsg2 = null;
      netherFogColor = null;
      endFogColor = null;
      blockColormaps = null;
      blockColormapsByBlockId = (CustomColormapEntry[][])null;
      useVanillaGrassColor = true;
      spawnEggShellColors = null;
      spawnEggSpotColors = null;
      grassColorComponents = (float[][])null;
      foliageColorComponents = (float[][])null;
      textCodeColors = null;
      applyMapColors(mapColors);
      applyDyeColors(dyeColorComponents);
      potionColors = null;
      paletteFormat = loadStringProperty("optifine/color.properties", "palette.format", CustomColormapEntry.FORMAT_NAMES, "vanilla");
      String var0 = "optifine/colormap/";
      String[] var1 = new String[]{"water.png", "watercolorx.png"};
      waterColormap = loadColormapFromPaths(var0, var1, 256, 256);
      updateVanillaGrassFlag();
      if (Config.isAnimatedSmoke()) {
         String[] var2 = new String[]{"pine.png", "pinecolor.png"};
         birchColormap = loadColormapFromPaths(var0, var2, 256, 256);
         String[] var3 = new String[]{"birch.png", "birchcolor.png"};
         pineColormap = loadColormapFromPaths(var0, var3, 256, 256);
         String[] var4 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
         swampGrassColormap = loadColormapFromPaths(var0, var4, 256, 256);
         String[] var5 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
         swampFoliageColormap = loadColormapFromPaths(var0, var5, 256, 256);
         String[] var6 = new String[]{"sky0.png", "skycolor0.png"};
         skyColormap = loadColormapFromPaths(var0, var6, 256, 256);
         String[] var7 = new String[]{"fog0.png", "fogcolor0.png"};
         fogColormap = loadColormapFromPaths(var0, var7, 256, 256);
         String[] var8 = new String[]{"underwater.png", "underwatercolor.png"};
         underwaterColormap = loadColormapFromPaths(var0, var8, 256, 256);
         String[] var9 = new String[]{"underlava.png", "underlavacolor.png"};
         underLavaColormap = loadColormapFromPaths(var0, var9, 256, 256);
         String[] var10 = new String[]{"redstone.png", "redstonecolor.png"};
         redstoneColormap = loadColormapFromPaths(var0, var10, 16, 1);
         xpOrbColormap = loadColormap(var0 + "xporb.png", -1, -1);
         durabilityColormap = loadColormap(var0 + "durability.png", -1, -1);
         String[] var11 = new String[]{"stem.png", "stemcolor.png"};
         stemColormap = loadColormapFromPaths(var0, var11, 8, 1);
         pumpkinStemColormap = loadColormap(var0 + "pumpkinstem.png", 8, 1);
         melonStemColormap = loadColormap(var0 + "melonstem.png", 8, 1);
         String[] var12 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
         field_Lsg = loadColormapFromPaths(var0, var12, -1, -1);
         Pair var13 = loadLightmapTextures();
         lightmapTextures = (Ус[])var13.getLeft();
         lightmapDimOffset = (Integer)var13.getRight();
         loadColorProperties("optifine/color.properties");
         blockColormapsByBlockId = loadBlockColormaps(new String[]{var0 + "custom/", var0 + "blocks/"}, blockColormaps, 256, 256);
         updateVanillaGrassFlag();
      }
   }

   public static void applyWaterParticleColor(щк var0, В8 var1, double var2, double var4, double var6, BlockRenderContext var8) {
      if (waterColormap != null || blockColormapsByBlockId != null || waterParticleColor >= 0) {
         цМ var9 = new цМ(var2, var4, var6);
         var8.setBlockContext(waterBlockState, var9);
         int var10 = getWaterBlockColor(var1, waterBlockState, var9, var8);
         int var11 = var10 >> 16 & 0xFF;
         int var12 = var10 >> 8 & 0xFF;
         int var13 = var10 & 0xFF;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         float var16 = (float)var13 / 255.0F;
         if (waterParticleColor >= 0) {
            int var17 = waterParticleColor >> 16 & 0xFF;
            int var18 = waterParticleColor >> 8 & 0xFF;
            int var19 = waterParticleColor & 0xFF;
            var14 = (float)var17 / 255.0F;
            var15 = (float)var18 / 255.0F;
            var16 = (float)var19 / 255.0F;
            var14 *= (float)var17 / 255.0F;
            var15 *= (float)var18 / 255.0F;
            var16 *= (float)var19 / 255.0F;
         }

         var0.setColor(var14, var15, var16);
      }
   }

   private static int loadColorProperty(Properties var0, String var1) {
      String var2 = var0.getProperty(var1);
      if (var2 == null) {
         return -1;
      } else {
         var2 = var2.trim();
         int var3 = parseHexColor(var2);
         if (var3 < 0) {
            logWarning("Invalid color: " + var1 + " = " + var2);
            return var3;
         } else {
            logInfo(var1 + " = " + var2);
            return var3;
         }
      }
   }

   private static int getStemColor(йщ var0, O0 var1, цМ var2, BlockRenderContext var3) {
      CustomColormapEntry var4 = stemColormap;
      Лм var5 = var0.getBlock();
      if (var5 == Рщ.PUMPKIN_STEM && pumpkinStemColormap != null) {
         var4 = pumpkinStemColormap;
      }

      if (var5 == Рщ.MELON_STEM && melonStemColormap != null) {
         var4 = melonStemColormap;
      }

      if (var4 == null) {
         return -1;
      } else if (!(var5 instanceof У5)) {
         return -1;
      } else {
         int var6 = (Integer)var0.get(У5.AGE);
         return var4.getFixedColor(var6);
      }
   }

   private static int[] loadIndexedColorArray(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[32];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (String var7 : var0.keySet()) {
         String var8 = var0.getProperty(var7);
         if (var7.startsWith(var2)) {
            String var9 = StringUtil.removePrefix(var7, var2);
            int var10 = Config.parseInt(var9, -1);
            int var11 = parseHexColor(var8);
            if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
               var4[var10] = var11;
               var5++;
            } else {
               logWarning("Invalid color: " + var7 + " = " + var8);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         logInfo(var3 + " colors: " + var5);
         return var4;
      }
   }

   private static int parseHexColor(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         var0 = var0.trim();
         return Integer.parseInt(var0, 16) & 16777215;
      }
   }

   public static int getRedstoneColor(int var0, int var1) {
      if (textCodeColors == null) {
         return var1;
      } else if (var0 >= 0 && var0 < textCodeColors.length) {
         int var2 = textCodeColors[var0];
         return var2 < 0 ? var1 : var2;
      } else {
         return var1;
      }
   }

   private static float[][] saveDyeColorComponents() {
      лЗ[] var0 = лЗ.values();
      float[][] var1 = new float[var0.length][];

      for (int var2 = 0; var2 < var0.length && var2 < var1.length; var2++) {
         лЗ var3 = var0[var2];
         if (var3 != null) {
            var1[var2] = var3.getColorComponentValues();
         }
      }

      return var1;
   }

   public static int getBlockQuadColor(зЦ var0, йщ var1, В8 var2, цМ var3, BlockRenderContext var4) {
      Лм var5 = var1.getBlock();
      йщ var6 = var1;
      if (blockColormapsByBlockId != null) {
         if (!var0.hasTintIndex()) {
            if (var5 == Рщ.GRASS_BLOCK) {
               var6 = dirtBlockState;
            }

            if (var5 == Рщ.REDSTONE_WIRE) {
               return -1;
            }
         }

         if (var5 instanceof Юх && var1.get(Юх.HALF) == Ч_.UPPER) {
            var3 = var3.down();
            var6 = var2.getBlockState(var3);
         }

         CustomColormapEntry var7 = getCustomColormapForBlock(var6);
         if (var7 != null) {
            if (Config.isBiomeBlend() && !var7.isColorMapAbsent()) {
               return getSmoothedBiomeColor(var1, var2, var3, var7, var4.getChunkPos());
            }

            return var7.getColorForBiomePos(var2, var3);
         }
      }

      if (!var0.hasTintIndex()) {
         return -1;
      } else if (var5 == Рщ.LILY_PAD) {
         return getLilyPadColor(var2, var3);
      } else if (var5 == Рщ.REDSTONE_WIRE) {
         return getRedstoneWirePower(var4.getBlockState());
      } else if (var5 instanceof У5) {
         return getStemColor(var1, var2, var3, var4);
      } else if (useVanillaGrassColor) {
         return -1;
      } else {
         RenderSorterInterface var8;
         if (var5 == Рщ.GRASS_BLOCK || var5 == Рщ.TALL_GRASS || var5 instanceof Юх) {
            var8 = foliageProvider;
         } else if (var5 instanceof Юх) {
            var8 = foliageProvider;
            if (var1.get(Юх.HALF) == Ч_.UPPER) {
               var3 = var3.down();
            }
         } else if (var5 instanceof ац) {
            if (var5 == Рщ.OAK_LEAVES) {
               var8 = waterProvider;
            } else if (var5 == Рщ.SPRUCE_LEAVES) {
               var8 = pineProvider;
            } else if (var5 == Рщ.BIRCH_LEAVES) {
               var8 = birchProvider;
            } else {
               var8 = waterProvider;
            }
         } else {
            if (var5 != Рщ.VINE) {
               return -1;
            }

            var8 = waterProvider;
         }

         return Config.isBiomeBlend() && !var8.isColorMapAbsent()
            ? getSmoothedBiomeColor(var1, var2, var3, var8, var4.getChunkPos())
            : var8.getColor(var6, var2, var3);
      }
   }

   public static Ды getUnderwaterColor(В8 var0, double var1, double var3, double var5) {
      return sampleColormapAsVec3(var0, var1, var3, var5, underwaterColormap, foliageColorFactory);
   }

   public static int getItemStackColor(мЕ var0, int var1, int var2) {
      if (var0 == null) {
         return var2;
      } else {
         ф9 var3 = var0.getItem();
         if (var3 == null) {
            return var2;
         } else {
            return var3 instanceof 6Х ? getSpawnEggColor((6Х)var3, var0, var1, var2) : var2;
         }
      }
   }

   private static int getSpawnEggColor(6Х var0, мЕ var1, int var2, int var3) {
      if (spawnEggShellColors == null && spawnEggSpotColors == null) {
         return var3;
      } else {
         1Х var4 = var0.getType(var1.getTag());
         if (var4 == null) {
            return var3;
         } else {
            int var5 = 2У.ENTITY_TYPE.getId(var4);
            if (var5 < 0) {
               return var3;
            } else {
               int[] var6 = var2 == 0 ? spawnEggShellColors : spawnEggSpotColors;
               if (var6 == null) {
                  return var3;
               } else if (var5 >= 0 && var5 < var6.length) {
                  int var7 = var6[var5];
                  return var7 < 0 ? var3 : var7;
               } else {
                  return var3;
               }
            }
         }
      }
   }

   private static int getImageHeight(String var0, int var1) {
      InputStream var2 = Config.openResourceStream(new до(var0));
      if (var2 == null) {
         return var1;
      } else {
         BufferedImage var3 = ImageIO.read(var2);
         var2.close();
         return var3 == null ? var1 : var3.getHeight();
      }
   }

   public static Ды getUnderLavaColor(В8 var0, double var1, double var3, double var5) {
      return sampleColormapAsVec3(var0, var1, var3, var5, underLavaColormap, waterColorFactory);
   }

   private static void logInfo(String var0) {
      Config.log("CustomColors: " + var0);
   }

   private static CustomColormapEntry loadColormapFromPaths(String var0, String[] var1, int var2, int var3) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         String var5 = var1[var4];
         var5 = var0 + var5;
         CustomColormapEntry var6 = loadColormap(var5, var2, var3);
         if (var6 != null) {
            return var6;
         }
      }

      return null;
   }

   private static int getSmoothedBiomeColor(йщ var0, В8 var1, цМ var2, RenderSorterInterface var3, MutableBlockPos var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = var2.getX();
      int var9 = var2.getY();
      int var10 = var2.getZ();
      MutableBlockPos var11 = var4;
      int var12 = Config.getBiomeBlendRadius();
      int var13 = var12 * 2 + 1;
      int var14 = var13 * var13;

      for (int var15 = var8 - var12; var15 <= var8 + var12; var15++) {
         for (int var16 = var10 - var12; var16 <= var10 + var12; var16++) {
            var11.method1687(var15, var9, var16);
            int var17 = var3.getColor(var0, var1, var11);
            var5 += var17 >> 16 & 0xFF;
            var6 += var17 >> 8 & 0xFF;
            var7 += var17 & 0xFF;
         }
      }

      int var18 = var5 / var14;
      int var19 = var6 / var14;
      int var20 = var7 / var14;
      return var18 << 16 | var19 << 8 | var20;
   }

   private static int[] loadPotionColors(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[getMaxEffectId()];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (String var7 : var0.keySet()) {
         String var8 = var0.getProperty(var7);
         if (var7.startsWith(var2)) {
            int var9 = getPotionEffectId(var7);
            int var10 = parseHexColor(var8);
            if (var9 >= 0 && var9 < var4.length && var10 >= 0) {
               var4[var9] = var10;
               var5++;
            } else {
               logWarning("Invalid color: " + var7 + " = " + var8);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         logInfo(var3 + " colors: " + var5);
         return var4;
      }
   }

   private static CustomColormapEntry getCustomColormapForBlock(йщ var0) {
      if (blockColormapsByBlockId == null) {
         return null;
      } else if (!(var0 instanceof йщ)) {
         return null;
      } else {
         йщ var1 = var0;
         int var2 = var0.getBlockId();
         if (var2 >= 0 && var2 < blockColormapsByBlockId.length) {
            CustomColormapEntry[] var3 = blockColormapsByBlockId[var2];
            if (var3 == null) {
               return null;
            } else {
               for (int var4 = 0; var4 < var3.length; var4++) {
                  CustomColormapEntry var5 = var3[var4];
                  if (var5.matchesBlock(var1)) {
                     return var5;
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   public static float[] getFoliageColorComponents(лЗ var0, float[] var1) {
      return getDyeColorForEnum(var0, foliageColorComponents, var1);
   }

   private static Ды getNetherFogColor(Ды var0) {
      return netherFogColor == null ? var0 : netherFogColor;
   }

   private static void logWarning(String var0) {
      Config.warn("CustomColors: " + var0);
   }

   private static void addColormapToList(CustomColormapEntry var0, List var1, int var2) {
      while (var2 >= var1.size()) {
         var1.add(null);
      }

      Object var3 = (List)var1.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         var1.set(var2, var3);
      }

      var3.add(var0);
   }

   public static int getPotionColor(lЭ var0, int var1) {
      int var2 = 0;
      if (var0 != null) {
         var2 = lЭ.getId(var0);
      }

      return getTextCodeColor(var2, var1);
   }

   public static int getXpOrbColor(float var0) {
      if (xpOrbColormap == null) {
         return -1;
      } else {
         int var1 = (int)Math.round((double)((УХ.sin(var0) + 1.0F) * (float)(xpOrbColormap.getPaletteSize() - 1)) / 2.0);
         return xpOrbColormap.getFixedColor(var1);
      }
   }

   private static Ды getEndSkyColor(Ды var0) {
      return endFogColor == null ? var0 : endFogColor;
   }

   public static int getTextCodeColor(int var0, int var1) {
      if (potionColors == null) {
         return var1;
      } else if (var0 >= 0 && var0 < potionColors.length) {
         int var2 = potionColors[var0];
         return var2 < 0 ? var1 : var2;
      } else {
         return var1;
      }
   }

   public static Ды getSkyColor(Ды var0, В8 var1, double var2, double var4, double var6) {
      if (skyColormap == null) {
         return var0;
      } else {
         int var8 = skyColormap.getAveragedColor(var1, var2, var4, var6, 3);
         int var9 = var8 >> 16 & 0xFF;
         int var10 = var8 >> 8 & 0xFF;
         int var11 = var8 & 0xFF;
         float var12 = (float)var9 / 255.0F;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var0.x / 0.5F;
         float var16 = (float)var0.y / 0.66275F;
         float var17 = (float)var0.z;
         var12 *= var15;
         var13 *= var16;
         var14 *= var17;
         return pineColorFactory.update((double)var12, (double)var13, (double)var14);
      }
   }

   private static int[] loadMapColors(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[Чг.COLORS.length];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (String var7 : var0.keySet()) {
         String var8 = var0.getProperty(var7);
         if (var7.startsWith(var2)) {
            String var9 = StringUtil.removePrefix(var7, var2);
            int var10 = getMaterialColorIndex(var9);
            int var11 = parseHexColor(var8);
            if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
               var4[var10] = var11;
               var5++;
            } else {
               logWarning("Invalid color: " + var7 + " = " + var8);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         logInfo(var3 + " colors: " + var5);
         return var4;
      }
   }

   public static void applyPortalParticleColor(щк var0) {
      if (portalParticleColor >= 0) {
         int var1 = portalParticleColor;
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         int var4 = var1 & 0xFF;
         float var5 = (float)var2 / 255.0F;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         var0.setColor(var5, var6, var7);
      }
   }

   private static int getMaterialColorIndex(String var0) {
      if (var0 == null) {
         return -1;
      } else if (var0.equals("air")) {
         return Чг.AIR.colorIndex;
      } else if (var0.equals("grass")) {
         return Чг.GRASS.colorIndex;
      } else if (var0.equals("sand")) {
         return Чг.SAND.colorIndex;
      } else if (var0.equals("cloth")) {
         return Чг.WOOL.colorIndex;
      } else if (var0.equals("tnt")) {
         return Чг.TNT.colorIndex;
      } else if (var0.equals("ice")) {
         return Чг.ICE.colorIndex;
      } else if (var0.equals("iron")) {
         return Чг.IRON.colorIndex;
      } else if (var0.equals("foliage")) {
         return Чг.FOLIAGE.colorIndex;
      } else if (var0.equals("clay")) {
         return Чг.CLAY.colorIndex;
      } else if (var0.equals("dirt")) {
         return Чг.DIRT.colorIndex;
      } else if (var0.equals("stone")) {
         return Чг.STONE.colorIndex;
      } else if (var0.equals("water")) {
         return Чг.WATER.colorIndex;
      } else if (var0.equals("wood")) {
         return Чг.WOOD.colorIndex;
      } else if (var0.equals("quartz")) {
         return Чг.QUARTZ.colorIndex;
      } else if (var0.equals("gold")) {
         return Чг.GOLD.colorIndex;
      } else if (var0.equals("diamond")) {
         return Чг.DIAMOND.colorIndex;
      } else if (var0.equals("lapis")) {
         return Чг.LAPIS.colorIndex;
      } else if (var0.equals("emerald")) {
         return Чг.EMERALD.colorIndex;
      } else if (var0.equals("obsidian")) {
         return Чг.OBSIDIAN.colorIndex;
      } else if (var0.equals("netherrack")) {
         return Чг.NETHERRACK.colorIndex;
      } else if (var0.equals("snow") || var0.equals("white")) {
         return Чг.SNOW.colorIndex;
      } else if (var0.equals("adobe") || var0.equals("orange")) {
         return Чг.ADOBE.colorIndex;
      } else if (var0.equals("magenta")) {
         return Чг.MAGENTA.colorIndex;
      } else if (var0.equals("light_blue") || var0.equals("lightBlue")) {
         return Чг.LIGHT_BLUE.colorIndex;
      } else if (var0.equals("yellow")) {
         return Чг.YELLOW.colorIndex;
      } else if (var0.equals("lime")) {
         return Чг.LIME.colorIndex;
      } else if (var0.equals("pink")) {
         return Чг.PINK.colorIndex;
      } else if (var0.equals("gray")) {
         return Чг.GRAY.colorIndex;
      } else if (var0.equals("silver") || var0.equals("light_gray")) {
         return Чг.LIGHT_GRAY.colorIndex;
      } else if (var0.equals("cyan")) {
         return Чг.CYAN.colorIndex;
      } else if (var0.equals("purple")) {
         return Чг.PURPLE.colorIndex;
      } else if (var0.equals("blue")) {
         return Чг.BLUE.colorIndex;
      } else if (var0.equals("brown")) {
         return Чг.BROWN.colorIndex;
      } else if (var0.equals("green")) {
         return Чг.GREEN.colorIndex;
      } else if (var0.equals("red")) {
         return Чг.RED.colorIndex;
      } else if (var0.equals("black")) {
         return Чг.BLACK.colorIndex;
      } else if (var0.equals("white_terracotta")) {
         return Чг.WHITE_TERRACOTTA.colorIndex;
      } else if (var0.equals("orange_terracotta")) {
         return Чг.ORANGE_TERRACOTTA.colorIndex;
      } else if (var0.equals("magenta_terracotta")) {
         return Чг.MAGENTA_TERRACOTTA.colorIndex;
      } else if (var0.equals("light_blue_terracotta")) {
         return Чг.LIGHT_BLUE_TERRACOTTA.colorIndex;
      } else if (var0.equals("yellow_terracotta")) {
         return Чг.YELLOW_TERRACOTTA.colorIndex;
      } else if (var0.equals("lime_terracotta")) {
         return Чг.LIME_TERRACOTTA.colorIndex;
      } else if (var0.equals("pink_terracotta")) {
         return Чг.PINK_TERRACOTTA.colorIndex;
      } else if (var0.equals("gray_terracotta")) {
         return Чг.GRAY_TERRACOTTA.colorIndex;
      } else if (var0.equals("light_gray_terracotta")) {
         return Чг.LIGHT_GRAY_TERRACOTTA.colorIndex;
      } else if (var0.equals("cyan_terracotta")) {
         return Чг.CYAN_TERRACOTTA.colorIndex;
      } else if (var0.equals("purple_terracotta")) {
         return Чг.PURPLE_TERRACOTTA.colorIndex;
      } else if (var0.equals("blue_terracotta")) {
         return Чг.BLUE_TERRACOTTA.colorIndex;
      } else if (var0.equals("brown_terracotta")) {
         return Чг.BROWN_TERRACOTTA.colorIndex;
      } else if (var0.equals("green_terracotta")) {
         return Чг.GREEN_TERRACOTTA.colorIndex;
      } else if (var0.equals("red_terracotta")) {
         return Чг.RED_TERRACOTTA.colorIndex;
      } else if (var0.equals("black_terracotta")) {
         return Чг.BLACK_TERRACOTTA.colorIndex;
      } else if (var0.equals("crimson_nylium")) {
         return Чг.CRIMSON_NYLIUM.colorIndex;
      } else if (var0.equals("crimson_stem")) {
         return Чг.CRIMSON_STEM.colorIndex;
      } else if (var0.equals("crimson_hyphae")) {
         return Чг.CRIMSON_HYPHAE.colorIndex;
      } else if (var0.equals("warped_nylium")) {
         return Чг.WARPED_NYLIUM.colorIndex;
      } else if (var0.equals("warped_stem")) {
         return Чг.WARPED_STEM.colorIndex;
      } else if (var0.equals("warped_hyphae")) {
         return Чг.WARPED_HYPHAE.colorIndex;
      } else {
         return var0.equals("warped_wart_block") ? Чг.WARPED_WART.colorIndex : -1;
      }
   }

   private static void registerColormapBlocks(CustomColormapEntry var0, List var1) {
      int[] var2 = var0.getBlockIds();
      if (var2 != null && var2.length > 0) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            int var4 = var2[var3];
            if (var4 < 0) {
               logWarning("Invalid block ID: " + var4);
            } else {
               addColormapToList(var0, var1, var4);
            }
         }
      } else {
         logWarning("No match blocks: " + Config.joinIntArray(var2));
      }
   }

   public static void init() {
      paletteFormat = "vanilla";
      waterColormap = null;
      birchColormap = null;
      pineColormap = null;
      swampFoliageColormap = null;
      swampGrassColormap = null;
      blockColormaps = null;
      blockColormapsByBlockId = (CustomColormapEntry[][])null;
      skyColormap = null;
      pineColorFactory = new SmoothPositionTracker();
      fogColormap = null;
      birchColorFactory = new SmoothPositionTracker();
      underwaterColormap = null;
      foliageColorFactory = new SmoothPositionTracker();
      underLavaColormap = null;
      waterColorFactory = new SmoothPositionTracker();
      lightmapTextures = null;
      lightmapDimOffset = 0;
      redstoneColormap = null;
      xpOrbColormap = null;
      xpOrbTime = -1;
      durabilityColormap = null;
      stemColormap = null;
      melonStemColormap = null;
      pumpkinStemColormap = null;
      field_Lsg = null;
      useVanillaGrassColor = true;
      waterParticleColor = -1;
      portalParticleColor = -1;
      lilyPadColor = -1;
      xpBarTextColor = -1;
      bossTextColor = -1;
      signTextColor = -1;
      field_Lsg2 = null;
      netherFogColor = null;
      endFogColor = null;
      spawnEggShellColors = null;
      spawnEggSpotColors = null;
      grassColorComponents = (float[][])null;
      foliageColorComponents = (float[][])null;
      textCodeColors = null;
      mapColors = null;
      dyeColorComponents = (float[][])null;
      potionColors = null;
      dirtBlockState = Рщ.DIRT.getDefaultState();
      waterBlockState = Рщ.WATER.getDefaultState();
      random = new Random();
      foliageProvider = new GrassColorProvider();
      waterProvider = new CustomFoliageColorProvider();
      pineProvider = new SpruceFoliageColorProvider();
      birchProvider = new BirchFoliageColorProvider();
      grassProvider = new WaterColorProvider();
   }

   private static int loadFirstColorProperty(Properties var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         int var4 = loadColorProperty(var0, var3);
         if (var4 >= 0) {
            return var4;
         }
      }

      return -1;
   }

   private static Ды getEndFogColor(Ды var0) {
      return field_Lsg2 == null ? var0 : field_Lsg2;
   }

   private static CustomColormapEntry[][] buildBlockColormapArray(List var0) {
      CustomColormapEntry[][] var1 = new CustomColormapEntry[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            CustomColormapEntry[] var4 = var3.toArray(new CustomColormapEntry[var3.size()]);
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static CustomColormapEntry[] loadPaletteBlockColormaps(Properties var0, String var1) {
      ArrayList var2 = new ArrayList();
      String var3 = "palette.block.";
      HashMap var4 = new HashMap();

      for (String var6 : var0.keySet()) {
         String var7 = var0.getProperty(var6);
         if (var6.startsWith(var3)) {
            var4.put(var6, var7);
         }
      }

      String[] var16 = var4.keySet().toArray(new String[var4.size()]);

      for (int var17 = 0; var17 < var16.length; var17++) {
         String var18 = var16[var17];
         String var8 = var0.getProperty(var18);
         logInfo("Block palette: " + var18 + " = " + var8);
         String var9 = var18.substring(var3.length());
         String var10 = TextureUtils.getParentPath(var1);
         var9 = TextureUtils.resolveRelativePath(var9, var10);
         CustomColormapEntry var11 = loadColormap(var9, 256, 256);
         if (var11 == null) {
            logWarning("Colormap not found: " + var9);
         } else {
            PropertyValueParser var12 = new PropertyValueParser("CustomColors");
            BlockFilter[] var13 = var12.parseBlockEntries(var8);
            if (var13 != null && var13.length > 0) {
               for (int var14 = 0; var14 < var13.length; var14++) {
                  BlockFilter var15 = var13[var14];
                  var11.addMatchBlock(var15);
               }

               var2.add(var11);
            } else {
               logWarning("Invalid match blocks: " + var8);
            }
         }
      }

      return var2.size() <= 0 ? null : var2.toArray(new CustomColormapEntry[var2.size()]);
   }

   public static CustomColormapEntry loadColormap(String var0, int var1, int var2) {
      до var3 = new до(var0);
      if (!Config.hasResource(var3)) {
         return null;
      } else {
         logInfo("Colormap " + var0);
         诶ы var4 = new 诶ы();
         String var5 = StringUtil.replaceIfEndsWith(var0, ".png", ".properties");
         до var6 = new до(var5);
         if (Config.hasResource(var6)) {
            InputStream var7 = Config.openResourceStream(var6);
            var4.load(var7);
            var7.close();
            logInfo("Colormap properties: " + var5);
         } else {
            var4.put("format", paletteFormat);
            var4.put("source", var0);
            var5 = var0;
         }

         CustomColormapEntry var8 = new CustomColormapEntry(var4, var5, var1, var2, paletteFormat);
         return !var8.validateSource(var5) ? null : var8;
      }
   }

   private static Ды loadColorPropertyAsVec3(Properties var0, String var1) {
      int var2 = loadColorProperty(var0, var1);
      if (var2 < 0) {
         return null;
      } else {
         int var3 = var2 >> 16 & 0xFF;
         int var4 = var2 >> 8 & 0xFF;
         int var5 = var2 & 0xFF;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         float var8 = (float)var5 / 255.0F;
         return new Ды((double)var6, (double)var7, (double)var8);
      }
   }

   public static int getDurabilityColor(float var0, int var1) {
      if (durabilityColormap == null) {
         return var1;
      } else {
         int var2 = (int)(var0 * (float)durabilityColormap.getPaletteSize());
         return durabilityColormap.getFixedColor(var2);
      }
   }

   private static int[] saveMapColors() {
      Чг[] var0 = Чг.COLORS;
      int[] var1 = new int[var0.length];
      Arrays.fill(var1, -1);

      for (int var2 = 0; var2 < var0.length && var2 < var1.length; var2++) {
         Чг var3 = var0[var2];
         if (var3 != null) {
            var1[var2] = var3.colorValue;
         }
      }

      return var1;
   }

   private static int getPotionEffectId(String var0) {
      if (var0.equals("potion.water")) {
         return 0;
      } else {
         var0 = StringUtil.replaceIfStartsWith(var0, "potion.", "effect.");
         String var1 = StringUtil.replaceIfStartsWith(var0, "effect.", "effect.minecraft.");

         for (до var3 : 2У.EFFECTS.keySet()) {
            lЭ var4 = бк.Д(var3);
            if (var4.getName().equals(var0)) {
               return lЭ.getId(var4);
            }

            if (var4.getName().equals(var1)) {
               return lЭ.getId(var4);
            }
         }

         return -1;
      }
   }

   private static void loadColorProperties(String var0) {
      до var1 = new до(var0);
      InputStream var2 = Config.openResourceStream(var1);
      if (var2 != null) {
         logInfo("Loading " + var0);
         诶ы var3 = new 诶ы();
         var3.load(var2);
         var2.close();
         waterParticleColor = loadFirstColorProperty(var3, new String[]{"particle.water", "drop.water"});
         portalParticleColor = loadColorProperty(var3, "particle.portal");
         lilyPadColor = loadColorProperty(var3, "lilypad");
         xpBarTextColor = loadColorProperty(var3, "text.xpbar");
         bossTextColor = loadColorProperty(var3, "text.boss");
         signTextColor = loadColorProperty(var3, "text.sign");
         field_Lsg2 = loadColorPropertyAsVec3(var3, "fog.nether");
         netherFogColor = loadColorPropertyAsVec3(var3, "fog.end");
         endFogColor = loadColorPropertyAsVec3(var3, "sky.end");
         blockColormaps = loadPaletteBlockColormaps(var3, var0);
         spawnEggShellColors = loadSpawnEggColors(var3, var0, "egg.shell.", "Spawn egg shell");
         spawnEggSpotColors = loadSpawnEggColors(var3, var0, "egg.spots.", "Spawn egg spot");
         grassColorComponents = loadDyeColors(var3, var0, "collar.", "Wolf collar");
         foliageColorComponents = loadDyeColors(var3, var0, "sheep.", "Sheep");
         textCodeColors = loadIndexedColorArray(var3, var0, "text.code.", "Text");
         int[] var4 = loadMapColors(var3, var0, "map.", "Map");
         if (var4 != null) {
            if (mapColors == null) {
               mapColors = saveMapColors();
            }

            applyMapColors(var4);
         }

         float[][] var5 = loadDyeColors(var3, var0, "dye.", "Dye");
         if (var5 != null) {
            if (dyeColorComponents == null) {
               dyeColorComponents = saveDyeColorComponents();
            }

            applyDyeColors(var5);
         }

         potionColors = loadPotionColors(var3, var0, "potion.", "Potion");
         xpOrbTime = Config.parseInt(var3.getProperty("xporb.time"), -1);
      }
   }

   public static void updateVanillaGrassFlag() {
      useVanillaGrassColor = pineColormap == null
         && birchColormap == null
         && swampGrassColormap == null
         && swampFoliageColormap == null
         && Config.isSwampColors();
   }

   private static CustomColormapEntry[][] loadBlockColormaps(String[] var0, CustomColormapEntry[] var1, int var2, int var3) {
      String[] var4 = юп.9(var0, new String[]{".properties"});
      Arrays.sort(var4);
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var4.length; var6++) {
         String var7 = var4[var6];
         logInfo("Block colormap: " + var7);
         до var8 = new до("minecraft", var7);
         InputStream var9 = Config.openResourceStream(var8);
         if (var9 == null) {
            logWarning("File not found: " + var7);
         } else {
            诶ы var10 = new 诶ы();
            var10.load(var9);
            var9.close();
            CustomColormapEntry var11 = new CustomColormapEntry(var10, var7, var2, var3, paletteFormat);
            if (var11.validateSource(var7) && var11.validateBlocks(var7)) {
               registerColormapBlocks(var11, var5);
            }
         }
      }

      if (var1 != null) {
         for (int var12 = 0; var12 < var1.length; var12++) {
            CustomColormapEntry var13 = var1[var12];
            registerColormapBlocks(var13, var5);
         }
      }

      return var5.size() <= 0 ? (CustomColormapEntry[][])null : buildBlockColormapArray(var5);
   }

   public static Ды getFogColorOverworld(Ды var0, Вг var1, ЪЮ var2, float var3) {
      西ж var4 = 西ж.getInstance();
      if (DimensionUtil.isNether(var1)) {
         return getEndFogColor(var0);
      } else if (DimensionUtil.isOverworld(var1)) {
         return getFogColorNether(var0, var4.world, var2.getPosX(), var2.getPosY() + 1.0, var2.getPosZ());
      } else {
         return DimensionUtil.isEnd(var1) ? getNetherFogColor(var0) : var0;
      }
   }

   private static int getRedstoneWirePower(йщ var0) {
      if (redstoneColormap == null) {
         return -1;
      } else {
         int var1 = getRedstonePower(var0, 15);
         return redstoneColormap.getFixedColor(var1);
      }
   }

   private static int[] loadSpawnEggColors(Properties var0, String var1, String var2, String var3) {
      ArrayList var4 = new ArrayList();
      Set var5 = var0.keySet();
      int var6 = 0;

      for (String var8 : var5) {
         String var9 = var0.getProperty(var8);
         if (var8.startsWith(var2)) {
            String var10 = StringUtil.removePrefix(var8, var2);
            int var11 = Ыл.з(var10);
            if (var11 < 0) {
               var11 = Ыл.Е(new до(var10).toString());
            }

            if (var11 < 0) {
               logWarning("Invalid spawn egg name: " + var8);
            } else {
               int var12 = parseHexColor(var9);
               if (var12 < 0) {
                  logWarning("Invalid spawn egg color: " + var8 + " = " + var9);
               } else {
                  while (var4.size() <= var11) {
                     var4.add(-1);
                  }

                  var4.set(var11, var12);
                  var6++;
               }
            }
         }
      }

      if (var6 <= 0) {
         return null;
      } else {
         logInfo(var3 + " colors: " + var6);
         int[] var13 = new int[var4.size()];

         for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] = (Integer)var4.get(var14);
         }

         return var13;
      }
   }

   private static float[] getDyeColorForEnum(лЗ var0, float[][] var1, float[] var2) {
      if (var1 == null) {
         return var2;
      } else if (var0 == null) {
         return var2;
      } else {
         float[] var3 = var1[var0.ordinal()];
         return var3 == null ? var2 : var3;
      }
   }

   public static int getXpBarTextColor(int var0) {
      return xpBarTextColor < 0 ? var0 : xpBarTextColor;
   }

   public static Ды sampleColormapAsVec3(В8 var0, double var1, double var3, double var5, CustomColormapEntry var7, SmoothPositionTracker var8) {
      if (var7 == null) {
         return null;
      } else {
         int var9 = var7.getAveragedColor(var0, var1, var3, var5, 3);
         int var10 = var9 >> 16 & 0xFF;
         int var11 = var9 >> 8 & 0xFF;
         int var12 = var9 & 0xFF;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         return var8.update((double)var13, (double)var14, (double)var15);
      }
   }

   public static boolean applyLightmapColor(Э诶 var0, float var1, Н3 var2, boolean var3, float var4) {
      if (var0 == null) {
         return false;
      } else if (lightmapTextures == null) {
         return false;
      } else {
         int var5 = DimensionUtil.getDimensionOrdinal(var0);
         int var6 = var5 - lightmapDimOffset;
         if (var6 >= 0 && var6 < lightmapTextures.length) {
            Ус var7 = lightmapTextures[var6];
            return var7 == null ? false : var7.Х(var0, var1, var2, var3, var4);
         } else {
            return false;
         }
      }
   }

   private static Ды getFogColorNether(Ды var0, В8 var1, double var2, double var4, double var6) {
      if (fogColormap == null) {
         return var0;
      } else {
         int var8 = fogColormap.getAveragedColor(var1, var2, var4, var6, 3);
         int var9 = var8 >> 16 & 0xFF;
         int var10 = var8 >> 8 & 0xFF;
         int var11 = var8 & 0xFF;
         float var12 = (float)var9 / 255.0F;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var0.x / 0.753F;
         float var16 = (float)var0.y / 0.8471F;
         float var17 = (float)var0.z;
         var12 *= var15;
         var13 *= var16;
         var14 *= var17;
         return birchColorFactory.update((double)var12, (double)var13, (double)var14);
      }
   }

   public static void applyRedstoneParticleColor(щк var0, В8 var1, double var2, double var4, double var6) {
      if (redstoneColormap != null) {
         йщ var8 = var1.getBlockState(new цМ(var2, var4, var6));
         int var9 = getRedstonePower(var8, 15);
         int var10 = redstoneColormap.getFixedColor(var9);
         int var11 = var10 >> 16 & 0xFF;
         int var12 = var10 >> 8 & 0xFF;
         int var13 = var10 & 0xFF;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         float var16 = (float)var13 / 255.0F;
         var0.setColor(var14, var15, var16);
      }
   }

   public static int getBossBarTextColor(int var0) {
      return bossTextColor < 0 ? var0 : bossTextColor;
   }

   public static int getSignTextColor(int var0) {
      if (var0 != 0) {
         return var0;
      } else {
         return signTextColor < 0 ? var0 : signTextColor;
      }
   }

   private static Pair loadLightmapTextures() {
      String var0 = "optifine/lightmap/world";
      String var1 = ".png";
      String[] var2 = юп.9(var0, var1);
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         String var6 = StringUtil.replaceSingle(var5, var0, var1);
         int var7 = Config.parseInt(var6, Integer.MIN_VALUE);
         if (var7 == Integer.MIN_VALUE) {
            logWarning("Invalid dimension ID: " + var6 + ", path: " + var5);
         } else {
            var3.put(var7, var5);
         }
      }

      Set var21 = var3.keySet();
      Integer[] var22 = var21.toArray(new Integer[var21.size()]);
      Arrays.sort(var22);
      if (var22.length <= 0) {
         return new ImmutablePair((Ус[])null, 0);
      } else {
         int var23 = var22[0];
         int var24 = var22[var22.length - 1];
         int var8 = var24 - var23 + 1;
         CustomColormapEntry[] var9 = new CustomColormapEntry[var8];

         for (int var10 = 0; var10 < var22.length; var10++) {
            Integer var11 = var22[var10];
            String var12 = (String)var3.get(var11);
            CustomColormapEntry var13 = loadColormap(var12, -1, -1);
            if (var13 != null) {
               if (var13.getWidth() < 16) {
                  logWarning("Invalid lightmap width: " + var13.getWidth() + ", path: " + var12);
               } else {
                  int var14 = var11 - var23;
                  var9[var14] = var13;
               }
            }
         }

         Ус[] var25 = new Ус[var9.length];

         for (int var26 = 0; var26 < var9.length; var26++) {
            CustomColormapEntry var27 = var9[var26];
            if (var27 != null) {
               String var28 = var27.source;
               String var29 = var27.namespace;
               CustomColormapEntry var15 = loadColormap(var29 + "/" + var28 + "_rain.png", -1, -1);
               CustomColormapEntry var16 = loadColormap(var29 + "/" + var28 + "_thunder.png", -1, -1);
               lг var17 = new lг(var27);
               lг var18 = var15 != null ? new lг(var15) : null;
               lг var19 = var16 != null ? new lг(var16) : null;
               Ус var20 = new Ус(var17, var18, var19);
               var25[var26] = var20;
            }
         }

         return new ImmutablePair(var25, var23);
      }
   }

   private static int getLilyPadColor(В8 var0, цМ var1) {
      return lilyPadColor < 0 ? getBlockColors().getColor(Рщ.LILY_PAD.getDefaultState(), var0, var1, 0) : lilyPadColor;
   }

   private static int getRedstonePower(йщ var0, int var1) {
      Лм var2 = var0.getBlock();
      if (!(var2 instanceof уФ)) {
         return var1;
      } else {
         Comparable var3 = var0.get(уФ.POWER);
         if (!(var3 instanceof Integer)) {
            return var1;
         } else {
            Integer var4 = (Integer)var3;
            return var4;
         }
      }
   }

   public static int getWaterBlockColor(В8 var0, йщ var1, цМ var2, BlockRenderContext var3) {
      Лм var4 = var1.getBlock();
      Object var5 = getCustomColormapForBlock(var1);
      if (var5 == null && var1.getMaterial() == щЩ.WATER) {
         var5 = grassProvider;
      }

      if (var5 == null) {
         return getBlockColors().getColor(var1, var0, var2, 0);
      } else {
         return Config.isBiomeBlend() && !((RenderSorterInterface)var5).isColorMapAbsent()
            ? getSmoothedBiomeColor(var1, var0, var2, (RenderSorterInterface)var5, var3.getChunkPos())
            : ((RenderSorterInterface)var5).getColor(var1, var0, var2);
      }
   }

   public static void applyMyceliumParticleColor(щк var0) {
      if (field_Lsg != null) {
         int var1 = field_Lsg.getRandomColor();
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         int var4 = var1 & 0xFF;
         float var5 = (float)var2 / 255.0F;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         var0.setColor(var5, var6, var7);
      }
   }

   public static Ды getSkyColorNether(Ды var0, Вг var1, ЪЮ var2, float var3) {
      西ж var4 = 西ж.getInstance();
      if (DimensionUtil.isOverworld(var1)) {
         return getSkyColor(var0, var4.world, var2.getPosX(), var2.getPosY() + 1.0, var2.getPosZ());
      } else {
         return DimensionUtil.isEnd(var1) ? getEndSkyColor(var0) : var0;
      }
   }

   private static String loadStringProperty(String var0, String var1, String[] var2, String var3) {
      до var4 = new до(var0);
      InputStream var5 = Config.openResourceStream(var4);
      if (var5 == null) {
         return var3;
      } else {
         诶ы var6 = new 诶ы();
         var6.load(var5);
         var5.close();
         String var7 = var6.getProperty(var1);
         if (var7 == null) {
            return var3;
         } else {
            List var8 = Arrays.asList(var2);
            if (!var8.contains(var7)) {
               logWarning("Invalid value: " + var1 + "=" + var7);
               logWarning("Expected values: " + Config.joinObjects(var2));
               return var3;
            } else {
               logInfo(var1 + "=" + var7);
               return var7;
            }
         }
      }
   }
}
