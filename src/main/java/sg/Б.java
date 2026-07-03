package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Б implements дб {
   static Map ID_TYPE_MAP;
   Logger LOGGER;
   static Map CLASS_TYPE_MAP;

   private static 3Я get(до var0) {
      return (3Я)ID_TYPE_MAP.get(var0);
   }

   private static void func_243512_a(CommandNode var0, Set var1, Set var2) {
      if (var2.add(var0)) {
         if (var0 instanceof ArgumentCommandNode) {
            var1.add(((ArgumentCommandNode)var0).getType());
         }

         var0.getChildren().forEach(var2x -> func_243512_a(var2x, var1, var2));
         CommandNode var3 = var0.getRedirect();
         if (var3 != null) {
            func_243512_a(var3, var1, var2);
         }
      }
   }

   public static ArgumentType deserialize(6д var0) {
      до var1 = var0.readResourceLocation();
      3Я var2 = get(var1);
      if (var2 == null) {
         LOGGER.error("Could not deserialize {}", var1);
         return null;
      } else {
         return var2.serializer.read(var0);
      }
   }

   public static void register(String var0, Class var1, дб var2) {
      до var3 = new до(var0);
      if (CLASS_TYPE_MAP.containsKey(var1)) {
         throw new IllegalArgumentException("Class " + var1.getName() + " already has a serializer!");
      } else if (ID_TYPE_MAP.containsKey(var3)) {
         throw new IllegalArgumentException("'" + var3 + "' is already a registered serializer!");
      } else {
         3Я var4 = new 3Я(var1, var2, var3);
         CLASS_TYPE_MAP.put(var1, var4);
         ID_TYPE_MAP.put(var3, var4);
      }
   }

   public static void Юз() {
      LOGGER = LogManager.getLogger();
      CLASS_TYPE_MAP = Maps.newHashMap();
      ID_TYPE_MAP = Maps.newHashMap();
   }

   public static void serialize(6д var0, ArgumentType var1) {
      3Я var2 = get(var1);
      if (var2 == null) {
         LOGGER.error("Could not serialize {} ({}) - will not be sent to client!", var1, var1.getClass());
         var0.writeResourceLocation(new до(""));
      } else {
         var0.writeResourceLocation(var2.id);
         var2.serializer.write(var1, var0);
      }
   }

   public static Set func_243511_a(CommandNode var0) {
      Set var1 = Sets.newIdentityHashSet();
      HashSet var2 = Sets.newHashSet();
      func_243512_a(var0, var2, var1);
      return var2;
   }

   public static JsonObject serialize(CommandDispatcher var0, CommandNode var1) {
      JsonObject var2 = new JsonObject();
      if (var1 instanceof RootCommandNode) {
         var2.addProperty("type", "root");
      } else if (var1 instanceof LiteralCommandNode) {
         var2.addProperty("type", "literal");
      } else if (var1 instanceof ArgumentCommandNode) {
         serialize(var2, ((ArgumentCommandNode)var1).getType());
      } else {
         LOGGER.error("Could not serialize node {} ({})!", var1, var1.getClass());
         var2.addProperty("type", "unknown");
      }

      JsonObject var3 = new JsonObject();

      for (CommandNode var5 : var1.getChildren()) {
         var3.add(var5.getName(), serialize(var0, var5));
      }

      if (var3.size() > 0) {
         var2.add("children", var3);
      }

      if (var1.getCommand() != null) {
         var2.addProperty("executable", true);
      }

      if (var1.getRedirect() != null) {
         Collection var8 = var0.getPath(var1.getRedirect());
         if (!var8.isEmpty()) {
            JsonArray var9 = new JsonArray();

            for (String var7 : var8) {
               var9.add(var7);
            }

            var2.add("redirect", var9);
         }
      }

      return var2;
   }

   public static void registerArgumentTypes() {
      УЬ.registerArgumentTypes();
      register("entity", 弟O.class, new Пф());
      register("game_profile", OА.class, new Й_(OА::gameProfile));
      register("block_pos", ам.class, new Й_(ам::blockPos));
      register("column_pos", лД.class, new Й_(лД::columnPos));
      register("vec3", РЖ.class, new Й_(РЖ::vec3));
      register("vec2", 1Ю.class, new Й_(1Ю::vec2));
      register("block_state", щЕ.class, new Й_(щЕ::blockState));
      register("block_predicate", яж.class, new Й_(яж::blockPredicate));
      register("item_stack", 6У.class, new Й_(6У::item));
      register("item_predicate", Г.class, new Й_(Г::itemPredicate));
      register("color", го.class, new Й_(го::color));
      register("component", Яъ.class, new Й_(Яъ::component));
      register("message", 衣Ъ.class, new Й_(衣Ъ::message));
      register("nbt_compound_tag", мЫ.class, new Й_(мЫ::nbt));
      register("nbt_tag", ЫШ.class, new Й_(ЫШ::func_218085_a));
      register("nbt_path", Ль.class, new Й_(Ль::nbtPath));
      register("objective", 3Ю.class, new Й_(3Ю::objective));
      register("objective_criteria", 7м.class, new Й_(7м::objectiveCriteria));
      register("operation", В必.class, new Й_(В必::operation));
      register("particle", хЫ.class, new Й_(хЫ::particle));
      register("angle", ыХ.class, new Й_(ыХ::func_242991_a));
      register("rotation", йк.class, new Й_(йк::rotation));
      register("scoreboard_slot", бэ.class, new Й_(бэ::scoreboardSlot));
      register("score_holder", Ши.class, new чя());
      register("swizzle", тя.class, new Й_(тя::swizzle));
      register("team", ьЪ.class, new Й_(ьЪ::team));
      register("item_slot", й衣.class, new Й_(й衣::slot));
      register("resource_location", ЖВ.class, new Й_(ЖВ::resourceLocation));
      register("mob_effect", иЕ.class, new Й_(иЕ::mobEffect));
      register("function", 必_.class, new Й_(必_::function));
      register("entity_anchor", Су.class, new Й_(Су::entityAnchor));
      register("int_range", ы2.class, new Й_(ьН::intRange));
      register("float_range", _Н.class, new Й_(ьН::func_243493_b));
      register("item_enchantment", щШ.class, new Й_(щШ::enchantment));
      register("entity_summon", 2l.class, new Й_(2l::entitySummon));
      register("dimension", ф衣.class, new Й_(ф衣::getDimension));
      register("time", оА.class, new Й_(оА::func_218091_a));
      register("uuid", Гц.class, new Й_(Гц::func_239194_a_));
      if (Тщ.developmentMode) {
         register("test_argument", еп.class, new Й_(еп::func_229665_a_));
         register("test_class", Ы.class, new Й_(Ы::func_229611_a_));
      }
   }

   private static 3Я get(ArgumentType var0) {
      return (3Я)CLASS_TYPE_MAP.get(var0.getClass());
   }

   public static boolean func_243510_a(ArgumentType var0) {
      return get(var0) != null;
   }

   private static void serialize(JsonObject var0, ArgumentType var1) {
      3Я var2 = get(var1);
      if (var2 == null) {
         LOGGER.error("Could not serialize argument {} ({})!", var1, var1.getClass());
         var0.addProperty("type", "unknown");
      } else {
         var0.addProperty("type", "argument");
         var0.addProperty("parser", var2.id.toString());
         JsonObject var3 = new JsonObject();
         var2.serializer.write(var1, var3);
         if (var3.size() > 0) {
            var0.add("properties", var3);
         }
      }
   }
}
