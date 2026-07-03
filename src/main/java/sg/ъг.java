package sg;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public interface ъг extends Supplier {
   ъг CRAFTING_SHAPED;
   ъг CRAFTING_SHAPELESS;
   У0 CRAFTING_SPECIAL_ARMORDYE;
   У0 CRAFTING_SPECIAL_BOOKCLONING;
   У0 CRAFTING_SPECIAL_MAPCLONING;
   У0 CRAFTING_SPECIAL_MAPEXTENDING;
   У0 CRAFTING_SPECIAL_FIREWORK_ROCKET;
   У0 CRAFTING_SPECIAL_FIREWORK_STAR;
   У0 CRAFTING_SPECIAL_FIREWORK_STAR_FADE;
   У0 CRAFTING_SPECIAL_TIPPEDARROW;
   У0 CRAFTING_SPECIAL_BANNERDUPLICATE;
   У0 CRAFTING_SPECIAL_SHIELD;
   У0 CRAFTING_SPECIAL_SHULKERBOXCOLORING;
   У0 CRAFTING_SPECIAL_SUSPICIOUSSTEW;
   У0 CRAFTING_SPECIAL_REPAIRITEM;
   ц弟 SMELTING;
   ц弟 BLASTING;
   ц弟 SMOKING;
   ц弟 CAMPFIRE_COOKING;
   ъг STONECUTTING;
   ъг SMITHING;

   иЙ read(до var1, JsonObject var2);

   static ъг register(String var0, ъг var1) {
      return (ъг)2У.register(2У.RECIPE_SERIALIZER, var0, var1);
   }

   иЙ read(до var1, 6д var2);

   void write(6д var1, иЙ var2);

   static void Жи() {
      CRAFTING_SHAPED = register("crafting_shaped", new сМ());
      CRAFTING_SHAPELESS = register("crafting_shapeless", new 9衣());
      CRAFTING_SPECIAL_ARMORDYE = (У0)register("crafting_special_armordye", new У0(Мl::new));
      CRAFTING_SPECIAL_BOOKCLONING = (У0)register("crafting_special_bookcloning", new У0(38::new));
      CRAFTING_SPECIAL_MAPCLONING = (У0)register("crafting_special_mapcloning", new У0(бя::new));
      CRAFTING_SPECIAL_MAPEXTENDING = (У0)register("crafting_special_mapextending", new У0(Вт::new));
      CRAFTING_SPECIAL_FIREWORK_ROCKET = (У0)register("crafting_special_firework_rocket", new У0(Эы::new));
      CRAFTING_SPECIAL_FIREWORK_STAR = (У0)register("crafting_special_firework_star", new У0(нИ::new));
      CRAFTING_SPECIAL_FIREWORK_STAR_FADE = (У0)register("crafting_special_firework_star_fade", new У0(СO::new));
      CRAFTING_SPECIAL_TIPPEDARROW = (У0)register("crafting_special_tippedarrow", new У0(ъ1::new));
      CRAFTING_SPECIAL_BANNERDUPLICATE = (У0)register("crafting_special_bannerduplicate", new У0(ЭМ::new));
      CRAFTING_SPECIAL_SHIELD = (У0)register("crafting_special_shielddecoration", new У0(зт::new));
      CRAFTING_SPECIAL_SHULKERBOXCOLORING = (У0)register("crafting_special_shulkerboxcoloring", new У0(1Р::new));
      CRAFTING_SPECIAL_SUSPICIOUSSTEW = (У0)register("crafting_special_suspiciousstew", new У0(е衣::new));
      CRAFTING_SPECIAL_REPAIRITEM = (У0)register("crafting_special_repairitem", new У0(Рэ::new));
      SMELTING = (ц弟)register("smelting", new ц弟(Жю::new, 200));
      BLASTING = (ц弟)register("blasting", new ц弟(яъ::new, 100));
      SMOKING = (ц弟)register("smoking", new ц弟(ОЧ::new, 100));
      CAMPFIRE_COOKING = (ц弟)register("campfire_cooking", new ц弟(Щ6::new, 100));
      STONECUTTING = register("stonecutting", new эl(А9::new));
      SMITHING = register("smithing", new ц7());
   }
}
