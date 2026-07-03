package sg;

import com.google.common.collect.Iterators;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;

public enum 弟l$Б implements Constable, Comparable, Iterable, Predicate {
   弟l$Б[] $VALUES;
   弟l[] facingValues;
   弟l$ы[] axisValues;
   弟l$Б HORIZONTAL;
   弟l$Б VERTICAL;

   private 弟l$Б(弟l[] var3, 弟l$ы[] var4) {
      this.facingValues = var3;
      this.axisValues = var4;
   }

   public 弟l random(Random var1) {
      return (弟l)诶У.getRandomObject(this.facingValues, var1);
   }

   public 弟l$ы func_244803_b(Random var1) {
      return (弟l$ы)诶У.getRandomObject(this.axisValues, var1);
   }

   public boolean test(弟l var1) {
      return var1 != null && var1.getAxis().getPlane() == this;
   }

   @Override
   public Iterator iterator() {
      return Iterators.forArray(this.facingValues);
   }

   public Stream getDirectionValues() {
      return Arrays.stream(this.facingValues);
   }

   public static void 弟3() {
      HORIZONTAL = new 弟l$Б(new 弟l[]{弟l.NORTH, 弟l.EAST, 弟l.SOUTH, 弟l.WEST}, new 弟l$ы[]{弟l$ы.X, 弟l$ы.Z});
      VERTICAL = new 弟l$Б(new 弟l[]{弟l.UP, 弟l.DOWN}, new 弟l$ы[]{弟l$ы.Y});
      $VALUES = $values();
   }
}
