package sg;

import java.lang.constant.Constable;

public enum цю implements Constable, Comparable {
   static цю[] $VALUES = new цю[]{
      цю.PLAYER,
      цю.FRAME,
      цю.RED_MARKER,
      цю.BLUE_MARKER,
      цю.TARGET_X,
      цю.TARGET_POINT,
      цю.PLAYER_OFF_MAP,
      цю.PLAYER_OFF_LIMITS,
      цю.MANSION,
      цю.MONUMENT,
      цю.BANNER_WHITE,
      цю.BANNER_ORANGE,
      цю.BANNER_MAGENTA,
      цю.BANNER_LIGHT_BLUE,
      цю.BANNER_YELLOW,
      цю.BANNER_LIME,
      цю.BANNER_PINK,
      цю.BANNER_GRAY,
      цю.BANNER_LIGHT_GRAY,
      цю.BANNER_CYAN,
      цю.BANNER_PURPLE,
      цю.BANNER_BLUE,
      цю.BANNER_BROWN,
      цю.BANNER_GREEN,
      цю.BANNER_RED,
      цю.BANNER_BLACK,
      цю.RED_X
   };
   byte icon = (byte)this.ordinal();
   boolean renderedOnFrame;
   int mapColor;
   цю PLAYER;
   цю FRAME;
   цю RED_MARKER;
   цю BLUE_MARKER;
   цю TARGET_X;
   цю TARGET_POINT;
   цю PLAYER_OFF_MAP;
   цю PLAYER_OFF_LIMITS;
   цю MANSION;
   цю MONUMENT;
   цю BANNER_WHITE;
   цю BANNER_ORANGE;
   цю BANNER_MAGENTA;
   цю BANNER_LIGHT_BLUE;
   цю BANNER_YELLOW;
   цю BANNER_LIME;
   цю BANNER_PINK;
   цю BANNER_GRAY;
   цю BANNER_LIGHT_GRAY;
   цю BANNER_CYAN;
   цю BANNER_PURPLE;
   цю BANNER_BLUE;
   цю BANNER_BROWN;
   цю BANNER_GREEN;
   цю BANNER_RED;
   цю BANNER_BLACK;
   цю RED_X;

   private цю(boolean var3) {
      this(var3, -1);
   }

   private цю(boolean var3, int var4) {
      this.renderedOnFrame = var3;
      this.mapColor = var4;
   }

   public byte getIcon() {
      return this.icon;
   }

   public boolean isRenderedOnFrame() {
      return this.renderedOnFrame;
   }

   public boolean hasMapColor() {
      return this.mapColor >= 0;
   }

   public int getMapColor() {
      return this.mapColor;
   }

   public static цю byIcon(byte var0) {
      return values()[УХ.clamp(var0, 0, values().length - 1)];
   }

   public static void АБ() {
      PLAYER = new цю(false);
      FRAME = new цю(true);
      RED_MARKER = new цю(false);
      BLUE_MARKER = new цю(false);
      TARGET_X = new цю(true);
      TARGET_POINT = new цю(true);
      PLAYER_OFF_MAP = new цю(false);
      PLAYER_OFF_LIMITS = new цю(false);
      MANSION = new цю(true, 5393476);
      MONUMENT = new цю(true, 3830373);
      BANNER_WHITE = new цю(true);
      BANNER_ORANGE = new цю(true);
      BANNER_MAGENTA = new цю(true);
      BANNER_LIGHT_BLUE = new цю(true);
      BANNER_YELLOW = new цю(true);
      BANNER_LIME = new цю(true);
      BANNER_PINK = new цю(true);
      BANNER_GRAY = new цю(true);
      BANNER_LIGHT_GRAY = new цю(true);
      BANNER_CYAN = new цю(true);
      BANNER_PURPLE = new цю(true);
      BANNER_BLUE = new цю(true);
      BANNER_BROWN = new цю(true);
      BANNER_GREEN = new цю(true);
      BANNER_RED = new цю(true);
      BANNER_BLACK = new цю(true);
      RED_X = new цю(true);
      $VALUES = $values();
   }
}
