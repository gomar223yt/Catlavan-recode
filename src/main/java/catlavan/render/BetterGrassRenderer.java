package catlavan.render;

import catlavan.lib.optifine.Config;
import de.maxhenkel.voicechat.net.ClientServerNetManager.ClientReceiver;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import sg.06;
import sg.O0;
import sg.Ди;
import sg.ЕВ;
import sg.Лм;
import sg.Рщ;
import sg.УI;
import sg.Фн;
import sg.ХЕ;
import sg.Эт;
import sg.до;
import sg.йБ;
import sg.йщ;
import sg.цМ;
import sg.弟l;
import sg.诶ы;

public class BetterGrassRenderer implements ClientReceiver {
   static boolean GRASS_ENABLED = true;
   static boolean SIDE_QUADS_ENABLED = true;
   static boolean PODZOL_SNOW_ENABLED = true;
   static УI snowModel;
   Random random;
   static boolean PODZOL_ENABLED = true;
   static УI field_LsgI;
   static boolean MYCELIUM_SNOW_ENABLED = true;
   static boolean MYCELIUM_ENABLED = true;
   static УI myceliumModel;
   static boolean GRASS_BLOCK_ENABLED = true;
   static boolean GRASS_PATH_ENABLED = true;
   static boolean GRASS_SNOW_ENABLED = true;
   static boolean GRASS_MULTILAYER = false;
   static Фн grassTopSprite;
   static Фн field_Lsg;
   static Фн grassSideSprite;
   static Фн grassPathTopSprite;
   static Фн grassPathSideSprite;
   static Фн field_Lsg2;
   static Фн myceliumTopSprite;
   static УI grassBlockModel;
   static УI grassPathModel;
   static УI grassPathTopModel;

   public static void onResourceReloadBegin(ХЕ var0) {
      GRASS_ENABLED = false;
      SIDE_QUADS_ENABLED = false;
      onResourceReload(var0);
   }

   private static Фн loadCustomTexture(Properties var0, String var1, String var2, ХЕ var3) {
      String var4 = var0.getProperty(var1);
      if (var4 == null) {
         var4 = var2;
      }

      до var5 = new до("textures/" + var4 + ".png");
      if (!Config.hasResource(var5)) {
         Config.warn("BetterGrass texture not found: " + var5);
         var4 = var2;
      }

      до var6 = new до(var4);
      return var3.registerSprite(var6);
   }

   private static List getPodzolSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      Лм var5 = getNeighborBlock(var2, 弟l.UP, var0);
      boolean var6 = var5 == Рщ.SNOW_BLOCK || var5 == Рщ.SNOW;
      if (Config.isBetterGrassFancy()) {
         if (var6) {
            if (PODZOL_SNOW_ENABLED && getNeighborBlock(var2, var3, var0) == Рщ.SNOW) {
               return snowModel.getQuads(var1, var3, random);
            }
         } else if (PODZOL_ENABLED) {
            цМ var7 = var2.down().offset(var3);
            йщ var8 = var0.getBlockState(var7);
            if (var8.getBlock() == Рщ.PODZOL) {
               return field_LsgI.getQuads(var1, var3, random);
            }
         }
      } else if (var6) {
         if (PODZOL_SNOW_ENABLED) {
            return snowModel.getQuads(var1, var3, random);
         }
      } else if (PODZOL_ENABLED) {
         return field_LsgI.getQuads(var1, var3, random);
      }

