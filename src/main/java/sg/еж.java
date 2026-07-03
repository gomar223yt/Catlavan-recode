package sg;

import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.List;

public class еж implements Constable, Comparable {
   List listItems = Lists.newArrayList();

   public еж add(УI var1, int var2) {
      if (var1 != null) {
         this.listItems.add(new 2в(var1, var2));
      }

      return this;
   }

   public УI build() {
      if (this.listItems.isEmpty()) {
         return null;
      } else {
         return (УI)(this.listItems.size() == 1 ? ((2в)this.listItems.get(0)).model : new lф(this.listItems));
      }
   }
}
