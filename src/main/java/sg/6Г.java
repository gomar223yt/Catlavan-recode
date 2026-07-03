package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class 6Г implements МЖ {
   Codec CODEC;
   int field_236680_i_;
   я9 leavesProvider;
   必Ч$西 field_236682_l_;
   йэ field_236679_h_;
   boolean forcePlacement;
   я9 trunkProvider;
   З5 field_236677_f_;
   Ol field_236678_g_;
   boolean field_236681_j_;
   List decorators;

   public static void У3() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  я9.CODEC.fieldOf("trunk_provider").forGetter(var0x -> var0x.trunkProvider),
                  я9.CODEC.fieldOf("leaves_provider").forGetter(var0x -> var0x.leavesProvider),
                  З5.field_236749_d_.fieldOf("foliage_placer").forGetter(var0x -> var0x.field_236677_f_),
                  Ol.field_236905_c_.fieldOf("trunk_placer").forGetter(var0x -> var0x.field_236678_g_),
                  йэ.field_236704_a_.fieldOf("minimum_size").forGetter(var0x -> var0x.field_236679_h_),
                  гЭ.field_236874_c_.listOf().fieldOf("decorators").forGetter(var0x -> var0x.decorators),
                  Codec.INT.fieldOf("max_water_depth").orElse(0).forGetter(var0x -> var0x.field_236680_i_),
                  Codec.BOOL.fieldOf("ignore_vines").orElse(false).forGetter(var0x -> var0x.field_236681_j_),
                  必Ч$西.field_236078_g_.fieldOf("heightmap").forGetter(var0x -> var0x.field_236682_l_)
               )
               .apply(var0, 6Г::new)
      );
   }

   public void forcePlacement() {
      this.forcePlacement = true;
   }

   public 6Г func_236685_a_(List var1) {
      return new 6Г(
         this.trunkProvider,
         this.leavesProvider,
         this.field_236677_f_,
         this.field_236678_g_,
         this.field_236679_h_,
         var1,
         this.field_236680_i_,
         this.field_236681_j_,
         this.field_236682_l_
      );
   }

   protected _Г/* $VF was: 6Г*/(я9 var1, я9 var2, З5 var3, Ol var4, йэ var5, List var6, int var7, boolean var8, 必Ч$西 var9) {
      this.trunkProvider = var1;
      this.leavesProvider = var2;
      this.decorators = var6;
      this.field_236677_f_ = var3;
      this.field_236679_h_ = var5;
      this.field_236678_g_ = var4;
      this.field_236680_i_ = var7;
      this.field_236681_j_ = var8;
      this.field_236682_l_ = var9;
   }
}
