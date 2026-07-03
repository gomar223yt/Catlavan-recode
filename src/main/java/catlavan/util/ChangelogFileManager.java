package catlavan.util;

import com.mojang.brigadier.Command;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import sg.西ж;

public class ChangelogFileManager implements Command {
   static File FILE;
   boolean initialized;
   String FILE_PATH;
   String lastLine;
   String LINE_SEPARATOR;

   public void writeLine(String var1) {
      this.appendAndSave(var1);
   }

   public void loadOrCreate() {
      if (!FILE.exists()) {
         FILE.createNewFile();
      } else {
         this.readLastLine();
      }
   }

   public static void staticInit() {
      initialized = false;
      FILE = new File(西ж.getInstance().gameDir, FILE_PATH);
   }

   public boolean matchesLastLine(String var1) {
      return lastLine.equals(var1);
   }

   private void readLastLine() {
      BufferedReader var1 = new BufferedReader(new InputStreamReader(new DataInputStream(new FileInputStream(FILE.getAbsolutePath()))));

      String var2;
      while ((var2 = var1.readLine()) != null) {
         lastLine = var2;
      }

      var1.close();
   }

   public void appendAndSave(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1).append(LINE_SEPARATOR);
      lastLine = var1;
      Files.write(FILE.toPath(), var2.toString().getBytes());
   }
}
