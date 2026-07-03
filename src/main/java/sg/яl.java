package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum яl implements Constable, Comparable {
   static яl[] $VALUES;
   int id;
   String translationKey;
   static яl[] ID_MAPPING = new яl[]{яl.PEACEFUL, яl.EASY, яl.NORMAL, яl.HARD};
   яl PEACEFUL;
   яl EASY;
   яl NORMAL;
   яl HARD;

   private яl(int var3, String var4) {
      this.id = var3;
      this.translationKey = var4;
   }

   public int getId() {
      return this.id;
   }

   public щЖ getDisplayName() {
      return new йа("options.difficulty." + this.translationKey);
   }

   public static яl byId(int var0) {
      return ID_MAPPING[var0 % ID_MAPPING.length];
   }

   public static яl byName(String var0) {
      for (яl var4 : values()) {
         if (var4.translationKey.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public String getTranslationKey() {
      return this.translationKey;
   }

   public яl getNextDifficulty() {
      return ID_MAPPING[(this.id + 1) % ID_MAPPING.length];
   }

   public static void _Р/* $VF was: 3Р*/() {
      PEACEFUL = new яl(0, "peaceful");
      EASY = new яl(1, "easy");
      NORMAL = new яl(2, "normal");
      HARD = new яl(3, "hard");
      $VALUES = $values();
      ID_MAPPING = Arrays.stream(values()).sorted(Comparator.comparingInt(яl::getId)).toArray(яl[]::new);
   }
}
