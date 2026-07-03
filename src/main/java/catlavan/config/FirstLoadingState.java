package catlavan.config;

import com.mojang.brigadier.Command;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import sg.西ж;

public class FirstLoadingState implements Command {
   String TRUE_VALUE;
   boolean isFirstLaunch;
   String FALSE_VALUE;
   String LINE_SEPARATOR;
   static File stateFile;
   String FILE_PATH;
   String TRUE_MARKER;

   public void setState(boolean var1) {
      String var2 = "";
      if (var1) {
         var2 = TRUE_VALUE;
         isFirstLaunch = true;
      } else {
         var2 = FALSE_VALUE;
         isFirstLaunch = false;
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(var2).append(LINE_SEPARATOR);
      Files.write(stateFile.toPath(), var3.toString().getBytes());
   }

   public void initFile() {
      if (!stateFile.exists()) {
         stateFile.createNewFile();
      } else {
         this.readStateFromFile();
      }
   }

   public static void setup() {
      stateFile = new File(西ж.getInstance().gameDir, FILE_PATH);
      isFirstLaunch = false;
   }

   private void readStateFromFile() {
      BufferedReader var1 = new BufferedReader(new InputStreamReader(new DataInputStream(new FileInputStream(stateFile.getAbsolutePath()))));

      String var2;
      while ((var2 = var1.readLine()) != null) {
         if (var2.contains(TRUE_MARKER)) {
            isFirstLaunch = true;
         }
      }

      var1.close();
   }
}
