package catlavan.util;

public class ChangelogEntryV1 implements McContextHolder {
   static String NOTE_AURA_FUNTIME = "[-] Aura - ''FunTime'', Теперь шанс кика составляет 0%";
   static String NOTE_GUIMOVE_FT_BYPASS = "[-] GuIMove - ''Обход FT'', Теперь не срабатывает на свап через мышку";
   static String NOTE_AUTOCRYSTAL_REWRITTEN = "[+] AutoCrystal - Был полностью переписан";
   static String NOTE_AURA_BREAK_SHIELD = "[-] Aura - ''Ломать щит'', Теперь работает от ''Click Settings''";
   static String NOTE_CLIENT_INTERFACE = "[-] Client Interface - Не большие изменения";
   static String NOTE_CUSTOM_TIME = "[+] Custom Time - Теперь можно выбрать ''Утро'', ''День''";
   static String NOTE_SWING_ANIMATION = "[+] Swing Animation - Добавлена ''2 Анимация''";
   static String NOTE_BIND_CATFLY = "[/] Теперь можно биндить через .bind функции по типу ''Cat Fly''";

   public static String[] getChangelog() {
      String var0 = NOTE_AURA_FUNTIME;
      String var1 = NOTE_GUIMOVE_FT_BYPASS;
      String var2 = NOTE_AUTOCRYSTAL_REWRITTEN;
      String var3 = NOTE_AURA_BREAK_SHIELD;
      String var4 = NOTE_CLIENT_INTERFACE;
      String var5 = NOTE_CUSTOM_TIME;
      String var6 = NOTE_SWING_ANIMATION;
      String var7 = NOTE_BIND_CATFLY;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7};
   }
}
