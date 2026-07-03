package sg;

import com.google.common.base.MoreObjects;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Collection;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

public abstract class ЩФ implements Function {
   Codec field_241488_e_;
   Class field_235913_a_;
   String field_235914_b_;
   Codec field_235916_d_ = Codec.STRING
      .comapFlatMap(
         var1x -> this.parseValue(var1x)
               .<DataResult>map(DataResult::success)
               .orElseGet(() -> DataResult.error("Unable to read property: " + this + " with value: " + var1x)),
         this::getName
      );
   Integer field_235915_c_;

   public Codec func_241492_e_() {
      return this.field_241488_e_;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ЩФ)) {
         return false;
      } else {
         ЩФ var2 = (ЩФ)var1;
         return this.field_235913_a_.equals(var2.field_235913_a_) && this.field_235914_b_.equals(var2.field_235914_b_);
      }
   }

   public abstract String getName(Comparable var1);

   public ЩФ$西 func_241489_a_(必Э var1) {
      return new ЩФ$西(this, var1.get(this));
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this)
         .add("name", this.field_235914_b_)
         .add("clazz", this.field_235913_a_)
         .add("values", this.getAllowedValues())
         .toString();
   }

   protected ЩФ(String var1, Class var2) {
      this.field_241488_e_ = this.field_235916_d_.xmap(this::func_241490_b_, ЩФ$西::func_241493_b_);
      this.field_235913_a_ = var2;
      this.field_235914_b_ = var1;
   }

   public abstract Collection getAllowedValues();

   public int computeHashCode() {
      return 31 * this.field_235913_a_.hashCode() + this.field_235914_b_.hashCode();
   }

   @Override
   public final int hashCode() {
      if (this.field_235915_c_ == null) {
         this.field_235915_c_ = this.computeHashCode();
      }

      return this.field_235915_c_;
   }

   public Stream func_241491_c_() {
      return this.getAllowedValues().stream().map(this::func_241490_b_);
   }

   public String getName() {
      return this.field_235914_b_;
   }

   public ЩФ$西 func_241490_b_(Comparable var1) {
      return new ЩФ$西(this, var1);
   }

   public abstract Optional parseValue(String var1);

   public Class getValueClass() {
      return this.field_235913_a_;
   }
}
