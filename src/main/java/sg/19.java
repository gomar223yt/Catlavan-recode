package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class 19 extends AbstractCollection implements Iterable, Collection {
   Map map = Maps.newHashMap();
   List values = Lists.newArrayList();
   Class baseClass;

   public _9/* $VF was: 19*/(Class var1) {
      this.baseClass = var1;
      this.map.put(var1, this.values);
   }

   @Override
   public Iterator iterator() {
      return (Iterator)(this.values.isEmpty() ? Collections.emptyIterator() : Iterators.unmodifiableIterator(this.values.iterator()));
   }

   @Override
   public int size() {
      return this.values.size();
   }

   @Override
   public boolean add(Object var1) {
      boolean var2 = false;

      for (Entry var4 : this.map.entrySet()) {
         if (((Class)var4.getKey()).isInstance(var1)) {
            var2 |= ((List)var4.getValue()).add(var1);
         }
      }

      return var2;
   }

   public List func_241289_a_() {
      return ImmutableList.copyOf(this.values);
   }

   @Override
   public boolean contains(Object var1) {
      return this.getByClass(var1.getClass()).contains(var1);
   }

   public Collection getByClass(Class var1) {
      if (!this.baseClass.isAssignableFrom(var1)) {
         throw new IllegalArgumentException("Don't know how to search for " + var1);
      } else {
         List var2 = this.map.computeIfAbsent(var1, var1x -> this.values.stream().filter(var1x::isInstance).collect(Collectors.toList()));
         return Collections.unmodifiableCollection(var2);
      }
   }

   @Override
   public boolean remove(Object var1) {
      boolean var2 = false;

      for (Entry var4 : this.map.entrySet()) {
         if (((Class)var4.getKey()).isInstance(var1)) {
            List var5 = (List)var4.getValue();
            var2 |= var5.remove(var1);
         }
      }

      return var2;
   }
}
