package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum ъА$西 implements Constable, Comparable {
   ъА$西[] $VALUES;
   Map nameMap;
   String name;
   int id;
   ъА$西 ALWAYS;
   ъА$西 NEVER;
   ъА$西 PUSH_OTHER_TEAMS;
   ъА$西 PUSH_OWN_TEAM;

   public static ъА$西 getByName(String var0) {
      return (ъА$西)nameMap.get(var0);
   }

   private ъА$西(String var3, int var4) {
      this.name = var3;
      this.id = var4;
   }

   public щЖ getDisplayName() {
      return new йа("team.collision." + this.name);
   }

   public static void ЙЪ() {
      ALWAYS = new ъА$西("always", 0);
      NEVER = new ъА$西("never", 1);
      PUSH_OTHER_TEAMS = new ъА$西("pushOtherTeams", 2);
      PUSH_OWN_TEAM = new ъА$西("pushOwnTeam", 3);
      $VALUES = $values();
      nameMap = Arrays.stream(values()).collect(Collectors.toMap(var0 -> var0.name, var0 -> (ъА$西)var0));
   }
}
