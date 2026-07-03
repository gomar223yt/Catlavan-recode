package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.Arrays;

public class 0м implements Щм {
   int experience;
   до[] loot;
   до[] recipes;
   тЖ$西 function;
   0м EMPTY;

   public static 0м deserializeRewards(JsonObject var0) {
      int var1 = 必Ь.getInt(var0, "experience", 0);
      JsonArray var2 = 必Ь.getJsonArray(var0, "loot", new JsonArray());
      до[] var3 = new до[var2.size()];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = new до(必Ь.getString(var2.get(var4), "loot[" + var4 + "]"));
      }

      JsonArray var7 = 必Ь.getJsonArray(var0, "recipes", new JsonArray());
      до[] var5 = new до[var7.size()];

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = new до(必Ь.getString(var7.get(var6), "recipes[" + var6 + "]"));
      }

      тЖ$西 var8;
      if (var0.has("function")) {
         var8 = new тЖ$西(new до(必Ь.getString(var0, "function")));
      } else {
         var8 = тЖ$西.EMPTY;
      }

      return new 0м(var1, var3, var5, var8);
   }

   public _м/* $VF was: 0м*/(int var1, до[] var2, до[] var3, тЖ$西 var4) {
      this.experience = var1;
      this.loot = var2;
      this.recipes = var3;
      this.function = var4;
   }

   @Override
   public String toString() {
      return "AdvancementRewards{experience="
         + this.experience
         + ", loot="
         + Arrays.toString(this.loot)
         + ", recipes="
         + Arrays.toString(this.recipes)
         + ", function="
         + this.function
         + "}";
   }

   public static void Ыз() {
      EMPTY = new 0м(0, new до[0], new до[0], тЖ$西.EMPTY);
   }

   public void apply(ГЕ var1) {
      var1.giveExperiencePoints(this.experience);
      9O var2 = new 9O$ж(var1.getServerWorld())
         .withParameter(西т.THIS_ENTITY, var1)
         .withParameter(西т.field_237457_g_, var1.getPositionVec())
         .withRandom(var1.getRNG())
         .build(0у.ADVANCEMENT);
      boolean var3 = false;

      for (до var7 : this.loot) {
         for (мЕ var9 : var1.server.getLootTableManager().getLootTableFromLocation(var7).generate(var2)) {
            if (var1.addItemStackToInventory(var9)) {
               var1.world
                  .playSound(
                     (М3)null,
                     var1.getPosX(),
                     var1.getPosY(),
                     var1.getPosZ(),
                     фы.ENTITY_ITEM_PICKUP,
                     А衣.PLAYERS,
                     0.2F,
                     ((var1.getRNG().nextFloat() - var1.getRNG().nextFloat()) * 0.7F + 1.0F) * 2.0F
                  );
               var3 = true;
            } else {
               нр var10 = var1.dropItem(var9, false);
               if (var10 != null) {
                  var10.setNoPickupDelay();
                  var10.setOwnerId(var1.getUniqueID());
               }
            }
         }
      }

      if (var3) {
         var1.container.detectAndSendChanges();
      }

      if (this.recipes.length > 0) {
         var1.unlockRecipes(this.recipes);
      }

      ОЮ var11 = var1.server;
      this.function
         .func_218039_a(var11.getFunctionManager())
         .ifPresent(var2x -> var11.getFunctionManager().execute(var2x, var1.getCommandSource().withFeedbackDisabled().withPermissionLevel(2)));
   }

   public JsonElement serialize() {
      if (this == EMPTY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (this.experience != 0) {
            var1.addProperty("experience", this.experience);
         }

         if (this.loot.length > 0) {
            JsonArray var2 = new JsonArray();

            for (до var6 : this.loot) {
               var2.add(var6.toString());
            }

            var1.add("loot", var2);
         }

         if (this.recipes.length > 0) {
            JsonArray var7 = new JsonArray();

            for (до var11 : this.recipes) {
               var7.add(var11.toString());
            }

            var1.add("recipes", var7);
         }

         if (this.function.getId() != null) {
            var1.addProperty("function", this.function.getId().toString());
         }

         return var1;
      }
   }
}
