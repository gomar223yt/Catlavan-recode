package sg;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.function.Consumer;

public class Т必$西 implements Consumer {
   int field_234981_a_;
   Object2IntOpenHashMap field_234982_b_;
   lЧ field_234983_c_;
   Object2IntMap field_234984_d_;
   цМ field_234985_e_;
   1Х field_234986_f_;
   double field_234987_g_;

   private Т必$西(int var1, Object2IntOpenHashMap var2, lЧ var3) {
      this.field_234981_a_ = var1;
      this.field_234982_b_ = var2;
      this.field_234983_c_ = var3;
      this.field_234984_d_ = Object2IntMaps.unmodifiable(var2);
   }

   private boolean func_234991_a_(вЦ var1) {
      int var2 = var1.getMaxNumberOfCreature() * this.field_234981_a_ / Т必.field_234960_b_;
      return this.field_234982_b_.getInt(var1) < var2;
   }

   private void func_234990_a_(0Ф var1, чы var2) {
      1Х var3 = var1.getType();
      цМ var4 = var1.getPosition();
      double var5;
      if (var4.equals(this.field_234985_e_) && var3 == this.field_234986_f_) {
         var5 = this.field_234987_g_;
      } else {
         д6$西 var7 = Т必.func_234980_b_(var4, var2).getMobSpawnInfo().getSpawnCost(var3);
         if (var7 != null) {
            var5 = var7.getEntitySpawnCost();
         } else {
            var5 = 0.0;
         }
      }

      this.field_234983_c_.func_234998_a_(var4, var5);
      this.field_234982_b_.addTo(var3.getClassification(), 1);
   }

   private boolean func_234989_a_(1Х var1, цМ var2, чы var3) {
      this.field_234985_e_ = var2;
      this.field_234986_f_ = var1;
      д6$西 var4 = Т必.func_234980_b_(var2, var3).getMobSpawnInfo().getSpawnCost(var1);
      if (var4 == null) {
         this.field_234987_g_ = 0.0;
         return true;
      } else {
         double var5 = var4.getEntitySpawnCost();
         this.field_234987_g_ = var5;
         double var7 = this.field_234983_c_.func_234999_b_(var2, var5);
         return var7 <= var4.getMaxSpawnCost();
      }
   }

   public int func_234988_a_() {
      return this.field_234981_a_;
   }

   public Object2IntMap func_234995_b_() {
      return this.field_234984_d_;
   }
}
