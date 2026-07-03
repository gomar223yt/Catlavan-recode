package catlavan.util;

public class ServerChangelog {
   static String HOLYWORLD_HEADER = "HolyWorld:";
   static String HOLYWORLD_VELOCITY_MSG = "[+] Velocity - ''HolyWorld'', работает на 80%";
   static String HOLYWORLD_SPIDER_MSG = "[+] Spider - ''HolyWorld Blocks'', для работы нужны блоки";
   static String REALLYWORLD_HEADER = "ReallyWorld:";
   static String REALLYWORLD_VELOCITY_MSG = "[+] Velocity - ''ReallyWorld'', теперь работает на 80%";
   static String REALLYWORLD_NOSLOW_MSG = "[+] NoSlow - ''ReallyWorld''. работает на все руки";

   public static String[] getMessages() {
      String var0 = HOLYWORLD_HEADER;
      String var1 = HOLYWORLD_VELOCITY_MSG;
      String var2 = HOLYWORLD_SPIDER_MSG;
      String var3 = "";
      String var4 = REALLYWORLD_HEADER;
      String var5 = REALLYWORLD_VELOCITY_MSG;
      String var6 = REALLYWORLD_NOSLOW_MSG;
      return new String[]{var0, var1, var2, var3, var4, var5, var6};
   }
}
