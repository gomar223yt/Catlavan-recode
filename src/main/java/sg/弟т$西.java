package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.lang.constant.Constable;
import java.util.Map;

public enum 弟т$西 implements Constable, Comparable {
   static 弟т$西[] $VALUES = new 弟т$西[]{弟т$西.INTEGER, 弟т$西.HEARTS};
   String field_211840_c;
   Map field_211841_d;
   弟т$西 INTEGER;
   弟т$西 HEARTS;

   private 弟т$西(String var3) {
      this.field_211840_c = var3;
   }

   public String getId() {
      return this.field_211840_c;
   }

   public static 弟т$西 byId(String var0) {
      return field_211841_d.getOrDefault(var0, INTEGER);
   }

   public static void 必з() {
      INTEGER = new 弟т$西("integer");
      HEARTS = new 弟т$西("hearts");
      $VALUES = $values();
      Builder var0 = ImmutableMap.builder();

      for (弟т$西 var4 : values()) {
         var0.put(var4.field_211840_c, var4);
      }

      field_211841_d = var0.build();
   }
}
