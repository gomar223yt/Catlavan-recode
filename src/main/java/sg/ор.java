package sg;

import java.lang.constant.Constable;
import java.net.URL;

enum ор implements Constable, Comparable {
   @Override
   protected String[] getOpenCommandLine(URL var1) {
      return new String[]{"rundll32", "url.dll,FileProtocolHandler", var1.toString()};
   }
}
