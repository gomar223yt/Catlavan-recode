package catlavan.util;

import sg.ЖБ;
import sg.Я3;
import sg.пВ;

public interface GlfwCallbackRegistry extends пВ {
   Я3 instance;
   ЖБ buffer;

   static void init() {
      instance = Я3.getInstance();
      buffer = instance.getBuffer();
   }
}
