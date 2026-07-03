package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import org.apache.commons.lang3.StringUtils;

public class ИЖ extends DataFix implements BiFunction {
   Set field_209682_a;
   Map field_209683_b;
   Map field_199189_b;
   Map field_209684_d;
   Map field_209685_e;

   public ИЖ(Schema var1, boolean var2) {
      super(var1, var2);
   }

   protected String upgradeItem(String var1) {
      return 3в.updateItem(var1, 0);
   }

   public TypeRewriteRule makeRule() {
      Type var1 = this.getOutputSchema().getType(7з.STATS);
      return this.fixTypeEverywhereTyped(
         "StatsCounterFix",
         this.getInputSchema().getType(7з.STATS),
         var1,
         var2 -> {
            Dynamic var3 = (Dynamic)var2.get(DSL.remainderFinder());
            HashMap var4 = Maps.newHashMap();
            Optional var5 = var3.getMapValues().result();
            if (!var5.isPresent()) {
               return (Typed)((Pair)var1.readTyped(var3.emptyMap().set("stats", var3.createMap(var4)))
                     .result()
                     .orElseThrow(() -> new IllegalStateException("Could not parse new stats object.")))
                  .getFirst();
            } else {
               for (Entry var7 : ((Map)var5.get()).entrySet()) {
                  if (((Dynamic)var7.getValue()).asNumber().result().isPresent()) {
                     String var10 = ((Dynamic)var7.getKey()).asString("");
                     if (!field_209682_a.contains(var10)) {
                        String var8;
                        String var9;
                        if (field_209683_b.containsKey(var10)) {
                           var8 = "minecraft:custom";
                           var9 = (String)field_209683_b.get(var10);
                        } else {
                           int var11 = StringUtils.ordinalIndexOf(var10, ".", 2);
                           if (var11 < 0) {
                              continue;
                           }

                           String var12 = var10.substring(0, var11);
                           if ("stat.mineBlock".equals(var12)) {
                              var8 = "minecraft:mined";
                              var9 = this.upgradeBlock(var10.substring(var11 + 1).replace('.', ':'));
                           } else if (field_199189_b.containsKey(var12)) {
                              var8 = (String)field_199189_b.get(var12);
                              String var13 = var10.substring(var11 + 1).replace('.', ':');
                              String var14 = this.upgradeItem(var13);
                              var9 = var14 == null ? var13 : var14;
                           } else {
                              if (!field_209684_d.containsKey(var12)) {
                                 continue;
                              }

                              var8 = (String)field_209684_d.get(var12);
                              String var17 = var10.substring(var11 + 1).replace('.', ':');
                              var9 = field_209685_e.getOrDefault(var17, var17);
                           }
                        }

                        Dynamic var15 = var3.createString(var8);
                        Dynamic var16 = var4.computeIfAbsent(var15, var1xx -> var3.emptyMap());
                        var4.put(var15, var16.set(var9, (Dynamic)var7.getValue()));
                     }
                  }
               }

               return (Typed)((Pair)var1.readTyped(var3.emptyMap().set("stats", var3.createMap(var4)))
                     .result()
                     .orElseThrow(() -> new IllegalStateException("Could not parse new stats object.")))
                  .getFirst();
            }
         }
      );
   }

   protected String upgradeBlock(String var1) {
      return бO.updateName(var1);
   }

