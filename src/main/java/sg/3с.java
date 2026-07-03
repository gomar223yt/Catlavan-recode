package sg;

import java.lang.constant.Constable;

public enum 3с implements Constable, Comparable, НO {
   static 3с[] $VALUES = new 3с[]{
      3с.HARP,
      3с.BASEDRUM,
      3с.SNARE,
      3с.HAT,
      3с.BASS,
      3с.FLUTE,
      3с.BELL,
      3с.GUITAR,
      3с.CHIME,
      3с.XYLOPHONE,
      3с.IRON_XYLOPHONE,
      3с.COW_BELL,
      3с.DIDGERIDOO,
      3с.BIT,
      3с.BANJO,
      3с.PLING
   };
   String name;
   бВ sound;
   3с FLUTE;
   3с BELL;
   3с GUITAR;
   3с CHIME;
   3с XYLOPHONE;
   3с IRON_XYLOPHONE;
   3с COW_BELL;
   3с DIDGERIDOO;
   3с BIT;
   3с BANJO;
   3с PLING;
   3с BASEDRUM;
   3с SNARE;
   3с HAT;
   3с HARP;
   3с BASS;

   private _с/* $VF was: 3с*/(String var3, бВ var4) {
      this.name = var3;
      this.sound = var4;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public бВ getSound() {
      return this.sound;
   }

   public static 3с byState(йщ var0) {
      if (var0.isIn(Рщ.CLAY)) {
         return FLUTE;
      } else if (var0.isIn(Рщ.GOLD_BLOCK)) {
         return BELL;
      } else if (var0.isIn(Еи.WOOL)) {
         return GUITAR;
      } else if (var0.isIn(Рщ.PACKED_ICE)) {
         return CHIME;
      } else if (var0.isIn(Рщ.BONE_BLOCK)) {
         return XYLOPHONE;
      } else if (var0.isIn(Рщ.IRON_BLOCK)) {
         return IRON_XYLOPHONE;
      } else if (var0.isIn(Рщ.SOUL_SAND)) {
         return COW_BELL;
      } else if (var0.isIn(Рщ.PUMPKIN)) {
         return DIDGERIDOO;
      } else if (var0.isIn(Рщ.EMERALD_BLOCK)) {
         return BIT;
      } else if (var0.isIn(Рщ.HAY_BLOCK)) {
         return BANJO;
      } else if (var0.isIn(Рщ.GLOWSTONE)) {
         return PLING;
      } else {
         щЩ var1 = var0.getMaterial();
         if (var1 == щЩ.ROCK) {
            return BASEDRUM;
         } else if (var1 == щЩ.SAND) {
            return SNARE;
         } else if (var1 == щЩ.GLASS) {
            return HAT;
         } else {
            return var1 != щЩ.WOOD && var1 != щЩ.NETHER_WOOD ? HARP : BASS;
         }
      }
   }

   public static void 弟у() {
      HARP = new 3с("harp", фы.BLOCK_NOTE_BLOCK_HARP);
      BASEDRUM = new 3с("basedrum", фы.BLOCK_NOTE_BLOCK_BASEDRUM);
      SNARE = new 3с("snare", фы.BLOCK_NOTE_BLOCK_SNARE);
      HAT = new 3с("hat", фы.BLOCK_NOTE_BLOCK_HAT);
      BASS = new 3с("bass", фы.BLOCK_NOTE_BLOCK_BASS);
      FLUTE = new 3с("flute", фы.BLOCK_NOTE_BLOCK_FLUTE);
      BELL = new 3с("bell", фы.BLOCK_NOTE_BLOCK_BELL);
      GUITAR = new 3с("guitar", фы.BLOCK_NOTE_BLOCK_GUITAR);
      CHIME = new 3с("chime", фы.BLOCK_NOTE_BLOCK_CHIME);
      XYLOPHONE = new 3с("xylophone", фы.BLOCK_NOTE_BLOCK_XYLOPHONE);
      IRON_XYLOPHONE = new 3с("iron_xylophone", фы.BLOCK_NOTE_BLOCK_IRON_XYLOPHONE);
      COW_BELL = new 3с("cow_bell", фы.BLOCK_NOTE_BLOCK_COW_BELL);
      DIDGERIDOO = new 3с("didgeridoo", фы.BLOCK_NOTE_BLOCK_DIDGERIDOO);
      BIT = new 3с("bit", фы.BLOCK_NOTE_BLOCK_BIT);
      BANJO = new 3с("banjo", фы.BLOCK_NOTE_BLOCK_BANJO);
      PLING = new 3с("pling", фы.BLOCK_NOTE_BLOCK_PLING);
      $VALUES = $values();
   }
}
