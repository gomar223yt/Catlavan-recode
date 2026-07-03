package sg;

import catlavan.util.FieldAccessorMixin;
import java.util.Comparator;

public class бв implements FieldAccessorMixin {
   Comparator typeComparator;
   String name;
   long lifespan;
   бв START;
   бв DRAGON;
   бв PLAYER;
   бв FORCED;
   бв LIGHT;
   бв PORTAL;
   бв POST_TELEPORT;
   бв UNKNOWN;

   public static бв create(String var0, Comparator var1, int var2) {
      return new бв(var0, var1, (long)var2);
   }

   public Comparator getComparator() {
      return this.typeComparator;
   }

   @Override
   public String toString() {
      return this.name;
   }

   protected бв(String var1, Comparator var2, long var3) {
      this.name = var1;
      this.typeComparator = var2;
      this.lifespan = var3;
   }

   public static бв create(String var0, Comparator var1) {
      return new бв(var0, var1, 0L);
   }

   public static void рФш() {
      START = create("start", (var0, var1) -> 0);
      DRAGON = create("dragon", (var0, var1) -> 0);
      PLAYER = create("player", Comparator.comparingLong(ъС::asLong));
      FORCED = create("forced", Comparator.comparingLong(ъС::asLong));
      LIGHT = create("light", Comparator.comparingLong(ъС::asLong));
      PORTAL = create("portal", 3й::compareTo, 300);
      POST_TELEPORT = create("post_teleport", Integer::compareTo, 5);
      UNKNOWN = create("unknown", Comparator.comparingLong(ъС::asLong), 1);
   }

   public long getLifespan() {
      return this.lifespan;
   }
}
