package sg;

import com.google.common.collect.Lists;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import org.apache.commons.lang3.Validate;

public class нп extends AbstractList implements Iterable, Collection, SequencedCollection, List {
   List delegate;
   Object defaultElement;

   public static нп withSize(int var0, Object var1) {
      Validate.notNull(var1);
      Object[] var2 = new Object[var0];
      Arrays.fill(var2, var1);
      return new нп(Arrays.asList(var2), var1);
   }

   public static нп create() {
      return new нп();
   }

   public static нп from(Object var0, Object... var1) {
      return new нп(Arrays.asList(var1), var0);
   }

   @Override
   public Object set(int var1, Object var2) {
      Validate.notNull(var2);
      return this.delegate.set(var1, var2);
   }

   protected нп() {
      this(Lists.newArrayList(), null);
   }

   @Override
   public Object get(int var1) {
      return this.delegate.get(var1);
   }

   @Override
   public Object remove(int var1) {
      return this.delegate.remove(var1);
   }

   @Override
   public int size() {
      return this.delegate.size();
   }

   @Override
   public void add(int var1, Object var2) {
      Validate.notNull(var2);
      this.delegate.add(var1, var2);
   }

   protected нп(List var1, Object var2) {
      this.delegate = var1;
      this.defaultElement = var2;
   }

   @Override
   public void clear() {
      if (this.defaultElement == null) {
         super.clear();
      } else {
         for (int var1 = 0; var1 < this.size(); var1++) {
            this.set(var1, this.defaultElement);
         }
      }
   }
}
