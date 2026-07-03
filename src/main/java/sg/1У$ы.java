package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum 1У$ы implements Constable, Comparable, НO {
   1У$ы[] $VALUES;
   String name;
   static Map BY_NAME;
   1У$ы NONE;
   1У$ы TAIGA;
   1У$ы EXTREME_HILLS;
   1У$ы JUNGLE;
   1У$ы MESA;
   1У$ы PLAINS;
   1У$ы SAVANNA;
   1У$ы ICY;
   1У$ы THEEND;
   1У$ы BEACH;
   1У$ы FOREST;
   1У$ы OCEAN;
   1У$ы DESERT;
   1У$ы RIVER;
   1У$ы SWAMP;
   1У$ы MUSHROOM;
   1У$ы NETHER;
   Codec CODEC;

   private _У$ы/* $VF was: 1У$ы*/(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static 1У$ы byName(String var0) {
      return (1У$ы)BY_NAME.get(var0);
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void 西Ш() {
      NONE = new 1У$ы("none");
      TAIGA = new 1У$ы("taiga");
      EXTREME_HILLS = new 1У$ы("extreme_hills");
      JUNGLE = new 1У$ы("jungle");
      MESA = new 1У$ы("mesa");
      PLAINS = new 1У$ы("plains");
      SAVANNA = new 1У$ы("savanna");
      ICY = new 1У$ы("icy");
      THEEND = new 1У$ы("the_end");
      BEACH = new 1У$ы("beach");
      FOREST = new 1У$ы("forest");
      OCEAN = new 1У$ы("ocean");
      DESERT = new 1У$ы("desert");
      RIVER = new 1У$ы("river");
      SWAMP = new 1У$ы("swamp");
      MUSHROOM = new 1У$ы("mushroom");
      NETHER = new 1У$ы("nether");
      $VALUES = $values();
      CODEC = НO.createEnumCodec(1У$ы::values, 1У$ы::byName);
      BY_NAME = Arrays.stream(values()).collect(Collectors.toMap(1У$ы::getName, var0 -> (1У$ы)var0));
   }
}
