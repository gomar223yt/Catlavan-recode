package sg;

import com.google.common.collect.Streams;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ьй implements пВ {
   Iterable conditions;

   @Override
   public Predicate getPredicate(4ч var1) {
      List var2 = Streams.stream(this.conditions).map(var1x -> var1x.getPredicate(var1)).collect(Collectors.toList());
      return var1x -> var2.stream().anyMatch(var1xx -> var1xx.test(var1x));
   }

   public ьй(Iterable var1) {
      this.conditions = var1;
   }
}
