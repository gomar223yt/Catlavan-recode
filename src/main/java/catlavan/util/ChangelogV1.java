package catlavan.util;

public class ChangelogV1 {
   static String FUNTIME_HELPER_NOTE = "[+] FunTime Helper - ''Индикатор времени трапы''";
   static String POTION_HELPER_NOTE = "[+] Potion Helper - Отображает все бафы в инвентаре";
   static String WATER_SPEED_NOTE = "[/] Water Speed - ''FunTime'', был вырезан";
   static String AUTO_SWAP_NOTE = "[+] Auto Swap - ''Режим свапа'', теперь можно выбрать режим ''шлем''";
   static String ITEM_ESP_NOTE = "[+] ItemESP - ''Выключить фон для текста''";
   static String ELYTRA_BOOSTER_NOTE = "[-] Elytra Booster - ''Disabler RW'' был переименован в ''Умный (под RW)''";
   static String INTERFACE_NOTE = "[-] Interface - Некоторые элементы интерфейса были подкорректированы";

   public static String[] getEntries() {
      String var0 = FUNTIME_HELPER_NOTE;
      String var1 = POTION_HELPER_NOTE;
      String var2 = WATER_SPEED_NOTE;
      String var3 = AUTO_SWAP_NOTE;
      String var4 = ITEM_ESP_NOTE;
      String var5 = ELYTRA_BOOSTER_NOTE;
      String var6 = INTERFACE_NOTE;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
