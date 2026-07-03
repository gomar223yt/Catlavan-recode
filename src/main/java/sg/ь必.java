package sg;

import it.unimi.dsi.fastutil.objects.Object2IntFunction;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class ь必 implements Function, it.unimi.dsi.fastutil.Function, ToIntFunction, Object2IntFunction {
   double baseValue;
   Collection modifiers;
   Фч field_240833_b_;

   public double getBaseValue() {
      return this.baseValue;
   }

   public Collection getModifiers() {
      return this.modifiers;
   }

   public ь必(Iд var1, Фч var2, double var3, Collection var5) {
      this.field_240833_b_ = var2;
      this.baseValue = var3;
      this.modifiers = var5;
   }

   public Фч func_240834_a_() {
      return this.field_240833_b_;
   }
}
