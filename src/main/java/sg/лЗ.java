package sg;

import catlavan.util.Reflector;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public enum лЗ implements Constable, Comparable, НO {
   static лЗ[] $VALUES;
   int id;
   String translationKey;
   int colorValue;
   Чг mapColor;
   int textColor;
   int swappedColorValue;
   ьв tag;
   float[] colorComponentValues;
   int fireworkColor;
   static лЗ[] VALUES = new лЗ[]{
      лЗ.WHITE,
      лЗ.ORANGE,
      лЗ.MAGENTA,
      лЗ.LIGHT_BLUE,
      лЗ.YELLOW,
      лЗ.LIME,
      лЗ.PINK,
      лЗ.GRAY,
      лЗ.LIGHT_GRAY,
      лЗ.CYAN,
      лЗ.PURPLE,
      лЗ.BLUE,
      лЗ.BROWN,
      лЗ.GREEN,
      лЗ.RED,
      лЗ.BLACK
   };
   Int2ObjectOpenHashMap BY_FIREWORK_COLOR;
   лЗ WHITE;
   лЗ ORANGE;
   лЗ MAGENTA;
   лЗ LIGHT_BLUE;
   лЗ YELLOW;
   лЗ LIME;
   лЗ PINK;
   лЗ GRAY;
   лЗ LIGHT_GRAY;
   лЗ CYAN;
   лЗ PURPLE;
   лЗ BLUE;
   лЗ BROWN;
   лЗ GREEN;
   лЗ RED;
   лЗ BLACK;

   private лЗ(int var3, String var4, int var5, Чг var6, int var7, int var8) {
      this.id = var3;
      this.translationKey = var4;
      this.colorValue = var5;
      this.mapColor = var6;
      this.textColor = var8;
      int var9 = (var5 & 0xFF0000) >> 16;
      int var10 = (var5 & 0xFF00) >> 8;
      int var11 = (var5 & 0xFF) >> 0;
      this.swappedColorValue = var11 << 16 | var10 << 8 | var9 << 0;
      this.tag = (ьв)Reflector.optionalItemCreateOptional.3(new до("forge", "dyes/" + var4));
      this.colorComponentValues = new float[]{(float)var9 / 255.0F, (float)var10 / 255.0F, (float)var11 / 255.0F};
      this.fireworkColor = var7;
   }

   public int getId() {
      return this.id;
   }

   public String getTranslationKey() {
      return this.translationKey;
   }

   public float[] getColorComponentValues() {
      return this.colorComponentValues;
   }

   public Чг getMapColor() {
      return this.mapColor;
   }

   public int getFireworkColor() {
      return this.fireworkColor;
   }

   public int getTextColor() {
      return this.textColor;
   }

   public static лЗ byId(int var0) {
      if (var0 < 0 || var0 >= VALUES.length) {
         var0 = 0;
      }

      return VALUES[var0];
   }

   public static лЗ byTranslationKey(String var0, лЗ var1) {
      for (лЗ var5 : values()) {
         if (var5.translationKey.equals(var0)) {
            return var5;
         }
      }

      return var1;
   }

   public static лЗ byFireworkColor(int var0) {
      return (лЗ)BY_FIREWORK_COLOR.get(var0);
   }

   @Override
   public String toString() {
      return this.translationKey;
   }

   @Override
   public String getString() {
      return this.translationKey;
   }

   public void setColorComponentValues(float[] var1) {
      this.colorComponentValues = var1;
   }

   public int getColorValue() {
      return this.colorValue;
   }

   public ьв getTag() {
      return this.tag;
   }

   public static лЗ getColor(мЕ var0) {
      if (var0.getItem() instanceof П弟) {
         return ((П弟)var0.getItem()).getDyeColor();
      } else {
         for (лЗ var4 : VALUES) {
            if (var0.getItem().isIn(var4.getTag())) {
               return var4;
            }
         }

         return null;
      }
   }

   public static void 诶诶2() {
      WHITE = new лЗ(0, "white", 16383998, Чг.SNOW, 15790320, 16777215);
      ORANGE = new лЗ(1, "orange", 16351261, Чг.ADOBE, 15435844, 16738335);
      MAGENTA = new лЗ(2, "magenta", 13061821, Чг.MAGENTA, 12801229, 16711935);
      LIGHT_BLUE = new лЗ(3, "light_blue", 3847130, Чг.LIGHT_BLUE, 6719955, 10141901);
      YELLOW = new лЗ(4, "yellow", 16701501, Чг.YELLOW, 14602026, 16776960);
      LIME = new лЗ(5, "lime", 8439583, Чг.LIME, 4312372, 12582656);
      PINK = new лЗ(6, "pink", 15961002, Чг.PINK, 14188952, 16738740);
      GRAY = new лЗ(7, "gray", 4673362, Чг.GRAY, 4408131, 8421504);
      LIGHT_GRAY = new лЗ(8, "light_gray", 10329495, Чг.LIGHT_GRAY, 11250603, 13882323);
      CYAN = new лЗ(9, "cyan", 1481884, Чг.CYAN, 2651799, 65535);
      PURPLE = new лЗ(10, "purple", 8991416, Чг.PURPLE, 8073150, 10494192);
      BLUE = new лЗ(11, "blue", 3949738, Чг.BLUE, 2437522, 255);
      BROWN = new лЗ(12, "brown", 8606770, Чг.BROWN, 5320730, 9127187);
      GREEN = new лЗ(13, "green", 6192150, Чг.GREEN, 3887386, 65280);
      RED = new лЗ(14, "red", 11546150, Чг.RED, 11743532, 16711680);
      BLACK = new лЗ(15, "black", 1908001, Чг.BLACK, 1973019, 0);
      $VALUES = $values();
      VALUES = Arrays.stream(values()).sorted(Comparator.comparingInt(лЗ::getId)).toArray(лЗ[]::new);
      BY_FIREWORK_COLOR = new Int2ObjectOpenHashMap(Arrays.stream(values()).collect(Collectors.toMap(var0 -> var0.fireworkColor, var0 -> (лЗ)var0)));
   }
}
