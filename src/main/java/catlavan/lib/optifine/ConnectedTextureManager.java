package catlavan.lib.optifine;

import catlavan.render.BetterGrassRenderer;
import catlavan.render.BlockRenderContext;
import catlavan.render.CtmProperties;
import catlavan.render.ShaderRenderFilter;
import catlavan.util.BiomeRegistry;
import catlavan.util.BlockStateList;
import catlavan.util.EnumSwitchTable;
import catlavan.util.StringUtil;
import java.io.InputStream;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import sg.1У;
import sg.7Т;
import sg.O0;
import sg._ш;
import sg.А5;
import sg.БЕ;
import sg.В8;
import sg.ЕВ;
import sg.Ж诶;
import sg.Лм;
import sg.Рщ;
import sg.УI;
import sg.Фн;
import sg.ХЕ;
import sg.ЩС;
import sg.ЬВ;
import sg.ЬН;
import sg.до;
import sg.зЦ;
import sg.йБ;
import sg.йщ;
import sg.ки;
import sg.лЗ;
import sg.цМ;
import sg.щ9;
import sg.ыЦ;
import sg.юК;
import sg.юп;
import sg.弟l;
import sg.弟l$ы;
import sg.西ж;
import sg.诶ы;

public class ConnectedTextureManager implements Constable, Comparable {
   static CtmProperties[][] blockCtmProperties;
   static CtmProperties[][] tileCtmProperties;
   static до field_Lsg;
   static Фн registeredSprite;
   static Map[][] multiSpriteRemapCache;
   юК[] downNeighbors;
   юК[] upNeighbors;
   юК[] northNeighbors;
   юК[] southNeighbors;
   юК[] westNeighbors;
   юК[] eastNeighbors;
   static Map[] faceSpriteCache;
   Random random;
   юК[] downDiagNeighbors;
   юК[] upDiagNeighbors;
   юК[] northDiagNeighbors;
   юК[] southDiagNeighbors;
   юК[] westDiagNeighbors;
   юК[] eastDiagNeighbors;
   static Map[] quadSpriteCache;
   йщ airBlockState;
   static boolean hasMultipassCtm = false;
   static Фн DEFAULT_SPRITE;

   public static void init(ХЕ var0) {
      loadCtmSprites(blockCtmProperties, var0);
      loadCtmSprites(tileCtmProperties, var0);
      registeredSprite = getMissingCtmSprite(var0, field_Lsg);
   }

   protected static Map[][] getMultiSpriteRemapCache() {
      return multiSpriteRemapCache;
   }

   private static boolean matchesNeighborBlock(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, Фн var5, int var6) {
      йщ var7 = var1.getBlockState(var3);
      if (!isBlockSuitable(var7, var1, var3)) {
         return false;
      } else if (var0.connectBlocks != null && !ShaderRenderFilter.matchesBlockMetaArray(var7.getBlockId(), var7.getMetadata(), var0.connectBlocks)) {
         return false;
      } else {
         if (var0.connectTileSprites != null) {
            Фн var8 = getNeighborSprite(var1, var2, var3, var7, var4);
            if (!Config.method5591(var8, var0.connectTileSprites)) {
               return false;
            }
         }

         цМ var10 = var3.offset(intToFacing(var4));
         йщ var9 = var1.getBlockState(var10);
         if (var9.isOpaqueCube(var1, var10)) {
            return false;
         } else {
            return var4 == 1 && var9.getBlock() == Рщ.SNOW ? false : !matchesNeighborMaterial(var0, var1, var2, var3, var7, var4, var5, var6);
         }
      }
   }

