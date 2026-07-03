package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class к5 implements Comparable {
   Map criteria = Maps.newHashMap();
   String[][] requirements = new String[0][];

   public float getPercent() {
      if (this.criteria.isEmpty()) {
         return 0.0F;
      } else {
         float var1 = (float)this.requirements.length;
         float var2 = (float)this.countCompletedRequirements();
         return var2 / var1;
      }
   }

   @Override
   public String toString() {
      return "AdvancementProgress{criteria=" + this.criteria + ", requirements=" + Arrays.deepToString(this.requirements) + "}";
   }

   public int compareTo(к5 var1) {
      Date var2 = this.getFirstProgressDate();
      Date var3 = var1.getFirstProgressDate();
      if (var2 == null && var3 != null) {
         return 1;
      } else if (var2 != null && var3 == null) {
         return -1;
      } else {
         return var2 == null && var3 == null ? 0 : var2.compareTo(var3);
      }
   }

   public Iterable getCompletedCriteria() {
      ArrayList var1 = Lists.newArrayList();

      for (Entry var3 : this.criteria.entrySet()) {
         if (((вЭ)var3.getValue()).isObtained()) {
            var1.add((String)var3.getKey());
         }
      }

      return var1;
   }

   public Iterable getRemaningCriteria() {
      ArrayList var1 = Lists.newArrayList();

      for (Entry var3 : this.criteria.entrySet()) {
         if (!((вЭ)var3.getValue()).isObtained()) {
            var1.add((String)var3.getKey());
         }
      }

      return var1;
   }

   public void serializeToNetwork(6д var1) {
      var1.writeVarInt(this.criteria.size());

      for (Entry var3 : this.criteria.entrySet()) {
         var1.writeString((String)var3.getKey());
         ((вЭ)var3.getValue()).write(var1);
      }
   }

   private int countCompletedRequirements() {
      int var1 = 0;

      for (String[] var5 : this.requirements) {
         boolean var6 = false;

         for (String var10 : var5) {
            вЭ var11 = this.getCriterionProgress(var10);
            if (var11 != null && var11.isObtained()) {
               var6 = true;
               break;
            }
         }

         if (var6) {
            var1++;
         }
      }

      return var1;
   }

   public String getProgressText() {
      if (this.criteria.isEmpty()) {
         return null;
      } else {
         int var1 = this.requirements.length;
         if (var1 <= 1) {
            return null;
         } else {
            int var2 = this.countCompletedRequirements();
            return var2 + "/" + var1;
         }
      }
   }

   public boolean isDone() {
      if (this.requirements.length == 0) {
         return false;
      } else {
         for (String[] var4 : this.requirements) {
            boolean var5 = false;

            for (String var9 : var4) {
               вЭ var10 = this.getCriterionProgress(var9);
               if (var10 != null && var10.isObtained()) {
                  var5 = true;
                  break;
               }
            }

            if (!var5) {
               return false;
            }
         }

         return true;
      }
   }

   public void update(Map var1, String[][] var2) {
      Set var3 = var1.keySet();
      this.criteria.entrySet().removeIf(var1x -> !var3.contains(var1x.getKey()));

      for (String var5 : var3) {
         if (!this.criteria.containsKey(var5)) {
            this.criteria.put(var5, new вЭ());
         }
      }

      this.requirements = var2;
   }

   public boolean grantCriterion(String var1) {
      вЭ var2 = (вЭ)this.criteria.get(var1);
      if (var2 != null && !var2.isObtained()) {
         var2.obtain();
         return true;
      } else {
         return false;
      }
   }

   public boolean hasProgress() {
      for (вЭ var2 : this.criteria.values()) {
         if (var2.isObtained()) {
            return true;
         }
      }

      return false;
   }

   public Date getFirstProgressDate() {
      Date var1 = null;

      for (вЭ var3 : this.criteria.values()) {
         if (var3.isObtained() && (var1 == null || var3.getObtained().before(var1))) {
            var1 = var3.getObtained();
         }
      }

      return var1;
   }

   public boolean revokeCriterion(String var1) {
      вЭ var2 = (вЭ)this.criteria.get(var1);
      if (var2 != null && var2.isObtained()) {
         var2.reset();
         return true;
      } else {
         return false;
      }
   }

   public static к5 fromNetwork(6д var0) {
      к5 var1 = new к5();
      int var2 = var0.readVarInt();

      for (int var3 = 0; var3 < var2; var3++) {
         var1.criteria.put(var0.readString(32767), вЭ.read(var0));
      }

      return var1;
   }

   public вЭ getCriterionProgress(String var1) {
      return (вЭ)this.criteria.get(var1);
   }
}
