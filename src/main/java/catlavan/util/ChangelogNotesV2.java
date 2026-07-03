package catlavan.util;

public class ChangelogNotesV2 implements McContextHolder {
   static String NOTE_CLICK_GUI = "[+] Добавлено новое Click GUI";
   static String NOTE_INTERFACE_REWORK = "[+] Полностью переработан Interface";
   static String NOTE_MAIN_MENU = "[+] Добавлено новое главное меню";
   static String NOTE_ALT_MANAGER = "[+] Добавлен новый альт менеджер";
   static String NOTE_AURA_ELYTRA = "[/] Aura - ''Элитра таргет под RW'', Был полностью переписан";
   static String NOTE_AURA_SNAP_SPEED = "[+] Aura - ''Ускорение снапов (RW)'', ускоряет снапы в 2 раза";
   static String NOTE_GOD_MODE_RW = "[/] GodMode - ''ReallyWorld'', теперь снова работает";
   static String NOTE_NO_RENDER_FIX = "[/] NoRender - ''Плохие эффекты'', фикс спринта от стрел шрека";
   static String NOTE_CAT_STRAFE_REWRITE = "[/] Cat Strafe - Были полностью переписаны";
   static String NOTE_AUCTION_HELPER = "[+] Auction Helper - Поиск дешёвых предметов";
   static String NOTE_GUI_MOVE_FIX = "[/] Gui move - ''Обходить FunTime'', Был пофикшен";
   static String NOTE_WATER_SPEED = "[-] WaterSpeed - ''FunTime'' Был улучшен";
   static String NOTE_TRANSFER_REMOVED = "[/] .transfer - Был убран";
   static String NOTE_SPEED_FUNTIME = "[+] Speed - ''FunTime (ground)'', работает только на земле";
   static String NOTE_NO_SLOW_FUNTIME = "[+] NoSlow - ''FunTime'', работает только на земле";
   static String NOTE_AURA_HOLY_WORLD = "[/] Aura - ''HolyWorld', Был полностью переделан";
   static String NOTE_DAMAGE_BOOSTER = "[+] Damage booster - Добавлен выбор предмета";
   static String NOTE_ITEM_ESP = "[+] Item esp - ''Увеличивать ценные предметы''";
   static String NOTE_BLOCK_ESP = "[+] BlockESP - ESP на спавнера и т.д";
   static String NOTE_AUTO_TP_ACCEPT = "[+] AutoTPAccept - Теперь можно выбрать режим ''Обычный (RW)'' и ''FunTime''";
   static String NOTE_CHINA_HAT = "[+] China hat - Так же можно поставить на друзей и игроков";
   static String NOTE_TARGET_ESP = "[+] Target esp - Добавлены ''Призраки''";
   static String NOTE_ELYTRA_HELPER = "[+] Elytra Helper - ''Время фейерверка''";
   static String NOTE_FIX_HP = "[/] funtime fix hp - был переименован в ''Fix HP''";
   static String NOTE_NAME_TAGS = "[-] Name tags - Были сильно изменены";

   public static String[] getLines() {
      String var0 = NOTE_CLICK_GUI;
      String var1 = NOTE_INTERFACE_REWORK;
      String var2 = NOTE_MAIN_MENU;
      String var3 = NOTE_ALT_MANAGER;
      String var4 = NOTE_AURA_ELYTRA;
      String var5 = NOTE_AURA_SNAP_SPEED;
      String var6 = NOTE_GOD_MODE_RW;
      String var7 = NOTE_NO_RENDER_FIX;
      String var8 = NOTE_CAT_STRAFE_REWRITE;
      String var9 = NOTE_AUCTION_HELPER;
      String var10 = NOTE_GUI_MOVE_FIX;
      String var11 = NOTE_WATER_SPEED;
      String var12 = NOTE_TRANSFER_REMOVED;
      String var13 = NOTE_SPEED_FUNTIME;
      String var14 = NOTE_NO_SLOW_FUNTIME;
      String var15 = NOTE_AURA_HOLY_WORLD;
      String var16 = NOTE_DAMAGE_BOOSTER;
      String var17 = NOTE_ITEM_ESP;
      String var18 = NOTE_BLOCK_ESP;
      String var19 = NOTE_AUTO_TP_ACCEPT;
      String var20 = NOTE_CHINA_HAT;
      String var21 = NOTE_TARGET_ESP;
      String var22 = NOTE_ELYTRA_HELPER;
      String var23 = NOTE_FIX_HP;
      String var24 = NOTE_NAME_TAGS;
      return new String[]{
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24
      };
   }
}
