package catlavan.util;

public class ChangelogNotes {
   static String NOTE_VELOCITY = "[+] Velocity - ''ReallyWorld [BETA]'' снижает откидывание на 35-45% процентов";
   static String NOTE_GUI_MOVE = "[-] Gui Move - ''ReallyWorld'' был улучшен, теперь вообще не замедляет при свапах";
   static String NOTE_AURA_REALLY = "[-] Aura - ''ReallyWorld'' теперь быстрее бьёт при беге (улучшен легитный сбрасыватель спринта)";
   static String NOTE_MACRO = "[/] .macro - теперь снова работает";
   static String NOTE_AURA_HOLY = "[-] Aura - ''HolyWorld'' теперь быстрее бьёт при беге (улучшен легитный сбрасыватель спринта)";
   static String NOTE_XRAY = "[+] Xray - ''Светокамень'' и ''Кварц'' добавлено";
   static String NOTE_NAMETAGS = "[-] NameTags - Пофикшено то что при выключеном нейм протекте срабатывал нейм протект на друзей";
   static String NOTE_DATE_1 = "Дополнение 21.08.2025";
   static String NOTE_NOCLIP = "[+] NoClip - ''ReallyWorld'', работает по W A S D";
   static String NOTE_DATE_2 = "Дополнение 30.08.2025";
   static String NOTE_FLIGHT = "[+] Flight - ''ReallyWorld'' работает по W A S D";

   public static String[] getNotes() {
      String var0 = NOTE_VELOCITY;
      String var1 = NOTE_GUI_MOVE;
      String var2 = NOTE_AURA_REALLY;
      String var3 = NOTE_MACRO;
      String var4 = NOTE_AURA_HOLY;
      String var5 = NOTE_XRAY;
      String var6 = NOTE_NAMETAGS;
      String var7 = "";
      String var8 = NOTE_DATE_1;
      String var9 = NOTE_NOCLIP;
      String var10 = "";
      String var11 = NOTE_DATE_2;
      String var12 = NOTE_FLIGHT;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12};
   }
}
