package sg;

import java.util.Comparator;
import java.util.function.Consumer;

public class Ъl implements Consumer {
   цМ position;
   Object target;
   static long nextTickEntryID = 546L;
   long tickEntryID = nextTickEntryID++;
   long field_235017_b_;
   7я priority;

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Ъl)) {
         return false;
      } else {
         Ъl var2 = (Ъl)var1;
         return this.position.equals(var2.position) && this.target == var2.target;
      }
   }

   public Ъl(цМ var1, Object var2, long var3, 7я var5) {
      this.position = var1.toImmutable();
      this.target = var2;
      this.field_235017_b_ = var3;
      this.priority = var5;
   }

   public Ъl(цМ var1, Object var2) {
      this(var1, var2, 0L, 7я.NORMAL);
   }

   public Object getTarget() {
      return this.target;
   }

   public static Comparator func_223192_a() {
      return Comparator.<Ъl>comparingLong(var0 -> var0.field_235017_b_).thenComparing(var0 -> var0.priority).thenComparingLong(var0 -> var0.tickEntryID);
   }

   @Override
   public String toString() {
      return this.target + ": " + this.position + ", " + this.field_235017_b_ + ", " + this.priority + ", " + this.tickEntryID;
   }

   @Override
   public int hashCode() {
      return this.position.hashCode();
   }
}
