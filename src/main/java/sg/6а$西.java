package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import org.apache.commons.lang3.ArrayUtils;
import sg.0м.西;

public class 6а$西 implements Щм {
   до parentId;
   Чз display;
   0м rewards = 0м.EMPTY;
   Map criteria = Maps.newLinkedHashMap();
   String[][] requirements;
   0Ж requirementsStrategy = 0Ж.AND;
   6а parent;

   @Override
   public String toString() {
      return "Task Advancement{parentId="
         + this.parentId
         + ", display="
         + this.display
         + ", rewards="
         + this.rewards
         + ", criteria="
         + this.criteria
         + ", requirements="
         + Arrays.deepToString(this.requirements)
         + "}";
   }

   public static 6а$西 builder() {
      return new 6а$西();
   }

   public 6а$西 withDisplay(Чз var1) {
      this.display = var1;
      return this;
   }

   public 6а$西 withRequirementsStrategy(0Ж var1) {
      this.requirementsStrategy = var1;
      return this;
   }

   public void writeTo(6д var1) {
      if (this.parentId == null) {
         var1.writeBoolean(false);
      } else {
         var1.writeBoolean(true);
         var1.writeResourceLocation(this.parentId);
      }

      if (this.display == null) {
         var1.writeBoolean(false);
      } else {
         var1.writeBoolean(true);
         this.display.write(var1);
      }

      юЖ.serializeToNetwork(this.criteria, var1);
      var1.writeVarInt(this.requirements.length);

      for (String[] var5 : this.requirements) {
         var1.writeVarInt(var5.length);

         for (String var9 : var5) {
            var1.writeString(var9);
         }
      }
   }

   public 6а$西 withParentId(до var1) {
      this.parentId = var1;
      return this;
   }

   public 6а$西 withCriterion(String var1, юЖ var2) {
      if (this.criteria.containsKey(var1)) {
         throw new IllegalArgumentException("Duplicate criterion " + var1);
      } else {
         this.criteria.put(var1, var2);
         return this;
      }
   }

   public boolean resolveParent(Function var1) {
      if (this.parentId == null) {
         return true;
      } else {
         if (this.parent == null) {
            this.parent = (6а)var1.apply(this.parentId);
         }

         return this.parent != null;
      }
   }

   public static 6а$西 readFrom(6д var0) {
      до var1 = var0.readBoolean() ? var0.readResourceLocation() : null;
      Чз var2 = var0.readBoolean() ? Чз.read(var0) : null;
      Map var3 = юЖ.criteriaFromNetwork(var0);
      String[][] var4 = new String[var0.readVarInt()][];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = new String[var0.readVarInt()];

         for (int var6 = 0; var6 < var4[var5].length; var6++) {
            var4[var5][var6] = var0.readString(32767);
         }
      }

