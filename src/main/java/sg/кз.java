package sg;

import catlavan.util.McContextHolder;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class кз implements McContextHolder {
   public static String _/* $VF was: 8*/(InputStream var0) {
      StringBuilder var1 = new StringBuilder();
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var0));

      String var3;
      while ((var3 = var2.readLine()) != null) {
         var1.append(var3).append('\n');
      }

      return var1.toString();
   }
}
