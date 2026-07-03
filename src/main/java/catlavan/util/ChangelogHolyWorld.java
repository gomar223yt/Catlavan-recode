package catlavan.util;

public class ChangelogHolyWorld {
   static String HEADER_HOLYWORLD = "HolyWorld:";
   static String CHANGE_FLIGHT_ELYTRA = "[+] Flight - ''HolyWorld Elytra'', Для срабатывания нужно одеть элитру, работает только вверх";
   static String CHANGE_AUTO_SWAP = "[+] Auto Swap - ''Кнопка цербера'', по нажатию кнопки перемещает сферу цербера в левую руку и ''Авто-цербер'' перемещает сферу цербера в левую руку когда у противника нету в руке меча";
   static String CHANGE_STAFF_LIST = "[-] Staff List - Теперь снова работает на стажёров";
   static String CHANGE_AURA_WATER_FLAGS = "[-] Aura - ''HolyWorld'', исправлены флаги в воде";
   static String HEADER_PVE_HOLYWORLD = "PVE HolyWorld:";
   static String CHANGE_NAROST_FARM = "[+] Narost Farm - Засаживает нарост и собирает когда он выростает";
   static String HEADER_VISUALS = "Visuals:";
   static String CHANGE_CLICKGUI_FIXES = "[-] Click GUI - Были подкорректированы некоторые детали";
   static String CHANGE_JUMP_CIRCLE = "[-] Jump Circle - Были возвращены";

   public static String[] getChangelog() {
      String var0 = HEADER_HOLYWORLD;
      String var1 = CHANGE_FLIGHT_ELYTRA;
      String var2 = CHANGE_AUTO_SWAP;
      String var3 = CHANGE_STAFF_LIST;
      String var4 = CHANGE_AURA_WATER_FLAGS;
      String var5 = "";
      String var6 = HEADER_PVE_HOLYWORLD;
      String var7 = CHANGE_NAROST_FARM;
      String var8 = "";
      String var9 = HEADER_VISUALS;
      String var10 = CHANGE_CLICKGUI_FIXES;
      String var11 = CHANGE_JUMP_CIRCLE;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11};
   }
}
