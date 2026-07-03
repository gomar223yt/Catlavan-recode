package sg;

import java.lang.constant.Constable;

enum ыо implements Constable, Comparable {
   static ыо[] $VALUES = new ыо[]{ыо.UP, ыо.DOWN, ыо.LEFT, ыо.RIGHT};
   弟l facing;
   int xOffset;
   int yOffset;
   static ыо DOWN = new ыо(null, 0, 1);
   static ыо UP = new ыо(null, 0, -1);
   ыо LEFT;
   ыо RIGHT;

   private ыо(弟l var3, int var4, int var5) {
      this.facing = var3;
      this.xOffset = var4;
      this.yOffset = var5;
   }

   public 弟l getFacing() {
      return this.facing;
   }

   public int getXOffset() {
      return this.xOffset;
   }

   public int getYOffset() {
      return this.yOffset;
   }

   private boolean isHorizontal() {
      return this == DOWN || this == UP;
   }

   public static void кН() {
      UP = new ыо(弟l.UP, 0, -1);
      DOWN = new ыо(弟l.DOWN, 0, 1);
      LEFT = new ыо(弟l.EAST, -1, 0);
      RIGHT = new ыо(弟l.WEST, 1, 0);
      $VALUES = $values();
   }
}
