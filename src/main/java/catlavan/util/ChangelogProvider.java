package catlavan.util;

public class ChangelogProvider {
   static String CHANGE_CRITICALS = "[+] Criticals - Рабочие криты с прыжка";
   static String CHANGE_REGION_EXPLOIT = "[-] Region Exploit - Снова работает";
   static String CHANGE_AUTO_LEAVE = "[-] Auto Leave - ''Модераторы'', теперь срабатывает мгновенно";
   static String CHANGE_TRAILS_PARTICLES = "[+] Trails Particles - За вами остаётся след в виде партиклов";
   static String CHANGE_SEE_INVISIBLES = "[+] See Invisibles - Делает невидимых на половину видимыми";
   static String CHANGE_FAST_EXP = "[+] Fast exp - Позволяет быстро кидать пузырьки опыта";
   static String CHANGE_DISCORD_RPC = "[-] Discord RPC - Теперь работает";
   static String CHANGE_VIA_VERSION = "[-] Via Version - Теперь работает";
   static String CHANGE_AURA = "[-] Aura - Теперь визуально полностью видно как работает ротация";
   static String CHANGE_NAMETAGS = "[-] NameTags - Визуально были изменены (были переписаны)";
   static String CHANGE_ITEM_ESP = "[-] Item ESP - Визуально были изменены (были переписаны)";
   static String CHANGE_TARGET_ESP = "[-] Target ESP - ''Призраки'' были улучшены анимации";
   static String CHANGE_INTERFACE = "[-] Interface - ''Таргет ауры'' была убрана alpha анимация и поставлена другая анимация ";

   public static String[] getChangelog() {
      String var0 = CHANGE_CRITICALS;
      String var1 = CHANGE_REGION_EXPLOIT;
      String var2 = CHANGE_AUTO_LEAVE;
      String var3 = CHANGE_TRAILS_PARTICLES;
      String var4 = CHANGE_SEE_INVISIBLES;
      String var5 = CHANGE_FAST_EXP;
      String var6 = CHANGE_DISCORD_RPC;
      String var7 = CHANGE_VIA_VERSION;
      String var8 = CHANGE_AURA;
      String var9 = CHANGE_NAMETAGS;
      String var10 = CHANGE_ITEM_ESP;
      String var11 = CHANGE_TARGET_ESP;
      String var12 = CHANGE_INTERFACE;
      return new String[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12};
   }
}
