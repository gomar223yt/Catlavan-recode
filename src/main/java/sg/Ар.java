package sg;

import java.lang.constant.Constable;

public enum Ар implements Constable, Comparable {
   Ар[] $VALUES;
   Ар NATURAL;
   Ар CHUNK_GENERATION;
   Ар SPAWNER;
   Ар STRUCTURE;
   Ар BREEDING;
   Ар MOB_SUMMONED;
   Ар JOCKEY;
   Ар EVENT;
   Ар CONVERSION;
   Ар REINFORCEMENT;
   Ар TRIGGERED;
   Ар BUCKET;
   Ар SPAWN_EGG;
   Ар COMMAND;
   Ар DISPENSER;
   Ар PATROL;

   public static void аЧ() {
      NATURAL = new Ар();
      CHUNK_GENERATION = new Ар();
      SPAWNER = new Ар();
      STRUCTURE = new Ар();
      BREEDING = new Ар();
      MOB_SUMMONED = new Ар();
      JOCKEY = new Ар();
      EVENT = new Ар();
      CONVERSION = new Ар();
      REINFORCEMENT = new Ар();
      TRIGGERED = new Ар();
      BUCKET = new Ар();
      SPAWN_EGG = new Ар();
      COMMAND = new Ар();
      DISPENSER = new Ар();
      PATROL = new Ар();
      $VALUES = $values();
   }
}
