package sg;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

public class Пщ implements Iterable {
   Map map = new IdentityHashMap();
   2У registry;
   щЖ field_242169_c;

   public String getTranslationKey() {
      return "stat_type." + 2У.STATS.getKey(this).toString().replace(':', '.');
   }

   public Пщ(2У var1) {
      this.registry = var1;
   }

   @Override
   public Iterator iterator() {
      return this.map.values().iterator();
   }

   public Оы get(Object var1, уЦ var2) {
      return this.map.computeIfAbsent(var1, var2x -> new Оы(this, var2x, var2));
   }

   public boolean contains(Object var1) {
      return this.map.containsKey(var1);
   }

   public Оы get(Object var1) {
      return this.get(var1, уЦ.DEFAULT);
   }

   public щЖ func_242170_d() {
      if (this.field_242169_c == null) {
         this.field_242169_c = new йа(this.getTranslationKey());
      }

      return this.field_242169_c;
   }

   public 2У getRegistry() {
      return this.registry;
   }
}
