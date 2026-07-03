package catlavan.config;

import java.lang.constant.Constable;
import sg.ъI;

// $VF: synthetic class
class SettingTypeSwitchTable implements Constable, Comparable {
   int[] ORDINAL_MAP;

   public static void init() {
      ORDINAL_MAP = new int[ъI.values().length];
      ORDINAL_MAP[ъI.BOOLEAN_OPTION.ordinal()] = 1;
      ORDINAL_MAP[ъI.SLIDER_SETTING.ordinal()] = 2;
      ORDINAL_MAP[ъI.MODE_SETTING.ordinal()] = 3;
      ORDINAL_MAP[ъI.COLOR_SETTING.ordinal()] = 4;
      ORDINAL_MAP[ъI.MULTI_BOX_SETTING.ordinal()] = 5;
      ORDINAL_MAP[ъI.BIND_SETTING.ordinal()] = 6;
      ORDINAL_MAP[ъI.STRING_SETTING.ordinal()] = 7;
   }
}
