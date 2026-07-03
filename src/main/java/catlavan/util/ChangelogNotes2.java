package catlavan.util;

public class ChangelogNotes2 {
   static String FLIGHT_NOTE = "[+] Flight - ''Паутина (FT, RW)'' работает в паутине";
   static String XRAY_NOTE = "[+] XRay - Режим ''Обычный'' с возможностью выбрать руды";
   static String GOD_MODE_NOTE = "[/] GodMode - Был пофикшен, теперь можно использовать";
   static String AURA_NOTE = "[/] Aura - Режим ''FunTime 360'' был вырезан (больше не обходит)";
   static String NAME_TAGS_NOTE = "[-] NameTags - ''Полоска здоровья'' был убран глов";
   static String INTERFACE_NOTE = "[-] Interface - Добавлено больше прозрачности";

   public static String[] getNotes() {
      String var0 = FLIGHT_NOTE;
      String var1 = XRAY_NOTE;
      String var2 = GOD_MODE_NOTE;
      String var3 = AURA_NOTE;
      String var4 = NAME_TAGS_NOTE;
      String var5 = INTERFACE_NOTE;
      return new String[]{var0, var1, var2, var3, var4, var5};
   }
}
