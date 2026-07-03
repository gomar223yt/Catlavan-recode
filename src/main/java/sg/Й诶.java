package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Й诶 implements МЖ {
   boolean field_227298_k_;
   Set whitelist;
   boolean requiresWater;
   int zSpread;
   boolean isReplaceable;
   я9 stateProvider;
   Codec field_236587_a_;
   int tryCount;
   Set blacklist;
   7Ц blockPlacer;
   int xSpread;
   int ySpread;

   public static void цЬ() {
      field_236587_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  я9.CODEC.fieldOf("state_provider").forGetter(var0x -> var0x.stateProvider),
                  7Ц.CODEC.fieldOf("block_placer").forGetter(var0x -> var0x.blockPlacer),
                  йщ.CODEC.listOf().fieldOf("whitelist").forGetter(var0x -> var0x.whitelist.stream().map(Лм::getDefaultState).collect(Collectors.toList())),
                  йщ.CODEC.listOf().fieldOf("blacklist").forGetter(var0x -> ImmutableList.copyOf(var0x.blacklist)),
                  Codec.INT.fieldOf("tries").orElse(128).forGetter(var0x -> var0x.tryCount),
                  Codec.INT.fieldOf("xspread").orElse(7).forGetter(var0x -> var0x.xSpread),
                  Codec.INT.fieldOf("yspread").orElse(3).forGetter(var0x -> var0x.ySpread),
                  Codec.INT.fieldOf("zspread").orElse(7).forGetter(var0x -> var0x.zSpread),
                  Codec.BOOL.fieldOf("can_replace").orElse(false).forGetter(var0x -> var0x.isReplaceable),
                  Codec.BOOL.fieldOf("project").orElse(true).forGetter(var0x -> var0x.field_227298_k_),
                  Codec.BOOL.fieldOf("need_water").orElse(false).forGetter(var0x -> var0x.requiresWater)
               )
               .apply(var0, Й诶::new)
      );
   }

   private Й诶(я9 var1, 7Ц var2, Set var3, Set var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10, boolean var11) {
      this.stateProvider = var1;
      this.blockPlacer = var2;
      this.whitelist = var3;
      this.blacklist = var4;
      this.tryCount = var5;
      this.xSpread = var6;
      this.ySpread = var7;
      this.zSpread = var8;
      this.isReplaceable = var9;
      this.field_227298_k_ = var10;
      this.requiresWater = var11;
   }

   private Й诶(я9 var1, 7Ц var2, List var3, List var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10, boolean var11) {
      this(var1, var2, var3.stream().map(щя$И::getBlock).collect(Collectors.toSet()), ImmutableSet.copyOf(var4), var5, var6, var7, var8, var9, var10, var11);
   }
}
