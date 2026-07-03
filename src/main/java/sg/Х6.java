package sg;

import catlavan.lib.voicechat.VoicechatLoggerExtension;

public class Х6 implements VoicechatLoggerExtension {
   static ЖЦ field_239501_a_;

   public static boolean hasKey(String var0) {
      return field_239501_a_.func_230506_b_(var0);
   }

   public static String format(String var0, Object... var1) {
      String var2 = field_239501_a_.func_230503_a_(var0);
      return String.format(var2, var1);
   }

   static void func_239502_a_(ЖЦ var0) {
      field_239501_a_ = var0;
   }

   public static void ГП() {
      field_239501_a_ = ЖЦ.getInstance();
   }
}
