package catlavan.util;

public class HolyWorldChangelogNotes {
   static String HEADER_HOLY_WORLD = "HolyWorld:";
   static String NOTE_KT_LEAVE = "[+] KT Leave - ''HolyWorld'', Для работы нужно 2 аккаунта, для того чтобы использовать нужно построить дыру с песком души внизу залив водой с люком на верху (обьяснение как построить в #новости)";
   static String NOTE_AURA = "[+] Aura - ''Ускорение HolyWorld'', Срабатывает когда вы находитесь в 2 блоках от противника (работает только с режимом ротации ''Обычный'')";
   static String HEADER_VISUALS = "Visuals:";
   static String NOTE_3D_ESP = "[+] 3D ESP - Показывает ESP на игроков";
   static String NOTE_TARGET_ESP = "[+] TargetESP - ''Скорость Y'' для режима призраков";

   public static String[] getNotes() {
      String var0 = HEADER_HOLY_WORLD;
      String var1 = NOTE_KT_LEAVE;
      String var2 = NOTE_AURA;
      String var3 = "";
      String var4 = HEADER_VISUALS;
      String var5 = NOTE_3D_ESP;
      String var6 = NOTE_TARGET_ESP;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
