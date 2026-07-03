package sg;

import com.google.common.collect.Streams;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ц西 implements пВ {
   Iterable conditions;

   public ц西(Iterable var1) {
      this.conditions = var1;
   }

   @Override
   public Predicate getPredicate(4ч var1) {
      List var2 = Streams.stream(this.conditions).map(var1x -> var1x.getPredicate(var1)).collect(Collectors.toList());
      return var1x -> var2.stream().allMatch(var1xx -> var1xx.test(var1x));
   }
}
