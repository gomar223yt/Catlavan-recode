package catlavan.util;

import com.google.gson.internal.ObjectConstructor;
import java.util.ArrayList;
import java.util.List;
import sg.ЖБ;
import sg.Я3;
import sg.бщ;
import sg.пЪ;
import sg.西ж;

public interface McContextHolder extends ObjectConstructor {
   Я3 tessellator;
   ЖБ buffer;
   西ж mc;
   пЪ mainWindow;
   бщ fontRenderer;
   List taskQueue;

   static void init() {
      tessellator = Я3.getInstance();
      buffer = tessellator.getBuffer();
      mc = 西ж.getInstance();
      mainWindow = mc.getMainWindow();
      fontRenderer = mc.fontRenderer;
      taskQueue = new ArrayList();
   }

   static void updatePlayerList() {
      taskQueue.clear();
   }

   default void enqueue(Runnable var1) {
      taskQueue.add(var1);
   }
}
