package catlavan.config;

import catlavan.util.McContextHolder;
import java.io.File;
import sg.西ж;

public class DirectoryManager implements McContextHolder {
   static File configDir;
   String DIR_NAME;

   public static void createDir() {
      if (!configDir.exists()) {
         configDir.mkdir();
      }
   }

   public static void init() {
      configDir = new File(西ж.getInstance().gameDir, DIR_NAME);
   }
}
