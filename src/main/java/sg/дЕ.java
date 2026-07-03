package sg;

import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;

public class дЕ extends ДД {
   TypeReference reference;

   private Dynamic func_233116_c_(Dynamic var1) {
      return func_233062_b_(var1, "target_uuid", "Target").orElse(var1);
   }

   public дЕ(Schema var1) {
      super(var1, 7з.BLOCK_ENTITY);
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped("BlockEntityUUIDFix", this.getInputSchema().getType(this.reference), var1 -> {
         var1 = this.func_233053_a_(var1, "minecraft:conduit", this::func_233116_c_);
         return this.func_233053_a_(var1, "minecraft:skull", this::func_233115_b_);
      });
   }

   private Dynamic func_233115_b_(Dynamic var1) {
      return var1.get("Owner")
         .get()
         .map(var0 -> func_233058_a_(var0, "Id", "Id").orElse(var0))
         .map(var1x -> var1.remove("Owner").set("SkullOwner", var1x))
         .result()
         .orElse(var1);
   }
}
