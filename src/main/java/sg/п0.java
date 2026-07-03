package sg;

import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleCollection;
import it.unimi.dsi.fastutil.doubles.DoubleIterable;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleStack;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class п0
   extends AbstractDoubleList
   implements Iterable,
   Collection,
   DoubleIterable,
   DoubleCollection,
   SequencedCollection,
   List,
   Comparable,
   Stack,
   DoubleList,
   DoubleStack {
   int field_197854_a;

   @Override
   public int size() {
      return this.field_197854_a + 1;
   }

   п0(int var1) {
      this.field_197854_a = var1;
   }

   public double getDouble(int var1) {
      return (double)var1 / (double)this.field_197854_a;
   }
}
