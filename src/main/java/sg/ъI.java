package sg;

import java.lang.constant.Constable;

public enum ъI implements Constable, Comparable {
   static ъI[] $VALUES = new ъI[]{
      ъI.BOOLEAN_OPTION, ъI.SLIDER_SETTING, ъI.STRING_SETTING, ъI.MODE_SETTING, ъI.MULTI_BOX_SETTING, ъI.COLOR_SETTING, ъI.BIND_SETTING, ъI.BUTTON_SETTING
   };
   ъI BOOLEAN_OPTION;
   ъI SLIDER_SETTING;
   ъI STRING_SETTING;
   ъI MODE_SETTING;
   ъI MULTI_BOX_SETTING;
   ъI COLOR_SETTING;
   ъI BIND_SETTING;
   ъI BUTTON_SETTING;

   public static void икн() {
      BOOLEAN_OPTION = new ъI();
      SLIDER_SETTING = new ъI();
      STRING_SETTING = new ъI();
      MODE_SETTING = new ъI();
      MULTI_BOX_SETTING = new ъI();
      COLOR_SETTING = new ъI();
      BIND_SETTING = new ъI();
      BUTTON_SETTING = new ъI();
      $VALUES = $values();
   }
}
