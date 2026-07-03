package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum А衣 implements Constable, Comparable {
   static А衣[] $VALUES = new А衣[]{А衣.MASTER, А衣.MUSIC, А衣.RECORDS, А衣.WEATHER, А衣.BLOCKS, А衣.HOSTILE, А衣.NEUTRAL, А衣.PLAYERS, А衣.AMBIENT, А衣.VOICE};
   String name;
   А衣 MASTER;
   А衣 MUSIC;
   А衣 RECORDS;
   А衣 WEATHER;
   А衣 BLOCKS;
   А衣 HOSTILE;
   А衣 NEUTRAL;
   А衣 PLAYERS;
   А衣 AMBIENT;
   А衣 VOICE;
   Map SOUND_CATEGORIES;

   private А衣(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static void Ю_() {
      MASTER = new А衣("master");
      MUSIC = new А衣("music");
      RECORDS = new А衣("record");
      WEATHER = new А衣("weather");
      BLOCKS = new А衣("block");
      HOSTILE = new А衣("hostile");
      NEUTRAL = new А衣("neutral");
      PLAYERS = new А衣("player");
      AMBIENT = new А衣("ambient");
      VOICE = new А衣("voice");
      $VALUES = $values();
      SOUND_CATEGORIES = Arrays.stream(values()).collect(Collectors.toMap(А衣::getName, Function.identity()));
   }
}
