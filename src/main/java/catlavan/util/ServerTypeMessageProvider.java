package catlavan.util;

public class ServerTypeMessageProvider {
   static String HOLY_WORLD_PREFIX = "HolyWorld:";
   static String HOLY_WORLD_NOSLOW_MSG = "[+] NoSlow - ''HolyWorld'', работает на 35%";
   static String HOLY_WORLD_RCT_MSG = "[+] .rct - автоматически перезаходит на анархию";
   static String REALLY_WORLD_PREFIX = "ReallyWorld:";
   static String REALLY_WORLD_NOSLOW_MSG = "[-] NoSlow - ''ReallyWorld'', теперь в правой руке работает на 35%";
   static String REALLY_WORLD_NOCLIP_MSG = "[-] NoClip - ''ReallyWorld'', теперь может проходить через песок душ";

   public static String[] getMessages() {
      String var0 = HOLY_WORLD_PREFIX;
      String var1 = HOLY_WORLD_NOSLOW_MSG;
      String var2 = HOLY_WORLD_RCT_MSG;
      String var3 = "";
      String var4 = REALLY_WORLD_PREFIX;
      String var5 = REALLY_WORLD_NOSLOW_MSG;
      String var6 = REALLY_WORLD_NOCLIP_MSG;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
