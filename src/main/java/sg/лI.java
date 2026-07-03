package sg;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.google.common.primitives.UnsignedLong;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class лI implements чр {
   Logger LOGGER;
   Queue entries = new PriorityQueue(sorter());
   衣Д field_216334_b;
   Table byName;
   UnsignedLong nextUniqueId = UnsignedLong.ZERO;

   public static void дР() {
      LOGGER = LogManager.getLogger();
   }

   public Мк write() {
      Мк var1 = new Мк();
      this.entries.stream().sorted(sorter()).map(this::writeEntry).forEach(var1::add);
      return var1;
   }

   private void readEntry(ЛЛ var1) {
      ЛЛ var2 = var1.getCompound("Callback");
      чр var3 = this.field_216334_b.func_216341_a(var2);
      if (var3 != null) {
         String var4 = var1.getString("Name");
         long var5 = var1.getLong("TriggerTime");
         this.func_227576_a_(var4, var5, var3);
      }
   }

   private ЛЛ writeEntry(3_ var1) {
      ЛЛ var2 = new ЛЛ();
      var2.putString("Name", var1.name);
      var2.putLong("TriggerTime", var1.triggerTime);
      var2.put("Callback", this.field_216334_b.func_216339_a(var1.callback));
      return var2;
   }

   public int func_227575_a_(String var1) {
      Collection var2 = this.byName.row(var1).values();
      var2.forEach(this.entries::remove);
      int var3 = var2.size();
      var2.clear();
      return var3;
   }

   public Set func_227574_a_() {
      return Collections.unmodifiableSet(this.byName.rowKeySet());
   }

   public лI(衣Д var1, Stream var2) {
      this(var1);
      this.entries.clear();
      this.byName.clear();
      this.nextUniqueId = UnsignedLong.ZERO;
      var2.forEach(var1x -> {
         if (!(var1x.getValue() instanceof ЛЛ)) {
            LOGGER.warn("Invalid format of events: {}", var1x);
         } else {
            this.readEntry((ЛЛ)var1x.getValue());
         }
      });
   }

   public void run(Object var1, long var2) {
      while (true) {
         3_ var4 = (3_)this.entries.peek();
         if (var4 == null || var4.triggerTime > var2) {
            return;
         }

         this.entries.remove();
         this.byName.remove(var4.name, var2);
         var4.callback.run(var1, this, var2);
      }
   }

   public void func_227576_a_(String var1, long var2, чр var4) {
      if (!this.byName.contains(var1, var2)) {
         this.nextUniqueId = this.nextUniqueId.plus(UnsignedLong.ONE);
         3_ var5 = new 3_(var2, this.nextUniqueId, var1, var4);
         this.byName.put(var1, var2, var5);
         this.entries.add(var5);
      }
   }

   private static Comparator sorter() {
      return Comparator.<3_>comparingLong(var0 -> var0.triggerTime).thenComparing(var0 -> var0.uniqueId);
   }

   public лI(衣Д var1) {
      this.byName = HashBasedTable.create();
      this.field_216334_b = var1;
   }
}
