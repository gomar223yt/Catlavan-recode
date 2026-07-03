package catlavan.util;

import java.util.function.Function;
import sg.Я4;

public class KeyInputUtil implements Function {
   public static boolean isKeyDown(int var0, boolean var1) {
      return var0 != 0 && Я4.isKeyDown(McContextHolder.mc.getMainWindow().getHandle(), var0) && (McContextHolder.mc.currentScreen == null || !var1);
   }
}
