package catlavan.manager;

import catlavan.util.PrimitiveCodecInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KeybindListenerList implements PrimitiveCodecInterface {
   static List listeners;
   static boolean flushed = true;

   public static void init() {
      listeners = Collections.synchronizedList(new ArrayList());
      flushed = false;
   }

   protected static void method4608(PrimitiveCodecInterface var0) {
      if (!flushed) {
         listeners.add(var0);
      } else {
         var0.log();
      }
   }

   public static void flush() {
      if (!flushed) {
         for (PrimitiveCodecInterface var1 : listeners) {
            var1.log();
         }

         flushed = true;
      }
   }
}
