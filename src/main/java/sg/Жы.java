package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Жы implements Constable, Comparable, НO {
   Жы[] $VALUES;
   String name;
   static Map BY_NAME;
   Жы NORMAL;
   Жы MESA;
   Codec field_236324_c_;

   private Жы(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   private static Жы byName(String var0) {
      return (Жы)BY_NAME.get(var0);
   }

   public static Жы byId(int var0) {
      return var0 >= 0 && var0 < values().length ? values()[var0] : NORMAL;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void сфЗ() {
      NORMAL = new Жы("normal");
      MESA = new Жы("mesa");
      $VALUES = $values();
      field_236324_c_ = НO.createEnumCodec(Жы::values, Жы::byName);
      BY_NAME = Arrays.stream(values()).collect(Collectors.toMap(Жы::getName, var0 -> (Жы)var0));
   }
}
