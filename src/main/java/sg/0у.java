package sg;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.function.Consumer;

public class 0у implements Consumer {
   static BiMap REGISTRY;
   б必 EMPTY;
   б必 CHEST;
   б必 COMMAND;
   б必 SELECTOR;
   б必 FISHING;
   б必 ENTITY;
   б必 GIFT;
   б必 field_237453_h_;
   б必 ADVANCEMENT;
   б必 field_237454_j_;
   б必 GENERIC;
   б必 BLOCK;

   public static void щМ() {
      REGISTRY = HashBiMap.create();
      EMPTY = register("empty", var0 -> {
      });
      CHEST = register("chest", var0 -> var0.required(西т.field_237457_g_).optional(西т.THIS_ENTITY));
      COMMAND = register("command", var0 -> var0.required(西т.field_237457_g_).optional(西т.THIS_ENTITY));
      SELECTOR = register("selector", var0 -> var0.required(西т.field_237457_g_).required(西т.THIS_ENTITY));
      FISHING = register("fishing", var0 -> var0.required(西т.field_237457_g_).required(西т.TOOL).optional(西т.THIS_ENTITY));
      ENTITY = register(
         "entity",
         var0 -> var0.required(西т.THIS_ENTITY)
               .required(西т.field_237457_g_)
               .required(西т.DAMAGE_SOURCE)
               .optional(西т.KILLER_ENTITY)
               .optional(西т.DIRECT_KILLER_ENTITY)
               .optional(西т.LAST_DAMAGE_PLAYER)
      );
      GIFT = register("gift", var0 -> var0.required(西т.field_237457_g_).required(西т.THIS_ENTITY));
      field_237453_h_ = register("barter", var0 -> var0.required(西т.THIS_ENTITY));
      ADVANCEMENT = register("advancement_reward", var0 -> var0.required(西т.THIS_ENTITY).required(西т.field_237457_g_));
      field_237454_j_ = register("advancement_entity", var0 -> var0.required(西т.THIS_ENTITY).required(西т.field_237457_g_));
      GENERIC = register(
         "generic",
         var0 -> var0.required(西т.THIS_ENTITY)
               .required(西т.LAST_DAMAGE_PLAYER)
               .required(西т.DAMAGE_SOURCE)
               .required(西т.KILLER_ENTITY)
               .required(西т.DIRECT_KILLER_ENTITY)
               .required(西т.field_237457_g_)
               .required(西т.BLOCK_STATE)
               .required(西т.BLOCK_ENTITY)
               .required(西т.TOOL)
               .required(西т.EXPLOSION_RADIUS)
      );
      BLOCK = register(
         "block",
         var0 -> var0.required(西т.BLOCK_STATE)
               .required(西т.field_237457_g_)
               .required(西т.TOOL)
               .optional(西т.THIS_ENTITY)
               .optional(西т.BLOCK_ENTITY)
               .optional(西т.EXPLOSION_RADIUS)
      );
   }

   public static б必 getValue(до var0) {
      return (б必)REGISTRY.get(var0);
   }

   private static б必 register(String var0, Consumer var1) {
      б必$西 var2 = new б必$西();
      var1.accept(var2);
      б必 var3 = var2.build();
      до var4 = new до(var0);
      б必 var5 = (б必)REGISTRY.put(var4, var3);
      if (var5 != null) {
         throw new IllegalStateException("Loot table parameter set " + var4 + " is already registered");
      } else {
         return var3;
      }
   }

   public static до getKey(б必 var0) {
      return (до)REGISTRY.inverse().get(var0);
   }
}
