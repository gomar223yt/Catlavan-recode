package sg;

import java.util.Random;

public class 34 extends ВА {
   @Override
   protected ьу getTreeFeature(Random var1, boolean var2) {
      if (var1.nextInt(10) == 0) {
         return var2 ? 西С.FANCY_OAK_BEES_005 : 西С.FANCY_OAK;
      } else {
         return var2 ? 西С.OAK_BEES_005 : 西С.OAK;
      }
   }
}
