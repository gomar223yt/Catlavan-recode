package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.DynamicLike;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class вЯ implements Function {
   Map rules;
   static Map GAME_RULES;
   Logger LOGGER;
   хм DO_FIRE_TICK;
   хм MOB_GRIEFING;
   хм KEEP_INVENTORY;
   хм DO_MOB_SPAWNING;
   хм DO_MOB_LOOT;
   хм DO_TILE_DROPS;
   хм DO_ENTITY_DROPS;
   хм COMMAND_BLOCK_OUTPUT;
   хм NATURAL_REGENERATION;
   хм DO_DAYLIGHT_CYCLE;
   хм LOG_ADMIN_COMMANDS;
   хм SHOW_DEATH_MESSAGES;
   хм RANDOM_TICK_SPEED;
   хм SEND_COMMAND_FEEDBACK;
   хм REDUCED_DEBUG_INFO;
   хм SPECTATORS_GENERATE_CHUNKS;
   хм SPAWN_RADIUS;
   хм DISABLE_ELYTRA_MOVEMENT_CHECK;
   хм MAX_ENTITY_CRAMMING;
   хм DO_WEATHER_CYCLE;
   хм DO_LIMITED_CRAFTING;
   хм MAX_COMMAND_CHAIN_LENGTH;
   хм ANNOUNCE_ADVANCEMENTS;
   хм DISABLE_RAIDS;
   хм DO_INSOMNIA;
   хм DO_IMMEDIATE_RESPAWN;
   хм DROWNING_DAMAGE;
   хм FALL_DAMAGE;
   хм FIRE_DAMAGE;
   хм DO_PATROL_SPAWNING;
   хм DO_TRADER_SPAWNING;
   хм FORGIVE_DEAD_PLAYERS;
   хм UNIVERSAL_ANGER;

   public void func_234899_a_(вЯ var1, ОЮ var2) {
      var1.rules.keySet().forEach(var3 -> this.getValue(var3, var1, var2));
   }

   public boolean getBoolean(хм var1) {
      return ((Бя)this.get(var1)).get();
   }

   public вЯ(DynamicLike var1) {
      this();
      this.decode(var1);
   }

   private void decode(DynamicLike var1) {
      this.rules.forEach((var1x, var2) -> var1.get(var1x.gameRuleName).asString().result().ifPresent(var2::setStringValue));
   }

   public вЯ() {
      this.rules = GAME_RULES.entrySet().stream().collect(ImmutableMap.toImmutableMap(Entry::getKey, var0 -> ((Эю)var0.getValue()).createValue()));
   }

   public вЯ clone() {
      return new вЯ(this.rules.entrySet().stream().collect(ImmutableMap.toImmutableMap(Entry::getKey, var0 -> ((яЫ)var0.getValue()).clone())));
   }

   public static void ЖпМ() {
      LOGGER = LogManager.getLogger();
      GAME_RULES = Maps.newTreeMap(Comparator.comparing(var0 -> var0.gameRuleName));
      DO_FIRE_TICK = register("doFireTick", Пь.UPDATES, Бя.create(true));
      MOB_GRIEFING = register("mobGriefing", Пь.MOBS, Бя.create(true));
      KEEP_INVENTORY = register("keepInventory", Пь.PLAYER, Бя.create(false));
      DO_MOB_SPAWNING = register("doMobSpawning", Пь.SPAWNING, Бя.create(true));
      DO_MOB_LOOT = register("doMobLoot", Пь.DROPS, Бя.create(true));
      DO_TILE_DROPS = register("doTileDrops", Пь.DROPS, Бя.create(true));
      DO_ENTITY_DROPS = register("doEntityDrops", Пь.DROPS, Бя.create(true));
      COMMAND_BLOCK_OUTPUT = register("commandBlockOutput", Пь.CHAT, Бя.create(true));
      NATURAL_REGENERATION = register("naturalRegeneration", Пь.PLAYER, Бя.create(true));
      DO_DAYLIGHT_CYCLE = register("doDaylightCycle", Пь.UPDATES, Бя.create(true));
      LOG_ADMIN_COMMANDS = register("logAdminCommands", Пь.CHAT, Бя.create(true));
      SHOW_DEATH_MESSAGES = register("showDeathMessages", Пь.CHAT, Бя.create(true));
      RANDOM_TICK_SPEED = register("randomTickSpeed", Пь.UPDATES, аУ.create(3));
      SEND_COMMAND_FEEDBACK = register("sendCommandFeedback", Пь.CHAT, Бя.create(true));
      REDUCED_DEBUG_INFO = register("reducedDebugInfo", Пь.MISC, Бя.create(false, (var0, var1) -> {
         byte var2 = (byte)(var1.get() ? 22 : 23);

         for (ГЕ var4 : var0.getPlayerList().getPlayers()) {
            var4.connection.sendPacket(new Ь4(var4, var2));
         }
      }));
      SPECTATORS_GENERATE_CHUNKS = register("spectatorsGenerateChunks", Пь.PLAYER, Бя.create(true));
      SPAWN_RADIUS = register("spawnRadius", Пь.PLAYER, аУ.create(10));
      DISABLE_ELYTRA_MOVEMENT_CHECK = register("disableElytraMovementCheck", Пь.PLAYER, Бя.create(false));
      MAX_ENTITY_CRAMMING = register("maxEntityCramming", Пь.MOBS, аУ.create(24));
      DO_WEATHER_CYCLE = register("doWeatherCycle", Пь.UPDATES, Бя.create(true));
      DO_LIMITED_CRAFTING = register("doLimitedCrafting", Пь.PLAYER, Бя.create(false));
      MAX_COMMAND_CHAIN_LENGTH = register("maxCommandChainLength", Пь.MISC, аУ.create(65536));
      ANNOUNCE_ADVANCEMENTS = register("announceAdvancements", Пь.CHAT, Бя.create(true));
      DISABLE_RAIDS = register("disableRaids", Пь.MOBS, Бя.create(false));
      DO_INSOMNIA = register("doInsomnia", Пь.SPAWNING, Бя.create(true));
      DO_IMMEDIATE_RESPAWN = register("doImmediateRespawn", Пь.PLAYER, Бя.create(false, (var0, var1) -> {
         for (ГЕ var3 : var0.getPlayerList().getPlayers()) {
            var3.connection.sendPacket(new уБ(уБ.field_241775_l_, var1.get() ? 1.0F : 0.0F));
         }
      }));
      DROWNING_DAMAGE = register("drowningDamage", Пь.PLAYER, Бя.create(true));
      FALL_DAMAGE = register("fallDamage", Пь.PLAYER, Бя.create(true));
      FIRE_DAMAGE = register("fireDamage", Пь.PLAYER, Бя.create(true));
      DO_PATROL_SPAWNING = register("doPatrolSpawning", Пь.SPAWNING, Бя.create(true));
      DO_TRADER_SPAWNING = register("doTraderSpawning", Пь.SPAWNING, Бя.create(true));
      FORGIVE_DEAD_PLAYERS = register("forgiveDeadPlayers", Пь.MOBS, Бя.create(true));
      UNIVERSAL_ANGER = register("universalAnger", Пь.MOBS, Бя.create(false));
   }

   public яЫ get(хм var1) {
      return (яЫ)this.rules.get(var1);
   }

   private static void visit(Iю var0, хм var1, Эю var2) {
      var0.visit(var1, var2);
      var2.visitRule(var0, var1);
   }

   private вЯ(Map var1) {
      this.rules = var1;
   }

   private static хм register(String var0, Пь var1, Эю var2) {
      хм var3 = new хм(var0, var1);
      Эю var4 = GAME_RULES.put(var3, var2);
      if (var4 != null) {
         throw new IllegalStateException("Duplicate game rule registration for " + var0);
      } else {
         return var3;
      }
   }

   private void getValue(хм var1, вЯ var2, ОЮ var3) {
      яЫ var4 = var2.get(var1);
      this.get(var1).changeValue(var4, var3);
   }

   public static void visitAll(Iю var0) {
      GAME_RULES.forEach((var1, var2) -> visit(var0, var1, var2));
   }

   public int getInt(хм var1) {
      return ((аУ)this.get(var1)).get();
   }

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();
      this.rules.forEach((var1x, var2) -> var1.putString(var1x.gameRuleName, var2.stringValue()));
      return var1;
   }
}
