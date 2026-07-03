package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrays;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 8Й implements Supplier {
   int maxSize = Integer.MIN_VALUE;
   List jigsawPieces;
   Logger field_236853_d_;
   List rawTemplates;
   до fallback;
   до name;
   Codec field_236852_a_;
   Codec field_244392_b_;

   public int getMaxSize(ЗД var1) {
      if (this.maxSize == Integer.MIN_VALUE) {
         this.maxSize = this.jigsawPieces.stream().mapToInt(var1x -> var1x.getBoundingBox(var1, цМ.ZERO, Х9.NONE).getYSize()).max().orElse(0);
      }

      return this.maxSize;
   }

   public int getNumberOfPieces() {
      return this.jigsawPieces.size();
   }

   public до getFallback() {
      return this.fallback;
   }

   public List getShuffledPieces(Random var1) {
      return ImmutableList.copyOf((уО[])ObjectArrays.shuffle((уО[])this.jigsawPieces.toArray(new уО[0]), var1));
   }

   public _Й/* $VF was: 8Й*/(до var1, до var2, List var3) {
      this.name = var1;
      this.rawTemplates = var3;
      this.jigsawPieces = Lists.newArrayList();

      for (Pair var5 : var3) {
         уО var6 = (уО)var5.getFirst();

         for (int var7 = 0; var7 < var5.getSecond(); var7++) {
            this.jigsawPieces.add(var6);
         }
      }

      this.fallback = var2;
   }

   public до getName() {
      return this.name;
   }

   public _Й/* $VF was: 8Й*/(до var1, до var2, List var3, _诶 var4) {
      this.name = var1;
      this.rawTemplates = Lists.newArrayList();
      this.jigsawPieces = Lists.newArrayList();

      for (Pair var6 : var3) {
         уО var7 = (уО)((Function)var6.getFirst()).apply(var4);
         this.rawTemplates.add(Pair.of(var7, (Integer)var6.getSecond()));

         for (int var8 = 0; var8 < var6.getSecond(); var8++) {
            this.jigsawPieces.add(var7);
         }
      }

      this.fallback = var2;
   }

   public уО getRandomPiece(Random var1) {
      return (уО)this.jigsawPieces.get(var1.nextInt(this.jigsawPieces.size()));
   }

   public static void нТ() {
      field_236853_d_ = LogManager.getLogger();
      field_236852_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  до.CODEC.fieldOf("name").forGetter(8Й::getName),
                  до.CODEC.fieldOf("fallback").forGetter(8Й::getFallback),
                  Codec.mapPair(уО.field_236847_e_.fieldOf("element"), Codec.INT.fieldOf("weight"))
                     .codec()
                     .listOf()
                     .promotePartial(诶У.func_240982_a_("Pool element: ", field_236853_d_::error))
                     .fieldOf("elements")
                     .forGetter(var0x -> var0x.rawTemplates)
               )
               .apply(var0, 8Й::new)
      );
      field_244392_b_ = Ял.create(2У.JIGSAW_POOL_KEY, field_236852_a_);
   }
}
