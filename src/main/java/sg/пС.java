package sg;

import com.mojang.datafixers.DSL.TypeReference;
import java.lang.constant.Constable;

public enum пС implements Constable, Comparable {
   пС[] $VALUES;
   TypeReference reference;
   пС LEVEL;
   пС PLAYER;
   пС CHUNK;
   пС HOTBAR;
   пС OPTIONS;
   пС STRUCTURE;
   пС STATS;
   пС SAVED_DATA;
   пС ADVANCEMENTS;
   пС POI_CHUNK;
   пС WORLD_GEN_SETTINGS;

   private пС(TypeReference var3) {
      this.reference = var3;
   }

   public TypeReference getTypeReference() {
      return this.reference;
   }

   public static void _к/* $VF was: 1к*/() {
      LEVEL = new пС(7з.LEVEL);
      PLAYER = new пС(7з.PLAYER);
      CHUNK = new пС(7з.CHUNK);
      HOTBAR = new пС(7з.HOTBAR);
      OPTIONS = new пС(7з.OPTIONS);
      STRUCTURE = new пС(7з.STRUCTURE);
      STATS = new пС(7з.STATS);
      SAVED_DATA = new пС(7з.SAVED_DATA);
      ADVANCEMENTS = new пС(7з.ADVANCEMENTS);
      POI_CHUNK = new пС(7з.POI_CHUNK);
      WORLD_GEN_SETTINGS = new пС(7з.WORLD_GEN_SETTINGS);
      $VALUES = $values();
   }
}
