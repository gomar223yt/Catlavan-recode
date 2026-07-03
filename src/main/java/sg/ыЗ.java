package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum ыЗ implements Constable, Comparable {
   ыЗ[] $VALUES;
   String field_217825_e;
   static Map field_217824_d;
   static ыЗ NONE = new ыЗ(null);
   ыЗ PARTIAL;
   ыЗ FULL;

   private ыЗ(String var3) {
      this.field_217825_e = var3;
   }

   public String func_217823_a() {
      return this.field_217825_e;
   }

   public static ыЗ func_217821_a(String var0) {
      return field_217824_d.getOrDefault(var0, NONE);
   }

   public static void ЛЛб() {
      NONE = new ыЗ("none");
      PARTIAL = new ыЗ("partial");
      FULL = new ыЗ("full");
      $VALUES = $values();
      field_217824_d = Arrays.stream(values()).collect(Collectors.toMap(ыЗ::func_217823_a, var0 -> (ыЗ)var0));
   }
}