   private static Фн getCtmSpriteVertical(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7) {
      Фн[] var8 = var0.tileSprites;
      Фн var9 = getCtmSpriteHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         Фн var10 = getCtmSpriteFull(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var10 == var8[0]) {
            return var8[4];
         } else if (var10 == var8[1]) {
            return var8[5];
         } else {
            return var10 == var8[2] ? var8[6] : var10;
         }
      }
   }

   private static зЦ remapQuadSprite(зЦ var0, Фн var1) {
      int[] var2 = (int[])var0.getVertexData().clone();
      Фн var3 = var0.getSprite();

      for (int var4 = 0; var4 < 4; var4++) {
         remapVertexUv(var2, var4, var3, var1);
      }

      return new зЦ(var2, var0.getTintIndex(), var0.getFace(), var1, var0.applyDiffuseLighting());
   }

   private static synchronized зЦ[] getCtmQuadsFullCtm(
      CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, зЦ var6, int var7, BlockRenderContext var8
   ) {
      Фн var9 = var6.getSprite();
      int var10 = getFullCtmIndex(var0, var1, var2, var3, var4, var5, var9, var7, var8);
      return ыЦ.必(var10, var0, var5, var6, var8);
   }

   private static 弟l intToFacing(int var0) {
      switch (var0) {
         case 0:
            return 弟l.DOWN;
         case 1:
            return 弟l.UP;
         case 2:
            return 弟l.NORTH;
         case 3:
            return 弟l.SOUTH;
         case 4:
            return 弟l.WEST;
         case 5:
            return 弟l.EAST;
         default:
            return 弟l.UP;
      }
   }

   private static зЦ[] getCtmQuadsChunk(CtmProperties var0, В8 var1, йщ var2, цМ var3, int var4, зЦ var5, int var6, BlockRenderContext var7) {
      int var8 = 0;
      int var9 = var2.getMetadata();
      Лм var10 = var2.getBlock();
      if (var10 instanceof ЬВ) {
         var8 = getLogAxisOffset(var2);
      }

      if (!var0.matchesBlockAndMeta(var2.getBlockId(), var9)) {
         return null;
      } else {
         if (var4 >= 0 && var0.connectType != 63) {
            int var11 = var4;
            if (var8 != 0) {
               var11 = remapSideForLogAxis(var4, var8);
            }

            if ((1 << var11 & var0.connectType) == 0) {
               return null;
            }
         }

         int var13 = var3.getY();
         if (var0.heights != null && !var0.heights.В(var13)) {
            return null;
         } else {
            if (var0.matchBlockStates != null) {
               1У var12 = BiomeRegistry.getBiomeAt(var1, var3);
               if (!var0.matchesBlockState(var12)) {
                  return null;
               }
            }

            if (var0.nameSprite != null) {
               String var14 = щ9.у(var1, var3);
               if (!var0.nameSprite.ь(var14)) {
                  return null;
               }
            }

            Фн var15 = var5.getSprite();
            switch (var0.field_I) {
               case 1:
                  return getCtmQuadsMultipass(getCtmSprite(var0, var1, var2, var3, var8, var4, var15, var9, var7), var5, var7);
               case 2:
                  return getCtmQuadsMultipass(getCtmSpriteHorizontal(var0, var1, var2, var3, var8, var4, var15, var9), var5, var7);
               case 3:
                  return getCtmQuadsMultipass(getCtmSpriteHorizontalVertical(var0, var1, var2, var3, var8, var4, var15, var9), var5, var7);
               case 4:
                  return getCtmQuadsMultipass(getCtmSpriteRandom(var0, var1, var2, var3, var4), var5, var7);
               case 5:
                  return getCtmQuadsMultipass(getCtmSpriteTiled(var0, var3, var4), var5, var7);
               case 6:
                  return getCtmQuadsMultipass(getCtmSpriteFull(var0, var1, var2, var3, var8, var4, var15, var9), var5, var7);
               case 7:
                  return getCtmQuadsMultipass(getFirstCtmSprite(var0), var5, var7);
               case 8:
                  return getCtmQuadsMultipass(getCtmSpriteVertical(var0, var1, var2, var3, var8, var4, var15, var9), var5, var7);
               case 9:
                  return getCtmQuadsMultipass(getCtmSpriteVerticalHorizontal(var0, var1, var2, var3, var8, var4, var15, var9), var5, var7);
               case 10:
                  if (var6 == 0) {
                     return getCtmQuadsFullCtm(var0, var1, var2, var3, var8, var4, var5, var9, var7);
                  }
               default:
                  return null;
               case 11:
                  return getCtmQuadsOverlay(var0, var1, var2, var3, var8, var4, var5, var9, var7);
               case 12:
                  return getCtmQuadsGlass(var0, var5, var7);
               case 13:
                  return applyCtmToQuad(var0, var1, var2, var3, var4, var5, var7);
               case 14:
                  return getCtmQuadsFixed(var0, var3, var4, var5, var7);
               case 15:
                  return getCtmQuadsHorizontal(var0, var1, var2, var3, var8, var4, var5, var9, var7);
            }
         }
      }
   }

   private static юК[] getNeighborOffsets(int var0, int var1) {
      switch (var0) {
         case 0:
            return downNeighbors;
         case 1:
            return upNeighbors;
         case 2:
            return northNeighbors;
         case 3:
            return southNeighbors;
         case 4:
            return westNeighbors;
         case 5:
            return eastNeighbors;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   private static int getLogAxisOffset(йщ var0) {
      弟l$ы var1 = (弟l$ы)var0.get(ЬВ.AXIS);
      switch (EnumSwitchTable.field_I[var1.ordinal()]) {
         case 1:
            return 2;
         case 2:
            return 1;
         default:
            return 0;
      }
   }

   private static Фн getCtmSprite(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7, BlockRenderContext var8) {
      int var9 = getFullCtmIndex(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      return var0.tileSprites[var9];
   }

   private static synchronized зЦ getCachedQuadForFaceRotation(Фн var0, зЦ var1, int var2) {
      if (faceSpriteCache == null) {
         return null;
      } else if (var0 == null) {
         return null;
      } else {
         int var3 = var0.getIndexInMap();
         if (var3 >= 0 && var3 < faceSpriteCache.length) {
            Object var4 = faceSpriteCache[var3];
            if (var4 == null) {
               var4 = new EnumMap<>(弟l.class);
               faceSpriteCache[var3] = (Map)var4;
            }

            弟l var5 = var1.getFace();
            зЦ var6 = (зЦ)var4.get(var5);
            if (var6 == null) {
               var6 = ЕВ.6(var5, var0, var2);
               var4.put(var5, var6);
            }

            return var6;
         } else {
            return null;
         }
      }
   }

   private static void registerBlockCtmProps(CtmProperties var0, List var1) {
      if (var0.matchBlocks != null) {
         for (int var2 = 0; var2 < var0.matchBlocks.length; var2++) {
            int var3 = var0.matchBlocks[var2].getBlockId();
            if (var3 < 0) {
               Config.warn("Invalid block ID: " + var3);
            } else {
               addCtmPropToList(var0, var1, var3);
            }
         }
      }
   }

   private static String[] getDefaultCtmPaths() {
      ArrayList var0 = new ArrayList();
      addDefaultCtmEntry(var0, "textures/block/glass.png", "20_glass/glass.properties");
      addDefaultCtmEntry(var0, "textures/block/glass.png", "20_glass/glass_pane.properties");
      addDefaultCtmEntry(var0, "textures/block/bookshelf.png", "30_bookshelf/bookshelf.properties");
      addDefaultCtmEntry(var0, "textures/block/sandstone.png", "40_sandstone/sandstone.properties");
      addDefaultCtmEntry(var0, "textures/block/red_sandstone.png", "41_red_sandstone/red_sandstone.properties");
      String[] var1 = new String[]{
         "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
      };

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         String var4 = StringUtil.padLeft(var2 + "", 2, '0');
         addDefaultCtmEntry(var0, "textures/block/" + var3 + "_stained_glass.png", var4 + "_glass_" + var3 + "/glass_" + var3 + ".properties");
         addDefaultCtmEntry(var0, "textures/block/" + var3 + "_stained_glass.png", var4 + "_glass_" + var3 + "/glass_pane_" + var3 + ".properties");
      }

      return var0.toArray(new String[var0.size()]);
   }

   private static CtmProperties[][] listToCtmArray(List var0) {
      CtmProperties[][] var1 = new CtmProperties[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            CtmProperties[] var4 = var3.toArray(new CtmProperties[var3.size()]);
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static Фн getCtmSpriteHorizontalVertical(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7) {
      boolean var8 = false;
      switch (var4) {
         case 0:
            if (var5 == 1 || var5 == 0) {
               return null;
            }

            var8 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            break;
         case 1:
            if (var5 == 3 || var5 == 2) {
               return null;
            }

            var8 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            break;
         case 2:
            if (var5 == 5 || var5 == 4) {
               return null;
            }

            var8 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
      }

      return var8 ? var0.tileSprites[0] : null;
   }

   private static void swapBooleans(int var0, int var1, boolean[] var2) {
      boolean var3 = var2[var0];
      var2[var0] = var2[var1];
      var2[var1] = var3;
   }

   private static boolean checkNeighborMatchCtm(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, Фн var5, int var6) {
      йщ var7 = var1.getBlockState(var3);
      return matchesNeighborMaterial(var0, var1, var2, var3, var7, var4, var5, var6);
   }

   private static зЦ[] getCtmQuadsHorizontal(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, зЦ var6, int var7, BlockRenderContext var8) {
      if (!var6.isFullQuad()) {
         return null;
      } else {
         BlockStateList var9 = var8.getRenderTypeBuffer(var0.layer);
         Фн var11 = getCtmSprite(var0, var1, var2, var3, var4, var5, var6.getSprite(), var7, var8);
         if (var11 != null) {
            var9.add(getCachedQuadForFaceRotation(var11, var6, var0.tintIndex), var0.tintBlock);
         }

         Object var10 = null;
         if (var9.size() > 0) {
            var8.setHasOverlay(true);
         }

         return (зЦ[])var10;
      }
   }

   private static boolean hasMultipassConflict() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < tileCtmProperties.length; var1++) {
         CtmProperties[] var2 = tileCtmProperties[var1];
         if (var2 != null) {
            var0.addAll(Arrays.asList(var2));
         }
      }

      for (int var6 = 0; var6 < blockCtmProperties.length; var6++) {
         CtmProperties[] var8 = blockCtmProperties[var6];
         if (var8 != null) {
            var0.addAll(Arrays.asList(var8));
         }
      }

      CtmProperties[] var7 = var0.toArray(new CtmProperties[var0.size()]);
      HashSet var9 = new HashSet();
      HashSet var3 = new HashSet();

      for (int var4 = 0; var4 < var7.length; var4++) {
         CtmProperties var5 = var7[var4];
         if (var5.matchTileSprites != null) {
            var9.addAll(Arrays.asList(var5.matchTileSprites));
         }

         if (var5.tileSprites != null) {
            var3.addAll(Arrays.asList(var5.tileSprites));
         }
      }

      var9.retainAll(var3);
      return !var9.isEmpty();
   }

   private static Фн getCtmSpriteFull(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7) {
      boolean var8 = false;
      boolean var9 = false;
      switch (var4) {
         case 0:
            if (var5 == 1) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            } else if (var5 == 0) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            } else {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            }
            break;
         case 1:
            if (var5 == 3) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            } else if (var5 == 2) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            } else {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            }
            break;
         case 2:
            if (var5 == 5) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            } else if (var5 == 4) {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            } else {
               var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
               var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.tileSprites[var10];
   }

   private static Фн getMissingCtmSprite(ХЕ var0, до var1) {
      Фн var2 = var0.getSprite(var1);
      if (var2 == null || var2 instanceof йБ) {
         Config.warn("Missing CTM sprite: " + var1);
      }

      return var2;
   }

   private static Фн getNeighborSprite(O0 var0, йщ var1, цМ var2, йщ var3, int var4) {
      УI var5 = 西ж.getInstance().getBlockRendererDispatcher().getBlockModelShapes().getModel(var3);
      if (var5 == null) {
         return null;
      } else {
         弟l var6 = intToFacing(var4);
         List var7 = var5.getQuads(var3, var6, random);
         if (var7 == null) {
            return null;
         } else {
            if (Config.isSmoke()) {
               var7 = BetterGrassRenderer.getMyceliumSideQuads(var0, var3, var2, var6, var7);
            }

            if (var7.size() > 0) {
               зЦ var11 = (зЦ)var7.get(0);
               return var11.getSprite();
            } else {
               List var8 = var5.getQuads(var3, (弟l)null, random);
               if (var8 == null) {
                  return null;
               } else {
                  for (int var9 = 0; var9 < var8.size(); var9++) {
                     зЦ var10 = (зЦ)var8.get(var9);
                     if (var10.getFace() == var6) {
                        return var10.getSprite();
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private static int remapSideForLogAxis(int var0, int var1) {
      switch (var1) {
         case 0:
            return var0;
         case 1:
            switch (var0) {
               case 0:
                  return 2;
               case 1:
                  return 3;
               case 2:
                  return 1;
               case 3:
                  return 0;
               default:
                  return var0;
            }
         case 2:
            switch (var0) {
               case 0:
                  return 4;
               case 1:
                  return 5;
               case 2:
               case 3:
               default:
                  return var0;
               case 4:
                  return 1;
               case 5:
                  return 0;
            }
         default:
            return var0;
      }
   }

   private static void loadCtmSprites(CtmProperties[][] var0, ХЕ var1) {
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            CtmProperties[] var3 = var0[var2];
            if (var3 != null) {
               for (int var4 = 0; var4 < var3.length; var4++) {
                  CtmProperties var5 = var3[var4];
                  if (var5 != null) {
                     var5.postLoadSprites(var1);
                  }
               }
            }
         }
      }
   }

   private static int getFullCtmIndex(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7, BlockRenderContext var8) {
      boolean[] var9 = var8.getFaceVisibility();
      switch (var5) {
         case 0:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var16 = var3.down();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var16.west(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var16.east(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var16.north(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var16.south(), var5, var6, var7);
            }
            break;
         case 1:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var15 = var3.up();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var15.west(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var15.east(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var15.south(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var15.north(), var5, var6, var7);
            }
            break;
         case 2:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var14 = var3.north();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var14.east(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var14.west(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var14.down(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var14.up(), var5, var6, var7);
            }
            break;
         case 3:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var13 = var3.south();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var13.west(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var13.east(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var13.down(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var13.up(), var5, var6, var7);
            }
            break;
         case 4:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var12 = var3.west();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var12.north(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var12.south(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var12.down(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var12.up(), var5, var6, var7);
            }
            break;
         case 5:
            var9[0] = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            var9[1] = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
            var9[2] = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
            var9[3] = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
            if (var0.innerSeams) {
               цМ var10 = var3.east();
               var9[0] = var9[0] && !checkNeighborMatchCtm(var0, var1, var2, var10.south(), var5, var6, var7);
               var9[1] = var9[1] && !checkNeighborMatchCtm(var0, var1, var2, var10.north(), var5, var6, var7);
               var9[2] = var9[2] && !checkNeighborMatchCtm(var0, var1, var2, var10.down(), var5, var6, var7);
               var9[3] = var9[3] && !checkNeighborMatchCtm(var0, var1, var2, var10.up(), var5, var6, var7);
            }
      }

      byte var17 = 0;
      if (var9[0] & !var9[1] & !var9[2] & !var9[3]) {
         var17 = 3;
      } else if (!var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 1;
      } else if (!var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 12;
      } else if (!var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 36;
      } else if (var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 2;
      } else if (!var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 24;
      } else if (var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 15;
      } else if (var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 39;
      } else if (!var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 13;
      } else if (!var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 37;
      } else if (!var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 25;
      } else if (var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 27;
      } else if (var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 38;
      } else if (var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 14;
      } else if (var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 26;
      }

      if (var17 == 0) {
         return var17;
      } else if (!Config.isConnectedTexturesFancy()) {
         return var17;
      } else {
         switch (var5) {
            case 0:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().north(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().north(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().south(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().south(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var22 = var3.down();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var22.east().north(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var22.west().north(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var22.east().south(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var22.west().south(), var5, var6, var7);
               }
               break;
            case 1:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().south(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().south(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().north(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().north(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var21 = var3.up();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var21.east().south(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var21.west().south(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var21.east().north(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var21.west().north(), var5, var6, var7);
               }
               break;
            case 2:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().down(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().down(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().up(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().up(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var20 = var3.north();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var20.west().down(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var20.east().down(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var20.west().up(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var20.east().up(), var5, var6, var7);
               }
               break;
            case 3:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().down(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().down(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.east().up(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.west().up(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var19 = var3.south();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var19.east().down(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var19.west().down(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var19.east().up(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var19.west().up(), var5, var6, var7);
               }
               break;
            case 4:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.down().south(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.down().north(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.up().south(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.up().north(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var18 = var3.west();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var18.down().south(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var18.down().north(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var18.up().south(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var18.up().north(), var5, var6, var7);
               }
               break;
            case 5:
               var9[0] = !checkNeighborMatchCtm(var0, var1, var2, var3.down().north(), var5, var6, var7);
               var9[1] = !checkNeighborMatchCtm(var0, var1, var2, var3.down().south(), var5, var6, var7);
               var9[2] = !checkNeighborMatchCtm(var0, var1, var2, var3.up().north(), var5, var6, var7);
               var9[3] = !checkNeighborMatchCtm(var0, var1, var2, var3.up().south(), var5, var6, var7);
               if (var0.innerSeams) {
                  цМ var11 = var3.east();
                  var9[0] = var9[0] || checkNeighborMatchCtm(var0, var1, var2, var11.down().north(), var5, var6, var7);
                  var9[1] = var9[1] || checkNeighborMatchCtm(var0, var1, var2, var11.down().south(), var5, var6, var7);
                  var9[2] = var9[2] || checkNeighborMatchCtm(var0, var1, var2, var11.up().north(), var5, var6, var7);
                  var9[3] = var9[3] || checkNeighborMatchCtm(var0, var1, var2, var11.up().south(), var5, var6, var7);
               }
         }

         if (var17 == 13 && var9[0]) {
            var17 = 4;
         } else if (var17 == 15 && var9[1]) {
            var17 = 5;
         } else if (var17 == 37 && var9[2]) {
            var17 = 16;
         } else if (var17 == 39 && var9[3]) {
            var17 = 17;
         } else if (var17 == 14 && var9[0] && var9[1]) {
            var17 = 7;
         } else if (var17 == 25 && var9[0] && var9[2]) {
            var17 = 6;
         } else if (var17 == 27 && var9[3] && var9[1]) {
            var17 = 19;
         } else if (var17 == 38 && var9[3] && var9[2]) {
            var17 = 18;
         } else if (var17 == 14 && !var9[0] && var9[1]) {
            var17 = 31;
         } else if (var17 == 25 && var9[0] && !var9[2]) {
            var17 = 30;
         } else if (var17 == 27 && !var9[3] && var9[1]) {
            var17 = 41;
         } else if (var17 == 38 && var9[3] && !var9[2]) {
            var17 = 40;
         } else if (var17 == 14 && var9[0] && !var9[1]) {
            var17 = 29;
         } else if (var17 == 25 && !var9[0] && var9[2]) {
            var17 = 28;
         } else if (var17 == 27 && var9[3] && !var9[1]) {
            var17 = 43;
         } else if (var17 == 38 && !var9[3] && var9[2]) {
            var17 = 42;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 46;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 9;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 21;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 8;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 20;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 11;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 22;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 23;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 10;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 34;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 35;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && !var9[3]) {
            var17 = 32;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 33;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 44;
         } else if (var17 == 26 && !var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 45;
         }

         return var17;
      }
   }

   private static Фн getCtmSpriteRandom(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4) {
      if (var0.tileSprites.length == 1) {
         return var0.tileSprites[0];
      } else {
         int var5 = var4 / var0.symmetry * var0.symmetry;
         if (var0.linked) {
            цМ var6 = var3.down();

            for (йщ var7 = var1.getBlockState(var6); var7.getBlock() == var2.getBlock(); var7 = var1.getBlockState(var6)) {
               var3 = var6;
               var6 = var6.down();
               if (var6.getY() < 0) {
                  break;
               }
            }
         }

         int var11 = Config.getChunkPositionHash(var3, var5) & 2147483647;

         for (int var12 = 0; var12 < var0.randomLoops; var12++) {
            var11 = Config.hash(var11);
         }

         int var13 = 0;
         if (var0.weights == null) {
            var13 = var11 % var0.tileSprites.length;
         } else {
            int var8 = var11 % var0.weightTotal;
            int[] var9 = var0.weightCumulative;

            for (int var10 = 0; var10 < var9.length; var10++) {
               if (var8 < var9[var10]) {
                  var13 = var10;
                  break;
               }
            }
         }

         return var0.tileSprites[var13];
      }
   }

   private static Фн getCtmSpriteHorizontal(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7) {
      boolean var8;
      boolean var9;
      var8 = false;
      var9 = false;
      label46:
      switch (var4) {
         case 0:
            switch (var5) {
               case 0:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
               default:
                  break label46;
            }
         case 1:
            switch (var5) {
               case 0:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.west(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.east(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
               default:
                  break label46;
            }
         case 2:
            switch (var5) {
               case 0:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
                  break;
               case 1:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
                  break;
               case 2:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
                  break;
               case 3:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.up(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.down(), var5, var6, var7);
                  break;
               case 4:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
                  break;
               case 5:
                  var8 = checkNeighborMatchCtm(var0, var1, var2, var3.north(), var5, var6, var7);
                  var9 = checkNeighborMatchCtm(var0, var1, var2, var3.south(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.tileSprites[var10];
   }

   private static Фн getCtmSpriteVerticalHorizontal(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, Фн var6, int var7) {
      Фн[] var8 = var0.tileSprites;
      Фн var9 = getCtmSpriteFull(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         Фн var10 = getCtmSpriteHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var10 == var8[0]) {
            return var8[4];
         } else if (var10 == var8[1]) {
            return var8[5];
         } else {
            return var10 == var8[2] ? var8[6] : var10;
         }
      }
   }

   private static юК[] getDiagNeighborOffsets(int var0, int var1) {
      switch (var0) {
         case 0:
            return downDiagNeighbors;
         case 1:
            return upDiagNeighbors;
         case 2:
            return northDiagNeighbors;
         case 3:
            return southDiagNeighbors;
         case 4:
            return westDiagNeighbors;
         case 5:
            return eastDiagNeighbors;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   private static void addDefaultCtmEntry(List var0, String var1, String var2) {
      String var3 = "optifine/ctm/default/";
      до var4 = new до(var1);
      Ж诶 var5 = Config.getResourcePackForLocation(var4);
      if (var5 != null) {
         if (var5.getName().equals("Programmer Art")) {
            String var6 = var3 + "programmer_art/";
            var0.add(var6 + var2);
         } else if (var5 == Config.getVanillaPack()) {
            var0.add(var3 + var2);
         }
      }
   }

   private static Фн getFirstCtmSprite(CtmProperties var0) {
      return var0.tileSprites[0];
   }

   private static зЦ[] getCtmQuadsFixed(CtmProperties var0, цМ var1, int var2, зЦ var3, BlockRenderContext var4) {
      if (!var3.isFullQuad()) {
         return null;
      } else {
         BlockStateList var5 = var4.getRenderTypeBuffer(var0.layer);
         Фн var7 = getCtmSpriteTiled(var0, var1, var2);
         if (var7 != null) {
            var5.add(getCachedQuadForFaceRotation(var7, var3, var0.tintIndex), var0.tintBlock);
         }

         Object var6 = null;
         if (var5.size() > 0) {
            var4.setHasOverlay(true);
         }

         return (зЦ[])var6;
      }
   }

   public static зЦ[] getCtmQuadsBlockChunk(В8 var0, йщ var1, цМ var2, зЦ var3, BlockRenderContext var4) {
      Фн var5 = var3.getSprite();
      if (var5 == null) {
         return var4.setQuad1(var3);
      } else if (isGlassPaneConnection(var0, var1, var2, var3, var4)) {
         var3 = getCachedRemappedQuad(registeredSprite, var3);
         return var4.setQuad1(var3);
      } else {
         弟l var6 = var3.getFace();
         return getCtmQuadsChunkFace(var0, var1, var2, var6, var3, var4);
      }
   }

   private static void remapVertexUv(int[] var0, int var1, Фн var2, Фн var3) {
      int var4 = var0.length / 4;
      int var5 = var4 * var1;
      float var6 = Float.intBitsToFloat(var0[var5 + 4]);
      float var7 = Float.intBitsToFloat(var0[var5 + 4 + 1]);
      double var8 = var2.getSpriteU16(var6);
      double var10 = var2.getSpriteV16(var7);
      var0[var5 + 4] = Float.floatToRawIntBits(var3.getInterpolatedU(var8));
      var0[var5 + 4 + 1] = Float.floatToRawIntBits(var3.getInterpolatedV(var10));
   }

   private static boolean isBlockSuitable(йщ var0, O0 var1, цМ var2) {
      if (ки.С(var0, var1, var2)) {
         return true;
      } else {
         Лм var3 = var0.getBlock();
         return var3 instanceof ЬН ? true : var3 instanceof БЕ;
      }
   }

   private static synchronized зЦ getCachedRemappedQuad(Фн var0, зЦ var1) {
      if (quadSpriteCache == null) {
         return var1;
      } else {
         int var2 = var0.getIndexInMap();
         if (var2 >= 0 && var2 < quadSpriteCache.length) {
            Object var3 = quadSpriteCache[var2];
            if (var3 == null) {
               var3 = new IdentityHashMap(1);
               quadSpriteCache[var2] = (Map)var3;
            }

            зЦ var4 = (зЦ)var3.get(var1);
            if (var4 == null) {
               var4 = remapQuadSprite(var1, var0);
               var3.put(var1, var4);
            }

            return var4;
         } else {
            return var1;
         }
      }
   }

   private static void addCtmPropToList(CtmProperties var0, List var1, int var2) {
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

   private static void registerTileCtmProps(CtmProperties var0, List var1) {
      if (var0.matchTileSprites != null) {
         for (int var2 = 0; var2 < var0.matchTileSprites.length; var2++) {
            Фн var3 = var0.matchTileSprites[var2];
            if (!(var3 instanceof Фн)) {
               Config.warn("TextureAtlasSprite is not TextureAtlasSprite: " + var3 + ", name: " + var3.getName());
            } else {
               int var4 = var3.getIndexInMap();
               if (var4 < 0) {
                  Config.warn("Invalid tile ID: " + var4 + ", icon: " + var3.getName());
               } else {
                  addCtmPropToList(var0, var1, var4);
               }
            }
         }
      }
   }

   private static boolean matchesNeighborTile(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, Фн var5, int var6) {
      йщ var7 = var1.getBlockState(var3);
      if (var7 == airBlockState) {
         return false;
      } else if (var0.matchBlocks != null && !var0.matchesBlockAndMeta(var7.getBlockId(), var7.getMetadata())) {
         return false;
      } else {
         if (var0.matchTileSprites != null) {
            Фн var8 = getNeighborSprite(var1, var2, var3, var7, var4);
            if (var8 != var5) {
               return false;
            }
         }

         цМ var10 = var3.offset(intToFacing(var4));
         йщ var9 = var1.getBlockState(var10);
         return var9.isOpaqueCube(var1, var10) ? false : var4 != 1 || var9.getBlock() != Рщ.SNOW;
      }
   }

   public static void loadCtmFromPack(ХЕ var0, Ж诶 var1) {
      String[] var2 = юп.9(var1, "optifine/ctm/", ".properties", getDefaultCtmPaths());
      Arrays.sort(var2);
      List var3 = ctmArrayToList(tileCtmProperties);
      List var4 = ctmArrayToList(blockCtmProperties);

      for (int var5 = 0; var5 < var2.length; var5++) {
         String var6 = var2[var5];
         Config.log("ConnectedTextures: " + var6);
         до var7 = new до(var6);
         InputStream var8 = var1.getResourceStream(ЩС.CLIENT_RESOURCES, var7);
         if (var8 == null) {
            Config.warn("ConnectedTextures file not found: " + var6);
         } else {
            诶ы var9 = new 诶ы();
            var9.load(var8);
            var8.close();
            CtmProperties var10 = new CtmProperties(var9, var6);
            if (var10.validate(var6)) {
               var10.registerTileSprites(var0);
               registerTileCtmProps(var10, var3);
               registerBlockCtmProps(var10, var4);
            }
         }
      }

      blockCtmProperties = listToCtmArray(var4);
      tileCtmProperties = listToCtmArray(var3);
      hasMultipassCtm = hasMultipassConflict();
      Config.log("Multipass connected textures: " + hasMultipassCtm);
   }

   protected static зЦ[] getCtmQuadsMultipass(Фн var0, зЦ var1, BlockRenderContext var2) {
      if (var0 == null) {
         return null;
      } else if (var0 == DEFAULT_SPRITE) {
         return var2.setQuad1(var1);
      } else {
         зЦ var3 = getCachedRemappedQuad(var0, var1);
         return var2.setQuad1(var3);
      }
   }

   public static void reload(ХЕ var0) {
      blockCtmProperties = (CtmProperties[][])null;
      tileCtmProperties = (CtmProperties[][])null;
      quadSpriteCache = null;
      multiSpriteRemapCache = (Map[][])null;
      if (Config.isConnectedTextures()) {
         Ж诶[] var1 = Config.getEnabledResourcePacks();

         for (int var2 = var1.length - 1; var2 >= 0; var2--) {
            Ж诶 var3 = var1[var2];
            loadCtmFromPack(var0, var3);
         }

         loadCtmFromPack(var0, Config.getVanillaPack());
         registeredSprite = var0.registerSprite(field_Lsg);
         quadSpriteCache = new Map[var0.getCountRegisteredSprites() + 1];
         faceSpriteCache = new Map[var0.getCountRegisteredSprites() + 1];
         multiSpriteRemapCache = new Map[var0.getCountRegisteredSprites() + 1][];
         if (blockCtmProperties.length <= 0) {
            blockCtmProperties = (CtmProperties[][])null;
         }

         if (tileCtmProperties.length <= 0) {
            tileCtmProperties = (CtmProperties[][])null;
         }
      }
   }

   private static Фн getCtmSpriteTiled(CtmProperties var0, цМ var1, int var2) {
      if (var0.tileSprites.length == 1) {
         return var0.tileSprites[0];
      } else {
         int var3 = var1.getX();
         int var4 = var1.getY();
         int var5 = var1.getZ();
         int var6 = 0;
         int var7 = 0;
         switch (var2) {
            case 0:
               var6 = var3;
               var7 = -var5 - 1;
               break;
            case 1:
               var6 = var3;
               var7 = var5;
               break;
            case 2:
               var6 = -var3 - 1;
               var7 = -var4;
               break;
            case 3:
               var6 = var3;
               var7 = -var4;
               break;
            case 4:
               var6 = var5;
               var7 = -var4;
               break;
            case 5:
               var6 = -var5 - 1;
               var7 = -var4;
         }

         var6 %= var0.field_I2;
         var7 %= var0.width;
         if (var6 < 0) {
            var6 += var0.field_I2;
         }

         if (var7 < 0) {
            var7 += var0.width;
         }

         int var8 = var7 * var0.field_I2 + var6;
         return var0.tileSprites[var8];
      }
   }

   private static зЦ[] getCtmQuadsOverlay(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, int var5, зЦ var6, int var7, BlockRenderContext var8) {
      if (!var6.isFullQuad()) {
         return null;
      } else {
         Фн var9 = var6.getSprite();
         юК[] var10 = getNeighborOffsets(var5, var4);
         boolean[] var11 = var8.getFaceVisibility();

         for (int var12 = 0; var12 < 4; var12++) {
            var11[var12] = matchesNeighborBlock(var0, var1, var2, var10[var12].И(var3), var5, var9, var7);
         }

         BlockStateList var19 = var8.getRenderTypeBuffer(var0.layer);
         if (var11[0] && var11[1] && var11[2] && var11[3]) {
            var19.add(getCachedQuadForFaceRotation(var0.tileSprites[8], var6, var0.tintIndex), var0.tintBlock);
            Object var13 = null;
            if (var19.size() > 0) {
               var8.setHasOverlay(true);
            }

            return (зЦ[])var13;
         } else if (var11[0] && var11[1] && var11[2]) {
            var19.add(getCachedQuadForFaceRotation(var0.tileSprites[5], var6, var0.tintIndex), var0.tintBlock);
            Object var23 = null;
            if (var19.size() > 0) {
               var8.setHasOverlay(true);
            }

            return (зЦ[])var23;
         } else if (var11[0] && var11[2] && var11[3]) {
            var19.add(getCachedQuadForFaceRotation(var0.tileSprites[6], var6, var0.tintIndex), var0.tintBlock);
            Object var22 = null;
            if (var19.size() > 0) {
               var8.setHasOverlay(true);
            }

            return (зЦ[])var22;
         } else if (var11[1] && var11[2] && var11[3]) {
            var19.add(getCachedQuadForFaceRotation(var0.tileSprites[12], var6, var0.tintIndex), var0.tintBlock);
            Object var21 = null;
            if (var19.size() > 0) {
               var8.setHasOverlay(true);
            }

            return (зЦ[])var21;
         } else if (var11[0] && var11[1] && var11[3]) {
            var19.add(getCachedQuadForFaceRotation(var0.tileSprites[13], var6, var0.tintIndex), var0.tintBlock);
            Object var20 = null;
            if (var19.size() > 0) {
               var8.setHasOverlay(true);
            }

            return (зЦ[])var20;
         } else {
            юК[] var14 = getDiagNeighborOffsets(var5, var4);
            boolean[] var15 = var8.getQuadBuffer3Flags();

            for (int var16 = 0; var16 < 4; var16++) {
               var15[var16] = matchesNeighborBlock(var0, var1, var2, var14[var16].И(var3), var5, var9, var7);
            }

            if (var11[1] && var11[2]) {
               var19.add(getCachedQuadForFaceRotation(var0.tileSprites[3], var6, var0.tintIndex), var0.tintBlock);
               if (var15[3]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[16], var6, var0.tintIndex), var0.tintBlock);
               }

               Object var28 = null;
               if (var19.size() > 0) {
                  var8.setHasOverlay(true);
               }

               return (зЦ[])var28;
            } else if (var11[0] && var11[2]) {
               var19.add(getCachedQuadForFaceRotation(var0.tileSprites[4], var6, var0.tintIndex), var0.tintBlock);
               if (var15[2]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[14], var6, var0.tintIndex), var0.tintBlock);
               }

               Object var27 = null;
               if (var19.size() > 0) {
                  var8.setHasOverlay(true);
               }

               return (зЦ[])var27;
            } else if (var11[1] && var11[3]) {
               var19.add(getCachedQuadForFaceRotation(var0.tileSprites[10], var6, var0.tintIndex), var0.tintBlock);
               if (var15[1]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[2], var6, var0.tintIndex), var0.tintBlock);
               }

               Object var26 = null;
               if (var19.size() > 0) {
                  var8.setHasOverlay(true);
               }

               return (зЦ[])var26;
            } else if (var11[0] && var11[3]) {
               var19.add(getCachedQuadForFaceRotation(var0.tileSprites[11], var6, var0.tintIndex), var0.tintBlock);
               if (var15[0]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[0], var6, var0.tintIndex), var0.tintBlock);
               }

               Object var25 = null;
               if (var19.size() > 0) {
                  var8.setHasOverlay(true);
               }

               return (зЦ[])var25;
            } else {
               boolean[] var24 = var8.getQuadFlags();

               for (int var17 = 0; var17 < 4; var17++) {
                  var24[var17] = matchesNeighborTile(var0, var1, var2, var10[var17].И(var3), var5, var9, var7);
               }

               if (var11[0]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[9], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var11[1]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[7], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var11[2]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[1], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var11[3]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[15], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var15[0] && (var24[1] || var24[2]) && !var11[1] && !var11[2]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[0], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var15[1] && (var24[0] || var24[2]) && !var11[0] && !var11[2]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[2], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var15[2] && (var24[1] || var24[3]) && !var11[1] && !var11[3]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[14], var6, var0.tintIndex), var0.tintBlock);
               }

               if (var15[3] && (var24[0] || var24[3]) && !var11[0] && !var11[3]) {
                  var19.add(getCachedQuadForFaceRotation(var0.tileSprites[16], var6, var0.tintIndex), var0.tintBlock);
               }

               Object var29 = null;
               if (var19.size() > 0) {
                  var8.setHasOverlay(true);
               }

               return (зЦ[])var29;
            }
         }
      }
   }

   private static зЦ[] getCtmQuadsChunkFace(В8 var0, йщ var1, цМ var2, 弟l var3, зЦ var4, BlockRenderContext var5) {
      зЦ[] var6 = getCtmQuadsDispatch(var0, var1, var2, var3, var4, true, 0, var5);
      if (!hasMultipassCtm) {
         return var6;
      } else if (var6.length == 1 && var6[0] == var4) {
         return var6;
      } else {
         List var7 = var5.setQuadArray(var6);

         for (int var8 = 0; var8 < var7.size(); var8++) {
            зЦ var9 = (зЦ)var7.get(var8);
            зЦ var10 = var9;

            for (int var11 = 0; var11 < 3; var11++) {
               зЦ[] var12 = getCtmQuadsDispatch(var0, var1, var2, var3, var10, false, var11 + 1, var5);
               if (var12.length != 1 || var12[0] == var10) {
                  break;
               }

               var10 = var12[0];
            }

            var7.set(var8, var10);
         }

         for (int var13 = 0; var13 < var6.length; var13++) {
            var6[var13] = (зЦ)var7.get(var13);
         }

         return var6;
      }
   }

   private static List ctmArrayToList(CtmProperties[][] var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            CtmProperties[] var3 = var0[var2];
            ArrayList var4 = null;
            if (var3 != null) {
               var4 = new ArrayList<>(Arrays.asList(var3));
            }

            var1.add(var4);
         }
      }

      return var1;
   }

   private static зЦ[] applyCtmToQuad(CtmProperties var0, O0 var1, йщ var2, цМ var3, int var4, зЦ var5, BlockRenderContext var6) {
      if (!var5.isFullQuad()) {
         return null;
      } else {
         BlockStateList var7 = var6.getRenderTypeBuffer(var0.layer);
         Фн var9 = getCtmSpriteRandom(var0, var1, var2, var3, var4);
         if (var9 != null) {
            var7.add(getCachedQuadForFaceRotation(var9, var5, var0.tintIndex), var0.tintBlock);
         }

         Object var8 = null;
         if (var7.size() > 0) {
            var6.setHasOverlay(true);
         }

         return (зЦ[])var8;
      }
   }

   public static void staticInit() {
      quadSpriteCache = null;
      faceSpriteCache = null;
      multiSpriteRemapCache = (Map[][])null;
      blockCtmProperties = (CtmProperties[][])null;
      tileCtmProperties = (CtmProperties[][])null;
      hasMultipassCtm = false;
      airBlockState = Рщ.AIR.getDefaultState();
      registeredSprite = null;
      field_Lsg = TextureUtils.EMPTY_CTM_LOCATION;
      downNeighbors = new юК[]{юК.WEST, юК.EAST, юК.NORTH, юК.SOUTH};
      upNeighbors = new юК[]{юК.WEST, юК.EAST, юК.SOUTH, юК.NORTH};
      northNeighbors = new юК[]{юК.EAST, юК.WEST, юК.DOWN, юК.UP};
      southNeighbors = new юК[]{юК.WEST, юК.EAST, юК.DOWN, юК.UP};
      westNeighbors = new юК[]{юК.NORTH, юК.SOUTH, юК.DOWN, юК.UP};
      eastNeighbors = new юК[]{юК.SOUTH, юК.NORTH, юК.DOWN, юК.UP};
      downDiagNeighbors = new юК[]{юК.NORTH_EAST, юК.NORTH_WEST, юК.SOUTH_EAST, юК.SOUTH_WEST};
      upDiagNeighbors = new юК[]{юК.SOUTH_EAST, юК.SOUTH_WEST, юК.NORTH_EAST, юК.NORTH_WEST};
      northDiagNeighbors = new юК[]{юК.DOWN_WEST, юК.DOWN_EAST, юК.UP_WEST, юК.UP_EAST};
      southDiagNeighbors = new юК[]{юК.DOWN_EAST, юК.DOWN_WEST, юК.UP_EAST, юК.UP_WEST};
      westDiagNeighbors = new юК[]{юК.DOWN_SOUTH, юК.DOWN_NORTH, юК.UP_SOUTH, юК.UP_NORTH};
      eastDiagNeighbors = new юК[]{юК.DOWN_NORTH, юК.DOWN_SOUTH, юК.UP_NORTH, юК.UP_SOUTH};
      DEFAULT_SPRITE = new Фн(new до("default"));
      random = new Random(0L);
   }

   private static зЦ[] getCtmQuadsGlass(CtmProperties var0, зЦ var1, BlockRenderContext var2) {
      if (!var1.isFullQuad()) {
         return null;
      } else {
         BlockStateList var3 = var2.getRenderTypeBuffer(var0.layer);
         Фн var5 = getFirstCtmSprite(var0);
         if (var5 != null) {
            var3.add(getCachedQuadForFaceRotation(var5, var1, var0.tintIndex), var0.tintBlock);
         }

         Object var4 = null;
         if (var3.size() > 0) {
            var2.setHasOverlay(true);
         }

         return (зЦ[])var4;
      }
   }

   private static boolean isGlassPaneConnection(O0 var0, йщ var1, цМ var2, зЦ var3, BlockRenderContext var4) {
      Лм var5 = var1.getBlock();
      if (var5 instanceof А5) {
         弟l var6 = var3.getFace();
         if (var6 != 弟l.UP && var6 != 弟l.DOWN) {
            return false;
         }

         if (!var3.isFaceQuad()) {
            return false;
         }

         цМ var7 = var2.offset(var3.getFace());
         йщ var8 = var0.getBlockState(var7);
         if (var8.getBlock() != var5) {
            return false;
         }

         Лм var9 = var8.getBlock();
         if (var5 instanceof 7Т && var9 instanceof 7Т) {
            лЗ var10 = ((7Т)var5).getColor();
            лЗ var11 = ((7Т)var9).getColor();
            if (var10 != var11) {
               return false;
            }
         }

         double var14 = (double)var3.getMidX();
         if (var14 < 0.4) {
            if ((Boolean)var8.get(_ш.WEST)) {
               return true;
            }
         } else if (var14 > 0.6) {
            if ((Boolean)var8.get(_ш.EAST)) {
               return true;
            }
         } else {
            double var12 = var3.getMidZ();
            if (var12 < 0.4) {
               if ((Boolean)var8.get(_ш.NORTH)) {
                  return true;
               }
            } else {
               if (!(var12 > 0.6)) {
                  return true;
               }

               if ((Boolean)var8.get(_ш.SOUTH)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static boolean matchesNeighborMaterial(CtmProperties var0, O0 var1, йщ var2, цМ var3, йщ var4, int var5, Фн var6, int var7) {
      if (var2 == var4) {
         return true;
      } else if (var0.method == 2) {
         if (var4 == null) {
            return false;
         } else if (var4 == airBlockState) {
            return false;
         } else {
            Фн var10 = getNeighborSprite(var1, var2, var3, var4, var5);
            return var10 == var6;
         }
      } else if (var0.method == 3) {
         if (var4 == null) {
            return false;
         } else {
            return var4 == airBlockState ? false : var4.getMaterial() == var2.getMaterial();
         }
      } else if (var0.method == 1) {
         Лм var8 = var2.getBlock();
         Лм var9 = var4.getBlock();
         return var9 == var8;
      } else {
         return false;
      }
   }

   public static зЦ[] getCtmQuadsDispatch(В8 var0, йщ var1, цМ var2, 弟l var3, зЦ var4, boolean var5, int var6, BlockRenderContext var7) {
      Лм var8 = var1.getBlock();
      Фн var9 = var4.getSprite();
      if (tileCtmProperties != null) {
         int var10 = var9.getIndexInMap();
         if (var10 >= 0 && var10 < tileCtmProperties.length) {
            CtmProperties[] var11 = tileCtmProperties[var10];
            if (var11 != null) {
               int var12 = facingToInt(var3);

               for (int var13 = 0; var13 < var11.length; var13++) {
                  CtmProperties var14 = var11[var13];
                  if (var14 != null && var14.matchesBlockId(var1.getBlockId())) {
                     зЦ[] var15 = getCtmQuadsChunk(var14, var0, var1, var2, var12, var4, var6, var7);
                     if (var15 != null) {
                        return var15;
                     }
                  }
               }
            }
         }
      }

      if (blockCtmProperties != null && var5) {
         int var16 = var7.getBlockId();
         if (var16 >= 0 && var16 < blockCtmProperties.length) {
            CtmProperties[] var17 = blockCtmProperties[var16];
            if (var17 != null) {
               int var18 = facingToInt(var3);

               for (int var19 = 0; var19 < var17.length; var19++) {
                  CtmProperties var20 = var17[var19];
                  if (var20 != null && var20.matchesTile(var9)) {
                     зЦ[] var21 = getCtmQuadsChunk(var20, var0, var1, var2, var18, var4, var6, var7);
                     if (var21 != null) {
                        return var21;
                     }
                  }
               }
            }
         }
      }

      return var7.setQuad1(var4);
   }

   public static int facingToInt(弟l var0) {
      if (var0 == null) {
         return -1;
      } else {
         switch (EnumSwitchTable.DIRECTION_ORDINALS[var0.ordinal()]) {
            case 1:
               return 0;
            case 2:
               return 1;
            case 3:
               return 5;
            case 4:
               return 4;
            case 5:
               return 2;
            case 6:
               return 3;
            default:
               return -1;
         }
      }
   }

   static {
      юь = 0;
      юЭ = 0;
      юг = 0;
      юI = 0;
      юн = 0;
      юЩ = 0;
      юж = 0;
      юХ = 0;
      юр = 0;
      юУ = 0;
   }
}
