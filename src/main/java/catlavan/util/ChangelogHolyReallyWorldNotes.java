package catlavan.util;

public class ChangelogHolyReallyWorldNotes {
   static String CATEGORY_HOLY_WORLD = "HolyWorld:";
   static String NOTE_SPEED_HOLY_WORLD = "[+] Speed HolyWorld - Спиды которые работают если в радиусе 2 блоков есть лодка (кастомный режим в котором можно настроить скорость)";
   static String CATEGORY_REALLY_WORLD = "ReallyWorld:";
   static String NOTE_CRITICALS_REALLY_WORLD = "[+] Criticals - ''ReallyWorld''. работают в паутине и на плавном падении";
   static String NOTE_AUTO_CRYSTAL = "[+] AutoCrystal - автоматически ставит и взрывает кристалл";
   static String CATEGORY_ADDED = "Добавлено:";
   static String NOTE_INTERFACE_RECHARGE = "[+] Interface - ''Перезарядка предметов'' показывает сколько осталось времени чтобы например перезарядилось золотое яблоко, эндер жемчуг и т.д";
   static String CATEGORY_CHANGED = "Изменено:";
   static String NOTE_STAFF_LIST_GM3 = "[-] Staff List - Модератор который находится в gm 3 будет иметь префикс в стафф листе ''(gm3)''";
   static String NOTE_CRITICALS_GRIM_REVERTED = "[-] Criticals - был вернут режим ''Grim'' (бывшие криты для холиворлда)";
   static String NOTE_CLICK_GUI_CONFIGS = "[-] Click GUI - ''Конфиги меню'' добавлена кнопка открытия папки с конфигами";
   static String NOTE_NOCLIP_RENAMED = "[-] NoClip - Режимы ''ReallyWorld'' были переименованы в ''Old Matrix'' (ноуклип был пофикшен на рилливорлде)";
   static String CATEGORY_BUGS = "Баги:";
   static String BUG_BLUR_INTERFACE = "[/] Блюр - Не работал у тех у кого стоял интерфейс 1 в настройках графики майнкрафта";
   static String BUG_INTERFACE_NOTIFICATIONS = "[/] Interface - Некоторые элементы интерфейса могли увеличиваться когда работали уведомления";
   static String FIX_GPS_COMMAND = "[-] .gps - теперь работает";

   public static String[] getChangelogEntries() {
      String var0 = CATEGORY_HOLY_WORLD;
      String var1 = NOTE_SPEED_HOLY_WORLD;
      String var2 = "";
      String var3 = CATEGORY_REALLY_WORLD;
      String var4 = NOTE_CRITICALS_REALLY_WORLD;
      String var5 = NOTE_AUTO_CRYSTAL;
      String var6 = "";
      String var7 = CATEGORY_ADDED;
      String var8 = NOTE_INTERFACE_RECHARGE;
      String var9 = "";
      String var10 = CATEGORY_CHANGED;
      String var11 = NOTE_STAFF_LIST_GM3;
      String var12 = NOTE_CRITICALS_GRIM_REVERTED;
      String var13 = NOTE_CLICK_GUI_CONFIGS;
      String var14 = NOTE_NOCLIP_RENAMED;
      String var15 = "";
      String var16 = CATEGORY_BUGS;
      String var17 = BUG_BLUR_INTERFACE;
      String var18 = BUG_INTERFACE_NOTIFICATIONS;
      String var19 = FIX_GPS_COMMAND;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19};
   }
}
