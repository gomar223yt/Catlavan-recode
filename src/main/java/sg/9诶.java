package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.BitSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 9诶 extends DataFix implements Consumer {
   Int2ObjectMap DYE_COLOR_MAP;
   Logger LOGGER;
   BitSet VIRTUAL;
   BitSet FIX;
   Dynamic PUMPKIN;
   Dynamic SNOWY_PODZOL;
   Dynamic SNOWY_GRASS;
   Dynamic SNOWY_MYCELIUM;
   Dynamic UPPER_SUNFLOWER;
   Dynamic UPPER_LILAC;
   Dynamic UPPER_TALL_GRASS;
   Dynamic UPPER_LARGE_FERN;
   Dynamic UPPER_ROSE_BUSH;
   Dynamic UPPER_PEONY;
   Map FLOWER_POT_MAP;
   Map SKULL_MAP;
   Map DOOR_MAP;
   Map NOTE_BLOCK_MAP;
   Map BED_BLOCK_MAP;
   Map BANNER_BLOCK_MAP;
   Dynamic AIR;

   private static void addBanners(Map var0, int var1, String var2) {
      for (int var3 = 0; var3 < 16; var3++) {
         var0.put(var3 + "_" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_banner',Properties:{rotation:'" + var3 + "'}}"));
      }

      var0.put("north_" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_banner',Properties:{facing:'north'}}"));
      var0.put("south_" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_banner',Properties:{facing:'south'}}"));
      var0.put("west_" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_banner',Properties:{facing:'west'}}"));
      var0.put("east_" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_banner',Properties:{facing:'east'}}"));
   }

   public _诶/* $VF was: 9诶*/(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public static String getName(Dynamic var0) {
      return var0.get("Name").asString("");
   }

   public static String getProperty(Dynamic var0, String var1) {
      return var0.get("Properties").get(var1).asString("");
   }

   private static void mapDoor(Map var0, String var1, int var2) {
      var0.put(
         "minecraft:" + var1 + "eastlowerleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "eastlowerleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "eastlowerlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "eastlowerlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "eastlowerrightfalsefalse", бO.getFixedNBTForID(var2));
      var0.put(
         "minecraft:" + var1 + "eastlowerrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "eastlowerrighttruefalse", бO.getFixedNBTForID(var2 + 4));
      var0.put(
         "minecraft:" + var1 + "eastlowerrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'lower',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "eastupperleftfalsefalse", бO.getFixedNBTForID(var2 + 8));
      var0.put("minecraft:" + var1 + "eastupperleftfalsetrue", бO.getFixedNBTForID(var2 + 10));
      var0.put(
         "minecraft:" + var1 + "eastupperlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'upper',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "eastupperlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'upper',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "eastupperrightfalsefalse", бO.getFixedNBTForID(var2 + 9));
      var0.put("minecraft:" + var1 + "eastupperrightfalsetrue", бO.getFixedNBTForID(var2 + 11));
      var0.put(
         "minecraft:" + var1 + "eastupperrighttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'upper',hinge:'right',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "eastupperrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'east',half:'upper',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northlowerleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northlowerleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northlowerlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northlowerlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "northlowerrightfalsefalse", бO.getFixedNBTForID(var2 + 3));
      var0.put(
         "minecraft:" + var1 + "northlowerrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "northlowerrighttruefalse", бO.getFixedNBTForID(var2 + 7));
      var0.put(
         "minecraft:" + var1 + "northlowerrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'lower',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperrightfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'right',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperrighttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'right',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "northupperrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'north',half:'upper',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southlowerleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southlowerleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southlowerlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southlowerlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "southlowerrightfalsefalse", бO.getFixedNBTForID(var2 + 1));
      var0.put(
         "minecraft:" + var1 + "southlowerrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "southlowerrighttruefalse", бO.getFixedNBTForID(var2 + 5));
      var0.put(
         "minecraft:" + var1 + "southlowerrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'lower',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperrightfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'right',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperrighttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'right',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "southupperrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'south',half:'upper',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westlowerleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westlowerleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westlowerlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westlowerlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "westlowerrightfalsefalse", бO.getFixedNBTForID(var2 + 2));
      var0.put(
         "minecraft:" + var1 + "westlowerrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put("minecraft:" + var1 + "westlowerrighttruefalse", бO.getFixedNBTForID(var2 + 6));
      var0.put(
         "minecraft:" + var1 + "westlowerrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'lower',hinge:'right',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperleftfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'left',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperleftfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'left',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperlefttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'left',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperlefttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'left',open:'true',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperrightfalsefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'right',open:'false',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperrightfalsetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'right',open:'false',powered:'true'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperrighttruefalse",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'right',open:'true',powered:'false'}}")
      );
      var0.put(
         "minecraft:" + var1 + "westupperrighttruetrue",
         бO.makeDynamic("{Name:'minecraft:" + var1 + "',Properties:{facing:'west',half:'upper',hinge:'right',open:'true',powered:'true'}}")
      );
   }

   public static int getSideMask(boolean var0, boolean var1, boolean var2, boolean var3) {
      short var4 = 0;
      if (var2) {
         if (var1) {
            var4 |= 2;
         } else if (var0) {
            var4 |= 128;
         } else {
            var4 |= 1;
         }
      } else if (var3) {
         if (var0) {
            var4 |= 32;
         } else if (var1) {
            var4 |= 8;
         } else {
            var4 |= 16;
         }
      } else if (var1) {
         var4 |= 4;
      } else if (var0) {
         var4 |= 64;
      }

      return var4;
   }

   private static void addBeds(Map var0, int var1, String var2) {
      var0.put("southfalsefoot" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'south',occupied:'false',part:'foot'}}"));
      var0.put("westfalsefoot" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'west',occupied:'false',part:'foot'}}"));
      var0.put("northfalsefoot" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'north',occupied:'false',part:'foot'}}"));
      var0.put("eastfalsefoot" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'east',occupied:'false',part:'foot'}}"));
      var0.put("southfalsehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'south',occupied:'false',part:'head'}}"));
      var0.put("westfalsehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'west',occupied:'false',part:'head'}}"));
      var0.put("northfalsehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'north',occupied:'false',part:'head'}}"));
      var0.put("eastfalsehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'east',occupied:'false',part:'head'}}"));
      var0.put("southtruehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'south',occupied:'true',part:'head'}}"));
      var0.put("westtruehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'west',occupied:'true',part:'head'}}"));
      var0.put("northtruehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'north',occupied:'true',part:'head'}}"));
      var0.put("easttruehead" + var1, бO.makeDynamic("{Name:'minecraft:" + var2 + "_bed',Properties:{facing:'east',occupied:'true',part:'head'}}"));
   }

   public static void _西/* $VF was: 3西*/() {
      LOGGER = LogManager.getLogger();
      VIRTUAL = new BitSet(256);
      FIX = new BitSet(256);
      PUMPKIN = бO.makeDynamic("{Name:'minecraft:pumpkin'}");
      SNOWY_PODZOL = бO.makeDynamic("{Name:'minecraft:podzol',Properties:{snowy:'true'}}");
      SNOWY_GRASS = бO.makeDynamic("{Name:'minecraft:grass_block',Properties:{snowy:'true'}}");
      SNOWY_MYCELIUM = бO.makeDynamic("{Name:'minecraft:mycelium',Properties:{snowy:'true'}}");
      UPPER_SUNFLOWER = бO.makeDynamic("{Name:'minecraft:sunflower',Properties:{half:'upper'}}");
      UPPER_LILAC = бO.makeDynamic("{Name:'minecraft:lilac',Properties:{half:'upper'}}");
      UPPER_TALL_GRASS = бO.makeDynamic("{Name:'minecraft:tall_grass',Properties:{half:'upper'}}");
      UPPER_LARGE_FERN = бO.makeDynamic("{Name:'minecraft:large_fern',Properties:{half:'upper'}}");
      UPPER_ROSE_BUSH = бO.makeDynamic("{Name:'minecraft:rose_bush',Properties:{half:'upper'}}");
      UPPER_PEONY = бO.makeDynamic("{Name:'minecraft:peony',Properties:{half:'upper'}}");
      FLOWER_POT_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         var0.put("minecraft:air0", бO.makeDynamic("{Name:'minecraft:flower_pot'}"));
         var0.put("minecraft:red_flower0", бO.makeDynamic("{Name:'minecraft:potted_poppy'}"));
         var0.put("minecraft:red_flower1", бO.makeDynamic("{Name:'minecraft:potted_blue_orchid'}"));
         var0.put("minecraft:red_flower2", бO.makeDynamic("{Name:'minecraft:potted_allium'}"));
         var0.put("minecraft:red_flower3", бO.makeDynamic("{Name:'minecraft:potted_azure_bluet'}"));
         var0.put("minecraft:red_flower4", бO.makeDynamic("{Name:'minecraft:potted_red_tulip'}"));
         var0.put("minecraft:red_flower5", бO.makeDynamic("{Name:'minecraft:potted_orange_tulip'}"));
         var0.put("minecraft:red_flower6", бO.makeDynamic("{Name:'minecraft:potted_white_tulip'}"));
         var0.put("minecraft:red_flower7", бO.makeDynamic("{Name:'minecraft:potted_pink_tulip'}"));
         var0.put("minecraft:red_flower8", бO.makeDynamic("{Name:'minecraft:potted_oxeye_daisy'}"));
         var0.put("minecraft:yellow_flower0", бO.makeDynamic("{Name:'minecraft:potted_dandelion'}"));
         var0.put("minecraft:sapling0", бO.makeDynamic("{Name:'minecraft:potted_oak_sapling'}"));
         var0.put("minecraft:sapling1", бO.makeDynamic("{Name:'minecraft:potted_spruce_sapling'}"));
         var0.put("minecraft:sapling2", бO.makeDynamic("{Name:'minecraft:potted_birch_sapling'}"));
         var0.put("minecraft:sapling3", бO.makeDynamic("{Name:'minecraft:potted_jungle_sapling'}"));
         var0.put("minecraft:sapling4", бO.makeDynamic("{Name:'minecraft:potted_acacia_sapling'}"));
         var0.put("minecraft:sapling5", бO.makeDynamic("{Name:'minecraft:potted_dark_oak_sapling'}"));
         var0.put("minecraft:red_mushroom0", бO.makeDynamic("{Name:'minecraft:potted_red_mushroom'}"));
         var0.put("minecraft:brown_mushroom0", бO.makeDynamic("{Name:'minecraft:potted_brown_mushroom'}"));
         var0.put("minecraft:deadbush0", бO.makeDynamic("{Name:'minecraft:potted_dead_bush'}"));
         var0.put("minecraft:tallgrass2", бO.makeDynamic("{Name:'minecraft:potted_fern'}"));
         var0.put("minecraft:cactus0", бO.getFixedNBTForID(2240));
      });
      SKULL_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         mapSkull(var0, 0, "skeleton", "skull");
         mapSkull(var0, 1, "wither_skeleton", "skull");
         mapSkull(var0, 2, "zombie", "head");
         mapSkull(var0, 3, "player", "head");
         mapSkull(var0, 4, "creeper", "head");
         mapSkull(var0, 5, "dragon", "head");
      });
      DOOR_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         mapDoor(var0, "oak_door", 1024);
         mapDoor(var0, "iron_door", 1136);
         mapDoor(var0, "spruce_door", 3088);
         mapDoor(var0, "birch_door", 3104);
         mapDoor(var0, "jungle_door", 3120);
         mapDoor(var0, "acacia_door", 3136);
         mapDoor(var0, "dark_oak_door", 3152);
      });
      NOTE_BLOCK_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         for (int var1 = 0; var1 < 26; var1++) {
            var0.put("true" + var1, бO.makeDynamic("{Name:'minecraft:note_block',Properties:{powered:'true',note:'" + var1 + "'}}"));
            var0.put("false" + var1, бO.makeDynamic("{Name:'minecraft:note_block',Properties:{powered:'false',note:'" + var1 + "'}}"));
         }
      });
      DYE_COLOR_MAP = (Int2ObjectMap)DataFixUtils.make(new Int2ObjectOpenHashMap(), var0 -> {
         var0.put(0, "white");
         var0.put(1, "orange");
         var0.put(2, "magenta");
         var0.put(3, "light_blue");
         var0.put(4, "yellow");
         var0.put(5, "lime");
         var0.put(6, "pink");
         var0.put(7, "gray");
         var0.put(8, "light_gray");
         var0.put(9, "cyan");
         var0.put(10, "purple");
         var0.put(11, "blue");
         var0.put(12, "brown");
         var0.put(13, "green");
         var0.put(14, "red");
         var0.put(15, "black");
      });
      BED_BLOCK_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         ObjectIterator var1 = DYE_COLOR_MAP.int2ObjectEntrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            if (!Objects.equals(var2.getValue(), "red")) {
               addBeds(var0, var2.getIntKey(), (String)var2.getValue());
            }
         }
      });
      BANNER_BLOCK_MAP = (Map)DataFixUtils.make(Maps.newHashMap(), var0 -> {
         ObjectIterator var1 = DYE_COLOR_MAP.int2ObjectEntrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            if (!Objects.equals(var2.getValue(), "white")) {
               addBanners(var0, 15 - var2.getIntKey(), (String)var2.getValue());
            }
         }
      });
      AIR = бO.getFixedNBTForID(0);
      FIX.set(2);
      FIX.set(3);
      FIX.set(110);
      FIX.set(140);
      FIX.set(144);
      FIX.set(25);
      FIX.set(86);
      FIX.set(26);
      FIX.set(176);
      FIX.set(177);
      FIX.set(175);
      FIX.set(64);
      FIX.set(71);
      FIX.set(193);
      FIX.set(194);
      FIX.set(195);
      FIX.set(196);
      FIX.set(197);
      VIRTUAL.set(54);
      VIRTUAL.set(146);
      VIRTUAL.set(25);
      VIRTUAL.set(26);
      VIRTUAL.set(51);
      VIRTUAL.set(53);
      VIRTUAL.set(67);
      VIRTUAL.set(108);
      VIRTUAL.set(109);
      VIRTUAL.set(114);
      VIRTUAL.set(128);
      VIRTUAL.set(134);
      VIRTUAL.set(135);
      VIRTUAL.set(136);
      VIRTUAL.set(156);
      VIRTUAL.set(163);
      VIRTUAL.set(164);
      VIRTUAL.set(180);
      VIRTUAL.set(203);
      VIRTUAL.set(55);
      VIRTUAL.set(85);
      VIRTUAL.set(113);
      VIRTUAL.set(188);
      VIRTUAL.set(189);
      VIRTUAL.set(190);
      VIRTUAL.set(191);
      VIRTUAL.set(192);
      VIRTUAL.set(93);
      VIRTUAL.set(94);
      VIRTUAL.set(101);
      VIRTUAL.set(102);
      VIRTUAL.set(160);
      VIRTUAL.set(106);
      VIRTUAL.set(107);
      VIRTUAL.set(183);
      VIRTUAL.set(184);
      VIRTUAL.set(185);
      VIRTUAL.set(186);
      VIRTUAL.set(187);
      VIRTUAL.set(132);
      VIRTUAL.set(139);
      VIRTUAL.set(199);
   }

   public TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.CHUNK);
      Type var2 = this.getOutputSchema().getType(7з.CHUNK);
      return this.writeFixAndRead("ChunkPalettedStorageFix", var1, var2, this::fix);
   }

   public static int idFor(衣Э var0, Dynamic var1) {
      int var2 = var0.getId(var1);
      if (var2 == -1) {
         var2 = var0.add(var1);
      }

      return var2;
   }

   private static void mapSkull(Map var0, int var1, String var2, String var3) {
      var0.put(var1 + "north", бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_" + var3 + "',Properties:{facing:'north'}}"));
      var0.put(var1 + "east", бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_" + var3 + "',Properties:{facing:'east'}}"));
      var0.put(var1 + "south", бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_" + var3 + "',Properties:{facing:'south'}}"));
      var0.put(var1 + "west", бO.makeDynamic("{Name:'minecraft:" + var2 + "_wall_" + var3 + "',Properties:{facing:'west'}}"));

      for (int var4 = 0; var4 < 16; var4++) {
         var0.put("" + var1 + var4, бO.makeDynamic("{Name:'minecraft:" + var2 + "_" + var3 + "',Properties:{rotation:'" + var4 + "'}}"));
      }
   }

   private Dynamic fix(Dynamic var1) {
      Optional var2 = var1.get("Level").result();
      return var2.isPresent() && ((Dynamic)var2.get()).get("Sections").asStreamOpt().result().isPresent()
         ? var1.set("Level", new йх((Dynamic)var2.get()).write())
         : var1;
   }
}