      return var4;
   }

   private static List getGrassBlockSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      Лм var5 = var0.getBlockState(var2.up()).getBlock();
      boolean var6 = var5 == Рщ.SNOW_BLOCK || var5 == Рщ.SNOW;
      if (Config.isBetterGrassFancy()) {
         if (var6) {
            if (MYCELIUM_SNOW_ENABLED && getNeighborBlock(var2, var3, var0) == Рщ.SNOW) {
               return snowModel.getQuads(var1, var3, random);
            }
         } else if (MYCELIUM_ENABLED && getNeighborBlock(var2.down(), var3, var0) == Рщ.MYCELIUM) {
            return myceliumModel.getQuads(var1, var3, random);
         }
      } else if (var6) {
         if (MYCELIUM_SNOW_ENABLED) {
            return snowModel.getQuads(var1, var3, random);
         }
      } else if (MYCELIUM_ENABLED) {
         return myceliumModel.getQuads(var1, var3, random);
      }

      return var4;
   }

   public static void resetAll() {
      GRASS_BLOCK_ENABLED = true;
      GRASS_PATH_ENABLED = true;
      MYCELIUM_ENABLED = true;
      PODZOL_ENABLED = true;
      GRASS_SNOW_ENABLED = true;
      MYCELIUM_SNOW_ENABLED = true;
      PODZOL_SNOW_ENABLED = true;
      GRASS_MULTILAYER = false;
      grassTopSprite = null;
      field_Lsg = null;
      grassSideSprite = null;
      grassPathTopSprite = null;
      grassPathSideSprite = null;
      field_Lsg2 = null;
      myceliumTopSprite = null;
      GRASS_ENABLED = false;
      grassBlockModel = null;
      grassPathModel = null;
      grassPathTopModel = null;
      myceliumModel = null;
      field_LsgI = null;
      snowModel = null;
      SIDE_QUADS_ENABLED = false;
      random = new Random(0L);
   }

   public static void reloadTextures(ХЕ var0) {
      grassTopSprite = registerSprite(var0, grassTopSprite.getName());
      field_Lsg = registerSprite(var0, field_Lsg.getName());
      grassSideSprite = registerSprite(var0, grassSideSprite.getName());
      grassPathTopSprite = registerSprite(var0, grassPathTopSprite.getName());
      grassPathSideSprite = registerSprite(var0, grassPathSideSprite.getName());
      field_Lsg2 = registerSprite(var0, field_Lsg2.getName());
      myceliumTopSprite = registerSprite(var0, myceliumTopSprite.getName());
   }

   private static Лм getNeighborBlock(цМ var0, 弟l var1, O0 var2) {
      цМ var3 = var0.offset(var1);
      return var2.getBlockState(var3).getBlock();
   }

   public static List getMyceliumSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      if (var3 == 弟l.UP || var3 == 弟l.DOWN) {
         return var4;
      } else if (!SIDE_QUADS_ENABLED) {
         return var4;
      } else {
         Лм var5 = var1.getBlock();
         if (var5 instanceof Эт) {
            return getGrassBlockSideQuads(var0, var1, var2, var3, var4);
         } else if (var5 instanceof 06) {
            return getGrassPathSideQuads(var0, var1, var2, var3, var4);
         } else if (var5 == Рщ.PODZOL) {
            return getPodzolSideQuads(var0, var1, var2, var3, var4);
         } else if (var5 == Рщ.DIRT) {
            return getDirtSideQuads(var0, var1, var2, var3, var4);
         } else {
            return var5 instanceof Ди ? getMushroomSideQuads(var0, var1, var2, var3, var4) : var4;
         }
      }
   }

   private static List getGrassPathSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      if (!GRASS_PATH_ENABLED) {
         return var4;
      } else if (Config.isBetterGrassFancy()) {
         return getNeighborBlock(var2.down(), var3, var0) == Рщ.GRASS_PATH ? grassPathModel.getQuads(var1, var3, random) : var4;
      } else {
         return grassPathModel.getQuads(var1, var3, random);
      }
   }

   private static List getDirtSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      Лм var5 = getNeighborBlock(var2, 弟l.UP, var0);
      return var5 == Рщ.GRASS_PATH && GRASS_PATH_ENABLED && getNeighborBlock(var2, var3, var0) == Рщ.GRASS_PATH
         ? grassPathTopModel.getQuads(var1, var3, random)
         : var4;
   }

   private static List getMushroomSideQuads(O0 var0, йщ var1, цМ var2, 弟l var3, List var4) {
      Лм var5 = var0.getBlockState(var2.up()).getBlock();
      boolean var6 = var5 == Рщ.SNOW_BLOCK || var5 == Рщ.SNOW;
      if (Config.isBetterGrassFancy()) {
         if (var6) {
            if (GRASS_SNOW_ENABLED && getNeighborBlock(var2, var3, var0) == Рщ.SNOW) {
               return snowModel.getQuads(var1, var3, random);
            }
         } else if (GRASS_BLOCK_ENABLED && getNeighborBlock(var2.down(), var3, var0) == Рщ.GRASS_BLOCK) {
            return grassBlockModel.getQuads(var1, var3, random);
         }
      } else if (var6) {
         if (GRASS_SNOW_ENABLED) {
            return snowModel.getQuads(var1, var3, random);
         }
      } else if (GRASS_BLOCK_ENABLED) {
         return grassBlockModel.getQuads(var1, var3, random);
      }

      return var4;
   }

   private static void onResourceReload(ХЕ var0) {
      GRASS_BLOCK_ENABLED = true;
      GRASS_PATH_ENABLED = true;
      MYCELIUM_ENABLED = true;
      PODZOL_ENABLED = true;
      GRASS_SNOW_ENABLED = true;
      MYCELIUM_SNOW_ENABLED = true;
      PODZOL_SNOW_ENABLED = true;
      grassTopSprite = var0.registerSprite(new до("block/grass_block_top"));
      field_Lsg = var0.registerSprite(new до("block/grass_block_side"));
      grassSideSprite = var0.registerSprite(new до("block/grass_path_top"));
      grassPathTopSprite = var0.registerSprite(new до("block/grass_path_side"));
      grassPathSideSprite = var0.registerSprite(new до("block/mycelium_top"));
      field_Lsg2 = var0.registerSprite(new до("block/podzol_top"));
      myceliumTopSprite = var0.registerSprite(new до("block/snow"));
      GRASS_ENABLED = true;
      String var1 = "optifine/bettergrass.properties";
      до var2 = new до(var1);
      if (Config.hasResource(var2)) {
         InputStream var3 = Config.openResourceStream(var2);
         if (var3 != null) {
            boolean var4 = Config.isVanillaResourcePack(var2);
            if (var4) {
               Config.log("BetterGrass: Parsing default configuration " + var1);
            } else {
               Config.log("BetterGrass: Parsing configuration " + var1);
            }

            诶ы var5 = new 诶ы();
            var5.load(var3);
            var3.close();
            GRASS_BLOCK_ENABLED = readBoolProperty(var5, "grass", true);
            GRASS_PATH_ENABLED = readBoolProperty(var5, "grass_path", true);
            MYCELIUM_ENABLED = readBoolProperty(var5, "mycelium", true);
            PODZOL_ENABLED = readBoolProperty(var5, "podzol", true);
            GRASS_SNOW_ENABLED = readBoolProperty(var5, "grass.snow", true);
            MYCELIUM_SNOW_ENABLED = readBoolProperty(var5, "mycelium.snow", true);
            PODZOL_SNOW_ENABLED = readBoolProperty(var5, "podzol.snow", true);
            GRASS_MULTILAYER = readBoolProperty(var5, "grass.multilayer", false);
            grassTopSprite = loadCustomTexture(var5, "texture.grass", "block/grass_block_top", var0);
            field_Lsg = loadCustomTexture(var5, "texture.grass_side", "block/grass_block_side", var0);
            grassSideSprite = loadCustomTexture(var5, "texture.grass_path", "block/grass_path_top", var0);
            grassPathTopSprite = loadCustomTexture(var5, "texture.grass_path_side", "block/grass_path_side", var0);
            grassPathSideSprite = loadCustomTexture(var5, "texture.mycelium", "block/mycelium_top", var0);
            field_Lsg2 = loadCustomTexture(var5, "texture.podzol", "block/podzol_top", var0);
            myceliumTopSprite = loadCustomTexture(var5, "texture.snow", "block/snow", var0);
         }
      }
   }

   private static boolean readBoolProperty(Properties var0, String var1, boolean var2) {
      String var3 = var0.getProperty(var1);
      return var3 == null ? var2 : Boolean.parseBoolean(var3);
   }

   public static void buildBakedModels() {
      if (GRASS_ENABLED) {
         grassBlockModel = ЕВ.6(grassTopSprite, 0);
         if (GRASS_MULTILAYER) {
            УI var0 = ЕВ.6(field_Lsg, -1);
            grassBlockModel = ЕВ.6(var0, grassBlockModel);
         }

         grassPathModel = ЕВ.6("grass_path", grassPathTopSprite, grassSideSprite);
         grassPathTopModel = ЕВ.6(grassSideSprite, -1);
         myceliumModel = ЕВ.6(grassPathSideSprite, -1);
         field_LsgI = ЕВ.6(field_Lsg2, 0);
         snowModel = ЕВ.6(myceliumTopSprite, -1);
         SIDE_QUADS_ENABLED = true;
      }
   }

   private static Фн registerSprite(ХЕ var0, до var1) {
      Фн var2 = var0.getSprite(var1);
      if (var2 == null || var2 instanceof йБ) {
         Config.warn("Missing BetterGrass sprite: " + var1);
      }

      return var2;
   }
}
