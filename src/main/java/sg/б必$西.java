package sg;

import com.google.common.collect.Sets;
import java.util.Set;
import java.util.function.Consumer;

public class б必$西 implements Consumer {
   Set required = Sets.newIdentityHashSet();
   Set optional = Sets.newIdentityHashSet();

   public б必$西 required(Юй var1) {
      if (this.optional.contains(var1)) {
         throw new IllegalArgumentException("Parameter " + var1.getId() + " is already optional");
      } else {
         this.required.add(var1);
         return this;
      }
   }

   public б必 build() {
      return new б必(this.required, this.optional);
   }

   public б必$西 optional(Юй var1) {
      if (this.required.contains(var1)) {
         throw new IllegalArgumentException("Parameter " + var1.getId() + " is already required");
      } else {
         this.optional.add(var1);
         return this;
      }
   }
}
