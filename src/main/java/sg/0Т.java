package sg;

import com.mojang.datafixers.DataFixUtils;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class 0Т implements Supplier {
   西Б field_235003_a_;
   И2 field_235004_b_;

   public Stream func_235011_a_(Гд var1, Гь var2) {
      return this.field_235003_a_
         .getChunk(var1.getSectionX(), var1.getSectionZ(), РМ.STRUCTURE_REFERENCES)
         .func_230346_b_(var2)
         .stream()
         .map(var0 -> Гд.from(new ъС(var0), 0))
         .map(var2x -> this.func_235013_a_(var2x, var2, this.field_235003_a_.getChunk(var2x.getSectionX(), var2x.getSectionZ(), РМ.STRUCTURE_STARTS)))
         .filter(var0 -> var0 != null && var0.isValid());
   }

   public boolean func_235005_a_() {
      return this.field_235004_b_.doesGenerateFeatures();
   }

   public _Т/* $VF was: 0Т*/(西Б var1, И2 var2) {
      this.field_235003_a_ = var1;
      this.field_235004_b_ = var2;
   }

   public void func_235012_a_(Гд var1, Гь var2, long var3, эж var5) {
      var5.func_230343_a_(var2, var3);
   }

   public void func_235014_a_(Гд var1, Гь var2, 衣д var3, эж var4) {
      var4.func_230344_a_(var2, var3);
   }

   public 衣д func_235013_a_(Гд var1, Гь var2, эж var3) {
      return var3.func_230342_a_(var2);
   }

   public 0Т func_241464_a_(аА var1) {
      if (var1.getWorld() != this.field_235003_a_) {
         throw new IllegalStateException("Using invalid feature manager (source level: " + var1.getWorld() + ", region: " + var1);
      } else {
         return new 0Т(var1, this.field_235004_b_);
      }
   }

   public 衣д func_235010_a_(цМ var1, boolean var2, Гь var3) {
      return (衣д)DataFixUtils.orElse(
         this.func_235011_a_(Гд.from(var1), var3)
            .filter(var1x -> var1x.getBoundingBox().isVecInside(var1))
            .filter(var2x -> !var2 || var2x.getComponents().stream().anyMatch(var1xx -> var1xx.getBoundingBox().isVecInside(var1)))
            .findFirst(),
         衣д.DUMMY
      );
   }
}
