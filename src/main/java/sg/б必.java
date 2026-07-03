package sg;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.Sets.SetView;
import java.util.Set;
import java.util.function.Consumer;

public class б必 implements Consumer {
   Set required;
   Set all;

   private б必(Set var1, Set var2) {
      this.required = ImmutableSet.copyOf(var1);
      this.all = ImmutableSet.copyOf(Sets.union(var1, var2));
   }

   public Set getRequiredParameters() {
      return this.required;
   }

   public Set getAllParameters() {
      return this.all;
   }

   @Override
   public String toString() {
      return "[" + Joiner.on(", ").join(this.all.stream().map(var1 -> (this.required.contains(var1) ? "!" : "") + var1.getId()).iterator()) + "]";
   }

   public void func_227556_a_(ъЫ var1, щй var2) {
      Set var3 = var2.getRequiredParameters();
      SetView var4 = Sets.difference(var3, this.all);
      if (!var4.isEmpty()) {
         var1.addProblem("Parameters " + var4 + " are not provided in this context");
      }
   }
}
