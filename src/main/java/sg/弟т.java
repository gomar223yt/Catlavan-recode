package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class 弟т implements Function {
   static Map INSTANCES;
   boolean readOnly;
   String name;
   弟т$西 renderType;
   弟т DUMMY;
   弟т TRIGGER;
   弟т DEATH_COUNT;
   弟т PLAYER_KILL_COUNT;
   弟т TOTAL_KILL_COUNT;
   弟т HEALTH;
   弟т FOOD;
   弟т AIR;
   弟т ARMOR;
   弟т XP;
   弟т LEVEL;
   弟т[] TEAM_KILL;
   弟т[] KILLED_BY_TEAM;

   public static Optional func_216390_a(String var0) {
      if (INSTANCES.containsKey(var0)) {
         return Optional.of((弟т)INSTANCES.get(var0));
      } else {
         int var1 = var0.indexOf(58);
         return var1 < 0
            ? Optional.empty()
            : 2У.STATS.getOptional(до.create(var0.substring(0, var1), '.')).flatMap(var2 -> func_216391_a(var2, до.create(var0.substring(var1 + 1), '.')));
      }
   }

   public 弟т(String var1) {
      this(var1, false, 弟т$西.INTEGER);
   }

   public boolean isReadOnly() {
      return this.readOnly;
   }

   public String getName() {
      return this.name;
   }

   private static Optional func_216391_a(Пщ var0, до var1) {
      return var0.getRegistry().getOptional(var1).map(var0::get);
   }

   public 弟т$西 getRenderType() {
      return this.renderType;
   }

   protected 弟т(String var1, boolean var2, 弟т$西 var3) {
      this.name = var1;
      this.readOnly = var2;
      this.renderType = var3;
      INSTANCES.put(var1, this);
   }

   public static void _ъ/* $VF was: 6ъ*/() {
      INSTANCES = Maps.newHashMap();
      DUMMY = new 弟т("dummy");
      TRIGGER = new 弟т("trigger");
      DEATH_COUNT = new 弟т("deathCount");
      PLAYER_KILL_COUNT = new 弟т("playerKillCount");
      TOTAL_KILL_COUNT = new 弟т("totalKillCount");
      HEALTH = new 弟т("health", true, 弟т$西.HEARTS);
      FOOD = new 弟т("food", true, 弟т$西.INTEGER);
      AIR = new 弟т("air", true, 弟т$西.INTEGER);
      ARMOR = new 弟т("armor", true, 弟т$西.INTEGER);
      XP = new 弟т("xp", true, 弟т$西.INTEGER);
      LEVEL = new 弟т("level", true, 弟т$西.INTEGER);
      TEAM_KILL = new 弟т[]{
         new 弟т("teamkill." + ж诶.BLACK.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_BLUE.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_GREEN.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_AQUA.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_RED.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_PURPLE.getFriendlyName()),
         new 弟т("teamkill." + ж诶.GOLD.getFriendlyName()),
         new 弟т("teamkill." + ж诶.GRAY.getFriendlyName()),
         new 弟т("teamkill." + ж诶.DARK_GRAY.getFriendlyName()),
         new 弟т("teamkill." + ж诶.BLUE.getFriendlyName()),
         new 弟т("teamkill." + ж诶.GREEN.getFriendlyName()),
         new 弟т("teamkill." + ж诶.AQUA.getFriendlyName()),
         new 弟т("teamkill." + ж诶.RED.getFriendlyName()),
         new 弟т("teamkill." + ж诶.LIGHT_PURPLE.getFriendlyName()),
         new 弟т("teamkill." + ж诶.YELLOW.getFriendlyName()),
         new 弟т("teamkill." + ж诶.WHITE.getFriendlyName())
      };
      KILLED_BY_TEAM = new 弟т[]{
         new 弟т("killedByTeam." + ж诶.BLACK.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_BLUE.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_GREEN.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_AQUA.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_RED.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_PURPLE.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.GOLD.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.GRAY.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.DARK_GRAY.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.BLUE.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.GREEN.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.AQUA.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.RED.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.LIGHT_PURPLE.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.YELLOW.getFriendlyName()),
         new 弟т("killedByTeam." + ж诶.WHITE.getFriendlyName())
      };
   }
}
