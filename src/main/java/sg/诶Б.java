package sg;

import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 诶Б extends Ьм implements Supplier {
   ЯЕ scoreboard;
   Logger LOGGER;
   ЛЛ delayedInitNbt;

   @Override
   public ЛЛ write(ЛЛ var1) {
      if (this.scoreboard == null) {
         LOGGER.warn("Tried to save scoreboard without having a scoreboard...");
         return var1;
      } else {
         var1.put("Objectives", this.objectivesToNbt());
         var1.put("PlayerScores", this.scoreboard.func_197902_i());
         var1.put("Teams", this.teamsToNbt());
         this.fillInDisplaySlots(var1);
         return var1;
      }
   }

   public 诶Б() {
      super("scoreboard");
   }

   public static void СК() {
      LOGGER = LogManager.getLogger();
   }

   protected void readTeams(Мк var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         ЛЛ var3 = var1.getCompound(var2);
         String var4 = var3.getString("Name");
         if (var4.length() > 16) {
            var4 = var4.substring(0, 16);
         }

         а6 var5 = this.scoreboard.createTeam(var4);
         рЗ var6 = щЖ$西.getComponentFromJson(var3.getString("DisplayName"));
         if (var6 != null) {
            var5.setDisplayName(var6);
         }

         if (var3.contains("TeamColor", 8)) {
            var5.setColor(ж诶.getValueByName(var3.getString("TeamColor")));
         }

         if (var3.contains("AllowFriendlyFire", 99)) {
            var5.setAllowFriendlyFire(var3.getBoolean("AllowFriendlyFire"));
         }

         if (var3.contains("SeeFriendlyInvisibles", 99)) {
            var5.setSeeFriendlyInvisiblesEnabled(var3.getBoolean("SeeFriendlyInvisibles"));
         }

         if (var3.contains("MemberNamePrefix", 8)) {
            рЗ var7 = щЖ$西.getComponentFromJson(var3.getString("MemberNamePrefix"));
            if (var7 != null) {
               var5.setPrefix(var7);
            }
         }

         if (var3.contains("MemberNameSuffix", 8)) {
            рЗ var8 = щЖ$西.getComponentFromJson(var3.getString("MemberNameSuffix"));
            if (var8 != null) {
               var5.setSuffix(var8);
            }
         }

         if (var3.contains("NameTagVisibility", 8)) {
            sg.ъА.ф var9 = sg.ъА.ф.getByName(var3.getString("NameTagVisibility"));
            if (var9 != null) {
               var5.setNameTagVisibility(var9);
            }
         }

         if (var3.contains("DeathMessageVisibility", 8)) {
            sg.ъА.ф var10 = sg.ъА.ф.getByName(var3.getString("DeathMessageVisibility"));
            if (var10 != null) {
               var5.setDeathMessageVisibility(var10);
            }
         }

         if (var3.contains("CollisionRule", 8)) {
            ъА$西 var11 = ъА$西.getByName(var3.getString("CollisionRule"));
            if (var11 != null) {
               var5.setCollisionRule(var11);
            }
         }

         this.loadTeamPlayers(var5, var3.getList("Players", 8));
      }
   }

   protected void fillInDisplaySlots(ЛЛ var1) {
      ЛЛ var2 = new ЛЛ();
      boolean var3 = false;

      for (int var4 = 0; var4 < 19; var4++) {
         зI var5 = this.scoreboard.getObjectiveInDisplaySlot(var4);
         if (var5 != null) {
            var2.putString("slot_" + var4, var5.getName());
            var3 = true;
         }
      }

      if (var3) {
         var1.put("DisplaySlots", var2);
      }
   }

   protected Мк teamsToNbt() {
      Мк var1 = new Мк();

      for (а6 var3 : this.scoreboard.getTeams()) {
         ЛЛ var4 = new ЛЛ();
         var4.putString("Name", var3.getName());
         var4.putString("DisplayName", щЖ$西.toJson(var3.getDisplayName()));
         if (var3.getColor().getColorIndex() >= 0) {
            var4.putString("TeamColor", var3.getColor().getFriendlyName());
         }

         var4.putBoolean("AllowFriendlyFire", var3.getAllowFriendlyFire());
         var4.putBoolean("SeeFriendlyInvisibles", var3.getSeeFriendlyInvisiblesEnabled());
         var4.putString("MemberNamePrefix", щЖ$西.toJson(var3.getPrefix()));
         var4.putString("MemberNameSuffix", щЖ$西.toJson(var3.getSuffix()));
         var4.putString("NameTagVisibility", var3.getNameTagVisibility().internalName);
         var4.putString("DeathMessageVisibility", var3.getDeathMessageVisibility().internalName);
         var4.putString("CollisionRule", var3.getCollisionRule().name);
         Мк var5 = new Мк();

         for (String var7 : var3.getMembershipCollection()) {
            var5.add(яф.valueOf(var7));
         }

         var4.put("Players", var5);
         var1.add(var4);
      }

      return var1;
   }

   @Override
   public void read(ЛЛ var1) {
      if (this.scoreboard == null) {
         this.delayedInitNbt = var1;
      } else {
         this.readObjectives(var1.getList("Objectives", 10));
         this.scoreboard.func_197905_a(var1.getList("PlayerScores", 10));
         if (var1.contains("DisplaySlots", 10)) {
            this.readDisplayConfig(var1.getCompound("DisplaySlots"));
         }

         if (var1.contains("Teams", 9)) {
            this.readTeams(var1.getList("Teams", 10));
         }
      }
   }

   protected void readObjectives(Мк var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         ЛЛ var3 = var1.getCompound(var2);
         弟т.func_216390_a(var3.getString("CriteriaName")).ifPresent(var2x -> {
            String var3x = var3.getString("Name");
            if (var3x.length() > 16) {
               var3x = var3x.substring(0, 16);
            }

            рЗ var4 = щЖ$西.getComponentFromJson(var3.getString("DisplayName"));
            弟т$西 var5 = 弟т$西.byId(var3.getString("RenderType"));
            this.scoreboard.addObjective(var3x, var2x, var4, var5);
         });
      }
   }

   public void setScoreboard(ЯЕ var1) {
      this.scoreboard = var1;
      if (this.delayedInitNbt != null) {
         this.read(this.delayedInitNbt);
      }
   }

   protected Мк objectivesToNbt() {
      Мк var1 = new Мк();

      for (зI var3 : this.scoreboard.getScoreObjectives()) {
         if (var3.getCriteria() != null) {
            ЛЛ var4 = new ЛЛ();
            var4.putString("Name", var3.getName());
            var4.putString("CriteriaName", var3.getCriteria().getName());
            var4.putString("DisplayName", щЖ$西.toJson(var3.getDisplayName()));
            var4.putString("RenderType", var3.getRenderType().getId());
            var1.add(var4);
         }
      }

      return var1;
   }

   protected void readDisplayConfig(ЛЛ var1) {
      for (int var2 = 0; var2 < 19; var2++) {
         if (var1.contains("slot_" + var2, 8)) {
            String var3 = var1.getString("slot_" + var2);
            зI var4 = this.scoreboard.getObjective(var3);
            this.scoreboard.setObjectiveInDisplaySlot(var2, var4);
         }
      }
   }

   protected void loadTeamPlayers(а6 var1, Мк var2) {
      for (int var3 = 0; var3 < var2.size(); var3++) {
         this.scoreboard.addPlayerToTeam(var2.getString(var3), var1);
      }
   }
}
