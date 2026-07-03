package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum м1$西 implements Constable, Comparable, НO {
   м1$西[] $VALUES;
   String name;
   static Map NAME_TO_MODIFIER_MAP;
   м1$西 NONE;
   м1$西 DARK_FOREST;
   м1$西 SWAMP;
   Codec CODEC;

   public abstract int getModifiedGrassColor(double var1, double var3, int var5);

   private м1$西(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static м1$西 byName(String var0) {
      return (м1$西)NAME_TO_MODIFIER_MAP.get(var0);
   }

   public static void _П/* $VF was: 8П*/() {
      NONE = new м1$ж("none");
      DARK_FOREST = new м1$Л("dark_forest");
      SWAMP = new м1$ф("swamp");
      $VALUES = $values();
      CODEC = НO.createEnumCodec(м1$西::values, м1$西::byName);
      NAME_TO_MODIFIER_MAP = Arrays.stream(values()).collect(Collectors.toMap(м1$西::getName, var0 -> (м1$西)var0));
   }
}
