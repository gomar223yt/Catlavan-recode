package catlavan.util;

public class ChangelogEntry implements McContextHolder {
   static String ENTRY_0 = "[+] Friend Helper - Настраивать друзей";
   static String ENTRY_1 = "[-] Aura - ''Бить через стены [HW]'', теперь не работает в воде";
   static String ENTRY_2 = "[-] .transfer - Немного был улучшен";
   static String ENTRY_3 = "[/] Aura - ''Не бить через стены'', Теперь не работает через водоросли";

   public static String[] getEntries() {
      String var0 = ENTRY_0;
      String var1 = ENTRY_1;
      String var2 = ENTRY_2;
      String var3 = ENTRY_3;
      return new String[]{var0, var1, var2, var3};
   }
}
