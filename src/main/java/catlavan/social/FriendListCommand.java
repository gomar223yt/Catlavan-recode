package catlavan.social;

import catlavan.util.StringPredicate;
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

public class FriendListCommand implements Command {
   List friendEntries = new ArrayList();
   String FILE_PATH;
   static File listFile;
   String LINE_SEPARATOR;

   public void clearList() {
      this.friendEntries.clear();
      this.saveToFile();
   }

   public List getList() {
      return this.friendEntries;
   }

   public static void init() {
      listFile = new File(西ж.getInstance().gameDir, FILE_PATH);
   }

   public void add(String var1) {
      this.friendEntries.add(new StringPredicate(var1));
      this.saveToFile();
   }

   private void loadFromFile() {
      BufferedReader var1 = new BufferedReader(new InputStreamReader(new DataInputStream(new FileInputStream(listFile.getAbsolutePath()))));

      String var2;
      while ((var2 = var1.readLine()) != null) {
         this.friendEntries.add(new StringPredicate(var2));
      }

      var1.close();
   }

   public void saveToFile() {
      StringBuilder var1 = new StringBuilder();
      this.friendEntries.forEach(var1x -> var1.append(var1x.getValue()).append(LINE_SEPARATOR));
      Files.write(listFile.toPath(), var1.toString().getBytes());
   }

   public void remove(String var1) {
      this.friendEntries.removeIf(var1x -> var1x.getValue().equalsIgnoreCase(var1));
      this.saveToFile();
   }

   public void loadOrCreate() {
      if (!listFile.exists()) {
         listFile.createNewFile();
      } else {
         this.loadFromFile();
      }
   }

   public boolean contains(String var1) {
      return this.friendEntries.stream().anyMatch(var1x -> var1x.getValue().equals(var1));
   }
}
