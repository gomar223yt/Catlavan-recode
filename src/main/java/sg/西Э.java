package sg;

import catlavan.util.OptiFineOption;
import java.util.Comparator;

class 西Э implements Comparator {
   public int ь(OptiFineOption var1, OptiFineOption var2) {
      return var1.getName().compareToIgnoreCase(var2.getName());
   }
}
