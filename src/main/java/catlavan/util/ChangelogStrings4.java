package catlavan.util;

public class ChangelogStrings4 {
   static String STAFF_KILL_NOTE = "[+] Staff Kill (AnyDesk) - Выключает модера от сервера";
   static String AUTO_BUY_HEADER = "[-] Auto Buy (Beta version) ->";
   static String AUTO_BUY_DETAIL1 = "- Теперь не покупается броня с проклятием несьёмности";
   static String AUTO_BUY_DETAIL2 = "- Улучшена работа";
   static String AUTO_BUY_DETAIL3 = "- Меч на добычу 5 (ставите цену примерно 800к и продаёте за 1.9кк)";
   static String CLICK_GUI_NOTE = "[/] Click Gui - Пофикшен баг с поисковиком";

   public static String[] getChangelogLines() {
      String var0 = STAFF_KILL_NOTE;
      String var1 = "";
      String var2 = AUTO_BUY_HEADER;
      String var3 = "";
      String var4 = AUTO_BUY_DETAIL1;
      String var5 = AUTO_BUY_DETAIL2;
      String var6 = AUTO_BUY_DETAIL3;
      String var7 = "";
      String var8 = CLICK_GUI_NOTE;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8};
   }
}
