package sg;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public interface ИФ extends Supplier {
   ИФ BLOCK_IGNORE;
   ИФ BLOCK_ROT;
   ИФ GRAVITY;
   ИФ JIGSAW_REPLACEMENT;
   ИФ RULE;
   ИФ NOP;
   ИФ field_237135_g_;
   ИФ field_237136_h_;
   ИФ field_241534_i_;
   Codec field_237137_i_;
   Codec field_242920_k;
   Codec field_242921_l;
   Codec field_242922_m;

   static void Ыl() {
      BLOCK_IGNORE = func_237139_a_("block_ignore", яр.field_237073_a_);
      BLOCK_ROT = func_237139_a_("block_rot", ФБ.field_237077_a_);
      GRAVITY = func_237139_a_("gravity", д2.field_237081_a_);
      JIGSAW_REPLACEMENT = func_237139_a_("jigsaw_replacement", цт.field_237085_a_);
      RULE = func_237139_a_("rule", лк.field_237125_a_);
      NOP = func_237139_a_("nop", чИ.field_237097_a_);
      field_237135_g_ = func_237139_a_("block_age", 西д.field_237062_a_);
      field_237136_h_ = func_237139_a_("blackstone_replace", Со.field_237057_a_);
      field_241534_i_ = func_237139_a_("lava_submerged_block", цп.field_241531_a_);
      field_237137_i_ = 2У.STRUCTURE_PROCESSOR.dispatch("processor_type", сБ::getType, ИФ::codec);
      field_242920_k = field_237137_i_.listOf().xmap(ао::new, ао::func_242919_a);
      field_242921_l = Codec.either(field_242920_k.fieldOf("processors").codec(), field_242920_k)
         .xmap(var0 -> (ао)var0.map(var0x -> var0x, var0x -> var0x), Either::left);
      field_242922_m = Ял.create(2У.STRUCTURE_PROCESSOR_LIST_KEY, field_242921_l);
   }

   static ИФ func_237139_a_(String var0, Codec var1) {
      return (ИФ)2У.register(2У.STRUCTURE_PROCESSOR, var0, (ИФ)() -> var1);
   }

   Codec codec();
}
