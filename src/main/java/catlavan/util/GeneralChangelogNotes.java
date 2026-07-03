package catlavan.util;

public class GeneralChangelogNotes {
   static String NOTE_CLICK_SETTINGS = "[-] Click Settings - ''FunTime'', не перемещается слот когда держите меч";
   static String NOTE_AUTO_LEAVE = "[-] Auto Leave - ''Модераторы'', был улучшен, теперь быстрее срабатывает";
   static String NOTE_NAMETAGS = "[/] NameTags - Теперь можно выбрать не только 1 дополнение";
   static String NOTE_NAME_PROTECT = "[/] NameProtect - Теперь не скрывает ник противников в новом таргет худе";
   static String NOTE_INTERFACE = "[/] Interface - Немного был подкорректирован";
   static String NOTE_AUTO_SWAP = "[/] Auto Swap - Был переписан, теперь лучше работает";
   static String NOTE_NOSLOW_SPEED = "[/] NoSlow и Speed - ''FunTime'', Режимы были убраны из-за того что были пофикшены";

   public static String[] getNotes() {
      String var0 = NOTE_CLICK_SETTINGS;
      String var1 = NOTE_AUTO_LEAVE;
      String var2 = NOTE_NAMETAGS;
      String var3 = NOTE_NAME_PROTECT;
      String var4 = NOTE_INTERFACE;
      String var5 = NOTE_AUTO_SWAP;
      String var6 = NOTE_NOSLOW_SPEED;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
