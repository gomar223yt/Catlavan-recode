package catlavan.gui.hud;

import catlavan.util.McContextHolder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import sg.西ж;

public class DraggablePositionManager implements McContextHolder {
   static HashMap positions;
   String filePath;
   static File configFile;
   static Gson gson;

   public static void init() {
      positions = new HashMap();
      configFile = new File(西ж.getInstance().gameDir, filePath);
      gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
   }

   public static void save() {
      if (!configFile.exists()) {
         configFile.getParentFile().mkdirs();
      }

      Files.writeString(configFile.toPath(), gson.toJson(positions.values()));
   }

   public static void load() {
      if (!configFile.exists()) {
         configFile.getParentFile().mkdirs();
      } else {
         DraggableHudElement[] var0 = (DraggableHudElement[])gson.fromJson(Files.readString(configFile.toPath()), DraggableHudElement[].class);

         for (DraggableHudElement var4 : var0) {
            if (var4 == null) {
               return;
            }

            DraggableHudElement var5 = (DraggableHudElement)positions.get(var4.getCategory());
            if (var5 != null) {
               var5.setX(var4.getY());
               var5.setHeight(var4.getSavedHeight());
               positions.put(var4.getCategory(), var5);
            }
         }
      }
   }
}
