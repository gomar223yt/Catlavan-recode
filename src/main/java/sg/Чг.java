package sg;

import java.lang.constant.Constable;

public class Чг implements Constable, Comparable {
   Чг[] COLORS;
   Чг AIR;
   Чг GRASS;
   Чг SAND;
   Чг WOOL;
   Чг TNT;
   Чг ICE;
   Чг IRON;
   Чг FOLIAGE;
   Чг SNOW;
   Чг CLAY;
   Чг DIRT;
   Чг STONE;
   Чг WATER;
   Чг WOOD;
   Чг QUARTZ;
   Чг ADOBE;
   Чг MAGENTA;
   Чг LIGHT_BLUE;
   Чг YELLOW;
   Чг LIME;
   Чг PINK;
   Чг GRAY;
   Чг LIGHT_GRAY;
   Чг CYAN;
   Чг PURPLE;
   Чг BLUE;
   Чг BROWN;
   Чг GREEN;
   Чг RED;
   Чг BLACK;
   Чг GOLD;
   Чг DIAMOND;
   Чг LAPIS;
   Чг EMERALD;
   Чг OBSIDIAN;
   Чг NETHERRACK;
   Чг WHITE_TERRACOTTA;
   Чг ORANGE_TERRACOTTA;
   Чг MAGENTA_TERRACOTTA;
   Чг LIGHT_BLUE_TERRACOTTA;
   Чг YELLOW_TERRACOTTA;
   Чг LIME_TERRACOTTA;
   Чг PINK_TERRACOTTA;
   Чг GRAY_TERRACOTTA;
   Чг LIGHT_GRAY_TERRACOTTA;
   Чг CYAN_TERRACOTTA;
   Чг PURPLE_TERRACOTTA;
   Чг BLUE_TERRACOTTA;
   Чг BROWN_TERRACOTTA;
   Чг GREEN_TERRACOTTA;
   Чг RED_TERRACOTTA;
   Чг BLACK_TERRACOTTA;
   Чг CRIMSON_NYLIUM;
   Чг CRIMSON_STEM;
   Чг CRIMSON_HYPHAE;
   Чг WARPED_NYLIUM;
   Чг WARPED_STEM;
   Чг WARPED_HYPHAE;
   Чг WARPED_WART;
   int colorValue;
   int colorIndex;

   public static void _м/* $VF was: 1м*/() {
      COLORS = new Чг[64];
      AIR = new Чг(0, 0);
      GRASS = new Чг(1, 8368696);
      SAND = new Чг(2, 16247203);
      WOOL = new Чг(3, 13092807);
      TNT = new Чг(4, 16711680);
      ICE = new Чг(5, 10526975);
      IRON = new Чг(6, 10987431);
      FOLIAGE = new Чг(7, 31744);
      SNOW = new Чг(8, 16777215);
      CLAY = new Чг(9, 10791096);
      DIRT = new Чг(10, 9923917);
      STONE = new Чг(11, 7368816);
      WATER = new Чг(12, 4210943);
      WOOD = new Чг(13, 9402184);
      QUARTZ = new Чг(14, 16776437);
      ADOBE = new Чг(15, 14188339);
      MAGENTA = new Чг(16, 11685080);
      LIGHT_BLUE = new Чг(17, 6724056);
      YELLOW = new Чг(18, 15066419);
      LIME = new Чг(19, 8375321);
      PINK = new Чг(20, 15892389);
      GRAY = new Чг(21, 5000268);
      LIGHT_GRAY = new Чг(22, 10066329);
      CYAN = new Чг(23, 5013401);
      PURPLE = new Чг(24, 8339378);
      BLUE = new Чг(25, 3361970);
      BROWN = new Чг(26, 6704179);
      GREEN = new Чг(27, 6717235);
      RED = new Чг(28, 10040115);
      BLACK = new Чг(29, 1644825);
      GOLD = new Чг(30, 16445005);
      DIAMOND = new Чг(31, 6085589);
      LAPIS = new Чг(32, 4882687);
      EMERALD = new Чг(33, 55610);
      OBSIDIAN = new Чг(34, 8476209);
      NETHERRACK = new Чг(35, 7340544);
      WHITE_TERRACOTTA = new Чг(36, 13742497);
      ORANGE_TERRACOTTA = new Чг(37, 10441252);
      MAGENTA_TERRACOTTA = new Чг(38, 9787244);
      LIGHT_BLUE_TERRACOTTA = new Чг(39, 7367818);
      YELLOW_TERRACOTTA = new Чг(40, 12223780);
      LIME_TERRACOTTA = new Чг(41, 6780213);
      PINK_TERRACOTTA = new Чг(42, 10505550);
      GRAY_TERRACOTTA = new Чг(43, 3746083);
      LIGHT_GRAY_TERRACOTTA = new Чг(44, 8874850);
      CYAN_TERRACOTTA = new Чг(45, 5725276);
      PURPLE_TERRACOTTA = new Чг(46, 8014168);
      BLUE_TERRACOTTA = new Чг(47, 4996700);
      BROWN_TERRACOTTA = new Чг(48, 4993571);
      GREEN_TERRACOTTA = new Чг(49, 5001770);
      RED_TERRACOTTA = new Чг(50, 9321518);
      BLACK_TERRACOTTA = new Чг(51, 2430480);
      CRIMSON_NYLIUM = new Чг(52, 12398641);
      CRIMSON_STEM = new Чг(53, 9715553);
      CRIMSON_HYPHAE = new Чг(54, 6035741);
      WARPED_NYLIUM = new Чг(55, 1474182);
      WARPED_STEM = new Чг(56, 3837580);
      WARPED_HYPHAE = new Чг(57, 5647422);
      WARPED_WART = new Чг(58, 1356933);
   }

   public int getMapColor(int var1) {
      short var2 = 220;
      if (var1 == 3) {
         var2 = 135;
      }

      if (var1 == 2) {
         var2 = 255;
      }

      if (var1 == 1) {
         var2 = 220;
      }

      if (var1 == 0) {
         var2 = 180;
      }

      int var3 = (this.colorValue >> 16 & 0xFF) * var2 / 255;
      int var4 = (this.colorValue >> 8 & 0xFF) * var2 / 255;
      int var5 = (this.colorValue & 0xFF) * var2 / 255;
      return 0xFF000000 | var5 << 16 | var4 << 8 | var3;
   }

   private Чг(int var1, int var2) {
      if (var1 >= 0 && var1 <= 63) {
         this.colorIndex = var1;
         this.colorValue = var2;
         COLORS[var1] = this;
      } else {
         throw new IndexOutOfBoundsException("Map colour ID must be between 0 and 63 (inclusive)");
      }
   }
}
