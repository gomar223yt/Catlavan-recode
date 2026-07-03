package sg;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;

class ЧЫ implements Consumer {
   Object2IntMap field_229715_a_ = (Object2IntMap)诶У.make(new Object2IntOpenHashMap(), var0 -> var0.defaultReturnValue(-1));
   List field_229716_b_ = Lists.newArrayList();

   public Iterable func_229717_a_() {
      return Iterables.unmodifiableIterable(this.field_229715_a_.keySet());
   }

   public ЧЫ func_229721_a_(Class var1, Supplier var2) {
      int var3 = this.field_229716_b_.size();
      int var4 = this.field_229715_a_.put(var1, var3);
      if (var4 != -1) {
         String var5 = "Packet " + var1 + " is already registered to ID " + var4;
         LogManager.getLogger().fatal(var5);
         throw new IllegalArgumentException(var5);
      } else {
         this.field_229716_b_.add(var2);
         return this;
      }
   }

   public Integer func_229720_a_(Class var1) {
      int var2 = this.field_229715_a_.getInt(var1);
      return var2 == -1 ? null : var2;
   }

   public Вя func_229718_a_(int var1) {
      Supplier var2 = (Supplier)this.field_229716_b_.get(var1);
      return var2 != null ? (Вя)var2.get() : null;
   }

   private ЧЫ() {
   }
}
