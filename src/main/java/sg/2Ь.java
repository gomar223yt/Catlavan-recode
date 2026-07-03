package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Set;

public class 2Ь implements МЖ {
   Set acceptedBlocks;
   int rockAmount;
   Сй state;
   boolean needsBlockBelow;
   int holeAmount;
   Codec field_236649_a_;

   public _Ь/* $VF was: 2Ь*/(Сй var1, boolean var2, int var3, int var4, Set var5) {
      this.state = var1;
      this.needsBlockBelow = var2;
      this.rockAmount = var3;
      this.holeAmount = var4;
      this.acceptedBlocks = var5;
   }

   public static void _К/* $VF was: 0К*/() {
      field_236649_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Сй.field_237213_a_.fieldOf("state").forGetter(var0x -> var0x.state),
                  Codec.BOOL.fieldOf("requires_block_below").orElse(true).forGetter(var0x -> var0x.needsBlockBelow),
                  Codec.INT.fieldOf("rock_count").orElse(4).forGetter(var0x -> var0x.rockAmount),
                  Codec.INT.fieldOf("hole_count").orElse(1).forGetter(var0x -> var0x.holeAmount),
                  2У.BLOCK.listOf().fieldOf("valid_blocks").xmap(ImmutableSet::copyOf, ImmutableList::copyOf).forGetter(var0x -> var0x.acceptedBlocks)
               )
               .apply(var0, 2Ь::new)
      );
   }
}
