package sg;

import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

public class цч implements Iterable, йй {
   int nextId;
   List objectList;
   IdentityHashMap identityMap;

   public void add(Object var1) {
      this.put(var1, this.nextId);
   }

   public цч() {
      this(512);
   }

   public цч(int var1) {
      this.objectList = Lists.newArrayListWithExpectedSize(var1);
      this.identityMap = new IdentityHashMap(var1);
   }

   @Override
   public int getId(Object var1) {
      Integer var2 = (Integer)this.identityMap.get(var1);
      return var2 == null ? -1 : var2;
   }

   @Override
   public Iterator iterator() {
      return Iterators.filter(this.objectList.iterator(), Predicates.notNull());
   }

   public void put(Object var1, int var2) {
      this.identityMap.put(var1, var2);

      while (this.objectList.size() <= var2) {
         this.objectList.add(null);
      }

      this.objectList.set(var2, var1);
      if (this.nextId <= var2) {
         this.nextId = var2 + 1;
      }
   }

   public int size() {
      return this.identityMap.size();
   }

   @Override
   public final Object getByValue(int var1) {
      return var1 >= 0 && var1 < this.objectList.size() ? this.objectList.get(var1) : null;
   }
}
