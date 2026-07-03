package sg;

import java.lang.constant.Constable;

public enum lМ implements Constable, Comparable {
   static lМ[] $VALUES = new lМ[]{
      lМ.BLOCKED,
      lМ.OPEN,
      lМ.WALKABLE,
      lМ.WALKABLE_DOOR,
      lМ.TRAPDOOR,
      lМ.FENCE,
      lМ.LAVA,
      lМ.WATER,
      lМ.WATER_BORDER,
      lМ.RAIL,
      lМ.UNPASSABLE_RAIL,
      lМ.DANGER_FIRE,
      lМ.DAMAGE_FIRE,
      lМ.DANGER_CACTUS,
      lМ.DAMAGE_CACTUS,
      lМ.DANGER_OTHER,
      lМ.DAMAGE_OTHER,
      lМ.DOOR_OPEN,
      lМ.DOOR_WOOD_CLOSED,
      lМ.DOOR_IRON_CLOSED,
      lМ.BREACH,
      lМ.LEAVES,
      lМ.STICKY_HONEY,
      lМ.COCOA
   };
   float priority;
   lМ BLOCKED;
   lМ OPEN;
   lМ WALKABLE;
   lМ WALKABLE_DOOR;
   lМ TRAPDOOR;
   lМ FENCE;
   lМ LAVA;
   lМ WATER;
   lМ WATER_BORDER;
   lМ RAIL;
   lМ UNPASSABLE_RAIL;
   lМ DANGER_FIRE;
   lМ DAMAGE_FIRE;
   lМ DANGER_CACTUS;
   lМ DAMAGE_CACTUS;
   lМ DANGER_OTHER;
   lМ DAMAGE_OTHER;
   lМ DOOR_OPEN;
   lМ DOOR_WOOD_CLOSED;
   lМ DOOR_IRON_CLOSED;
   lМ BREACH;
   lМ LEAVES;
   lМ STICKY_HONEY;
   lМ COCOA;

   private lМ(float var3) {
      this.priority = var3;
   }

   public float getPriority() {
      return this.priority;
   }

   public static void Ед() {
      BLOCKED = new lМ(-1.0F);
      OPEN = new lМ(0.0F);
      WALKABLE = new lМ(0.0F);
      WALKABLE_DOOR = new lМ(0.0F);
      TRAPDOOR = new lМ(0.0F);
      FENCE = new lМ(-1.0F);
      LAVA = new lМ(-1.0F);
      WATER = new lМ(8.0F);
      WATER_BORDER = new lМ(8.0F);
      RAIL = new lМ(0.0F);
      UNPASSABLE_RAIL = new lМ(-1.0F);
      DANGER_FIRE = new lМ(8.0F);
      DAMAGE_FIRE = new lМ(16.0F);
      DANGER_CACTUS = new lМ(8.0F);
      DAMAGE_CACTUS = new lМ(-1.0F);
      DANGER_OTHER = new lМ(8.0F);
      DAMAGE_OTHER = new lМ(-1.0F);
      DOOR_OPEN = new lМ(0.0F);
      DOOR_WOOD_CLOSED = new lМ(-1.0F);
      DOOR_IRON_CLOSED = new lМ(-1.0F);
      BREACH = new lМ(4.0F);
      LEAVES = new lМ(-1.0F);
      STICKY_HONEY = new lМ(8.0F);
      COCOA = new lМ(0.0F);
      $VALUES = $values();
   }
}
