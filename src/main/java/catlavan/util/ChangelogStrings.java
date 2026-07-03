package catlavan.util;

public class ChangelogStrings {
   static String field_String = "[+] NoClip - ''ReallyWorld'', Работает на ивентах";
   static String ENTRY_NOCLIP = "[+] Aura - ''Бить до 6 блоков HW'', Позволяет бить до 6 блоков";
   static String ENTRY_AURA_HW = "[+] Speed - ''HolyWorld'', работает возле лодки";
   static String ENTRY_SPEED_HW = "[-] Aura - ''HolyWorld'', Теперь снова обходит";
   static String ENTRY_AURA_HW_BYPASS = "[+] Aura - ''FunTime 360'', Полностью рабочая 360 FOV снап киллаура";
   static String ENTRY_AURA_FUNTIME = "[+] Speed - ''FT (возле игрока)'', работают если вы в 1 блоке с каким то игроком";
   static String ENTRY_SPEED_FT = "[+] xRay - ''Auto-Mine'', нужен для авто шахты на фантайме";
   static String ENTRY_XRAY_AUTOMINE = "[+] Auto Farm - Фармит автоматически морковь";
   static String ENTRY_AUTOFARM = "[+] FunTime Helper - ''Трапа если рядом З5 (удержание)''";
   static String ENTRY_FUNTIME_HELPER = "[-] China Hat - Теперь прикреплён к головам игроков";
   static String ENTRY_CHINA_HAT = "[-] Aura - ''Элитра таргет'', был переделан (самый обычный элитра таргет)";
   static String ENTRY_AURA_ELITARGET = "[/] Client interface - ''Key Binds'', название не накладывается на бинд";
   static String ENTRY_CLIENT_KEYBINDS = "[+] Elytra Helper - ''По удержанию кнопки (авто-фейерверк)''";
   static String ENTRY_ELYTRA_HELPER = "[+] AutoPotion - ''Работать только в PVP''";
   static String ENTRY_AUTOPOTION = "[+] В новом Click GUI была добавлена настройка ввода текста в нейм протект";

   public static String[] getEntries() {
      String var0 = field_String;
      String var1 = ENTRY_NOCLIP;
      String var2 = ENTRY_AURA_HW;
      String var3 = ENTRY_SPEED_HW;
      String var4 = ENTRY_AURA_HW_BYPASS;
      String var5 = ENTRY_AURA_FUNTIME;
      String var6 = ENTRY_SPEED_FT;
      String var7 = ENTRY_XRAY_AUTOMINE;
      String var8 = ENTRY_AUTOFARM;
      String var9 = ENTRY_FUNTIME_HELPER;
      String var10 = ENTRY_CHINA_HAT;
      String var11 = ENTRY_AURA_ELITARGET;
      String var12 = ENTRY_CLIENT_KEYBINDS;
      String var13 = ENTRY_ELYTRA_HELPER;
      String var14 = ENTRY_AUTOPOTION;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14};
   }
}
