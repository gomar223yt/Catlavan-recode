package sg;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.Supplier;

public interface э2 extends Supplier {
   default Collection getDependencies() {
      return ImmutableList.of();
   }

   default boolean hasCustomLoader(Йу var1, до var2) {
      return false;
   }

   default boolean load(Йу var1, до var2, Function var3) {
      return true;
   }
}
