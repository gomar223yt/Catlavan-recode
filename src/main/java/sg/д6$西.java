package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class д6$西 implements Function {
   double maxSpawnCost;
   double entitySpawnCost;
   Codec CODEC;

   private д6$西(double var1, double var3) {
      this.maxSpawnCost = var1;
      this.entitySpawnCost = var3;
   }

   public double getEntitySpawnCost() {
      return this.entitySpawnCost;
   }

   public static void ЯЯХ() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.DOUBLE.fieldOf("energy_budget").forGetter(var0x -> var0x.maxSpawnCost),
                  Codec.DOUBLE.fieldOf("charge").forGetter(var0x -> var0x.entitySpawnCost)
               )
               .apply(var0, д6$西::new)
      );
   }

   public double getMaxSpawnCost() {
      return this.maxSpawnCost;
   }
}
