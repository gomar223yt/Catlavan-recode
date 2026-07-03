package catlavan.social;

import com.mojang.brigadier.Command;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import sg.西ж;

public class StaffListCommand implements Command {
   List staffEntries;
   String FILE_PATH;
   static File field_ioFile;
   String LINE_SEPARATOR;

   public static void init() {
      staffEntries = new ArrayList();
      field_ioFile = new File(西ж.getInstance().gameDir, FILE_PATH);
   }

   public boolean contains(String var1) {
      return staffEntries.stream().anyMatch(var1x -> var1x.equals(var1));
   }

   public List getList() {
      return staffEntries;
   }

   private void clear() {
      BufferedReader var1 = new BufferedReader(new InputStreamReader(new DataInputStream(new FileInputStream(field_ioFile.getAbsolutePath()))));

      String var2;
      while ((var2 = var1.readLine()) != null) {
         staffEntries.add(var2);
      }

      var1.close();
   }

   public void saveToFile() {
      StringBuilder var1 = new StringBuilder();
      staffEntries.forEach(var1x -> var1.append(var1x).append(LINE_SEPARATOR));
      Files.write(field_ioFile.toPath(), var1.toString().getBytes());
   }

   public void loadOrCreate() {
      if (!field_ioFile.exists()) {
         field_ioFile.createNewFile();
      } else {
         this.clear();
      }
   }

   public void remove(String var1) {
      staffEntries.removeIf(var1x -> var1x.equalsIgnoreCase(var1));
      this.saveToFile();
   }

   public void loadFromFile() {
      staffEntries.clear();
      this.saveToFile();
   }

   public String findEntry(String var1) {
      return staffEntries.stream().filter(var1x -> var1x.equals(var1)).findFirst().get();
   }

   public void add(String var1) {
      staffEntries.add(var1);
      this.saveToFile();
   }
}
