package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Ъ5$西 implements Constable, Comparable, НO {
   static Ъ5$西[] $VALUES = new Ъ5$西[]{Ъ5$西.AIR, Ъ5$西.LIQUID};
   String name;
   static Map BY_NAME;
   Ъ5$西 AIR;
   Ъ5$西 LIQUID;
   Codec field_236074_c_;

   private Ъ5$西(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static Ъ5$西 func_236075_a_(String var0) {
      return (Ъ5$西)BY_NAME.get(var0);
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void _В/* $VF was: 0В*/() {
      AIR = new Ъ5$西("air");
      LIQUID = new Ъ5$西("liquid");
      $VALUES = $values();
      field_236074_c_ = НO.createEnumCodec(Ъ5$西::values, Ъ5$西::func_236075_a_);
      BY_NAME = Arrays.stream(values()).collect(Collectors.toMap(Ъ5$西::getName, var0 -> (Ъ5$西)var0));
   }
}
