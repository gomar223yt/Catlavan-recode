package sg;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ОП extends ЦА implements Predicate {
   protected ОП(String var1, Collection var2) {
      super(var1, 弟l.class, var2);
   }

   public static ОП create(String var0, 弟l... var1) {
      return create(var0, Lists.newArrayList(var1));
   }

   public static ОП create(String var0, Collection var1) {
      return new ОП(var0, var1);
   }

   public static ОП create(String var0, Predicate var1) {
      return create(var0, Arrays.stream(弟l.values()).filter(var1).collect(Collectors.toList()));
   }
}
