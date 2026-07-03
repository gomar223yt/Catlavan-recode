package catlavan.gui.hud;

import catlavan.util.McContextHolder;

public class ChangelogEntryProvider implements McContextHolder {
   static String FIRST_RELEASE_MESSAGE = "В этот день релизнулась первая версия котлавана";

   public static String[] getChangelogLines(String var0) {
      String var1 = FIRST_RELEASE_MESSAGE;
      return new String[]{var1};
   }
}
