package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Stream;

public class д6$Л implements Function {
   float creatureSpawnProbability;
   Map spawners = Stream.of(вЦ.values()).collect(ImmutableMap.toImmutableMap(var0 -> var0, var0 -> Lists.newArrayList()));
   Map spawnCosts = Maps.newLinkedHashMap();
   boolean validSpawnBiomeForPlayer;

   public д6 copy() {
      return new д6(
         this.creatureSpawnProbability,
         this.spawners.entrySet().stream().collect(ImmutableMap.toImmutableMap(Entry::getKey, var0 -> ImmutableList.copyOf((Collection)var0.getValue()))),
         ImmutableMap.copyOf(this.spawnCosts),
         this.validSpawnBiomeForPlayer
      );
   }

   public д6$Л withSpawner(вЦ var1, д6$ф var2) {
      ((List)this.spawners.get(var1)).add(var2);
      return this;
   }

   public д6$Л isValidSpawnBiomeForPlayer() {
      this.validSpawnBiomeForPlayer = true;
      return this;
   }

   public д6$Л() {
      this.creatureSpawnProbability = 0.1F;
   }

   public д6$Л withSpawnCost(1Х var1, double var2, double var4) {
      this.spawnCosts.put(var1, new д6$西(var4, var2));
      return this;
   }

   public д6$Л withCreatureSpawnProbability(float var1) {
      this.creatureSpawnProbability = var1;
      return this;
   }
}
