package sg;

import com.mojang.serialization.Codec;
import java.util.Map;

public interface е6 extends Map {
   е6 ALWAYS_TRUE;
   е6 BLOCK_MATCH;
   е6 BLOCKSTATE_MATCH;
   е6 TAG_MATCH;
   е6 RANDOM_BLOCK_MATCH;
   е6 RANDOM_BLOCKSTATE_MATCH;

   Codec codec();

   static е6 func_237129_a_(String var0, Codec var1) {
      return (е6)2У.register(2У.RULE_TEST, var0, (е6)() -> var1);
   }

   static void lП() {
      ALWAYS_TRUE = func_237129_a_("always_true", 6Щ.field_237043_a_);
      BLOCK_MATCH = func_237129_a_("block_match", 6ж.field_237075_a_);
      BLOCKSTATE_MATCH = func_237129_a_("blockstate_match", Ыl.field_237079_a_);
      TAG_MATCH = func_237129_a_("tag_match", вь.field_237161_a_);
      RANDOM_BLOCK_MATCH = func_237129_a_("random_block_match", 6у.field_237117_a_);
      RANDOM_BLOCKSTATE_MATCH = func_237129_a_("random_blockstate_match", 9Ь.field_237121_a_);
   }
}
