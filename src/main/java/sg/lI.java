package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum lI implements Constable, Comparable, НO {
   lI[] $VALUES;
   String field_236344_j_;
   static Map field_236343_i_;
   lI STANDARD;
   lI DESERT;
   lI JUNGLE;
   lI SWAMP;
   lI MOUNTAIN;
   lI OCEAN;
   lI NETHER;
   Codec field_236342_h_;

   private lI(String var3) {
      this.field_236344_j_ = var3;
   }

   public String func_236347_b_() {
      return this.field_236344_j_;
   }

   public static lI func_236346_a_(String var0) {
      return (lI)field_236343_i_.get(var0);
   }

   @Override
   public String getString() {
      return this.field_236344_j_;
   }

   public static void дбФ() {
      STANDARD = new lI("standard");
      DESERT = new lI("desert");
      JUNGLE = new lI("jungle");
      SWAMP = new lI("swamp");
      MOUNTAIN = new lI("mountain");
      OCEAN = new lI("ocean");
      NETHER = new lI("nether");
      $VALUES = $values();
      field_236342_h_ = НO.createEnumCodec(lI::values, lI::func_236346_a_);
      field_236343_i_ = Arrays.stream(values()).collect(Collectors.toMap(lI::func_236347_b_, var0 -> (lI)var0));
   }
}
