package sg;

import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public enum ж诶 implements Constable, Comparable {
   static ж诶[] $VALUES = new ж诶[]{
      ж诶.BLACK,
      ж诶.DARK_BLUE,
      ж诶.DARK_GREEN,
      ж诶.DARK_AQUA,
      ж诶.DARK_RED,
      ж诶.DARK_PURPLE,
      ж诶.GOLD,
      ж诶.GRAY,
      ж诶.DARK_GRAY,
      ж诶.BLUE,
      ж诶.GREEN,
      ж诶.AQUA,
      ж诶.RED,
      ж诶.LIGHT_PURPLE,
      ж诶.YELLOW,
      ж诶.WHITE,
      ж诶.OBFUSCATED,
      ж诶.BOLD,
      ж诶.STRIKETHROUGH,
      ж诶.UNDERLINE,
      ж诶.ITALIC,
      ж诶.RESET
   };
   String name;
   char formattingCode;
   boolean fancyStyling;
   int colorIndex;
   Integer color;
   String controlString;
   static ж诶 RESET = new ж诶("RESET", 'r', 0, "§r");
   static Pattern FORMATTING_CODE_PATTERN;
   Map NAME_MAPPING;
   ж诶 BLACK;
   ж诶 DARK_BLUE;
   ж诶 DARK_GREEN;
   ж诶 DARK_AQUA;
   ж诶 DARK_RED;
   ж诶 DARK_PURPLE;
   ж诶 GOLD;
   ж诶 GRAY;
   ж诶 DARK_GRAY;
   ж诶 BLUE;
   ж诶 GREEN;
   ж诶 AQUA;
   ж诶 RED;
   ж诶 LIGHT_PURPLE;
   ж诶 YELLOW;
   ж诶 WHITE;
   ж诶 OBFUSCATED;
   ж诶 BOLD;
   ж诶 STRIKETHROUGH;
   ж诶 UNDERLINE;
   ж诶 ITALIC;

   public static Collection getValidValues(boolean var0, boolean var1) {
      ArrayList var2 = Lists.newArrayList();

      for (ж诶 var6 : values()) {
         if ((!var6.isColor() || var0) && (!var6.isFancyStyling() || var1)) {
            var2.add(var6.getFriendlyName());
         }
      }

      return var2;
   }

   private static String lowercaseAlpha(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
   }

   private ж诶(String var3, char var4, int var5, Integer var6) {
      this(var3, var4, false, var5, var6);
   }

   private ж诶(String var3, char var4, boolean var5) {
      this(var3, var4, var5, -1, (Integer)null);
   }

   private ж诶(String var3, char var4, boolean var5, int var6, Integer var7) {
      this.name = var3;
      this.formattingCode = var4;
      this.fancyStyling = var5;
      this.colorIndex = var6;
      this.color = var7;
      this.controlString = "§" + var4;
   }

   public int getColorIndex() {
      return this.colorIndex;
   }

   public boolean isFancyStyling() {
      return this.fancyStyling;
   }

   public boolean isColor() {
      return !this.fancyStyling && this != RESET;
   }

   public Integer getColor() {
      return this.color;
   }

   public String getFriendlyName() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   @Override
   public String toString() {
      return this.controlString;
   }

   public static String getTextWithoutFormattingCodes(String var0) {
      return var0 == null ? null : FORMATTING_CODE_PATTERN.matcher(var0).replaceAll("");
   }

   public static ж诶 getValueByName(String var0) {
      return var0 == null ? null : (ж诶)NAME_MAPPING.get(lowercaseAlpha(var0));
   }

   public static ж诶 fromColorIndex(int var0) {
      if (var0 < 0) {
         return RESET;
      } else {
         for (ж诶 var4 : values()) {
            if (var4.getColorIndex() == var0) {
               return var4;
            }
         }

         return null;
      }
   }

   public static ж诶 fromFormattingCode(char var0) {
      char var1 = Character.toString(var0).toLowerCase(Locale.ROOT).charAt(0);

      for (ж诶 var5 : values()) {
         if (var5.formattingCode == var1) {
            return var5;
         }
      }

      return null;
   }

   public static void м7() {
      BLACK = new ж诶("BLACK", '0', 0, 0);
      DARK_BLUE = new ж诶("DARK_BLUE", '1', 1, 170);
      DARK_GREEN = new ж诶("DARK_GREEN", '2', 2, 43520);
      DARK_AQUA = new ж诶("DARK_AQUA", '3', 3, 43690);
      DARK_RED = new ж诶("DARK_RED", '4', 4, 11141120);
      DARK_PURPLE = new ж诶("DARK_PURPLE", '5', 5, 11141290);
      GOLD = new ж诶("GOLD", '6', 6, 16755200);
      GRAY = new ж诶("GRAY", '7', 7, 11184810);
      DARK_GRAY = new ж诶("DARK_GRAY", '8', 8, 5592405);
      BLUE = new ж诶("BLUE", '9', 9, 5592575);
      GREEN = new ж诶("GREEN", 'a', 10, 5635925);
      AQUA = new ж诶("AQUA", 'b', 11, 5636095);
      RED = new ж诶("RED", 'c', 12, 16733525);
      LIGHT_PURPLE = new ж诶("LIGHT_PURPLE", 'd', 13, 16733695);
      YELLOW = new ж诶("YELLOW", 'e', 14, 16777045);
      WHITE = new ж诶("WHITE", 'f', 15, 16777215);
      OBFUSCATED = new ж诶("OBFUSCATED", 'k', true);
      BOLD = new ж诶("BOLD", 'l', true);
      STRIKETHROUGH = new ж诶("STRIKETHROUGH", 'm', true);
      UNDERLINE = new ж诶("UNDERLINE", 'n', true);
      ITALIC = new ж诶("ITALIC", 'o', true);
      RESET = new ж诶("RESET", 'r', -1, (Integer)null);
      $VALUES = $values();
      NAME_MAPPING = Arrays.stream(values()).collect(Collectors.toMap(var0 -> lowercaseAlpha(var0.name), var0 -> (ж诶)var0));
      FORMATTING_CODE_PATTERN = Pattern.compile("(?i)§[0-9A-FK-OR]");
   }
}
