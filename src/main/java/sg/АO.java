package sg;

import java.lang.constant.Constable;

enum АO implements Constable, Comparable {
   АO[] $VALUES;
   АO NONE;
   АO TAIGA;
   АO EXTREME_HILLS;
   АO JUNGLE;
   АO MESA;
   АO BADLANDS_PLATEAU;
   АO PLAINS;
   АO SAVANNA;
   АO ICY;
   АO BEACH;
   АO FOREST;
   АO OCEAN;
   АO DESERT;
   АO RIVER;
   АO SWAMP;
   АO MUSHROOM;

   public static void оы() {
      NONE = new АO();
      TAIGA = new АO();
      EXTREME_HILLS = new АO();
      JUNGLE = new АO();
      MESA = new АO();
      BADLANDS_PLATEAU = new АO();
      PLAINS = new АO();
      SAVANNA = new АO();
      ICY = new АO();
      BEACH = new АO();
      FOREST = new АO();
      OCEAN = new АO();
      DESERT = new АO();
      RIVER = new АO();
      SWAMP = new АO();
      MUSHROOM = new АO();
      $VALUES = $values();
   }
}
