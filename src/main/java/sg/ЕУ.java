package sg;

import java.util.function.Supplier;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class ЕУ implements Supplier {
   static Pattern PATTERN_CONTROL_CODE;

   public static void лМ() {
      PATTERN_CONTROL_CODE = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
   }

   public static boolean isNullOrEmpty(String var0) {
      return StringUtils.isEmpty(var0);
   }

   public static String ticksToElapsedTime(int var0) {
      int var1 = var0 / 20;
      int var2 = var1 / 60;
      var1 %= 60;
      return var1 < 10 ? var2 + ":0" + var1 : var2 + ":" + var1;
   }

   public static String stripControlCodes(String var0) {
      return PATTERN_CONTROL_CODE.matcher(var0).replaceAll("");
   }
}
