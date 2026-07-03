package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public enum 弟l$ы implements Constable, Comparable, НO, Predicate {
   static 弟l$ы[] $VALUES;
   String name;
   static Map NAME_LOOKUP;
   弟l$ы Y;
   static 弟l$ы X = new 弟l$ы(null);
   static 弟l$ы Z = new 弟l$ы(null);
   弟l$ы[] VALUES;
   Codec CODEC;

   private 弟l$ы(String var3) {
      this.name = var3;
   }

   public static 弟l$ы byName(String var0) {
      return (弟l$ы)NAME_LOOKUP.get(var0.toLowerCase(Locale.ROOT));
   }

   public String getName2() {
      return this.name;
   }

   public boolean isVertical() {
      return this == Y;
   }

   public boolean isHorizontal() {
      return this == X || this == Z;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static 弟l$ы getRandomAxis(Random var0) {
      return (弟l$ы)诶У.getRandomObject(VALUES, var0);
   }

   public boolean test(弟l var1) {
      return var1 != null && var1.getAxis() == this;
   }

   public 弟l$Б getPlane() {
      switch (弟l$ф.$SwitchMap$net$minecraft$util$Direction$Axis[this.ordinal()]) {
         case 1:
         case 3:
            return 弟l$Б.HORIZONTAL;
         case 2:
            return 弟l$Б.VERTICAL;
         default:
            throw new Error("Someone's been tampering with the universe!");
      }
   }

   @Override
   public String getString() {
      return this.name;
   }

   public abstract int getCoordinate(int var1, int var2, int var3);

   public abstract double getCoordinate(double var1, double var3, double var5);

   public static void 弟т() {
      X = new 弟l$И("x");
      Y = new 弟l$西("y");
      Z = new 弟l$Л("z");
      $VALUES = $values();
      VALUES = values();
      CODEC = НO.createEnumCodec(弟l$ы::values, 弟l$ы::byName);
      NAME_LOOKUP = Arrays.stream(VALUES).collect(Collectors.toMap(弟l$ы::getName2, var0 -> (弟l$ы)var0));
   }
}
