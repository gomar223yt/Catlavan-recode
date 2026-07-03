package catlavan.util;

public class ChangelogV2 {
   static String AUTO_BUY_NOTE = "[+] Auto Buy (beta) - Автоматически покупает предметы";
   static String REGION_EXPLOIT_NOTE = "[+] Region Exploit - ''2 Майнкрафт'' по нажатию кнопки";
   static String AUTO_EAT_NOTE = "[+] Auto Eat - Автоматически использует еду";
   static String TAPE_MOUSE_NOTE = "[+] Tape Mouse - Автоматически кликает (авто-кликер)";
   static String INTERFACE_NOTE = "[+] Interface - ''Спрятать логин'', Можно спрятать логин";
   static String SPIDER_NOTE = "[+] Spider - ''FunTime'' Убран, был пофикшен";
   static String TARGET_ESP_NOTE = "[+] Target ESP - ''Тонкий квадрат'' Был возвращён";

   public static String[] getEntries() {
      String var0 = AUTO_BUY_NOTE;
      String var1 = REGION_EXPLOIT_NOTE;
      String var2 = AUTO_EAT_NOTE;
      String var3 = TAPE_MOUSE_NOTE;
      String var4 = INTERFACE_NOTE;
      String var5 = SPIDER_NOTE;
      String var6 = TARGET_ESP_NOTE;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
