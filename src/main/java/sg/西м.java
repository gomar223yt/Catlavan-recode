package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import java.util.Arrays;
import java.util.function.Function;

public class 西м extends DataFix {
   private Dynamic func_233188_b_(Dynamic var1) {
      OptionalDynamic var2 = var1.get("Owner");
      long var3 = var2.get("OwnerUUIDMost").asLong(0L);
      long var5 = var2.get("OwnerUUIDLeast").asLong(0L);
      return this.func_233186_a_(var1, var3, var5).remove("Owner");
   }

   private Typed func_233184_a_(Typed var1, String var2, Function var3) {
      Type var4 = this.getInputSchema().getChoiceType(7з.ENTITY, var2);
      Type var5 = this.getOutputSchema().getChoiceType(7з.ENTITY, var2);
      return var1.updateTyped(DSL.namedChoice(var2, var4), var5, var1x -> var1x.update(DSL.remainderFinder(), var3));
   }

   private Dynamic func_233189_c_(Dynamic var1) {
      OptionalDynamic var2 = var1.get("Potion");
      return var1.set("Item", var2.orElseEmptyMap()).remove("Potion");
   }

   private Dynamic func_233185_a_(Dynamic var1) {
      long var2 = var1.get("OwnerUUIDMost").asLong(0L);
      long var4 = var1.get("OwnerUUIDLeast").asLong(0L);
      return this.func_233186_a_(var1, var2, var4).remove("OwnerUUIDMost").remove("OwnerUUIDLeast");
   }

   private Typed func_233183_a_(Typed var1) {
      var1 = this.func_233184_a_(var1, "minecraft:egg", this::func_233190_d_);
      var1 = this.func_233184_a_(var1, "minecraft:ender_pearl", this::func_233190_d_);
      var1 = this.func_233184_a_(var1, "minecraft:experience_bottle", this::func_233190_d_);
      var1 = this.func_233184_a_(var1, "minecraft:snowball", this::func_233190_d_);
      var1 = this.func_233184_a_(var1, "minecraft:potion", this::func_233190_d_);
      var1 = this.func_233184_a_(var1, "minecraft:potion", this::func_233189_c_);
      var1 = this.func_233184_a_(var1, "minecraft:llama_spit", this::func_233188_b_);
      var1 = this.func_233184_a_(var1, "minecraft:arrow", this::func_233185_a_);
      var1 = this.func_233184_a_(var1, "minecraft:spectral_arrow", this::func_233185_a_);
      return this.func_233184_a_(var1, "minecraft:trident", this::func_233185_a_);
   }

   private static int[] func_233182_a_(long var0, long var2) {
      return new int[]{(int)(var0 >> 32), (int)var0, (int)(var2 >> 32), (int)var2};
   }

   public 西м(Schema var1) {
      super(var1, false);
   }

   private Dynamic func_233186_a_(Dynamic var1, long var2, long var4) {
      String var6 = "OwnerUUID";
      return var2 != 0L && var4 != 0L ? var1.set("OwnerUUID", var1.createIntList(Arrays.stream(func_233182_a_(var2, var4)))) : var1;
   }

   protected TypeRewriteRule makeRule() {
      Schema var1 = this.getInputSchema();
      return this.fixTypeEverywhereTyped("EntityProjectileOwner", var1.getType(7з.ENTITY), this::func_233183_a_);
   }

   private Dynamic func_233190_d_(Dynamic var1) {
      String var2 = "owner";
      OptionalDynamic var3 = var1.get("owner");
      long var4 = var3.get("M").asLong(0L);
      long var6 = var3.get("L").asLong(0L);
      return this.func_233186_a_(var1, var4, var6).remove("owner");
   }
}
