package catlavan.module;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ColorSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.config.SettingTypeSwitchTable;
import catlavan.config.SettingsHolder;
import catlavan.config.StringSetting;
import catlavan.event.Event;
import catlavan.event.EventBus;
import catlavan.gui.hud.NotificationRenderer;
import catlavan.util.BooleanRunnable;
import catlavan.util.McContextHolder;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import sg.Ж必;
import sg.ТЙ;
import sg.Ыи;
import sg.Ю9;
import sg.ъЬ;
import sg.西ж;

public abstract class Module extends SettingsHolder implements McContextHolder {
   ТЙ enableAnimator;
   static String JSON_KEY_BIND = "bind";
   int keyBind;
   static String JSON_KEY_STATE = "state";
   boolean enabled;
   ArrayList settings;
   Ыи category = this.getClass().getAnnotation(Ыи.class);
   String description;
   String name;
   Ю9 annotation;
   String JSON_HAS_BIND;
   String JSON_GET_BIND;
   String JSON_HAS_STATE;
   String JSON_GET_STATE_BL;
   String JSON_GET_STATE_NBL;
   static 西ж mc;

   protected void onEnable() {
      this.enableAnimator.8(ъЬ.FORWARDS);
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(JSON_KEY_BIND, this.keyBind);
      var1.addProperty(JSON_KEY_STATE, this.enabled);

      for (AbstractModuleSetting var3 : this.settings) {
         String var4 = var3.displayName;
         switch (SettingTypeSwitchTable.ORDINAL_MAP[var3.getType().ordinal()]) {
            case 1:
               var1.addProperty(var4, ((BooleanSetting)var3).getValue());
               break;
            case 2:
               var1.addProperty(var4, ((FloatSliderSetting)var3).get().floatValue());
               break;
            case 3:
               var1.addProperty(var4, ((ModeSetting)var3).getIndex());
               break;
            case 4:
               var1.addProperty(var4, ((ColorSetting)var3).getRgbColor());
               break;
            case 5:
               ((MultiBoxSetting)var3).checkboxList.forEach(var1x -> var1.addProperty(var1x.getDisplayName(), var1x.getValue()));
               break;
            case 6:
               var1.addProperty(var4, ((BindSetting)var3).getKeyCode());
               break;
            case 7:
               var1.addProperty(var4, ((StringSetting)var3).getValue());
         }
      }

      return var1;
   }

   protected void onDisable() {
      this.enableAnimator.8(ъЬ.BACKWARDS);
   }

   public void setEnabledSilent(boolean var1) {
      this.enabled = var1;
   }

   public Module() {
      this.enableAnimator = new Ж必(200, 1.0, ъЬ.BACKWARDS);
      this.description = this.category.description();
      this.name = this.category.name();
      this.annotation = this.category.category();
      this.enabled = false;
      this.keyBind = this.category.key();
   }

   public void fromJson(JsonObject var1, boolean var2) {
      if (var1 != null) {
         if (var1.has(JSON_HAS_BIND)) {
            this.keyBind = var1.get(JSON_GET_BIND).getAsInt();
         }

         if (var1.has(JSON_HAS_STATE)) {
            if (var2) {
               this.setEnabledSilent(var1.get(JSON_GET_STATE_BL).getAsBoolean());
            } else {
               this.setEnabled(var1.get(JSON_GET_STATE_NBL).getAsBoolean());
            }
         }

         for (AbstractModuleSetting var4 : this.settings) {
            String var5 = var4.getDisplayName();
            if (var1.has(var5) || var4 instanceof MultiBoxSetting) {
               switch (SettingTypeSwitchTable.ORDINAL_MAP[var4.getType().ordinal()]) {
                  case 1:
                     ((BooleanSetting)var4).setValue(var1.get(var5).getAsBoolean());
                     break;
                  case 2:
                     ((FloatSliderSetting)var4).setValue((float)var1.get(var5).getAsDouble());
                     break;
                  case 3:
                     ((ModeSetting)var4).setIndex(var1.get(var5).getAsInt());
                     break;
                  case 4:
                     ((ColorSetting)var4).setRgbColor(var1.get(var5).getAsInt());
                     break;
                  case 5:
                     ((MultiBoxSetting)var4)
                        .checkboxList
                        .forEach(var1x -> var1x.setValue(var1.get(var1x.getDisplayName()) != null && var1.get(var1x.getDisplayName()).getAsBoolean()));
                     break;
                  case 6:
                     ((BindSetting)var4).setKeyCode(var1.get(var5).getAsInt());
                     break;
                  case 7:
                     ((StringSetting)var4).setValue(var1.get(var5).getAsString());
               }
            }
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      if (mc.player != null && mc.world != null) {
         if (!var1) {
            this.onDisable();
         } else {
            this.onEnable();
         }

         this.enabled = var1;
      }
   }

   public abstract void onEvent(Event var1);

   public void toggle() {
      if (mc.player != null && mc.world != null) {
         this.enabled = !this.enabled;
         if (!this.enabled) {
            this.onDisable();
            NotificationRenderer.pushModuleNotification(Xe8.зз<"makeConcatWithConstants">(this.name), 1300, false, this.annotation.Я7());
         } else {
            this.onEnable();
            NotificationRenderer.pushModuleNotification(Xe8.зб<"makeConcatWithConstants">(this.name), 1900, true, this.annotation.Я7());
         }

         EventBus.post(new BooleanRunnable(this.enabled));
      }
   }

   static {
      ИК = "Module \u0001 disabled";
      Ит = "Module \u0001 enabled";
   }
}
