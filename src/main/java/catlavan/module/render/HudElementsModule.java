package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ColorSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.gui.hud.CatlavanHudElement;
import catlavan.gui.hud.CooldownsHud;
import catlavan.gui.hud.KeybindsHudElement;
import catlavan.gui.hud.NotificationRenderer;
import catlavan.gui.hud.PotionHudElement;
import catlavan.gui.hud.StaffListWidget;
import catlavan.gui.hud.TargetHudElement;
import catlavan.module.Module;
import catlavan.module.combat.TargetComparator;
import catlavan.util.ClientInitializer;
import catlavan.util.McContextHolder;
import catlavan.util.UiScaleUtil;
import sg.жм;
import sg.西ж;

public class HudElementsModule extends Module implements McContextHolder {
   static MultiBoxSetting elementGroup;
   PotionHudElement watermarkElement;
   StaffListWidget keybindsElement;
   static 西ж mc;
   CatlavanHudElement potionsListElement;
   KeybindsHudElement keybindsHudElement;
   TargetHudElement targetHudElement;
   CooldownsHud notificationsElement;
   static BooleanSetting hideInfoSetting;
   static ColorSetting clientColorSetting;
   static String elementsCategoryRu;
   static float watermarkX = 6.0F;
   static float watermarkY = 6.0F;
   static String watermarkName;
   static float keybindsX = 6.0F;
   static float keybindsY = 350.0F;
   static String keybindsName;
   static float potionsX = 6.0F;
   static float potionsY = 150.0F;
   static String staffListName;
   static float staffListX = 6.0F;
   static float staffListY = 250.0F;
   static String targetHudName;
   static float targetHudX = 200.0F;
   static float targetHudY = 6.0F;
   static String notificationsName;
   static float notificationsX = 6.0F;
   static float notificationsY = 220.0F;
   String elementsCategoryName;
   String elementsLabelEn;
   String watermarkLabel;
   String keybindsLabel;
   String potionsListLabel;
   String staffListLabel;
   String targetHudLabel;
   String notificationsLabel;
   String cooldownsLabel;
   String hideInfoLabelRu;
   String hideInfoLabelEn;
   String clientColorLabelRu;
   String clientColorLabelEn;
   String cooldownsName;
   String cooldownsX_label;
   String cooldownsY_label;
   String hideInfoDesc;
   String viewInfoDesc;
   String clientColorTitleRu;
   String clientColorTitleEn;
   int defaultClientColor;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         жм var2 = (жм)var1;
         if (elementGroup.isCheckedByIndex(2)) {
            this.watermarkElement.onGameTick(var2);
         }

         if (elementGroup.isCheckedByIndex(3)) {
            this.keybindsElement.onGameTick(var2);
         }
      }

      if (var1 instanceof TargetComparator) {
         TargetComparator var5 = (TargetComparator)var1;
         float var3 = UiScaleUtil.getScale();
         mc.gameRenderer.setupOverlayRendering(var3);
         if (elementGroup.isCheckedByIndex(0)) {
            this.potionsListElement.render(var5);
         }

         if (elementGroup.isCheckedByIndex(1)) {
            this.keybindsHudElement.render(var5);
         }

         if (elementGroup.isCheckedByIndex(2)) {
            this.watermarkElement.render(var5);
         }

         if (elementGroup.isCheckedByIndex(3)) {
            this.keybindsElement.render(var5);
         }

         if (elementGroup.isCheckedByIndex(4)) {
            this.targetHudElement.render(var5);
         }

         if (elementGroup.isCheckedByIndex(5)) {
            NotificationRenderer.render(var5.range);
         }

         if (elementGroup.isCheckedByIndex(6)) {
            this.notificationsElement.render(var5);
         }

         mc.gameRenderer.setupOverlayRendering();
      }
   }

   public HudElementsModule() {
      this.addSettings(new AbstractModuleSetting[]{elementGroup, hideInfoSetting, clientColorSetting});
      this.potionsListElement = new CatlavanHudElement(ClientInitializer.registerHudElement(this, elementsCategoryRu, watermarkX, watermarkY));
      this.keybindsHudElement = new KeybindsHudElement(ClientInitializer.registerHudElement(this, watermarkName, keybindsX, keybindsY));
      this.watermarkElement = new PotionHudElement(ClientInitializer.registerHudElement(this, keybindsName, potionsX, potionsY));
      this.keybindsElement = new StaffListWidget(ClientInitializer.registerHudElement(this, staffListName, staffListX, staffListY));
      this.targetHudElement = new TargetHudElement(ClientInitializer.registerHudElement(this, targetHudName, targetHudX, targetHudY));
      this.notificationsElement = new CooldownsHud(ClientInitializer.registerHudElement(this, notificationsName, notificationsX, notificationsY));
   }

   public static void initStatic() {
      elementGroup = new MultiBoxSetting(
         elementsCategoryName,
         elementsLabelEn,
         new BooleanSetting(watermarkLabel, true, keybindsLabel),
         new BooleanSetting(potionsListLabel, true, staffListLabel),
         new BooleanSetting(targetHudLabel, true, notificationsLabel),
         new BooleanSetting(cooldownsLabel, true, hideInfoLabelRu),
         new BooleanSetting(hideInfoLabelEn, true, clientColorLabelRu),
         new BooleanSetting(clientColorLabelEn, true, cooldownsName),
         new BooleanSetting(cooldownsX_label, true, cooldownsY_label)
      );
      hideInfoSetting = new BooleanSetting(hideInfoDesc, false, viewInfoDesc).setSupplier(() -> elementGroup.isCheckedByIndex(0));
      clientColorSetting = new ColorSetting(clientColorTitleRu, clientColorTitleEn, defaultClientColor);
   }
}
