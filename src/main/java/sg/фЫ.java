package sg;

import java.lang.constant.Constable;
import java.net.URL;

enum фЫ implements Constable, Comparable {
   @Override
   protected String[] getOpenCommandLine(URL var1) {
      return new String[]{"open", var1.toString()};
   }
}
