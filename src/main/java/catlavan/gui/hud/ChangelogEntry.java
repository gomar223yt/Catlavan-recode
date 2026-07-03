package catlavan.gui.hud;

public class ChangelogEntry {
   static String HEADER_UPDATE = "Зимнее обновление:";
   static String LINE_CLICKGUI = "[+] ClickGUI и ChangelogGUI - Добавлен снег на задний фон (можно выключить в ''Click GUI'')";
   static String HEADER_FIXES = "Исправления:";
   static String LINE_CRITICALS = "[-] Criticals - ''ReallyWorld'' теперь срабатывают только в паутине и на плавном падении";
   static String LINE_INTERFACE = "[-] Interface - Были изменены цвета, был подправлен";

   public static String[] getLines() {
      String var0 = HEADER_UPDATE;
      String var1 = LINE_CLICKGUI;
      String var2 = "";
      String var3 = HEADER_FIXES;
      String var4 = LINE_CRITICALS;
      String var5 = LINE_INTERFACE;
      return new String[]{var0, var1, var2, var3, var4, var5};
   }
}
