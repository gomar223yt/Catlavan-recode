package catlavan.config;

import catlavan.util.McContextHolder;
import java.util.ArrayList;
import java.util.Arrays;

public class SettingsHolder implements McContextHolder {
   ArrayList settings = new ArrayList();

   public final void addSettings(AbstractModuleSetting... var1) {
      this.settings.addAll(Arrays.asList(var1));
   }
}
