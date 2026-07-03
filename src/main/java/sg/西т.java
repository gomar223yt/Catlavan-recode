package sg;

import java.util.function.Consumer;

public class 西т implements Consumer {
   Юй THIS_ENTITY;
   Юй LAST_DAMAGE_PLAYER;
   Юй DAMAGE_SOURCE;
   Юй KILLER_ENTITY;
   Юй DIRECT_KILLER_ENTITY;
   Юй field_237457_g_;
   Юй BLOCK_STATE;
   Юй BLOCK_ENTITY;
   Юй TOOL;
   Юй EXPLOSION_RADIUS;

   public static void ЭТ() {
      THIS_ENTITY = register("this_entity");
      LAST_DAMAGE_PLAYER = register("last_damage_player");
      DAMAGE_SOURCE = register("damage_source");
      KILLER_ENTITY = register("killer_entity");
      DIRECT_KILLER_ENTITY = register("direct_killer_entity");
      field_237457_g_ = register("origin");
      BLOCK_STATE = register("block_state");
      BLOCK_ENTITY = register("block_entity");
      TOOL = register("tool");
      EXPLOSION_RADIUS = register("explosion_radius");
   }

   private static Юй register(String var0) {
      return new Юй(new до(var0));
   }
}
