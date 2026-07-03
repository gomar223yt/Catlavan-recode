package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class д6 implements Function {
   Logger LOGGER;
   float creatureSpawnProbability;
   Map spawners;
   Map spawnCosts;
   boolean validSpawnBiomeForPlayer;
   д6 EMPTY;
   MapCodec CODEC;

   private д6(float var1, Map var2, Map var3, boolean var4) {
      this.creatureSpawnProbability = var1;
      this.spawners = var2;
      this.spawnCosts = var3;
      this.validSpawnBiomeForPlayer = var4;
   }

   public float getCreatureSpawnProbability() {
      return this.creatureSpawnProbability;
   }

   public boolean isValidSpawnBiomeForPlayer() {
      return this.validSpawnBiomeForPlayer;
   }

   public static void ьк() {
      LOGGER = LogManager.getLogger();
      EMPTY = new д6(0.1F, Stream.of(вЦ.values()).collect(ImmutableMap.toImmutableMap(var0 -> var0, var0 -> ImmutableList.of())), ImmutableMap.of(), false);
      CODEC = RecordCodecBuilder.mapCodec(
         var0 -> var0.group(
                  Codec.FLOAT.optionalFieldOf("creature_spawn_probability", 0.1F).forGetter(var0x -> var0x.creatureSpawnProbability),
                  Codec.simpleMap(вЦ.CODEC, д6$ф.CODEC.listOf().promotePartial(诶У.func_240982_a_("Spawn data: ", LOGGER::error)), НO.createKeyable(вЦ.values()))
                     .fieldOf("spawners")
                     .forGetter(var0x -> var0x.spawners),
                  Codec.simpleMap(2У.ENTITY_TYPE, д6$西.CODEC, 2У.ENTITY_TYPE).fieldOf("spawn_costs").forGetter(var0x -> var0x.spawnCosts),
                  Codec.BOOL.fieldOf("player_spawn_friendly").orElse(false).forGetter(д6::isValidSpawnBiomeForPlayer)
               )
               .apply(var0, д6::new)
      );
   }

   public List getSpawners(вЦ var1) {
      return (List)this.spawners.getOrDefault(var1, ImmutableList.of());
   }

   public д6$西 getSpawnCost(1Х var1) {
      return (д6$西)this.spawnCosts.get(var1);
   }
}
