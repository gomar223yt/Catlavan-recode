package catlavan.gui.clickgui;

import catlavan.util.ColorTheme;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ColorPresetManager {
   List presets = new ArrayList();
   static String NAME_RED = "Красный цвет";
   static String NAME_BLUE = "Синий";
   static String NAME_COLORFUL = "Цветной";
   static String NAME_SUNSET = "Закат солнца";
   static String NAME_FOGGY = "Туманный";
   static String NAME_BLUE_GREEN = "Синий-зелёный";
   static String NAME_BLUE_AZURE = "Синий-голубой";
   static String NAME_BLUE_PIGEON = "Синий-голубой";
   static String NAME_VIOLET_BLUE = "Фиолетово-голубой";
   static String NAME_VIOLET_DARK = "Фиолетово-синий";
   static String NAME_BLUE2 = "Синий";
   static String NAME_GREEN = "Зелёный";
   static String NAME_PRETTY = "Красивый";
   static String NAME_BLOOD_MOON = "Кровавая-луна";
   static String NAME_CUSTOM = "Кастомный цвет";
   ColorTheme selectedPreset = null;

   public void method1723() {
      this.presets.add(new ColorTheme(NAME_RED, new Color(183, 17, 17, 255).getRGB(), new Color(141, 22, 22, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLUE, new Color(18, 134, 216, 255).getRGB(), new Color(18, 134, 216, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_COLORFUL, new Color(227, 20, 210, 255).getRGB(), new Color(17, 124, 199, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_SUNSET, new Color(234, 130, 12, 255).getRGB(), new Color(227, 185, 18, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_FOGGY, new Color(24, 148, 215, 255).getRGB(), new Color(23, 218, 70, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLUE_GREEN, new Color(55, 211, 19, 255).getRGB(), new Color(20, 130, 222, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLUE_AZURE, new Color(8, 184, 248, 255).getRGB(), new Color(16, 117, 232, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLUE_PIGEON, new Color(19, 222, 22, 255).getRGB(), new Color(28, 227, 21, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_VIOLET_BLUE, new Color(168, 16, 229, 255).getRGB(), new Color(25, 146, 192, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_VIOLET_DARK, new Color(168, 16, 229, 255).getRGB(), new Color(18, 90, 225, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLUE2, new Color(32, 150, 213, 255).getRGB(), new Color(32, 150, 213, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_GREEN, new Color(30, 193, 38, 255).getRGB(), new Color(30, 193, 38, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_PRETTY, new Color(118, 172, 215, 255).getRGB(), new Color(241, 95, 233, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_BLOOD_MOON, new Color(224, 20, 20, 255).getRGB(), new Color(232, 232, 232, 255).getRGB()));
      this.presets.add(new ColorTheme(NAME_CUSTOM, new Color(0, 127, 255, 255).getRGB(), new Color(2, 109, 255, 255).getRGB()));
      this.selectedPreset = (ColorTheme)this.presets.get(0);
   }

   public ColorTheme getSelectedPreset() {
      return this.selectedPreset;
   }

   public void setSelectedPreset(ColorTheme var1) {
      this.selectedPreset = var1;
   }
}
