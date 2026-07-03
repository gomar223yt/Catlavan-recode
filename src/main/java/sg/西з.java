package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apache.commons.lang3.tuple.Pair;

public class 西з implements Supplier {
   List selectors = Lists.newArrayList();

   public УI build() {
      return new ЦД(this.selectors);
   }

   public void putModel(Predicate var1, УI var2) {
      this.selectors.add(Pair.of(var1, var2));
   }
}
