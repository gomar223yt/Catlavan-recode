package sg;

import java.lang.constant.Constable;
import java.util.Arrays;

public enum Уш implements Constable, Comparable {
   static Уш[] $VALUES;
   String fileName;
   String hashname;
   boolean hasPatternItem;
   Уш BASE;
   Уш SQUARE_BOTTOM_LEFT;
   Уш SQUARE_BOTTOM_RIGHT;
   Уш SQUARE_TOP_LEFT;
   Уш SQUARE_TOP_RIGHT;
   Уш STRIPE_BOTTOM;
   Уш STRIPE_TOP;
   Уш STRIPE_LEFT;
   Уш STRIPE_RIGHT;
   Уш STRIPE_CENTER;
   Уш STRIPE_MIDDLE;
   Уш STRIPE_DOWNRIGHT;
   Уш STRIPE_DOWNLEFT;
   Уш STRIPE_SMALL;
   Уш CROSS;
   Уш STRAIGHT_CROSS;
   Уш TRIANGLE_BOTTOM;
   Уш TRIANGLE_TOP;
   Уш TRIANGLES_BOTTOM;
   Уш TRIANGLES_TOP;
   Уш DIAGONAL_LEFT;
   Уш DIAGONAL_RIGHT;
   Уш DIAGONAL_LEFT_MIRROR;
   Уш DIAGONAL_RIGHT_MIRROR;
   Уш CIRCLE_MIDDLE;
   Уш RHOMBUS_MIDDLE;
   Уш HALF_VERTICAL;
   Уш HALF_HORIZONTAL;
   Уш HALF_VERTICAL_MIRROR;
   Уш HALF_HORIZONTAL_MIRROR;
   Уш BORDER;
   Уш CURLY_BORDER;
   Уш GRADIENT;
   Уш GRADIENT_UP;
   Уш BRICKS;
   Уш GLOBE;
   Уш CREEPER;
   Уш SKULL;
   Уш FLOWER;
   Уш MOJANG;
   Уш PIGLIN;
   Уш[] BANNER_PATTERNS;
   int BANNER_PATTERNS_COUNT;
   int BANNERS_WITH_ITEMS;
   int PATTERN_ITEM_INDEX;

   private Уш(String var3, String var4) {
      this(var3, var4, false);
   }

   private Уш(String var3, String var4, boolean var5) {
      this.fileName = var3;
      this.hashname = var4;
      this.hasPatternItem = var5;
   }

   public до getTextureLocation(boolean var1) {
      String var2 = var1 ? "banner" : "shield";
      return new до("entity/" + var2 + "/" + this.getFileName());
   }

   public String getFileName() {
      return this.fileName;
   }

   public String getHashname() {
      return this.hashname;
   }

   public static Уш byHash(String var0) {
      for (Уш var4 : values()) {
         if (var4.hashname.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static void ЦъВ() {
      BASE = new Уш("base", "b", false);
      SQUARE_BOTTOM_LEFT = new Уш("square_bottom_left", "bl");
      SQUARE_BOTTOM_RIGHT = new Уш("square_bottom_right", "br");
      SQUARE_TOP_LEFT = new Уш("square_top_left", "tl");
      SQUARE_TOP_RIGHT = new Уш("square_top_right", "tr");
      STRIPE_BOTTOM = new Уш("stripe_bottom", "bs");
      STRIPE_TOP = new Уш("stripe_top", "ts");
      STRIPE_LEFT = new Уш("stripe_left", "ls");
      STRIPE_RIGHT = new Уш("stripe_right", "rs");
      STRIPE_CENTER = new Уш("stripe_center", "cs");
      STRIPE_MIDDLE = new Уш("stripe_middle", "ms");
      STRIPE_DOWNRIGHT = new Уш("stripe_downright", "drs");
      STRIPE_DOWNLEFT = new Уш("stripe_downleft", "dls");
      STRIPE_SMALL = new Уш("small_stripes", "ss");
      CROSS = new Уш("cross", "cr");
      STRAIGHT_CROSS = new Уш("straight_cross", "sc");
      TRIANGLE_BOTTOM = new Уш("triangle_bottom", "bt");
      TRIANGLE_TOP = new Уш("triangle_top", "tt");
      TRIANGLES_BOTTOM = new Уш("triangles_bottom", "bts");
      TRIANGLES_TOP = new Уш("triangles_top", "tts");
      DIAGONAL_LEFT = new Уш("diagonal_left", "ld");
      DIAGONAL_RIGHT = new Уш("diagonal_up_right", "rd");
      DIAGONAL_LEFT_MIRROR = new Уш("diagonal_up_left", "lud");
      DIAGONAL_RIGHT_MIRROR = new Уш("diagonal_right", "rud");
      CIRCLE_MIDDLE = new Уш("circle", "mc");
      RHOMBUS_MIDDLE = new Уш("rhombus", "mr");
      HALF_VERTICAL = new Уш("half_vertical", "vh");
      HALF_HORIZONTAL = new Уш("half_horizontal", "hh");
      HALF_VERTICAL_MIRROR = new Уш("half_vertical_right", "vhr");
      HALF_HORIZONTAL_MIRROR = new Уш("half_horizontal_bottom", "hhb");
      BORDER = new Уш("border", "bo");
      CURLY_BORDER = new Уш("curly_border", "cbo");
      GRADIENT = new Уш("gradient", "gra");
      GRADIENT_UP = new Уш("gradient_up", "gru");
      BRICKS = new Уш("bricks", "bri");
      GLOBE = new Уш("globe", "glb", true);
      CREEPER = new Уш("creeper", "cre", true);
      SKULL = new Уш("skull", "sku", true);
      FLOWER = new Уш("flower", "flo", true);
      MOJANG = new Уш("mojang", "moj", true);
      PIGLIN = new Уш("piglin", "pig", true);
      $VALUES = $values();
      BANNER_PATTERNS = values();
      BANNER_PATTERNS_COUNT = BANNER_PATTERNS.length;
      BANNERS_WITH_ITEMS = (int)Arrays.stream(BANNER_PATTERNS).filter(var0 -> var0.hasPatternItem).count();
      PATTERN_ITEM_INDEX = BANNER_PATTERNS_COUNT - BANNERS_WITH_ITEMS - 1;
   }
}
