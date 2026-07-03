package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class ЯЕ {
   Map scoreObjectives = Maps.newHashMap();
   Map scoreObjectiveCriterias = Maps.newHashMap();
   Map entitiesScoreObjectives = Maps.newHashMap();
   Map teams;
   зI[] objectiveDisplaySlots = new зI[19];
   String[] displaySlots;
   Map teamMemberships;

   public зI getObjective(String var1) {
      return (зI)this.scoreObjectives.get(var1);
   }

   public зI addObjective(String var1, 弟т var2, щЖ var3, 弟т$西 var4) {
      if (var1.length() > 16) {
         throw new IllegalArgumentException("The objective name '" + var1 + "' is too long!");
      } else if (this.scoreObjectives.containsKey(var1)) {
         throw new IllegalArgumentException("An objective with the name '" + var1 + "' already exists!");
      } else {
         зI var5 = new зI(this, var1, var2, var3, var4);
         this.scoreObjectiveCriterias.computeIfAbsent(var2, var0 -> Lists.newArrayList()).add(var5);
         this.scoreObjectives.put(var1, var5);
         this.onObjectiveAdded(var5);
         return var5;
      }
   }

   public void onTeamChanged(а6 var1) {
   }

   public Collection func_197897_d() {
      return this.scoreObjectives.keySet();
   }

   protected Мк func_197902_i() {
      Мк var1 = new Мк();
      this.entitiesScoreObjectives
         .values()
         .stream()
         .map(Map::values)
         .forEach(var1x -> var1x.stream().filter(var0x -> var0x.getObjective() != null).forEach(var1xx -> {
               ЛЛ var2 = new ЛЛ();
               var2.putString("Name", var1xx.getPlayerName());
               var2.putString("Objective", var1xx.getObjective().getName());
               var2.putInt("Score", var1xx.getScorePoints());
               var2.putBoolean("Locked", var1xx.isLocked());
               var1.add(var2);
            }));
      return var1;
   }

   public void onPlayerScoreRemoved(String var1, зI var2) {
   }

   public а6 createTeam(String var1) {
      if (var1.length() > 16) {
         throw new IllegalArgumentException("The team name '" + var1 + "' is too long!");
      } else {
         а6 var2 = this.getTeam(var1);
         if (var2 != null) {
            throw new IllegalArgumentException("A team with the name '" + var1 + "' already exists!");
         } else {
            var2 = new а6(this, var1);
            this.teams.put(var1, var2);
            this.onTeamAdded(var2);
            return var2;
         }
      }
   }

   public зI getObjectiveInDisplaySlot(int var1) {
      return this.objectiveDisplaySlots[var1];
   }

   public зI getOrCreateObjective(String var1) {
      return (зI)this.scoreObjectives.get(var1);
   }

   public Collection getSortedScores(зI var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Map var4 : this.entitiesScoreObjectives.values()) {
         Пе var5 = (Пе)var4.get(var1);
         if (var5 != null) {
            var2.add(var5);
         }
      }

      var2.sort(Пе.SCORE_COMPARATOR);
      return var2;
   }

   public Collection getTeamNames() {
      return this.teams.keySet();
   }

   public static String[] getDisplaySlotStrings() {
      if (displaySlots == null) {
         displaySlots = new String[19];

         for (int var0 = 0; var0 < 19; var0++) {
            displaySlots[var0] = getObjectiveDisplaySlot(var0);
         }
      }

      return displaySlots;
   }

   public ЯЕ() {
      this.teams = Maps.newHashMap();
      this.teamMemberships = Maps.newHashMap();
   }

   public Collection getTeams() {
      return this.teams.values();
   }

   public void removePlayerFromTeam(String var1, а6 var2) {
      if (this.getPlayersTeam(var1) != var2) {
         throw new IllegalStateException("Player is either on another team or not on any team. Cannot remove from team '" + var2.getName() + "'.");
      } else {
         this.teamMemberships.remove(var1);
         var2.getMembershipCollection().remove(var1);
      }
   }

   public boolean hasObjective(String var1) {
      return this.scoreObjectives.containsKey(var1);
   }

   public а6 getPlayersTeam(String var1) {
      return (а6)this.teamMemberships.get(var1);
   }

   public void removeTeam(а6 var1) {
      this.teams.remove(var1.getName());

      for (String var3 : var1.getMembershipCollection()) {
         this.teamMemberships.remove(var3);
      }

      this.onTeamRemoved(var1);
   }

   public boolean removePlayerFromTeams(String var1) {
      а6 var2 = this.getPlayersTeam(var1);
      if (var2 != null) {
         this.removePlayerFromTeam(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public а6 getTeam(String var1) {
      return (а6)this.teams.get(var1);
   }

   public void removeObjective(зI var1) {
      this.scoreObjectives.remove(var1.getName());

      for (int var2 = 0; var2 < 19; var2++) {
         if (this.getObjectiveInDisplaySlot(var2) == var1) {
            this.setObjectiveInDisplaySlot(var2, (зI)null);
         }
      }

      List var5 = (List)this.scoreObjectiveCriterias.get(var1.getCriteria());
      if (var5 != null) {
         var5.remove(var1);
      }

      for (Map var4 : this.entitiesScoreObjectives.values()) {
         var4.remove(var1);
      }

      this.onObjectiveRemoved(var1);
   }

   public boolean entityHasObjective(String var1, зI var2) {
      Map var3 = (Map)this.entitiesScoreObjectives.get(var1);
      if (var3 == null) {
         return false;
      } else {
         Пе var4 = (Пе)var3.get(var2);
         return var4 != null;
      }
   }

   public void removeObjectiveFromEntity(String var1, зI var2) {
      if (var2 == null) {
         Map var3 = (Map)this.entitiesScoreObjectives.remove(var1);
         if (var3 != null) {
            this.onPlayerRemoved(var1);
         }
      } else {
         Map var6 = (Map)this.entitiesScoreObjectives.get(var1);
         if (var6 != null) {
            Пе var4 = (Пе)var6.remove(var2);
            if (var6.size() < 1) {
               Map var5 = (Map)this.entitiesScoreObjectives.remove(var1);
               if (var5 != null) {
                  this.onPlayerRemoved(var1);
               }
            } else if (var4 != null) {
               this.onPlayerScoreRemoved(var1, var2);
            }
         }
      }
   }

   protected void func_197905_a(Мк var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         ЛЛ var3 = var1.getCompound(var2);
         зI var4 = this.getOrCreateObjective(var3.getString("Objective"));
         String var5 = var3.getString("Name");
         if (var5.length() > 40) {
            var5 = var5.substring(0, 40);
         }

         Пе var6 = this.getOrCreateScore(var5, var4);
         var6.setScorePoints(var3.getInt("Score"));
         if (var3.contains("Locked")) {
            var6.setLocked(var3.getBoolean("Locked"));
         }
      }
   }

   public void removeEntity(ЪЮ var1) {
      if (var1 != null && !(var1 instanceof М3) && !var1.isAlive()) {
         String var2 = var1.getCachedUniqueIdString();
         this.removeObjectiveFromEntity(var2, (зI)null);
         this.removePlayerFromTeams(var2);
      }
   }

   public void onObjectiveChanged(зI var1) {
   }

   public void onTeamRemoved(а6 var1) {
   }

   public void onPlayerRemoved(String var1) {
   }

   public boolean addPlayerToTeam(String var1, а6 var2) {
      if (var1.length() > 40) {
         throw new IllegalArgumentException("The player name '" + var1 + "' is too long!");
      } else {
         if (this.getPlayersTeam(var1) != null) {
            this.removePlayerFromTeams(var1);
         }

         this.teamMemberships.put(var1, var2);
         return var2.getMembershipCollection().add(var1);
      }
   }

   public static int getObjectiveDisplaySlotNumber(String var0) {
      if ("list".equalsIgnoreCase(var0)) {
         return 0;
      } else if ("sidebar".equalsIgnoreCase(var0)) {
         return 1;
      } else if ("belowName".equalsIgnoreCase(var0)) {
         return 2;
      } else {
         if (var0.startsWith("sidebar.team.")) {
            String var1 = var0.substring("sidebar.team.".length());
            ж诶 var2 = ж诶.getValueByName(var1);
            if (var2 != null && var2.getColorIndex() >= 0) {
               return var2.getColorIndex() + 3;
            }
         }

         return -1;
      }
   }

   public void onScoreChanged(Пе var1) {
   }

   public void onObjectiveAdded(зI var1) {
   }

   public void setObjectiveInDisplaySlot(int var1, зI var2) {
      this.objectiveDisplaySlots[var1] = var2;
   }

   public static String getObjectiveDisplaySlot(int var0) {
      switch (var0) {
         case 0:
            return "list";
         case 1:
            return "sidebar";
         case 2:
            return "belowName";
         default:
            if (var0 >= 3 && var0 <= 18) {
               ж诶 var1 = ж诶.fromColorIndex(var0 - 3);
               if (var1 != null && var1 != ж诶.RESET) {
                  return "sidebar.team." + var1.getFriendlyName();
               }
            }

            return null;
      }
   }

   public final void forAllObjectives(弟т var1, String var2, Consumer var3) {
      this.scoreObjectiveCriterias.getOrDefault(var1, Collections.emptyList()).forEach(var3x -> var3.accept(this.getOrCreateScore(var2, var3x)));
   }

   public Collection getObjectiveNames() {
      return Lists.newArrayList(this.entitiesScoreObjectives.keySet());
   }

   public Пе getOrCreateScore(String var1, зI var2) {
      if (var1.length() > 40) {
         throw new IllegalArgumentException("The player name '" + var1 + "' is too long!");
      } else {
         Map var3 = this.entitiesScoreObjectives.computeIfAbsent(var1, var0 -> Maps.newHashMap());
         return var3.computeIfAbsent(var2, var2x -> {
            Пе var3x = new Пе(this, var2x, var1);
            var3x.setScorePoints(0);
            return var3x;
         });
      }
   }

   public Map getObjectivesForEntity(String var1) {
      Object var2 = (Map)this.entitiesScoreObjectives.get(var1);
      if (var2 == null) {
         var2 = Maps.newHashMap();
      }

      return (Map)var2;
   }

   public void onTeamAdded(а6 var1) {
   }

   public void onObjectiveRemoved(зI var1) {
   }

   public Collection getScoreObjectives() {
      return this.scoreObjectives.values();
   }
}
