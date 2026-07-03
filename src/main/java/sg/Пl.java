package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class Пl extends цТ implements 1р {
   List pendingChildren = Lists.newArrayList();
   List primaryWeights;
   List secondaryWeights;

   public Пl(Random var1, int var2, int var3) {
      super(var1, var2, var3);
      this.primaryWeights = Lists.newArrayList();

      for (ц5 var7 : ыд.PRIMARY_COMPONENTS) {
         var7.placeCount = 0;
         this.primaryWeights.add(var7);
      }

      this.secondaryWeights = Lists.newArrayList();

      for (ц5 var11 : ыд.SECONDARY_COMPONENTS) {
         var11.placeCount = 0;
         this.secondaryWeights.add(var11);
      }
   }

   public Пl(ЗД var1, ЛЛ var2) {
      super(1р.NESTART, var2);
   }
}
