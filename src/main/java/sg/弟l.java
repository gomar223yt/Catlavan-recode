package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public enum 弟l implements Constable, Comparable, НO {
   static 弟l[] $VALUES;
   int index;
   int horizontalIndex;
   int opposite;
   String name;
   弟l$ы axis;
   弟l$ж axisDirection;
   3й directionVec;
   static 弟l EAST = new 弟l(5, 4, 3, null, null, null, null);
   static 弟l WEST = new 弟l(4, 5, 1, null, null, null, null);
   static 弟l UP = new 弟l(1, 0, -1, null, null, null, null);
   static 弟l DOWN = new 弟l(0, 1, -1, null, null, null, null);
   static 弟l SOUTH = new 弟l(3, 2, 0, null, null, null, null);
   static 弟l NORTH = new 弟l(2, 3, 2, null, null, null, null);
   static 弟l[] VALUES = new 弟l[]{DOWN, UP, NORTH, SOUTH, WEST, EAST};
   static Map NAME_LOOKUP;
   弟l[] BY_INDEX;
   弟l[] BY_HORIZONTAL_INDEX;
   static Long2ObjectMap BY_LONG;

   private 弟l(int var3, int var4, int var5, String var6, 弟l$ж var7, 弟l$ы var8, 3й var9) {
      this.index = var3;
      this.horizontalIndex = var5;
      this.opposite = var4;
      this.name = var6;
      this.axis = var8;
      this.axisDirection = var7;
      this.directionVec = var9;
   }

   public static 弟l[] getFacingDirections(ЪЮ var0) {
      float var1 = var0.getPitch(1.0F) * (float) (Math.PI / 180.0);
      float var2 = -var0.getYaw(1.0F) * (float) (Math.PI / 180.0);
      float var3 = УХ.sin(var1);
      float var4 = УХ.cos(var1);
      float var5 = УХ.sin(var2);
      float var6 = УХ.cos(var2);
      boolean var7 = var5 > 0.0F;
      boolean var8 = var3 < 0.0F;
      boolean var9 = var6 > 0.0F;
      float var10 = var7 ? var5 : -var5;
      float var11 = var8 ? -var3 : var3;
      float var12 = var9 ? var6 : -var6;
      float var13 = var10 * var4;
      float var14 = var12 * var4;
      弟l var15 = var7 ? EAST : WEST;
      弟l var16 = var8 ? UP : DOWN;
      弟l var17 = var9 ? SOUTH : NORTH;
      if (var10 > var12) {
         if (var11 > var13) {
            return compose(var16, var15, var17);
         } else {
            return var14 > var11 ? compose(var15, var17, var16) : compose(var15, var16, var17);
         }
      } else if (var11 > var14) {
         return compose(var16, var17, var15);
      } else {
         return var13 > var11 ? compose(var17, var15, var16) : compose(var17, var16, var15);
      }
   }

   private static 弟l[] compose(弟l var0, 弟l var1, 弟l var2) {
      return new 弟l[]{var0, var1, var2, var2.getOpposite(), var1.getOpposite(), var0.getOpposite()};
   }

   public static 弟l rotateFace(Ф8 var0, 弟l var1) {
      3й var2 = var1.getDirectionVec();
      ъХ var3 = new ъХ((float)var2.getX(), (float)var2.getY(), (float)var2.getZ(), 0.0F);
      var3.transform(var0);
      return getFacingFromVector(var3.getX(), var3.getY(), var3.getZ());
   }

   public ъO getRotation() {
      ъO var1 = 0с.XP.rotationDegrees(90.0F);
      switch (弟l$ф.$SwitchMap$net$minecraft$util$Direction[this.ordinal()]) {
         case 1:
            return 0с.XP.rotationDegrees(180.0F);
         case 2:
            return ъO.ONE.copy();
         case 3:
            var1.multiply(0с.ZP.rotationDegrees(180.0F));
            return var1;
         case 4:
            return var1;
         case 5:
            var1.multiply(0с.ZP.rotationDegrees(90.0F));
            return var1;
         case 6:
         default:
            var1.multiply(0с.ZP.rotationDegrees(-90.0F));
            return var1;
      }
   }

   public int getIndex() {
      return this.index;
   }

   public int getHorizontalIndex() {
      return this.horizontalIndex;
   }

   public 弟l$ж getAxisDirection() {
      return this.axisDirection;
   }

   public 弟l getOpposite() {
      return VALUES[this.opposite];
   }

   public 弟l rotateY() {
      switch (弟l$ф.$SwitchMap$net$minecraft$util$Direction[this.ordinal()]) {
         case 3:
            return EAST;
         case 4:
            return WEST;
         case 5:
            return NORTH;
         case 6:
            return SOUTH;
         default:
            throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   public 弟l rotateYCCW() {
      switch (弟l$ф.$SwitchMap$net$minecraft$util$Direction[this.ordinal()]) {
         case 3:
            return WEST;
         case 4:
            return EAST;
         case 5:
            return SOUTH;
         case 6:
            return NORTH;
         default:
            throw new IllegalStateException("Unable to get CCW facing of " + this);
      }
   }

   public int getXOffset() {
      return this.directionVec.getX();
   }

   public int getYOffset() {
      return this.directionVec.getY();
   }

   public int getZOffset() {
      return this.directionVec.getZ();
   }

   public 0с toVector3f() {
      return new 0с((float)this.getXOffset(), (float)this.getYOffset(), (float)this.getZOffset());
   }

   public String getName2() {
      return this.name;
   }

   public 弟l$ы getAxis() {
      return this.axis;
   }

   public static 弟l byName(String var0) {
      return var0 == null ? null : (弟l)NAME_LOOKUP.get(var0.toLowerCase(Locale.ROOT));
   }

   public static 弟l byIndex(int var0) {
      return BY_INDEX[УХ.abs(var0 % BY_INDEX.length)];
   }

   public static 弟l byHorizontalIndex(int var0) {
      return BY_HORIZONTAL_INDEX[УХ.abs(var0 % BY_HORIZONTAL_INDEX.length)];
   }

   public static 弟l byLong(int var0, int var1, int var2) {
      return (弟l)BY_LONG.get(цМ.pack(var0, var1, var2));
   }

   public static 弟l fromAngle(double var0) {
      return byHorizontalIndex(УХ.floor(var0 / 90.0 + 0.5) & 3);
   }

   public static 弟l getFacingFromAxisDirection(弟l$ы var0, 弟l$ж var1) {
      switch (弟l$ф.$SwitchMap$net$minecraft$util$Direction$Axis[var0.ordinal()]) {
         case 1:
            return var1 == 弟l$ж.POSITIVE ? EAST : WEST;
         case 2:
            return var1 == 弟l$ж.POSITIVE ? UP : DOWN;
         case 3:
         default:
            return var1 == 弟l$ж.POSITIVE ? SOUTH : NORTH;
      }
   }

   public float getHorizontalAngle() {
      return (float)((this.horizontalIndex & 3) * 90);
   }

   public static 弟l getRandomDirection(Random var0) {
      return (弟l)诶У.getRandomObject(VALUES, var0);
   }

   public static 弟l getFacingFromVector(double var0, double var2, double var4) {
      return getFacingFromVector((float)var0, (float)var2, (float)var4);
   }

   public static 弟l getFacingFromVector(float var0, float var1, float var2) {
      弟l var3 = NORTH;
      float var4 = Float.MIN_VALUE;

      for (弟l var8 : VALUES) {
         float var9 = var0 * (float)var8.directionVec.getX() + var1 * (float)var8.directionVec.getY() + var2 * (float)var8.directionVec.getZ();
         if (var9 > var4) {
            var4 = var9;
            var3 = var8;
         }
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static 弟l getFacingFromAxis(弟l$ж var0, 弟l$ы var1) {
      for (弟l var5 : VALUES) {
         if (var5.getAxisDirection() == var0 && var5.getAxis() == var1) {
            return var5;
         }
      }

      throw new IllegalArgumentException("No such direction: " + var0 + " " + var1);
   }

   public 3й getDirectionVec() {
      return this.directionVec;
   }

   public boolean hasOrientation(float var1) {
      float var2 = var1 * (float) (Math.PI / 180.0);
      float var3 = -УХ.sin(var2);
      float var4 = УХ.cos(var2);
      return (float)this.directionVec.getX() * var3 + (float)this.directionVec.getZ() * var4 > 0.0F;
   }

   public static void вч() {
      DOWN = new 弟l(0, 1, -1, "down", 弟l$ж.NEGATIVE, 弟l$ы.Y, new 3й(0, -1, 0));
      UP = new 弟l(1, 0, -1, "up", 弟l$ж.POSITIVE, 弟l$ы.Y, new 3й(0, 1, 0));
      NORTH = new 弟l(2, 3, 2, "north", 弟l$ж.NEGATIVE, 弟l$ы.Z, new 3й(0, 0, -1));
      SOUTH = new 弟l(3, 2, 0, "south", 弟l$ж.POSITIVE, 弟l$ы.Z, new 3й(0, 0, 1));
      WEST = new 弟l(4, 5, 1, "west", 弟l$ж.NEGATIVE, 弟l$ы.X, new 3й(-1, 0, 0));
      EAST = new 弟l(5, 4, 3, "east", 弟l$ж.POSITIVE, 弟l$ы.X, new 3й(1, 0, 0));
      $VALUES = $values();
      VALUES = values();
      NAME_LOOKUP = Arrays.stream(VALUES).collect(Collectors.toMap(弟l::getName2, var0 -> (弟l)var0));
      BY_INDEX = Arrays.stream(VALUES).sorted(Comparator.comparingInt(var0 -> var0.index)).toArray(弟l[]::new);
      BY_HORIZONTAL_INDEX = Arrays.stream(VALUES)
         .filter(var0 -> var0.getAxis().isHorizontal())
         .sorted(Comparator.comparingInt(var0 -> var0.horizontalIndex))
         .toArray(弟l[]::new);
      BY_LONG = Arrays.stream(VALUES).collect(Collectors.toMap(var0 -> new цМ(var0.getDirectionVec()).toLong(), var0 -> (弟l)var0, (var0, var1) -> {
         throw new IllegalArgumentException("Duplicate keys");
      }, Long2ObjectOpenHashMap::new));
   }
}
