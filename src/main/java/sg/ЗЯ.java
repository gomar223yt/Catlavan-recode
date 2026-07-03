package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Map;

public class ЗЯ extends DataFix {
   Map field_233070_a_;

   private static Typed func_233076_b_(Typed var0) {
      return var0.update(
         DSL.remainderFinder(),
         var0x -> var0x.update(
               "Attributes",
               var0xx -> (Dynamic)DataFixUtils.orElse(
                     var0xx.asStreamOpt().result().map(var0xxx -> var0xxx.map(var0xxxx -> var0xxxx.update("Name", ЗЯ::func_233073_a_))).map(var0xx::createList),
                     var0xx
                  )
            )
      );
   }

   public ЗЯ(Schema var1) {
      super(var1, false);
   }

   private static Dynamic func_233073_a_(Dynamic var0) {
      return (Dynamic)DataFixUtils.orElse(
         var0.asString().result().map(var0x -> (String)field_233070_a_.getOrDefault(var0x, var0x)).map(var0::createString), var0
      );
   }

   public static void 西С() {
      field_233070_a_ = ImmutableMap.builder()
         .put("generic.maxHealth", "generic.max_health")
         .put("Max Health", "generic.max_health")
         .put("zombie.spawnReinforcements", "zombie.spawn_reinforcements")
         .put("Spawn Reinforcements Chance", "zombie.spawn_reinforcements")
         .put("horse.jumpStrength", "horse.jump_strength")
         .put("Jump Strength", "horse.jump_strength")
         .put("generic.followRange", "generic.follow_range")
         .put("Follow Range", "generic.follow_range")
         .put("generic.knockbackResistance", "generic.knockback_resistance")
         .put("Knockback Resistance", "generic.knockback_resistance")
         .put("generic.movementSpeed", "generic.movement_speed")
         .put("Movement Speed", "generic.movement_speed")
         .put("generic.flyingSpeed", "generic.flying_speed")
         .put("Flying Speed", "generic.flying_speed")
         .put("generic.attackDamage", "generic.attack_damage")
         .put("generic.attackKnockback", "generic.attack_knockback")
         .put("generic.attackSpeed", "generic.attack_speed")
         .put("generic.armorToughness", "generic.armor_toughness")
         .build();
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.ITEM_STACK);
      OpticFinder var2 = var1.findField("tag");
      return TypeRewriteRule.seq(
         this.fixTypeEverywhereTyped("Rename ItemStack Attributes", var1, var1x -> var1x.updateTyped(var2, ЗЯ::func_233072_a_)),
         new TypeRewriteRule[]{
            this.fixTypeEverywhereTyped("Rename Entity Attributes", this.getInputSchema().getType(7з.ENTITY), ЗЯ::func_233076_b_),
            this.fixTypeEverywhereTyped("Rename Player Attributes", this.getInputSchema().getType(7з.PLAYER), ЗЯ::func_233076_b_)
         }
      );
   }

   private static Typed func_233072_a_(Typed var0) {
      return var0.update(
         DSL.remainderFinder(),
         var0x -> var0x.update(
               "AttributeModifiers",
               var0xx -> (Dynamic)DataFixUtils.orElse(
                     var0xx.asStreamOpt()
                        .result()
                        .map(var0xxx -> var0xxx.map(var0xxxx -> var0xxxx.update("AttributeName", ЗЯ::func_233073_a_)))
                        .map(var0xx::createList),
                     var0xx
                  )
            )
      );
   }
}
