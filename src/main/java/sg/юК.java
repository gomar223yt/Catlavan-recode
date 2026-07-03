package sg;

import java.lang.constant.Constable;

public enum юК implements Constable, Comparable {
   юК[] $VALUES;
   弟l ы;
   弟l Ф;
   юК DOWN;
   юК UP;
   юК NORTH;
   юК SOUTH;
   юК WEST;
   юК EAST;
   юК NORTH_WEST;
   юК NORTH_EAST;
   юК SOUTH_WEST;
   юК SOUTH_EAST;
   юК DOWN_NORTH;
   юК DOWN_SOUTH;
   юК UP_NORTH;
   юК UP_SOUTH;
   юК DOWN_WEST;
   юК DOWN_EAST;
   юК UP_WEST;
   юК UP_EAST;

   private юК(弟l var3) {
      this.ы = var3;
   }

   private юК(弟l var3, 弟l var4) {
      this.ы = var3;
      this.Ф = var4;
   }

   public 弟l И() {
      return this.ы;
   }

   public 弟l В() {
      return this.Ф;
   }

   цМ И(цМ var1) {
      var1 = var1.offset(this.ы, 1);
      if (this.Ф != null) {
         var1 = var1.offset(this.Ф, 1);
      }

      return var1;
   }

   public int 诶г() {
      int var1 = this.ы.getXOffset();
      if (this.Ф != null) {
         var1 += this.Ф.getXOffset();
      }

      return var1;
   }

   public int 诶0() {
      int var1 = this.ы.getYOffset();
      if (this.Ф != null) {
         var1 += this.Ф.getYOffset();
      }

      return var1;
   }

   public int 诶ф() {
      int var1 = this.ы.getZOffset();
      if (this.Ф != null) {
         var1 += this.Ф.getZOffset();
      }

      return var1;
   }

   public boolean 诶6() {
      return this.Ф != null;
   }

   public static void сЕ() {
      DOWN = new юК(弟l.DOWN);
      UP = new юК(弟l.UP);
      NORTH = new юК(弟l.NORTH);
      SOUTH = new юК(弟l.SOUTH);
      WEST = new юК(弟l.WEST);
      EAST = new юК(弟l.EAST);
      NORTH_WEST = new юК(弟l.NORTH, 弟l.WEST);
      NORTH_EAST = new юК(弟l.NORTH, 弟l.EAST);
      SOUTH_WEST = new юК(弟l.SOUTH, 弟l.WEST);
      SOUTH_EAST = new юК(弟l.SOUTH, 弟l.EAST);
      DOWN_NORTH = new юК(弟l.DOWN, 弟l.NORTH);
      DOWN_SOUTH = new юК(弟l.DOWN, 弟l.SOUTH);
      UP_NORTH = new юК(弟l.UP, 弟l.NORTH);
      UP_SOUTH = new юК(弟l.UP, 弟l.SOUTH);
      DOWN_WEST = new юК(弟l.DOWN, 弟l.WEST);
      DOWN_EAST = new юК(弟l.DOWN, 弟l.EAST);
      UP_WEST = new юК(弟l.UP, 弟l.WEST);
      UP_EAST = new юК(弟l.UP, 弟l.EAST);
      $VALUES = $values();
   }
}
