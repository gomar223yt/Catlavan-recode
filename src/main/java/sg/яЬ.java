package sg;

import com.google.common.collect.Sets;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import java.util.Set;
import org.apache.logging.log4j.Logger;

public class яЬ extends ДД {
   Set field_233204_c_;
   Set field_233205_d_;
   Set field_233206_e_;
   Set field_233207_f_;
   Set field_233208_g_;
   Set field_233209_h_;
   Logger LOGGER;
   TypeReference reference;

   public яЬ(Schema var1) {
      super(var1, 7з.ENTITY);
   }

   private static Dynamic func_233223_i_(Dynamic var0) {
      var0 = func_233062_b_(var0, "Owner", "Owner").orElse(var0);
      return func_233062_b_(var0, "Thrower", "Thrower").orElse(var0);
   }

   private static Dynamic func_233225_k_(Dynamic var0) {
      return func_233058_a_(var0, "HurtBy", "HurtBy").orElse(var0);
   }

   private static Dynamic func_233226_l_(Dynamic var0) {
      Dynamic var1 = func_233227_m_(var0);
      return func_233058_a_(var1, "OwnerUUID", "Owner").orElse(var1);
   }

   public static Dynamic func_233212_b_(Dynamic var0) {
      return var0.update(
         "Attributes",
         var1 -> var0.createList(
               var1.asStream()
                  .map(
                     var0xx -> var0xx.update(
                           "Modifiers",
                           var1x -> var0xx.createList(var1x.asStream().map(var0xxxx -> (Dynamic)func_233064_c_(var0xxxx, "UUID", "UUID").orElse(var0xxxx)))
                        )
                  )
            )
      );
   }

   private static Dynamic func_233228_n_(Dynamic var0) {
      return func_233212_b_(var0).update("Leash", var0x -> func_233064_c_(var0x, "UUID", "UUID").orElse(var0x));
   }

   private static Dynamic func_233227_m_(Dynamic var0) {
      Dynamic var1 = func_233228_n_(var0);
      return func_233064_c_(var1, "LoveCause", "LoveCause").orElse(var1);
   }

   public static Dynamic func_233214_c_(Dynamic var0) {
      return func_233064_c_(var0, "UUID", "UUID").orElse(var0);
   }

   private static Dynamic func_233229_o_(Dynamic var0) {
      return (Dynamic)DataFixUtils.orElse(var0.get("OwnerUUID").result().map(var1 -> var0.remove("OwnerUUID").set("Owner", var1)), var0);
   }

   private static Dynamic func_233216_d_(Dynamic var0) {
      return var0.update(
         "Brain",
         var0x -> var0x.update("memories", var0xx -> var0xx.update("minecraft:angry_at", var0xxx -> func_233058_a_(var0xxx, "value", "value").orElseGet(() -> {
                     LOGGER.warn("angry_at has no value.");
                     return var0xxx;
                  })))
      );
   }

   private static Dynamic func_233221_g_(Dynamic var0) {
      return func_233064_c_(var0, "OwnerUUID", "Owner").orElse(var0);
   }

   private static Dynamic func_233224_j_(Dynamic var0) {
      Optional var1 = var0.get("TrustedUUIDs").result().map(var1x -> var0.createList(var1x.asStream().map(var0xx -> func_233054_a_(var0xx).orElseGet(() -> {
               LOGGER.warn("Trusted contained invalid data.");
               return (Dynamic)var0xx;
            }))));
      return (Dynamic)DataFixUtils.orElse(var1.map(var1x -> var0.remove("TrustedUUIDs").set("Trusted", var1x)), var0);
   }

