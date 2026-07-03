package sg;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Эю implements Supplier {
   9у rule;
   Function valueCreator;
   Supplier argTypeSupplier;
   BiConsumer changeListener;

   public void visitRule(Iю var1, хм var2) {
      this.rule.call(var1, var2, this);
   }

   public яЫ createValue() {
      return (яЫ)this.valueCreator.apply(this);
   }

   private Эю(Supplier var1, Function var2, BiConsumer var3, 9у var4) {
      this.argTypeSupplier = var1;
      this.valueCreator = var2;
      this.changeListener = var3;
      this.rule = var4;
   }

   public RequiredArgumentBuilder createArgument(String var1) {
      return Ез.argument(var1, (ArgumentType)this.argTypeSupplier.get());
   }
}
