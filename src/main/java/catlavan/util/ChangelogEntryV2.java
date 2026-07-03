package catlavan.util;

public class ChangelogEntryV2 {
   static String NOTE_ITEM_PHYSIC = "[+] Item Physic - Добавляет предметам физику";
   static String NOTE_CLICKGUI_BLUR = "[+] Click GUI - ''Сила Blur'' для меню ''Основное (CS GUI)''";
   static String NOTE_CLICKGUI_SEARCH = "[+] Click GUI - ''Поисковик'' для меню ''Основное (CS GUI)''";
   static String NOTE_XRAY_ORES = "[+] XRay - Добавлена руда ''Изумруды'' и ''Редстоун'' для режима ''Обычный''";
   static String NOTE_INTERFACE_KEYBIND = "[-] Interface - Теперь кей бинды увеличиваются если текст слишком большой";
   static String NOTE_ITEM_ESP_FONT = "[-] Item ESP - Размер шрифта был немного уменьшен";
   static String NOTE_FLIGHT_SPIDER = "[-] Flight - ''Паутина (FT, RW)'' был улучшен";
   static String NOTE_DISCORD_RPC = "[+] Discord RPC";

   public static String[] getChangelog() {
      String var0 = NOTE_ITEM_PHYSIC;
      String var1 = NOTE_CLICKGUI_BLUR;
      String var2 = NOTE_CLICKGUI_SEARCH;
      String var3 = NOTE_XRAY_ORES;
      String var4 = NOTE_INTERFACE_KEYBIND;
      String var5 = NOTE_ITEM_ESP_FONT;
      String var6 = NOTE_FLIGHT_SPIDER;
      String var7 = NOTE_DISCORD_RPC;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7};
   }
}