   public static void ч西() {
      field_233204_c_ = Sets.newHashSet();
      field_233205_d_ = Sets.newHashSet();
      field_233206_e_ = Sets.newHashSet();
      field_233207_f_ = Sets.newHashSet();
      field_233208_g_ = Sets.newHashSet();
      field_233209_h_ = Sets.newHashSet();
      field_233204_c_.add("minecraft:donkey");
      field_233204_c_.add("minecraft:horse");
      field_233204_c_.add("minecraft:llama");
      field_233204_c_.add("minecraft:mule");
      field_233204_c_.add("minecraft:skeleton_horse");
      field_233204_c_.add("minecraft:trader_llama");
      field_233204_c_.add("minecraft:zombie_horse");
      field_233205_d_.add("minecraft:cat");
      field_233205_d_.add("minecraft:parrot");
      field_233205_d_.add("minecraft:wolf");
      field_233206_e_.add("minecraft:bee");
      field_233206_e_.add("minecraft:chicken");
      field_233206_e_.add("minecraft:cow");
      field_233206_e_.add("minecraft:fox");
      field_233206_e_.add("minecraft:mooshroom");
      field_233206_e_.add("minecraft:ocelot");
      field_233206_e_.add("minecraft:panda");
      field_233206_e_.add("minecraft:pig");
      field_233206_e_.add("minecraft:polar_bear");
      field_233206_e_.add("minecraft:rabbit");
      field_233206_e_.add("minecraft:sheep");
      field_233206_e_.add("minecraft:turtle");
      field_233206_e_.add("minecraft:hoglin");
      field_233207_f_.add("minecraft:bat");
      field_233207_f_.add("minecraft:blaze");
      field_233207_f_.add("minecraft:cave_spider");
      field_233207_f_.add("minecraft:cod");
      field_233207_f_.add("minecraft:creeper");
      field_233207_f_.add("minecraft:dolphin");
      field_233207_f_.add("minecraft:drowned");
      field_233207_f_.add("minecraft:elder_guardian");
      field_233207_f_.add("minecraft:ender_dragon");
      field_233207_f_.add("minecraft:enderman");
      field_233207_f_.add("minecraft:endermite");
      field_233207_f_.add("minecraft:evoker");
      field_233207_f_.add("minecraft:ghast");
      field_233207_f_.add("minecraft:giant");
      field_233207_f_.add("minecraft:guardian");
      field_233207_f_.add("minecraft:husk");
      field_233207_f_.add("minecraft:illusioner");
      field_233207_f_.add("minecraft:magma_cube");
      field_233207_f_.add("minecraft:pufferfish");
      field_233207_f_.add("minecraft:zombified_piglin");
      field_233207_f_.add("minecraft:salmon");
      field_233207_f_.add("minecraft:shulker");
      field_233207_f_.add("minecraft:silverfish");
      field_233207_f_.add("minecraft:skeleton");
      field_233207_f_.add("minecraft:slime");
      field_233207_f_.add("minecraft:snow_golem");
      field_233207_f_.add("minecraft:spider");
      field_233207_f_.add("minecraft:squid");
      field_233207_f_.add("minecraft:stray");
      field_233207_f_.add("minecraft:tropical_fish");
      field_233207_f_.add("minecraft:vex");
      field_233207_f_.add("minecraft:villager");
      field_233207_f_.add("minecraft:iron_golem");
      field_233207_f_.add("minecraft:vindicator");
      field_233207_f_.add("minecraft:pillager");
      field_233207_f_.add("minecraft:wandering_trader");
      field_233207_f_.add("minecraft:witch");
      field_233207_f_.add("minecraft:wither");
      field_233207_f_.add("minecraft:wither_skeleton");
      field_233207_f_.add("minecraft:zombie");
      field_233207_f_.add("minecraft:zombie_villager");
      field_233207_f_.add("minecraft:phantom");
      field_233207_f_.add("minecraft:ravager");
      field_233207_f_.add("minecraft:piglin");
      field_233208_g_.add("minecraft:armor_stand");
      field_233209_h_.add("minecraft:arrow");
      field_233209_h_.add("minecraft:dragon_fireball");
      field_233209_h_.add("minecraft:firework_rocket");
      field_233209_h_.add("minecraft:fireball");
      field_233209_h_.add("minecraft:llama_spit");
      field_233209_h_.add("minecraft:small_fireball");
      field_233209_h_.add("minecraft:snowball");
      field_233209_h_.add("minecraft:spectral_arrow");
      field_233209_h_.add("minecraft:egg");
      field_233209_h_.add("minecraft:ender_pearl");
      field_233209_h_.add("minecraft:experience_bottle");
      field_233209_h_.add("minecraft:potion");
      field_233209_h_.add("minecraft:trident");
      field_233209_h_.add("minecraft:wither_skull");
   }

   private static Dynamic func_233218_e_(Dynamic var0) {
      return func_233064_c_(var0, "OwnerUUID", "Owner").orElse(var0);
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped("EntityUUIDFixes", this.getInputSchema().getType(this.reference), var1 -> {
         var1 = var1.update(DSL.remainderFinder(), яЬ::func_233214_c_);

         for (String var3 : field_233204_c_) {
            var1 = this.func_233053_a_(var1, var3, яЬ::func_233226_l_);
         }

         for (String var18 : field_233205_d_) {
            var1 = this.func_233053_a_(var1, var18, яЬ::func_233226_l_);
         }

         for (String var19 : field_233206_e_) {
            var1 = this.func_233053_a_(var1, var19, яЬ::func_233227_m_);
         }

         for (String var20 : field_233207_f_) {
            var1 = this.func_233053_a_(var1, var20, яЬ::func_233228_n_);
         }

         for (String var21 : field_233208_g_) {
            var1 = this.func_233053_a_(var1, var21, яЬ::func_233212_b_);
         }

         for (String var22 : field_233209_h_) {
            var1 = this.func_233053_a_(var1, var22, яЬ::func_233229_o_);
         }

         var1 = this.func_233053_a_(var1, "minecraft:bee", яЬ::func_233225_k_);
         var1 = this.func_233053_a_(var1, "minecraft:zombified_piglin", яЬ::func_233225_k_);
         var1 = this.func_233053_a_(var1, "minecraft:fox", яЬ::func_233224_j_);
         var1 = this.func_233053_a_(var1, "minecraft:item", яЬ::func_233223_i_);
         var1 = this.func_233053_a_(var1, "minecraft:shulker_bullet", яЬ::func_233222_h_);
         var1 = this.func_233053_a_(var1, "minecraft:area_effect_cloud", яЬ::func_233221_g_);
         var1 = this.func_233053_a_(var1, "minecraft:zombie_villager", яЬ::func_233220_f_);
         var1 = this.func_233053_a_(var1, "minecraft:evoker_fangs", яЬ::func_233218_e_);
         return this.func_233053_a_(var1, "minecraft:piglin", яЬ::func_233216_d_);
      });
   }

   private static Dynamic func_233220_f_(Dynamic var0) {
      return func_233064_c_(var0, "ConversionPlayer", "ConversionPlayer").orElse(var0);
   }

   private static Dynamic func_233222_h_(Dynamic var0) {
      var0 = func_233062_b_(var0, "Owner", "Owner").orElse(var0);
      return func_233062_b_(var0, "Target", "Target").orElse(var0);
   }
}
