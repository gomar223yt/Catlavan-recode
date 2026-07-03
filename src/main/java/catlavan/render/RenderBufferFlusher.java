package catlavan.render;

import java.util.function.Predicate;
import sg.ЧН;
import sg.西ж;

public class RenderBufferFlusher implements Predicate {
   static boolean flushEnabled = true;
   static 西ж minecraft;

   public static void flushBuffers() {
      if (flushEnabled) {
         ЧН var0 = minecraft.getRenderTypeBuffers();
         var0.getBufferSource().flushRenderBuffers();
         var0.getCrumblingBufferSource().flushRenderBuffers();
      }
   }

   public static void init() {
      flushEnabled = true;
      minecraft = 西ж.getInstance();
   }

   public static boolean setFlushEnabled(boolean var0) {
      boolean var1 = flushEnabled;
      flushEnabled = var0;
      return var1;
   }

   public static boolean isFlushEnabled() {
      return flushEnabled;
   }
}
