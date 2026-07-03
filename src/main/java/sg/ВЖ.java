package sg;

import java.util.function.Function;

public class ВЖ implements Function {
   float babySpawnProbability;
   boolean canBabySpawn;
   int indexInGroup;

   public ВЖ(boolean var1) {
      this(var1, 0.05F);
   }

   public float getBabySpawnProbability() {
      return this.babySpawnProbability;
   }

   public boolean canBabySpawn() {
      return this.canBabySpawn;
   }

   public void incrementIndexInGroup() {
      this.indexInGroup++;
   }

   public int getIndexInGroup() {
      return this.indexInGroup;
   }

   public ВЖ(float var1) {
      this(true, var1);
   }

   private ВЖ(boolean var1, float var2) {
      this.canBabySpawn = var1;
      this.babySpawnProbability = var2;
   }
}