   public static void ЖП() {
      field_209682_a = ImmutableSet.builder()
         .add("stat.craftItem.minecraft.spawn_egg")
         .add("stat.useItem.minecraft.spawn_egg")
         .add("stat.breakItem.minecraft.spawn_egg")
         .add("stat.pickup.minecraft.spawn_egg")
         .add("stat.drop.minecraft.spawn_egg")
         .build();
      field_209683_b = ImmutableMap.builder()
         .put("stat.leaveGame", "minecraft:leave_game")
         .put("stat.playOneMinute", "minecraft:play_one_minute")
         .put("stat.timeSinceDeath", "minecraft:time_since_death")
         .put("stat.sneakTime", "minecraft:sneak_time")
         .put("stat.walkOneCm", "minecraft:walk_one_cm")
         .put("stat.crouchOneCm", "minecraft:crouch_one_cm")
         .put("stat.sprintOneCm", "minecraft:sprint_one_cm")
         .put("stat.swimOneCm", "minecraft:swim_one_cm")
         .put("stat.fallOneCm", "minecraft:fall_one_cm")
         .put("stat.climbOneCm", "minecraft:climb_one_cm")
         .put("stat.flyOneCm", "minecraft:fly_one_cm")
         .put("stat.diveOneCm", "minecraft:dive_one_cm")
         .put("stat.minecartOneCm", "minecraft:minecart_one_cm")
         .put("stat.boatOneCm", "minecraft:boat_one_cm")
         .put("stat.pigOneCm", "minecraft:pig_one_cm")
         .put("stat.horseOneCm", "minecraft:horse_one_cm")
         .put("stat.aviateOneCm", "minecraft:aviate_one_cm")
         .put("stat.jump", "minecraft:jump")
         .put("stat.drop", "minecraft:drop")
         .put("stat.damageDealt", "minecraft:damage_dealt")
         .put("stat.damageTaken", "minecraft:damage_taken")
         .put("stat.deaths", "minecraft:deaths")
         .put("stat.mobKills", "minecraft:mob_kills")
         .put("stat.animalsBred", "minecraft:animals_bred")
         .put("stat.playerKills", "minecraft:player_kills")
         .put("stat.fishCaught", "minecraft:fish_caught")
         .put("stat.talkedToVillager", "minecraft:talked_to_villager")
         .put("stat.tradedWithVillager", "minecraft:traded_with_villager")
         .put("stat.cakeSlicesEaten", "minecraft:eat_cake_slice")
         .put("stat.cauldronFilled", "minecraft:fill_cauldron")
         .put("stat.cauldronUsed", "minecraft:use_cauldron")
         .put("stat.armorCleaned", "minecraft:clean_armor")
         .put("stat.bannerCleaned", "minecraft:clean_banner")
         .put("stat.brewingstandInteraction", "minecraft:interact_with_brewingstand")
         .put("stat.beaconInteraction", "minecraft:interact_with_beacon")
         .put("stat.dropperInspected", "minecraft:inspect_dropper")
         .put("stat.hopperInspected", "minecraft:inspect_hopper")
         .put("stat.dispenserInspected", "minecraft:inspect_dispenser")
         .put("stat.noteblockPlayed", "minecraft:play_noteblock")
         .put("stat.noteblockTuned", "minecraft:tune_noteblock")
         .put("stat.flowerPotted", "minecraft:pot_flower")
         .put("stat.trappedChestTriggered", "minecraft:trigger_trapped_chest")
         .put("stat.enderchestOpened", "minecraft:open_enderchest")
         .put("stat.itemEnchanted", "minecraft:enchant_item")
         .put("stat.recordPlayed", "minecraft:play_record")
         .put("stat.furnaceInteraction", "minecraft:interact_with_furnace")
         .put("stat.craftingTableInteraction", "minecraft:interact_with_crafting_table")
         .put("stat.chestOpened", "minecraft:open_chest")
         .put("stat.sleepInBed", "minecraft:sleep_in_bed")
         .put("stat.shulkerBoxOpened", "minecraft:open_shulker_box")
         .build();
      field_199189_b = ImmutableMap.builder()
         .put("stat.craftItem", "minecraft:crafted")
         .put("stat.useItem", "minecraft:used")
         .put("stat.breakItem", "minecraft:broken")
         .put("stat.pickup", "minecraft:picked_up")
         .put("stat.drop", "minecraft:dropped")
         .build();
      field_209684_d = ImmutableMap.builder().put("stat.entityKilledBy", "minecraft:killed_by").put("stat.killEntity", "minecraft:killed").build();
      field_209685_e = ImmutableMap.builder()
         .put("Bat", "minecraft:bat")
         .put("Blaze", "minecraft:blaze")
         .put("CaveSpider", "minecraft:cave_spider")
         .put("Chicken", "minecraft:chicken")
         .put("Cow", "minecraft:cow")
         .put("Creeper", "minecraft:creeper")
         .put("Donkey", "minecraft:donkey")
         .put("ElderGuardian", "minecraft:elder_guardian")
         .put("Enderman", "minecraft:enderman")
         .put("Endermite", "minecraft:endermite")
         .put("EvocationIllager", "minecraft:evocation_illager")
         .put("Ghast", "minecraft:ghast")
         .put("Guardian", "minecraft:guardian")
         .put("Horse", "minecraft:horse")
         .put("Husk", "minecraft:husk")
         .put("Llama", "minecraft:llama")
         .put("LavaSlime", "minecraft:magma_cube")
         .put("MushroomCow", "minecraft:mooshroom")
         .put("Mule", "minecraft:mule")
         .put("Ozelot", "minecraft:ocelot")
         .put("Parrot", "minecraft:parrot")
         .put("Pig", "minecraft:pig")
         .put("PolarBear", "minecraft:polar_bear")
         .put("Rabbit", "minecraft:rabbit")
         .put("Sheep", "minecraft:sheep")
         .put("Shulker", "minecraft:shulker")
         .put("Silverfish", "minecraft:silverfish")
         .put("SkeletonHorse", "minecraft:skeleton_horse")
         .put("Skeleton", "minecraft:skeleton")
         .put("Slime", "minecraft:slime")
         .put("Spider", "minecraft:spider")
         .put("Squid", "minecraft:squid")
         .put("Stray", "minecraft:stray")
         .put("Vex", "minecraft:vex")
         .put("Villager", "minecraft:villager")
         .put("VindicationIllager", "minecraft:vindication_illager")
         .put("Witch", "minecraft:witch")
         .put("WitherSkeleton", "minecraft:wither_skeleton")
         .put("Wolf", "minecraft:wolf")
         .put("ZombieHorse", "minecraft:zombie_horse")
         .put("PigZombie", "minecraft:zombie_pigman")
         .put("ZombieVillager", "minecraft:zombie_villager")
         .put("Zombie", "minecraft:zombie")
         .build();
   }
}
