package catlavan.util;

public class ReallyWorldChangelog {
   static String GUI_MOVE_MSG = "[+] Gui Move - режим ''ReallyWorld'', обход нового анти-чита";
   static String AURA_MSG = "[+] Aura - Обход ротации ''ReallyWorld'' снова будет работать";
   static String NO_SLOW_MSG = "[-] No Slow - ''ReallyWorld'' был временно убран (был пофикшен)''";
   static String field_String = "[-] God Mode - был убран (был пофикшен)";

   public static String[] getMessages() {
      String var0 = GUI_MOVE_MSG;
      String var1 = AURA_MSG;
      String var2 = NO_SLOW_MSG;
      String var3 = field_String;
      return new String[]{var0, var1, var2, var3};
   }
}
