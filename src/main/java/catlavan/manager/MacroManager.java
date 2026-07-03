package catlavan.manager;

import catlavan.util.McContextHolder;
import catlavan.util.NamedPredicate;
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

public class MacroManager implements Command {
   static File field_ioFile;
   String splitDelimiter;
   String splitDelimiter2;
   List macros = new ArrayList();
   String macrosFilePath;
   String saveDelimiter;
   String lineSeparator;

   private void loadFromFile() {
      FileInputStream var1 = new FileInputStream(field_ioFile.getAbsolutePath());
      BufferedReader var2 = new BufferedReader(new InputStreamReader(new DataInputStream(var1)));

      String var3;
      while ((var3 = var2.readLine()) != null) {
         String var4 = var3.trim();
         String var5 = var4.split(splitDelimiter)[0];
         String var6 = var4.split(splitDelimiter2)[1];
         this.macros.add(new NamedPredicate(var5, Integer.parseInt(var6)));
      }

      var2.close();
   }

   public List getMacros() {
      return this.macros;
   }

   public void removeMacroByKey(int var1) {
      this.macros.removeIf(var1x -> var1x.getValue() == var1);
      this.saveToFile();
   }

   public void addMacro(NamedPredicate var1) {
      this.macros.add(var1);
      this.saveToFile();
   }

   public static void initFile() {
      field_ioFile = new File(西ж.getInstance().gameDir, macrosFilePath);
   }

   public void executeMacroByKey(int var1) {
      this.macros.stream().filter(var1x -> var1x.getValue() == var1).forEach(var0 -> {
         String var1x = var0.getName().trim();
         McContextHolder.mc.player.sendChatMessage(var1x);
      });
   }

   public void loadOrCreate() {
      if (!field_ioFile.exists()) {
         field_ioFile.createNewFile();
      } else {
         this.loadFromFile();
      }
   }

   public void saveToFile() {
      StringBuilder var1 = new StringBuilder();
      this.macros
         .forEach(var1x -> var1.append(var1x.getName()).append(saveDelimiter).append(String.valueOf(var1x.getValue()).toUpperCase()).append(lineSeparator));
      Files.write(field_ioFile.toPath(), var1.toString().getBytes());
   }
}
