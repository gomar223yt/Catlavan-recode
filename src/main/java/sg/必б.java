package sg;

import java.util.function.Supplier;

public class 必б implements Supplier {
   String id;
   int hash;
   必б CORE;
   必б IDLE;
   必б WORK;
   必б PLAY;
   必б REST;
   必б MEET;
   必б PANIC;
   必б RAID;
   必б PRE_RAID;
   必б HIDE;
   必б FIGHT;
   必б CELEBRATE;
   必б ADMIRE_ITEM;
   必б AVOID;
   必б RIDE;

   private 必б(String var1) {
      this.id = var1;
      this.hash = var1.hashCode();
   }

   public static void р6() {
      CORE = register("core");
      IDLE = register("idle");
      WORK = register("work");
      PLAY = register("play");
      REST = register("rest");
      MEET = register("meet");
      PANIC = register("panic");
      RAID = register("raid");
      PRE_RAID = register("pre_raid");
      HIDE = register("hide");
      FIGHT = register("fight");
      CELEBRATE = register("celebrate");
      ADMIRE_ITEM = register("admire_item");
      AVOID = register("avoid");
      RIDE = register("ride");
   }

   private static 必б register(String var0) {
      return (必б)2У.register(2У.ACTIVITY, var0, new 必б(var0));
   }

   @Override
   public int hashCode() {
      return this.hash;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         必б var2 = (必б)var1;
         return this.id.equals(var2.id);
      } else {
         return false;
      }
   }

   public String getKey() {
      return this.id;
   }

   @Override
   public String toString() {
      return this.getKey();
   }
}