      return new 6а$西(var1, var2, 0м.EMPTY, var3, var4);
   }

   private _а$西/* $VF was: 6а$西*/(до var1, Чз var2, 0м var3, Map var4, String[][] var5) {
      this.parentId = var1;
      this.display = var2;
      this.rewards = var3;
      this.criteria = var4;
      this.requirements = var5;
   }

   private _а$西/* $VF was: 6а$西*/() {
   }

   public 6а$西 withDisplay(мЕ var1, щЖ var2, щЖ var3, до var4, юк var5, boolean var6, boolean var7, boolean var8) {
      return this.withDisplay(new Чз(var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public 6а$西 withCriterion(String var1, lЫ var2) {
      return this.withCriterion(var1, new юЖ(var2));
   }

   public 6а$西 withRewards(西 var1) {
      return this.withRewards(var1.build());
   }

   public 6а register(Consumer var1, String var2) {
      6а var3 = this.build(new до(var2));
      var1.accept(var3);
      return var3;
   }

   public 6а$西 withDisplay(Ж弟 var1, щЖ var2, щЖ var3, до var4, юк var5, boolean var6, boolean var7, boolean var8) {
      return this.withDisplay(new Чз(new мЕ(var1.asItem()), var2, var3, var4, var5, var6, var7, var8));
   }

   public 6а$西 withRewards(0м var1) {
      this.rewards = var1;
      return this;
   }

   public static 6а$西 deserialize(JsonObject var0, 5м var1) {
      до var2 = var0.has("parent") ? new до(必Ь.getString(var0, "parent")) : null;
      Чз var3 = var0.has("display") ? Чз.deserialize(必Ь.getJsonObject(var0, "display")) : null;
      0м var4 = var0.has("rewards") ? 0м.deserializeRewards(必Ь.getJsonObject(var0, "rewards")) : 0м.EMPTY;
      Map var5 = юЖ.deserializeAll(必Ь.getJsonObject(var0, "criteria"), var1);
      if (var5.isEmpty()) {
         throw new JsonSyntaxException("Advancement criteria cannot be empty");
      } else {
         JsonArray var6 = 必Ь.getJsonArray(var0, "requirements", new JsonArray());
         String[][] var7 = new String[var6.size()][];

         for (int var8 = 0; var8 < var6.size(); var8++) {
            JsonArray var9 = 必Ь.getJsonArray(var6.get(var8), "requirements[" + var8 + "]");
            var7[var8] = new String[var9.size()];

            for (int var10 = 0; var10 < var9.size(); var10++) {
               var7[var8][var10] = 必Ь.getString(var9.get(var10), "requirements[" + var8 + "][" + var10 + "]");
            }
         }

         if (var7.length == 0) {
            var7 = new String[var5.size()][];
            int var16 = 0;

            for (String var22 : var5.keySet()) {
               var7[var16++] = new String[]{var22};
            }
         }

         for (String[] var11 : var7) {
            if (var11.length == 0 && var5.isEmpty()) {
               throw new JsonSyntaxException("Requirement entry cannot be empty");
            }

            for (String var15 : var11) {
               if (!var5.containsKey(var15)) {
                  throw new JsonSyntaxException("Unknown required criterion '" + var15 + "'");
               }
            }
         }

         for (String var21 : var5.keySet()) {
            boolean var24 = false;

            for (String[] var28 : var7) {
               if (ArrayUtils.contains(var28, var21)) {
                  var24 = true;
                  break;
               }
            }

            if (!var24) {
               throw new JsonSyntaxException(
                  "Criterion '" + var21 + "' isn't a requirement for completion. This isn't supported behaviour, all criteria must be required."
               );
            }
         }

         return new 6а$西(var2, var3, var4, var5, var7);
      }
   }

   public JsonObject serialize() {
      if (this.requirements == null) {
         this.requirements = this.requirementsStrategy.createRequirements(this.criteria.keySet());
      }

      JsonObject var1 = new JsonObject();
      if (this.parent != null) {
         var1.addProperty("parent", this.parent.getId().toString());
      } else if (this.parentId != null) {
         var1.addProperty("parent", this.parentId.toString());
      }

      if (this.display != null) {
         var1.add("display", this.display.serialize());
      }

      var1.add("rewards", this.rewards.serialize());
      JsonObject var2 = new JsonObject();

      for (Entry var4 : this.criteria.entrySet()) {
         var2.add((String)var4.getKey(), ((юЖ)var4.getValue()).serialize());
      }

      var1.add("criteria", var2);
      JsonArray var13 = new JsonArray();

      for (String[] var7 : this.requirements) {
         JsonArray var8 = new JsonArray();

         for (String var12 : var7) {
            var8.add(var12);
         }

         var13.add(var8);
      }

      var1.add("requirements", var13);
      return var1;
   }

   public Map getCriteria() {
      return this.criteria;
   }

   public 6а build(до var1) {
      if (!this.resolveParent(var0 -> null)) {
         throw new IllegalStateException("Tried to build incomplete advancement!");
      } else {
         if (this.requirements == null) {
            this.requirements = this.requirementsStrategy.createRequirements(this.criteria.keySet());
         }

         return new 6а(var1, this.parent, this.display, this.rewards, this.criteria, this.requirements);
      }
   }

   public 6а$西 withParent(6а var1) {
      this.parent = var1;
      return this;
   }
}
