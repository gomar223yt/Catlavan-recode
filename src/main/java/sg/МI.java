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

public class МI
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
   DoubleList delegate;
   double offset;

   @Override
   public int size() {
      return this.delegate.size();
   }

   public double getDouble(int var1) {
      return this.delegate.getDouble(var1) + this.offset;
   }

   public МI(DoubleList var1, double var2) {
      this.delegate = var1;
      this.offset = var2;
   }
}
