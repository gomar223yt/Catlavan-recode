package catlavan.gui.hud;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.module.combat.KillAuraModule;
import catlavan.module.combat.TargetComparator;
import catlavan.render.GlStateManager;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.render.RenderUtil;
import catlavan.render.ScissorUtil;
import catlavan.render.ShaderManager;
import catlavan.util.AnimationUtil;
import catlavan.util.BackOutEasing;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ClientInitializer;
import catlavan.util.ColorUtil;
import catlavan.util.KeyBindingRegistry;
import catlavan.util.McContextHolder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.joml.Vector4i;
import sg.lЭ;
import sg.lЮ;
import sg.ИА;
import sg.Иц;
import sg.М3;
import sg.ТЙ;
import sg.УХ;
import sg.Фн;
import sg.Х6;
import sg.Хы;
import sg.Ю9;
import sg.а诶;
import sg.до;
import sg.ж1;
import sg.кШ;
import sg.мЕ;
import sg.ск;
import sg.сс;
import sg.ф9;
import sg.хЛ;
import sg.ъЬ;
import sg.必西;
import sg.西ж;

public class HudRenderer extends Module implements McContextHolder {
   String settingGroupNameRu;
   String settingGroupNameEn;
   String armorHudNameRu;
   String armorHudNameEn;
   String targetHudNameRu;
   String targetHudNameEn;
   String logoNameRu;
   String logoNameEn;
   String keybindsNameRu;
   String keybindsNameEn;
   String speedNameRu;
   String speedNameEn;
   String coordsNameRu;
   String coordsNameEn;
   String notificationsNameRu;
   String notificationsNameEn;
   String effectsNameRu;
   String effectsNameEn;
   String staffNameRu;
   String staffNameEn;
   String bindItemsNameRu;
   String bindItemsNameEn;
   String cooldownsNameRu;
   String cooldownsNameEn;
   MultiBoxSetting mainSettingsGroup;
   String armorInTargetHudNameRu;
   String armorInTargetHudNameEn;
   BooleanSetting armorInTargetHudSetting;
   String disableNotificationsNameRu;
   String disableNotificationsNameEn;
   BooleanSetting disableNotificationsSetting;
   String notificationsFromNameRu;
   String notificationsFromNameEn;
   String staffsSourceNameRu;
   String staffsSourceNameEn;
   String potionsSourceNameRu;
   String potionsSourceNameEn;
   MultiBoxSetting notifSettingsGroup;
   西ж mc;
   String speedFormatString;
   double speedMultiplier;
   String coordsCheckName;
   float speedCoordOffsetY;
   float speedPosX;
   float speedOffsetY;
   float logoBgPosX;
   float logoBgPosY;
   float logoBgWidth;
   float logoBarCurrentWidth;
   float logoBgHeight;
   DraggableHudElement logoBarPanel;
   float logoBgCornerRadius;
   String logoLabelText;
   float logoLabelOffsetY;
   float logoLabelGap;
   float logoClientNameOffsetY;
   String clientName;
   float logoClientNamePosOffset;
   float logoSepOffsetX;
   float logoSepWidth;
   float logoSepOffsetY;
   String logoQLabel;
   float logoQLabelOffsetY;
   float logoQLabelGap;
   String logoVersionPlaceholder;
   float logoPidorOffsetX;
   float logoPidorOffsetY;
   String logoJLabel;
   float logoJLabelOffsetY;
   float logoJLabelGap;
   float logoFpsOffsetY;
   float logoFpsGap;
   float logoFpsLabelOffsetY;
   String logoFpsLabel;
   float logoFpsLabelOffsetY2;
   DraggableHudElement field_LsgI8;
   float bindItemsSlotSize;
   float bindItemsCornerRadius;
   float bindItemsBorderRadius;
   float bindItemsIconOffsetX;
   float bindItemsIconOffsetY;
   float bindItemsIconScale;
   float bindItemsCountOffsetX;
   float bindItemsCountOffsetY;
   float bindItemsTimeOffsetY;
   DraggableHudElement staffHudPanel;
   float staffHudDefaultPosX;
   float staffHudDefaultPosY;
   float staffHudCornerRadius;
   float staffHudAlpha;
   float staffHudFadeSpeed;
   Map staffEntryAnimMap;
   float staffHudCurrentWidth;
   float staffHudCurrentHeight;
   float staffHudDividerWidth;
   float staffHudDividerOffsetX;
   float staffHudDividerOffsetY;
   String staffHudTitle;
   float staffHudTitleOffsetX;
   float staffHudTitleOffsetY;
   float staffHudTitlePosY;
   String staffHudRightLabel;
   float staffHudRightLabelOffsetX;
   float staffHudRightLabelOffsetY;
   float staffHudRightLabelPosY;
   float staffHudEntryStartY;
   float staffHudEntryFadeSpeed;
   float staffHudEntryOffsetX;
   float staffHudAvatarSize;
   String staffHudDefaultAvatarUuid;
   float staffHudNameOffsetX;
   float staffHudAvatarMarginRight;
   float staffHudSepOffsetY;
   float staffHudRoleOffsetX;
   float staffHudRoleOffsetY;
   float staffHudTimeBoxOffsetX;
   float staffHudTimeBoxHeight;
   float staffHudTimeBoxGap;
   float staffHudTimeTextOffsetY;
   float staffHudTimeBoxBorderRadius;
   float staffHudTimeTextPosY;
   float staffHudOverflowOffset;
   float staffHudRowSpacing;
   float staffHudRowHeight;
   float staffHudHeightSpeed;
   float staffHudWidthSpeed;
   ТЙ targetAnim;
   String categoryCombatLetter;
   String categoryMovementLetter;
   String categoryPlayerLetter;
   String categoryMiscLetter;
   String categoryVisualsLetter;
   String categoryDefaultLetter;
   DraggableHudElement targetHudPanel;
   float targetHudPanelWidth;
   ск currentTarget;
   double targetAnimValue;
   float targetBgCornerRadius;
   float targetAlphaFactor;
   float targetInnerPadding;
   float targetIconBorderRadius;
   String targetNameFallback;
   float targetIconWidthFactor;
   float targetInfoOffsetX;
   float targetInfoOffsetY1;
   float targetInfoOffsetY2;
   float targetHealthAnimValue;
   float targetHealthBarAnimSpeed;
   float targetAbsorbAnimValue;
   float targetAbsorbAnimSpeed;
   float targetNameOffsetY;
   float targetNameRightEdge;
   float targetNameClipOffset;
   String targetHpLabel;
   float targetHpThreshold;
   float targetHpMaxThreshold;
   String targetHpUnknownText;
   float targetHpLabelOffsetY;
   float targetArmorIconSize;
   float targetArmorIconOffset;
   float targetArmorIconX;
   float targetArmorIconOffsetY;
   float targetPanelRightEdge;
   String shaderUniformLocation;
   String shaderUniformSize;
   String shaderUniformTexture;
   String shaderUniformRadius;
   String shaderUniformAlpha;
   String shaderUniformU;
   float shaderUValue;
   String shaderUniformV;
   float shaderVValue;
   String shaderUniformW;
   float shaderWValue;
   String shaderUniformH;
   float shaderHValue;
   String shaderUniformHurtColor;
   float avatarBorderRadius;
   float armorIconOffsetX;
   float armorIconOffsetY;
   float avatarHalfOffset;
   float visibilityThreshold;
   DraggableHudElement keybindsPanel;
   float keybindsPanelDefaultHeight;
   float keybindsCurrentHeight;
   float keybindsPanelDefaultWidth;
   float keybindsAnimFadeTime;
   float keybindsAlpha;
   float keybindsFadeSpeed;
   Map keybindEntryAnimMap;
   float keybindsCurrentWidth;
   float keybindsDividerWidth;
   float keybindsDividerOffsetX;
   float keybindsDividerOffsetY;
   String keybindsPanelTitle;
   float keybindsTitleOffsetX;
   float keybindsTitleOffsetY;
   String keybindsRightLabel;
   float keybindsRightLabelOffsetX;
   float keybindsRightLabelOffsetY;
   float keybindsRightLabelPosY;
   float keybindsEntryStartY;
   float keybindsEntryFadeSpeed;
   float keybindsCategoryOffsetX;
   float keybindsCategoryOffsetY;
   float keybindsSepWidth;
   float keybindsSepHeight;
   float keybindsSepWidthText;
   float keybindsSepOffsetX;
   float keybindsClipOffsetX;
   float keybindsTimeBoxOffsetX;
   float keybindsTimeBoxPosY;
   float keybindsTimeBoxWidth;
   float keybindsTimeBoxHeight;
   float keybindsTimeBoxCornerRadius;
   float keybindsTimeTextOffsetX;
   float keybindsTimeTextPosY;
   DraggableHudElement field_LsgI82;
   float potionHudDefaultPosX;
   float keybindsOverflowOffset;
   float keybindsRowHeight;
   float keybindsAlpha2;
   float keybindsRowSpacing;
   Map potionEntryAnimMap;
   float potionHudCurrentWidth;
   float potionHudCurrentHeight;
   float keybindsHeightSpeed;
   float keybindsWidthSpeed;
   float potionHudAnimSpeed;
   String potionHudTitle;
   float potionHudTitleOffsetX;
   float potionHudTitleOffsetY;
   String potionHudRightLabel;
   float potionHudRightLabelOffsetX;
   float potionHudRightLabelOffsetY;
   float potionHudRightLabelPosY;
   float potionHudEntryStartY;
   float potionHudFadeSpeed;
   float potionHudIconSize;
   float potionHudEntryOffsetX;
   float potionHudIconOffsetX;
   float potionHudTimeBoxWidth;
   float potionHudTimeBoxWidthGap;
   float potionHudTimeBoxOffsetX;
   float potionHudTimeBoxCornerRadius;
   float potionHudSepWidth;
   float potionHudSepOffsetX;
   float potionHudSepOffsetY;
   float potionHudIconSep;
   String potionHudAmplifierOneStr;
   float potionHudNameOffsetY;
   float potionHudAmplifierOffsetY;
   float potionHudOverflowOffset;
   float potionHudRowHeight;
   float potionHudHeightSpeed;
   float potionHudWidthSpeed;
   float hudVisibilityThreshold;
   String targetHudConfigKey;
   float targetHudScaleDivisorY;
   String keybindsConfigKey;
   float keybindsScaleDivisorX;
   float keybindsScaleDivisorY;
   String potionHudConfigKey;
   float potionHudScaleDivisorY;
   String staffHudConfigKey;
   float staffHudScaleDivisorX;
   float staffHudScaleDivisorY;
   String bindItemsConfigKey;
   float bindItemsScaleDivisorX;
   String logoConfigKey;
   float logoScaleDivisorX;
   String cooldownConfigKey;
   float cooldownScaleDivisorX;
   DraggableHudElement field_LsgI83;
   Map cooldownEntryAnimMap;
   float cooldownScaleDivisorY;
   float cooldownHudCurrentWidth;
   float cooldownHudDefaultWidth;
   float cooldownHudCurrentHeight;
   float cooldownHudDefaultHeight;
   float staffHudDefaultHeight;
   float staffHudDefaultWidth;
   float potionHudDefaultHeight;
   float potionHudDefaultWidth;
   float keybindsDefaultWidth;
   float keybindsDefaultHeight;
   float logoDefaultHeight;
   float logoDefaultWidth;
   float targetHudDefaultHeight;
   float keybindsAlpha3;
   float targetHudDefaultWidth;
   float cooldownFadeTime;
   float cooldownDividerOffsetX;
   float cooldownDividerOffsetY;
   String cooldownPanelTitle;
   float cooldownTitleOffsetX;
   float cooldownTitleOffsetY;
   float cooldownTitlePosY;
   String cooldownRightLabel;
   float cooldownRightLabelOffsetX;
   float cooldownRightLabelOffsetY;
   float cooldownEntryStartY;
   float cooldownEntryFadeSpeed;
   float cooldownIconOffsetX;
   float cooldownIconOffsetY;
   float cooldownIconScale;
   float cooldownSepSpacing;
   float cooldownIconGap;
   float cooldownTimerHeight;
   float cooldownTimerWidthGap;
   float cooldownTimerOffsetX;
   float cooldownTimerBorderRadius;
   float cooldownTimerOffsetY;
   float cooldownOverflowOffset;
   float cooldownRowHeight;
   float cooldownExtraHeight;
   float cooldownWidthAnimSpeed;
   float cooldownHeightAnimSpeed;
   float keybindsWidthAnimSpeed2;
   float keybindsHeightAnimSpeed2;

   public static void initSettings() {
      mainSettingsGroup = new MultiBoxSetting(
         settingGroupNameRu,
         settingGroupNameEn,
         new BooleanSetting(armorHudNameRu, true, armorHudNameEn),
         new BooleanSetting(targetHudNameRu, true, targetHudNameEn),
         new BooleanSetting(logoNameRu, true, logoNameEn),
         new BooleanSetting(keybindsNameRu, true, keybindsNameEn),
         new BooleanSetting(speedNameRu, true, speedNameEn),
         new BooleanSetting(coordsNameRu, true, coordsNameEn),
         new BooleanSetting(notificationsNameRu, true, notificationsNameEn),
         new BooleanSetting(effectsNameRu, true, effectsNameEn),
         new BooleanSetting(staffNameRu, true, staffNameEn),
         new BooleanSetting(bindItemsNameRu, true, bindItemsNameEn),
         new BooleanSetting(cooldownsNameRu, true, cooldownsNameEn)
      );
      armorInTargetHudSetting = new BooleanSetting(armorInTargetHudNameRu, false, armorInTargetHudNameEn)
         .setSupplier(() -> mainSettingsGroup.isCheckedByIndex(1));
      disableNotificationsSetting = new BooleanSetting(disableNotificationsNameRu, false, disableNotificationsNameEn);
      notifSettingsGroup = new MultiBoxSetting(
            notificationsFromNameRu,
            notificationsFromNameEn,
            new BooleanSetting(staffsSourceNameRu, false, staffsSourceNameEn),
            new BooleanSetting(potionsSourceNameRu, false, potionsSourceNameEn)
         )
         .setVisibilitySupplier(() -> disableNotificationsSetting.getValue());
   }

   public void renderSpeed(MatrixStack var1) {
      CustomFontRenderer var2 = FontManager.fontsSize18[12];
      double var3 = mc.player.getPosX() - mc.player.prevPosX;
      double var5 = mc.player.getPosZ() - mc.player.prevPosZ;
      double var7 = mc.player.getPosY() - mc.player.prevPosY;
      double var9 = Math.hypot(var3, var5);
      var9 = Math.hypot(var9, var7);
      String var11 = Xe8.я<"makeConcatWithConstants">(String.format(Locale.US, speedFormatString, var9 * speedMultiplier));
      float var12 = 0.0F;
      if (mainSettingsGroup.isCheckedByNameOnly(coordsCheckName)) {
         var12 = speedCoordOffsetY;
      }

      float var13 = speedPosX;
      float var14 = (float)mc.getMainWindow().getScaledHeight() - speedOffsetY + var12;
      var2.drawString(var1, var11, (double)var13, (double)var14, ColorUtil.method5926(255, 255, 255, 255));
   }

   public void renderLogoBar(MatrixStack var1) {
      float var2 = logoBgPosX;
      float var3 = logoBgPosY;
      float var4 = logoBgWidth;
      float var5 = this.logoBarCurrentWidth - var3 + var2;
      float var6 = logoBgHeight;
      this.logoBarPanel.setX(var3);
      this.logoBarPanel.setHeight(var4);
      this.logoBarPanel.setWidth(var5);
      this.logoBarPanel.setY(var6);
      float var7 = logoBgCornerRadius;
      drawBackground(var3, var4, var5, var6, var7);
      String var8 = logoLabelText;
      CustomFontRenderer var9 = FontManager.fontsSize20[15];
      float var10 = var3 + var2;
      float var11 = var4 + var6 / 2.0F;
      var9.drawString(var1, var8, (double)var10, (double)(var11 - logoLabelOffsetY), -1);
      float var12 = var10 + var9.measureStringWidth(var8) + logoLabelGap;
      float var13 = var4 + var6 / 2.0F - logoClientNameOffsetY;
      CustomFontRenderer var14 = FontManager.fontsSize18[13];
      String var15 = clientName;
      var14.drawString(var1, var15, (double)var12, (double)(var13 + logoClientNamePosOffset), -1);
      float var16 = logoSepOffsetX;
      float var17 = logoSepWidth;
      float var18 = var12 + var14.measureStringWidth(var15) + var16;
      float var19 = var4 + var6 / 2.0F + 1.0F;
      RenderUtil.drawCircle(var18, var19 - logoSepOffsetY, var17, ColorUtil.method5926(255, 255, 255, 61));
      float var20 = var18 + var17 + var16;
      float var21 = var11 + 1.0F;
      CustomFontRenderer var22 = FontManager.fontsSize20[12];
      String var23 = logoQLabel;
      var22.drawString(var1, var23, (double)var20, (double)(var21 - logoQLabelOffsetY), -1);
      float var24 = var20 + var22.measureStringWidth(var23) + logoQLabelGap;
      CustomFontRenderer var26 = FontManager.fontsSize18[13];
      String var27 = logoVersionPlaceholder;
      if (ClientInitializer.getUsername() != null) {
         var27 = ClientInitializer.getUsername();
      }

      var26.drawString(var1, var27, (double)var24, (double)(var13 + 1.0F), -1);
      float var28 = logoPidorOffsetX;
      float var29 = var24 + var26.measureStringWidth(var27) + var16;
      float var30 = var4 + var6 / 2.0F + 1.0F;
      RenderUtil.drawCircle(var29, var30 - logoPidorOffsetY, var28, ColorUtil.method5926(255, 255, 255, 61));
      float var31 = var29 + var28 + var16;
      float var32 = var11 + 1.0F;
      CustomFontRenderer var33 = FontManager.fontsSize20[12];
      String var34 = logoJLabel;
      var33.drawString(var1, var34, (double)var31, (double)(var32 - logoJLabelOffsetY), -1);
      float var35 = var31 + var33.measureStringWidth(var34) + logoJLabelGap;
      CustomFontRenderer var37 = FontManager.fontsSize18[13];
      String var38 = String.valueOf(西ж.debugFPS);
      var37.drawString(var1, var38, (double)var35, (double)(var13 + logoFpsOffsetY), -1);
      float var39 = var35 + var37.measureStringWidth(var38) + logoFpsGap;
      float var40 = var13 + logoFpsLabelOffsetY;
      CustomFontRenderer var41 = FontManager.fontsSize18[11];
      String var42 = logoFpsLabel;
      var41.drawString(var1, var42, (double)var39, (double)(var40 + logoFpsLabelOffsetY2), ColorUtil.method5926(255, 255, 255, 122));
      this.logoBarCurrentWidth = var39 + var41.measureStringWidth(var42);
   }

   public void renderBindItems(MatrixStack var1) {
      float var2 = this.field_LsgI8.getY();
      float var3 = this.field_LsgI8.getSavedHeight();
      float var4 = bindItemsSlotSize;
      float var5 = var4;
      float var6 = bindItemsCornerRadius;
      float var7 = 0.0F;

      for (Module var9 : BiConsumerImpl.й.getModules()) {
         for (AbstractModuleSetting var11 : var9.settings) {
            if (var11 instanceof BindSetting && ((BindSetting)var11).settingOptions != null && ((BindSetting)var11).getKeyCode() != 0 && var9.enabled) {
               ScissorUtil.init();
               ScissorUtil.method9071((double)var2, (double)var3, (double)var4, (double)var5);
               int var12 = 0;

               for (int var13 = 0; var13 < 36; var13++) {
                  if (mc.player.inventory.getStackInSlot(var13).getItem() == ((BindSetting)var11).settingOptions) {
                     var12 += mc.player.inventory.getStackInSlot(var13).getCount();
                  }
               }

               float var21 = mc.player.getCooldownTracker().getCooldown(((BindSetting)var11).settingOptions, 1.0F);
               int var14 = ColorUtil.method5926(18, 18, 18, 190);
               if (var12 == 0) {
                  var14 = ColorUtil.method5926(141, 31, 31, 175);
               }

               int var15 = ColorUtil.lerpColorsF(ColorUtil.method5926(225, 225, 225, 15), ColorUtil.method5926(225, 225, 225, 15), 1.0F);
               RenderUtil.drawOutlinedRoundedRect(
                  var2, var3, var4, var5, var6, bindItemsBorderRadius, ColorUtil.method5926(0, 0, 0, 0), new Vector4i(var15, var15, var15, var15)
               );
               RenderUtil.drawRoundedRectWithRadius(var2, var3, var4, var5, var6, var14, 1.0F);
               if (var12 != 0) {
                  RenderUtil.drawSimpleRoundedRect(var2, var3 + var5 - var5 * var21, var4, var5 * var21, var6, ColorUtil.method5926(216, 183, 50, 170));
               }

               мЕ var16 = new мЕ(((BindSetting)var11).settingOptions);
               кШ.О(var16, var2 + bindItemsIconOffsetX, var3 + bindItemsIconOffsetY, false, true, bindItemsIconScale);
               CustomFontRenderer var17 = FontManager.fontsSize18[11];
               String var18 = String.valueOf(var12);
               var17.drawString(
                  var1, var18, (double)(var2 + bindItemsCountOffsetX), (double)(var3 + bindItemsCountOffsetY), ColorUtil.method5926(255, 255, 255, 255)
               );
               CustomFontRenderer var19 = FontManager.fontsSize13[11];
               String var20 = KeyBindingRegistry.getDisplayName(((BindSetting)var11).getKeyCode());
               var19.drawString(
                  var1,
                  var20,
                  (double)(var2 + var4 / 2.0F - var19.measureStringWidth(var20) / 2.0F),
                  (double)(var3 + var5 - bindItemsTimeOffsetY),
                  ColorUtil.method5926(255, 255, 255, 255)
               );
               ScissorUtil.disableScissor();
               ScissorUtil.popState();
               var2 += var4 + 2.0F;
               var7 += var4 + 2.0F;
            }
         }
      }

      this.field_LsgI8.setWidth(var7);
      this.field_LsgI8.setY(var5);
   }

   public void method6321(MatrixStack var1) {
      float var2 = this.staffHudPanel.getY();
      float var3 = this.staffHudPanel.getSavedHeight();
      float var4 = staffHudDefaultPosX;
      float var5 = staffHudDefaultPosY;
      float var7 = var5;
      float var8 = staffHudCornerRadius;
      boolean var9 = this.hasActiveCooldowns() || !必西.Н.isEmpty();
      this.staffHudAlpha = AnimationUtil.lerpFloat(this.staffHudAlpha, var9 ? 1.0F : 0.0F, staffHudFadeSpeed);
      if (!var9 && !isVisible(this.staffHudAlpha)) {
         this.staffEntryAnimMap.clear();
      } else {
         float var10 = this.staffHudAlpha;
         drawPanel(var2, var3, this.staffHudCurrentWidth, this.staffHudCurrentHeight, var8, var10);
         float var11 = 1.0F;
         float var12 = staffHudDividerWidth;
         float var13 = var2 + staffHudDividerOffsetX;
         float var14 = var3 + var5 / 2.0F - var12 / 2.0F + 1.0F;
         RenderUtil.drawSimpleRoundedRect(var13, var14 - staffHudDividerOffsetY, var11, var12, 0.0F, applyAlpha(-1, var10));
         CustomFontRenderer var15 = FontManager.fontsSize18[13];
         String var16 = staffHudTitle;
         float var17 = var13 + staffHudTitleOffsetX;
         float var18 = var3 + var5 / 2.0F - staffHudTitleOffsetY;
         var15.drawString(var1, var16, (double)var17, (double)(var18 + staffHudTitlePosY), applyAlpha(-1, var10));
         CustomFontRenderer var19 = FontManager.fontsSize20[13];
         String var20 = staffHudRightLabel;
         float var21 = var2 + this.staffHudCurrentWidth - var19.measureStringWidth(var20) - staffHudRightLabelOffsetX;
         float var22 = var3 + var5 / 2.0F + staffHudRightLabelOffsetY;
         var19.drawString(var1, var20, (double)var21, (double)(var22 - staffHudRightLabelPosY), applyAlpha(-1, var10));
         boolean var23 = false;
         float var24 = var3 + var5 + staffHudEntryStartY;
         ScissorUtil.init();
         ScissorUtil.method9071((double)var2, (double)var3, (double)this.staffHudCurrentWidth, (double)this.staffHudCurrentHeight);
         float var25 = 0.0F;
         HashSet var26 = new HashSet();

         for (сс var28 : 必西.Н) {
            String var29 = var28.ж + var28.Х;
            var26.add(var29);
            float var30 = AnimationUtil.lerpFloat(this.staffEntryAnimMap.getOrDefault(var29, 0.0F), 1.0F, staffHudEntryFadeSpeed);
            this.staffEntryAnimMap.put(var29, var30);
            float var31 = var10 * var30;
            if (isVisible(var31)) {
               float var32 = var2 + staffHudEntryOffsetX;
               float var34 = staffHudAvatarSize;
               UUID var36 = UUID.nameUUIDFromBytes(staffHudDefaultAvatarUuid.getBytes(StandardCharsets.UTF_8));
               до var37 = ИА.getDefaultSkin(var36);
               this.renderAvatarPanel(var32, var24, var34, var37, var31);
               float var38 = staffHudNameOffsetX;
               float var39 = staffHudAvatarMarginRight;
               float var40 = var32 + var34 + var38;
               float var41 = var24 + var34 / 2.0F;
               RenderUtil.drawCircle(var40, var41, var39, applyAlpha(ColorUtil.method5926(255, 255, 255, 61), var31));
               float var42 = var40 + var38;
               float var43 = var24 + var34 / 2.0F - staffHudSepOffsetY;
               CustomFontRenderer var44 = FontManager.fontsSize18[13];
               var44.drawString(var1, var28.ж, (double)var42, (double)(var43 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 199), var31));
               float var45 = var42 + var44.measureStringWidth(var28.ж) + staffHudRoleOffsetX;
               float var46 = var43 + 1.0F;
               CustomFontRenderer var47 = FontManager.fontsSize18[11];
               var47.drawString(
                  var1, var28.Х, (double)var45, (double)(var46 + staffHudRoleOffsetY), applyAlpha(ColorUtil.method5926(255, 255, 255, 122), var31)
               );
               CustomFontRenderer var48 = FontManager.fontsSize18[10];
               String var49 = 必西.Г(var28.Ц);
               float var50 = staffHudTimeBoxOffsetX;
               float var51 = staffHudTimeBoxHeight;
               float var52 = var48.measureStringWidth(var49) + staffHudTimeBoxGap;
               float var53 = var2 + this.staffHudCurrentWidth - var52 - var50;
               float var54 = var24 + var34 / 2.0F - var51 / 2.0F + staffHudTimeTextOffsetY;
               int var55 = applyAlpha(ColorUtil.lerpColorsF(ColorUtil.method5926(225, 225, 225, 15), ColorUtil.method5926(225, 225, 225, 15), 1.0F), var31);
               RenderUtil.drawOutlinedRoundedRect(
                  var53, var54, var52, var51, 1.0F, staffHudTimeBoxBorderRadius, ColorUtil.method5926(0, 0, 0, 0), new Vector4i(var55, var55, var55, var55)
               );
               RenderUtil.drawSimpleRoundedRect(var53, var54, var52, var51, 1.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 8), var31));
               float var56 = var53 + var52 / 2.0F - var48.measureStringWidth(var49) / 2.0F;
               float var57 = var54 + var51 / 2.0F;
               var48.drawString(var1, var49, (double)var56, (double)(var57 + staffHudTimeTextPosY), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var31));
               float var58 = var2 + var4 - var52 - var50;
               float var59 = var45 + var47.measureStringWidth(var28.Х) - var58 + staffHudOverflowOffset;
               if (var25 < var59 && var59 < var4) {
                  var25 = var59;
               }

               var7 += staffHudRowSpacing;
               var24 += staffHudRowHeight;
               var23 = true;
            }
         }

         this.staffEntryAnimMap.keySet().retainAll(var26);
         ScissorUtil.disableScissor();
         ScissorUtil.popState();
         if (var23) {
            var7++;
         }

         this.staffHudCurrentHeight = AnimationUtil.lerpFloat(this.staffHudCurrentHeight, var7, staffHudHeightSpeed);
         this.staffHudCurrentWidth = AnimationUtil.lerpFloat(this.staffHudCurrentWidth, var4 + var25, staffHudWidthSpeed);
         this.staffHudPanel.setWidth(this.staffHudCurrentWidth);
         this.staffHudPanel.setY(this.staffHudCurrentHeight);
      }
   }

   private ск resolveTarget(ск var1) {
      Object var2 = var1;
      if (KillAuraModule.getCurrentTarget() instanceof ск) {
         var2 = KillAuraModule.getCurrentTarget();
         this.targetAnim.8(ъЬ.FORWARDS);
      } else if (McContextHolder.mc.currentScreen instanceof а诶) {
         var2 = McContextHolder.mc.player;
         this.targetAnim.8(ъЬ.FORWARDS);
      } else {
         this.targetAnim.8(ъЬ.BACKWARDS);
      }

      return (ск)var2;
   }

   private static int applyAlpha(int var0, float var1) {
      return ColorUtil.adjustAlpha(var0, УХ.clamp(var1, 0.0F, 1.0F));
   }

   public static String getCategoryLetter(Ю9 var0) {
      if (Ю9.Combat == var0) {
         return categoryCombatLetter;
      } else if (Ю9.Movement == var0) {
         return categoryMovementLetter;
      } else if (Ю9.Player == var0) {
         return categoryPlayerLetter;
      } else if (Ю9.Misc == var0) {
         return categoryMiscLetter;
      } else {
         return Ю9.Visuals == var0 ? categoryVisualsLetter : categoryDefaultLetter;
      }
   }

   private boolean hasActiveCooldowns() {
      return mc.currentScreen instanceof а诶;
   }

   public void renderTargetHud(MatrixStack var1) {
      float var2 = this.targetHudPanel.getY();
      float var3 = this.targetHudPanel.getSavedHeight();
      float var4 = targetHudPanelWidth;
      this.currentTarget = this.resolveTarget(this.currentTarget);
      this.targetAnim.ун(330);
      this.targetAnimValue = this.targetAnim.l();
      float var6 = УХ.clamp((float)this.targetAnimValue, 0.0F, 1.0F);
      if (this.targetAnimValue == 0.0) {
         this.currentTarget = null;
      }

      if (this.currentTarget != null && isVisible(var6)) {
         GlStateManager.pushMatrix();
         float var7 = targetBgCornerRadius;
         int var8 = УХ.clamp((int)(var6 * targetAlphaFactor), 0, 255);
         drawPanel(var2, var3, var4, var4, var7, var6);
         float var9 = targetInnerPadding;
         float var10 = var2 + var9;
         float var11 = var3 + var9;
         float var12 = var4 - var9 * 2.0F;
         float var13 = var4 - var9 * 2.0F;
         if (this.currentTarget instanceof М3) {
            RenderUtil.drawSkinRounded(var10, var11, var12, var13, targetIconBorderRadius, var6, (Иц)this.currentTarget);
         } else {
            CustomFontRenderer var14 = FontManager.fontsSize18[13];
            String var15 = targetNameFallback;
            var14.drawString(
               var1,
               var15,
               (double)(var10 + var12 / 2.0F - var14.measureStringWidth(var15) / 2.0F),
               (double)(var11 + var13 / 2.0F - 1.0F),
               ColorUtil.setAlpha(-1, var8)
            );
         }

         float var41 = 2.0F;
         float var42 = var2 + var4 + var41;
         float var17 = var4 * targetIconWidthFactor;
         drawPanel(var42, var3, var17, var4, var7, var6);
         float var19 = targetInfoOffsetX;
         float var20 = targetInfoOffsetY1;
         float var21 = var17 - var19 * 2.0F;
         float var22 = targetInfoOffsetY2;
         float var23 = var42 + var19;
         float var24 = var3 + var4 - var22 - var20;
         float var25 = 1.0F;
         this.targetHealthAnimValue = AnimationUtil.lerpFloat(
            this.targetHealthAnimValue, this.currentTarget.getHealth() / this.currentTarget.getMaxHealth(), targetHealthBarAnimSpeed
         );
         this.targetHealthAnimValue = УХ.clamp(this.targetHealthAnimValue, 0.0F, 1.0F);
         this.targetAbsorbAnimValue = AnimationUtil.lerpFloat(
            this.targetAbsorbAnimValue, this.currentTarget.getAbsorptionAmount() / this.currentTarget.getMaxHealth(), targetAbsorbAnimSpeed
         );
         this.targetAbsorbAnimValue = УХ.clamp(this.targetAbsorbAnimValue, 0.0F, 1.0F);
         RenderUtil.drawSimpleRoundedRect(var23, var24, var21, var22, var25, applyAlpha(ColorUtil.method5926(255, 255, 255, 10), var6));
         RenderUtil.drawSimpleRoundedRect(
            var23, var24, var21 * this.targetHealthAnimValue, var22, var25, applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var6)
         );
         RenderUtil.drawSimpleRoundedRect(
            var23, var24, var21 * this.targetAbsorbAnimValue, var22, var25, applyAlpha(ColorUtil.method5926(174, 143, 20, 205), var6)
         );
         CustomFontRenderer var26 = FontManager.fontsSize18[13];
         String var27 = this.currentTarget.getName().getString();
         float var29 = var3 + targetNameOffsetY;
         ScissorUtil.init();
         ScissorUtil.method9071((double)var23, (double)var3, (double)(this.targetNameRightEdge - var23 - targetNameClipOffset), (double)var4);
         var26.drawString(var1, var27, (double)var23, (double)var29, applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var6));
         ScissorUtil.disableScissor();
         ScissorUtil.popState();
         CustomFontRenderer var30 = FontManager.fontsSize18[11];
         String var31 = targetHpLabel;
         float var32 = var29 + 1.0F;
         float var33 = var23 + var21 - var30.measureStringWidth(var31);
         var30.drawString(var1, var31, (double)var33, (double)var32, applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var6));
         CustomFontRenderer var34 = FontManager.fontsSize18[12];
         String var35 = String.valueOf(this.currentTarget.getHealth() + this.currentTarget.getAbsorptionAmount());
         String var36 = var35.substring(0, Math.min(var35.length(), 4));
         if (this.currentTarget.getHealth() + this.currentTarget.getAbsorptionAmount() < targetHpThreshold) {
            var36 = var35.substring(0, Math.min(var35.length(), 3));
         }

         if (this.currentTarget.getHealth() + this.currentTarget.getAbsorptionAmount() > targetHpMaxThreshold) {
            var36 = targetHpUnknownText;
         }

         float var37 = var29 + targetHpLabelOffsetY;
         float var38 = var33 - var34.measureStringWidth(var36) - 1.0F;
         var34.drawString(var1, var36, (double)var38, (double)var37, applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var6));
         this.targetNameRightEdge = var38;
         if (armorInTargetHudSetting.getValue()) {
            float var39 = targetArmorIconSize;
            this.renderArmorIcons(var2, var3 - var39 - targetArmorIconOffset, targetArmorIconX, targetArmorIconOffsetY, var39, var39, var6);
         }

         GlStateManager.popMatrix();
         float var43 = var4 + var41 + var17;
         this.targetPanelRightEdge = var43;
         this.targetHudPanel.setWidth(var43);
         this.targetHudPanel.setY(var4);
      }
   }

   private void drawPlayerAvatar(float var1, float var2, float var3, float var4, float var5, float var6, до var7) {
      mc.getTextureManager().bindTexture(var7);
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.texParameter2i(770, 771);
      ShaderManager.fogShader.bindProgram();
      ShaderManager.fogShader.setUniformFloats(shaderUniformLocation, var1 * 2.0F, (float)mc.getMainWindow().getHeight() - var4 * 2.0F - var2 * 2.0F);
      ShaderManager.fogShader.setUniformFloats(shaderUniformSize, var3 * 2.0F, var4 * 2.0F);
      ShaderManager.fogShader.setUniformInts(shaderUniformTexture, 0);
      ShaderManager.fogShader.setUniformFloats(shaderUniformRadius, var5 * 2.0F);
      ShaderManager.fogShader.setUniformFloats(shaderUniformAlpha, var6);
      ShaderManager.fogShader.setUniformFloats(shaderUniformU, shaderUValue);
      ShaderManager.fogShader.setUniformFloats(shaderUniformV, shaderVValue);
      ShaderManager.fogShader.setUniformFloats(shaderUniformW, shaderWValue);
      ShaderManager.fogShader.setUniformFloats(shaderUniformH, shaderHValue);
      ShaderManager.fogShader.setUniformFloats(shaderUniformHurtColor, 1.0F, 1.0F, 1.0F);
      RenderUtil.drawTexturedRect(var1, var2, var3, var4, 7);
      ShaderManager.fogShader.unbindProgram();
      RenderSystem.enableCull();
      RenderSystem.disablePolygonOffset();
   }

   private void renderArmorIcons(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      ArrayList var8 = new ArrayList<>(Arrays.asList(this.currentTarget.getHeldItemMainhand(), this.currentTarget.getHeldItemOffhand()));
      var8.addAll((Collection)this.currentTarget.getArmorInventoryList());
      AtomicReference var9 = new AtomicReference<>(var1);
      var8.stream().filter(var0 -> !var0.isEmpty()).forEach(var8x -> {
         float var9x = var9.getAndAccumulate(var3, Float::sum);
         drawPanel(var9x, var2, var5, var6, avatarBorderRadius, var7);
         this.renderItemStack(var8x, var9x + armorIconOffsetX, var2 + armorIconOffsetY, true, true, var4, var7);
      });
   }

   public void renderAvatarPanel(float var1, float var2, float var3, до var4, float var5) {
      this.drawPlayerAvatar(var1, var2, var3, var3, var3 / 2.0F - avatarHalfOffset, var5, var4);
   }

   private static boolean isVisible(float var0) {
      return var0 > visibilityThreshold;
   }

   public void renderKeybinds(MatrixStack var1) {
      float var2 = this.keybindsPanel.getY();
      float var3 = this.keybindsPanel.getSavedHeight();
      float var4 = keybindsPanelDefaultHeight;
      float var5 = this.keybindsCurrentHeight;
      float var6 = keybindsPanelDefaultWidth;
      float var7 = var6;
      float var8 = keybindsAnimFadeTime;
      boolean var9 = this.hasActiveCooldowns() || this.hasActivePotions();
      this.keybindsAlpha = AnimationUtil.lerpFloat(this.keybindsAlpha, var9 ? 1.0F : 0.0F, keybindsFadeSpeed);
      if (!var9 && !isVisible(this.keybindsAlpha)) {
         this.keybindEntryAnimMap.clear();
      } else {
         float var10 = this.keybindsAlpha;
         drawPanel(var2, var3, var5, this.keybindsCurrentWidth, var8, var10);
         float var11 = 1.0F;
         float var12 = keybindsDividerWidth;
         float var13 = var2 + keybindsDividerOffsetX;
         float var14 = var3 + var6 / 2.0F - var12 / 2.0F + 1.0F;
         RenderUtil.drawSimpleRoundedRect(
            var13, var14 - keybindsDividerOffsetY, var11, var12, 0.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 122), var10)
         );
         CustomFontRenderer var15 = FontManager.fontsSize18[13];
         String var16 = keybindsPanelTitle;
         float var17 = var13 + keybindsTitleOffsetX;
         float var18 = var3 + var6 / 2.0F - keybindsTitleOffsetY;
         var15.drawString(var1, var16, (double)var17, (double)(var18 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10));
         CustomFontRenderer var19 = FontManager.fontsSize20[13];
         String var20 = keybindsRightLabel;
         float var21 = var2 + var5 - var19.measureStringWidth(var20) - keybindsRightLabelOffsetX;
         float var22 = var3 + var6 / 2.0F + keybindsRightLabelOffsetY;
         var19.drawString(
            var1, var20, (double)(var21 - 1.0F), (double)(var22 - keybindsRightLabelPosY), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10)
         );
         boolean var23 = false;
         float var24 = var3 + var6 + keybindsEntryStartY;
         float var25 = 0.0F;
         HashSet var26 = new HashSet();

         for (Module var28 : BiConsumerImpl.й.getModules()) {
            if (var28.keyBind != 0 && var28.enabled) {
               String var29 = KeyBindingRegistry.getDisplayName(var28.keyBind);
               if (var29 != null) {
                  String var30 = var28.name + var29;
                  var26.add(var30);
                  float var31 = AnimationUtil.lerpFloat(this.keybindEntryAnimMap.getOrDefault(var30, 0.0F), 1.0F, keybindsEntryFadeSpeed);
                  this.keybindEntryAnimMap.put(var30, var31);
                  float var32 = var10 * var31;
                  if (isVisible(var32)) {
                     ScissorUtil.init();
                     ScissorUtil.method9071((double)var2, (double)var3, (double)var5, (double)this.keybindsCurrentWidth);
                     CustomFontRenderer var33 = FontManager.fontsSize20[12];
                     String var34 = getCategoryLetter(var28.annotation);
                     float var35 = var2 + keybindsCategoryOffsetX;
                     float var36 = var24 + keybindsCategoryOffsetY;
                     var33.drawString(var1, var34, (double)var35, (double)(var36 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 184), var32));
                     float var37 = 2.0F;
                     float var38 = keybindsSepWidth;
                     float var39 = var35 + var33.measureStringWidth(var34) + var38;
                     RenderUtil.drawCircle(var39, var24 + var37 / 2.0F, var37, applyAlpha(ColorUtil.method5926(255, 255, 255, 61), var32));
                     String var40 = var28.name;
                     CustomFontRenderer var41 = FontManager.fontsSize18[12];
                     float var42 = var39 + var38;
                     CustomFontRenderer var43 = FontManager.fontsSize18[10];
                     float var45 = keybindsSepHeight;
                     float var46 = var43.measureStringWidth(var29) + keybindsSepWidthText;
                     float var47 = keybindsSepOffsetX;
                     float var48 = var2 + var5 - var46 - var47;
                     float var49 = var24 - var45 / 2.0F + 1.0F;
                     float var50 = var48 - var2 - keybindsClipOffsetX;
                     float var51 = this.keybindsCurrentWidth;
                     ScissorUtil.init();
                     ScissorUtil.method9071((double)var2, (double)var3, (double)var50, (double)var51);
                     var41.drawString(var1, var40, (double)var42, (double)(var24 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 199), var32));
                     ScissorUtil.disableScissor();
                     ScissorUtil.popState();
                     int var54 = applyAlpha(
                        ColorUtil.lerpColorsF(ColorUtil.method5926(225, 225, 225, 15), ColorUtil.method5926(225, 225, 225, 15), 1.0F), var32
                     );
                     RenderUtil.drawOutlinedRoundedRect(
                        var48, var49, var46, var45, 1.0F, keybindsTimeBoxOffsetX, ColorUtil.method5926(0, 0, 0, 0), new Vector4i(var54, var54, var54, var54)
                     );
                     RenderUtil.drawSimpleRoundedRect(var48, var49, var46, var45, 1.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 8), var32));
                     float var55 = var48 + var46 / 2.0F - var43.measureStringWidth(var29) / 2.0F;
                     float var56 = var49 + var45 / 2.0F;
                     var43.drawString(
                        var1, var29, (double)(var55 - keybindsTimeBoxPosY), (double)(var56 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var32)
                     );
                     float var57 = var2 + var4 - var46 - var47;
                     float var58 = var42 + var41.measureStringWidth(var40) - var57 + keybindsTimeBoxWidth;
                     if (var25 < var58 && var58 < var4) {
                        var25 = var58;
                     }

                     ScissorUtil.disableScissor();
                     ScissorUtil.popState();
                     var7 += keybindsTimeBoxHeight;
                     var24 += keybindsTimeBoxCornerRadius;
                     var23 = true;
                  }
               }
            }
         }

         this.keybindEntryAnimMap.keySet().retainAll(var26);
         if (var23) {
            var7++;
         }

         this.keybindsCurrentHeight = AnimationUtil.lerpFloat(this.keybindsCurrentHeight, var4 + var25, keybindsTimeTextOffsetX);
         this.keybindsCurrentWidth = AnimationUtil.lerpFloat(this.keybindsCurrentWidth, var7, keybindsTimeTextPosY);
         this.keybindsPanel.setWidth(var5);
         this.keybindsPanel.setY(this.keybindsCurrentWidth);
      }
   }

   private void renderItemStack(мЕ var1, float var2, float var3, boolean var4, boolean var5, float var6, float var7) {
      if (isVisible(var7)) {
         RenderSystem.clearDepth();
         RenderSystem.clearColor(1.0F, 1.0F, 1.0F, УХ.clamp(var7, 0.0F, 1.0F));
         кШ.О(var1, var2, var3, var4, var5, var6);
         RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private boolean hasActiveKeybinds() {
      if (mc.player == null) {
         return false;
      } else {
         HashSet var1 = new HashSet();

         for (int var2 = 0; var2 < mc.player.inventory.getSizeInventory(); var2++) {
            мЕ var3 = mc.player.inventory.getStackInSlot(var2);
            if (!var3.isEmpty()) {
               ф9 var4 = var3.getItem();
               if (!var1.contains(var4)) {
                  var1.add(var4);
                  float var5 = mc.player.getCooldownTracker().getCustomCooldown(var4, mc.getRenderPartialTicks());
                  if (var5 > 0.0F) {
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   public void renderPotions(MatrixStack var1) {
      float var2 = this.field_LsgI82.getY();
      float var3 = this.field_LsgI82.getSavedHeight();
      float var4 = potionHudDefaultPosX;
      float var5 = keybindsOverflowOffset;
      float var6 = var5;
      float var8 = keybindsRowHeight;
      boolean var9 = this.hasActiveCooldowns() || !mc.player.getActivePotionEffects().isEmpty();
      this.keybindsAlpha2 = AnimationUtil.lerpFloat(this.keybindsAlpha2, var9 ? 1.0F : 0.0F, keybindsRowSpacing);
      if (!var9 && !isVisible(this.keybindsAlpha2)) {
         this.potionEntryAnimMap.clear();
      } else {
         float var10 = this.keybindsAlpha2;
         drawPanel(var2, var3, this.potionHudCurrentWidth, this.potionHudCurrentHeight, var8, var10);
         float var11 = 1.0F;
         float var12 = keybindsHeightSpeed;
         float var13 = var2 + keybindsWidthSpeed;
         float var14 = var3 + var5 / 2.0F - var12 / 2.0F + 1.0F;
         RenderUtil.drawSimpleRoundedRect(var13, var14 - potionHudAnimSpeed, var11, var12, 0.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 122), var10));
         CustomFontRenderer var15 = FontManager.fontsSize18[13];
         String var16 = potionHudTitle;
         float var17 = var13 + potionHudTitleOffsetX;
         float var18 = var3 + var5 / 2.0F - potionHudTitleOffsetY;
         var15.drawString(var1, var16, (double)var17, (double)(var18 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10));
         CustomFontRenderer var19 = FontManager.fontsSize20[13];
         String var20 = potionHudRightLabel;
         float var21 = var2 + this.potionHudCurrentWidth - var19.measureStringWidth(var20) - potionHudRightLabelOffsetX;
         float var22 = var3 + var5 / 2.0F + potionHudRightLabelOffsetY;
         var19.drawString(var1, var20, (double)var21, (double)(var22 - potionHudRightLabelPosY), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10));
         boolean var23 = false;
         float var24 = var3 + var5 + potionHudEntryStartY;
         ScissorUtil.init();
         ScissorUtil.method9071((double)var2, (double)var3, (double)this.potionHudCurrentWidth, (double)this.potionHudCurrentHeight);
         float var25 = 0.0F;
         HashSet var26 = new HashSet();

         for (хЛ var28 : mc.player.getActivePotionEffects()) {
            String var29 = var28.getEffectName() + var28.getAmplifier();
            var26.add(var29);
            float var30 = AnimationUtil.lerpFloat(this.potionEntryAnimMap.getOrDefault(var29, 0.0F), 1.0F, potionHudFadeSpeed);
            this.potionEntryAnimMap.put(var29, var30);
            float var31 = var10 * var30;
            if (isVisible(var31)) {
               float var32 = potionHudIconSize;
               float var34 = var2 + potionHudEntryOffsetX;
               String var36 = lЮ.getPotionDurationString(var28, 1.0F);
               CustomFontRenderer var37 = FontManager.fontsSize18[10];
               float var39 = potionHudIconOffsetX;
               float var40 = potionHudTimeBoxWidth;
               float var41 = var37.measureStringWidth(var36) + potionHudTimeBoxWidthGap;
               float var42 = var2 + this.potionHudCurrentWidth - var41 - var39;
               float var43 = var24 + var32 / 2.0F - var40 / 2.0F - potionHudTimeBoxOffsetX;
               int var44 = applyAlpha(ColorUtil.lerpColorsF(ColorUtil.method5926(225, 225, 225, 15), ColorUtil.method5926(225, 225, 225, 15), 1.0F), var31);
               RenderUtil.drawOutlinedRoundedRect(
                  var42, var43, var41, var40, 1.0F, potionHudTimeBoxCornerRadius, ColorUtil.method5926(0, 0, 0, 0), new Vector4i(var44, var44, var44, var44)
               );
               RenderUtil.drawSimpleRoundedRect(var42, var43, var41, var40, 1.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 8), var31));
               float var45 = var42 + var41 / 2.0F - var37.measureStringWidth(var36) / 2.0F;
               float var46 = var43 + var40 / 2.0F;
               var37.drawString(var1, var36, (double)var45, (double)var46, applyAlpha(ColorUtil.method5926(255, 255, 255, 199), var31));
               ScissorUtil.init();
               ScissorUtil.method9071(
                  (double)var2, (double)var3, (double)(this.potionHudCurrentWidth - var39 - var41 - 1.0F), (double)this.potionHudCurrentHeight
               );
               Хы var47 = mc.getPotionSpriteUploader();
               lЭ var48 = var28.getPotion();
               Фн var49 = var47.getSprite(var48);
               mc.getTextureManager().bindTexture(var49.getAtlasTexture().getTextureLocation());
               RenderSystem.clearColor(1.0F, 1.0F, 1.0F, var31);
               ж1.blit(var1, (int)var34, (int)var24, 9, (int)var32, (int)var32, var49);
               RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
               float var50 = potionHudSepWidth;
               float var51 = var34 + var32 + potionHudSepOffsetX;
               float var52 = var24 + var32 / 2.0F - potionHudSepOffsetY;
               RenderUtil.drawCircle(var51, var52, var50, applyAlpha(ColorUtil.method5926(255, 255, 255, 61), var31));
               float var53 = var51 + var50 + potionHudIconSep;
               float var54 = var24 + var32 / 2.0F - 2.0F;
               String var55 = Х6.format(var28.getEffectName());
               String var56 = String.valueOf(var28.getAmplifier() + 1);
               if (var56.equals(potionHudAmplifierOneStr)) {
                  var56 = "";
               }

               CustomFontRenderer var57 = FontManager.fontsSize18[13];
               var57.drawString(var1, var55, (double)var53, (double)(var54 + 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 199), var31));
               float var58 = var53 + var57.measureStringWidth(var55) + 2.0F;
               float var59 = var54 + 1.0F;
               CustomFontRenderer var60 = FontManager.fontsSize18[11];
               var60.drawString(var1, var56, (double)var58, (double)var59, applyAlpha(ColorUtil.method5926(255, 255, 255, 122), var31));
               ScissorUtil.disableScissor();
               ScissorUtil.popState();
               float var61 = var2 + var4 - var41 - var39;
               float var62 = var58 + var60.measureStringWidth(var56) - var61 + potionHudNameOffsetY;
               if (var25 < var62) {
                  var25 = var62;
               }

               var6 += potionHudAmplifierOffsetY;
               var24 += potionHudOverflowOffset;
               var23 = true;
            }
         }

         this.potionEntryAnimMap.keySet().retainAll(var26);
         ScissorUtil.disableScissor();
         ScissorUtil.popState();
         if (var23) {
            var6 += potionHudRowHeight;
         }

         this.potionHudCurrentWidth = AnimationUtil.lerpFloat(this.potionHudCurrentWidth, var4 + var25, potionHudHeightSpeed);
         this.potionHudCurrentHeight = AnimationUtil.lerpFloat(this.potionHudCurrentHeight, var6, potionHudWidthSpeed);
         this.field_LsgI82.setWidth(this.potionHudCurrentWidth);
         this.field_LsgI82.setY(this.potionHudCurrentHeight);
      }
   }

   public static void drawPanel(float var0, float var1, float var2, float var3, float var4, float var5) {
      var5 = УХ.clamp(var5, 0.0F, 1.0F);
      if (!(var5 <= hudVisibilityThreshold)) {
         int var6 = ColorUtil.method5926(22, 22, 22, 185);
         int var7 = applyAlpha(ColorUtil.method5926(225, 225, 225, 20), var5);
         RenderUtil.drawRoundedRectWithRadius(var0, var1, var2, var3, var4, var6, var5);
      }
   }

   public HudRenderer() {
      this.targetHudPanel = ClientInitializer.registerHudElement(
         this, targetHudConfigKey, (float)(mc.getMainWindow().scaledWidth() / 2), (float)mc.getMainWindow().scaledHeight() / targetHudScaleDivisorY
      );
      this.keybindsPanel = ClientInitializer.registerHudElement(
         this,
         keybindsConfigKey,
         (float)mc.getMainWindow().scaledWidth() / keybindsScaleDivisorX,
         (float)mc.getMainWindow().scaledHeight() / keybindsScaleDivisorY
      );
      this.field_LsgI82 = ClientInitializer.registerHudElement(
         this, potionHudConfigKey, (float)(mc.getMainWindow().scaledWidth() / 2), (float)mc.getMainWindow().scaledHeight() / potionHudScaleDivisorY
      );
      this.staffHudPanel = ClientInitializer.registerHudElement(
         this,
         staffHudConfigKey,
         (float)mc.getMainWindow().scaledWidth() / staffHudScaleDivisorX,
         (float)mc.getMainWindow().scaledHeight() / staffHudScaleDivisorY
      );
      this.field_LsgI8 = ClientInitializer.registerHudElement(
         this, bindItemsConfigKey, (float)(mc.getMainWindow().scaledWidth() / 2), (float)mc.getMainWindow().scaledHeight() / bindItemsScaleDivisorX
      );
      this.logoBarPanel = ClientInitializer.registerHudElement(
         this, logoConfigKey, (float)(mc.getMainWindow().scaledWidth() / 2), (float)mc.getMainWindow().scaledHeight() / logoScaleDivisorX
      );
      this.field_LsgI83 = ClientInitializer.registerHudElement(
         this, cooldownConfigKey, (float)(mc.getMainWindow().scaledWidth() / 2), (float)mc.getMainWindow().scaledHeight() / cooldownScaleDivisorX
      );
      this.keybindEntryAnimMap = new HashMap();
      this.potionEntryAnimMap = new HashMap();
      this.staffEntryAnimMap = new HashMap();
      this.cooldownEntryAnimMap = new HashMap();
      this.cooldownHudCurrentWidth = cooldownScaleDivisorY;
      this.cooldownHudCurrentHeight = cooldownHudDefaultWidth;
      this.staffHudCurrentHeight = cooldownHudDefaultHeight;
      this.staffHudCurrentWidth = staffHudDefaultHeight;
      this.potionHudCurrentHeight = staffHudDefaultWidth;
      this.potionHudCurrentWidth = potionHudDefaultHeight;
      this.potionHudDefaultWidth = 0.0F;
      this.keybindsCurrentWidth = keybindsDefaultWidth;
      this.keybindsCurrentHeight = keybindsDefaultHeight;
      this.logoBarCurrentWidth = 0.0F;
      this.currentTarget = null;
      this.targetAnim = new BackOutEasing(220, 1.0, 1.0F);
      this.targetAnimValue = 0.0;
      this.targetPanelRightEdge = 0.0F;
      this.targetHealthAnimValue = 0.0F;
      this.targetNameRightEdge = 0.0F;
      this.targetAbsorbAnimValue = 0.0F;
      this.addSettings(new AbstractModuleSetting[]{mainSettingsGroup, armorInTargetHudSetting, disableNotificationsSetting, notifSettingsGroup});
   }

   public static void drawBackground(float var0, float var1, float var2, float var3, float var4) {
      drawPanel(var0, var1, var2, var3, var4, 1.0F);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof TargetComparator) {
         TargetComparator var2 = (TargetComparator)var1;
         MatrixStack var3 = var2.range;
         if (mainSettingsGroup.isCheckedByIndex(3)) {
            this.renderKeybinds(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(4)) {
            this.renderSpeed(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(5)) {
            this.renderCoords(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(7)) {
            this.renderPotions(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(6)) {
            NotificationRenderer.render(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(1)) {
            this.renderTargetHud(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(9)) {
            this.renderBindItems(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(8)) {
            必西.6С();
            this.method6321(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(2)) {
            this.renderLogoBar(var3);
         }

         if (mainSettingsGroup.isCheckedByIndex(10)) {
            this.renderCooldownItems(var3);
         }
      }
   }

   public void renderCooldownItems(MatrixStack var1) {
      float var2 = this.field_LsgI83.getY();
      float var3 = this.field_LsgI83.getSavedHeight();
      float var4 = logoDefaultHeight;
      float var5 = this.cooldownHudCurrentHeight;
      float var6 = logoDefaultWidth;
      float var7 = var6;
      float var8 = targetHudDefaultHeight;
      boolean var9 = this.hasActiveCooldowns() || this.hasActiveKeybinds();
      this.keybindsAlpha3 = AnimationUtil.lerpFloat(this.keybindsAlpha3, var9 ? 1.0F : 0.0F, targetHudDefaultWidth);
      if (!var9 && !isVisible(this.keybindsAlpha3)) {
         this.cooldownEntryAnimMap.clear();
      } else {
         float var10 = this.keybindsAlpha3;
         drawPanel(var2, var3, var5, this.cooldownHudCurrentWidth, var8, var10);
         float var11 = 1.0F;
         float var12 = cooldownFadeTime;
         float var13 = var2 + cooldownDividerOffsetX;
         float var14 = var3 + var6 / 2.0F - var12 / 2.0F + 1.0F;
         RenderUtil.drawSimpleRoundedRect(
            var13, var14 - cooldownDividerOffsetY, var11, var12, 0.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 122), var10)
         );
         CustomFontRenderer var15 = FontManager.fontsSize18[13];
         String var16 = cooldownPanelTitle;
         float var17 = var13 + cooldownTitleOffsetX;
         float var18 = var3 + var6 / 2.0F - cooldownTitleOffsetY;
         var15.drawString(var1, var16, (double)var17, (double)(var18 - cooldownTitlePosY), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10));
         CustomFontRenderer var19 = FontManager.fontsSize23[15];
         String var20 = cooldownRightLabel;
         float var21 = var2 + var5 - var19.measureStringWidth(var20) - cooldownRightLabelOffsetX;
         float var22 = var3 + var6 / 2.0F + cooldownRightLabelOffsetY;
         var19.drawString(var1, var20, (double)var21, (double)(var22 - 1.0F), applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var10));
         boolean var23 = false;
         float var24 = var3 + var6 + cooldownEntryStartY;
         float var25 = 0.0F;
         HashSet var26 = new HashSet();
         HashSet var27 = new HashSet();
         ScissorUtil.init();
         ScissorUtil.method9071((double)var2, (double)var3, (double)this.cooldownHudCurrentHeight, (double)this.cooldownHudCurrentWidth);

         for (int var28 = 0; var28 < mc.player.inventory.getSizeInventory(); var28++) {
            мЕ var29 = mc.player.inventory.getStackInSlot(var28);
            if (!var29.isEmpty()) {
               ф9 var30 = var29.getItem();
               if (!var26.contains(var30)) {
                  float var31 = mc.player.getCooldownTracker().getCustomCooldown(var30, mc.getRenderPartialTicks());
                  if (var31 > 0.0F) {
                     var26.add(var30);
                     String var32 = var30.getName() != null ? var30.getName().toString() : var30.getTranslationKey();
                     var27.add(var32);
                     float var33 = AnimationUtil.lerpFloat(this.cooldownEntryAnimMap.getOrDefault(var32, 0.0F), 1.0F, cooldownEntryFadeSpeed);
                     this.cooldownEntryAnimMap.put(var32, var33);
                     float var34 = var10 * var33;
                     if (isVisible(var34)) {
                        float var35 = var2 + cooldownIconOffsetX;
                        this.renderItemStack(var29, var35, var24 - cooldownIconOffsetY, false, true, cooldownIconScale, var34);
                        CustomFontRenderer var36 = FontManager.fontsSize18[12];
                        float var37 = 2.0F;
                        float var38 = cooldownSepSpacing;
                        float var55;
                        float var39 = var55 = var35 + cooldownIconGap + var38;
                        float var40 = var24 + var37 / 2.0F;
                        RenderUtil.drawCircle(var39, var40, var37, applyAlpha(ColorUtil.method5926(255, 255, 255, 61), var34));
                        float var41 = var39 + var38;
                        String var42 = var29.getDisplayName().getString();
                        var36.drawString(var1, var42, (double)var41, (double)var24, applyAlpha(ColorUtil.method5926(255, 255, 255, 199), var34));
                        CustomFontRenderer var43 = FontManager.fontsSize18[10];
                        String var44 = String.valueOf((int)var31 + "");
                        float var45 = cooldownTimerHeight;
                        float var46 = var43.measureStringWidth(var44) + cooldownTimerWidthGap;
                        float var47 = cooldownTimerOffsetX;
                        float var48 = var2 + var5 - var46 - var47;
                        float var49 = var24 - var45 / 2.0F + 1.0F;
                        int var50 = applyAlpha(
                           ColorUtil.lerpColorsF(ColorUtil.method5926(225, 225, 225, 15), ColorUtil.method5926(225, 225, 225, 15), 1.0F), var34
                        );
                        RenderUtil.drawOutlinedRoundedRect(
                           var48,
                           var49,
                           var46,
                           var45,
                           1.0F,
                           cooldownTimerBorderRadius,
                           ColorUtil.method5926(0, 0, 0, 0),
                           new Vector4i(var50, var50, var50, var50)
                        );
                        RenderUtil.drawSimpleRoundedRect(var48, var49, var46, var45, 1.0F, applyAlpha(ColorUtil.method5926(255, 255, 255, 8), var34));
                        float var51 = var48 + var46 / 2.0F - var43.measureStringWidth(var44) / 2.0F;
                        float var52 = var49 + var45 / 2.0F;
                        var43.drawString(var1, var44, (double)var51, (double)var52, applyAlpha(ColorUtil.method5926(255, 255, 255, 255), var34));
                        float var53 = var2 + var4 - var46 - var47;
                        float var54 = var41 + var36.measureStringWidth(var42) - var53 + cooldownTimerOffsetY;
                        if (var25 < var54 && var54 < var4) {
                           var25 = var54;
                        }

                        var7 += cooldownOverflowOffset;
                        var24 += cooldownRowHeight;
                        var23 = true;
                     }
                  }
               }
            }
         }

         this.cooldownEntryAnimMap.keySet().retainAll(var27);
         ScissorUtil.disableScissor();
         ScissorUtil.popState();
         if (var23) {
            var7 += cooldownExtraHeight;
         }

         this.cooldownHudCurrentHeight = AnimationUtil.lerpFloat(this.cooldownHudCurrentHeight, var4 + var25, cooldownWidthAnimSpeed);
         this.cooldownHudCurrentWidth = AnimationUtil.lerpFloat(this.cooldownHudCurrentWidth, var7, cooldownHeightAnimSpeed);
         this.field_LsgI83.setWidth(this.cooldownHudCurrentHeight);
         this.field_LsgI83.setY(this.cooldownHudCurrentWidth);
      }
   }

   private boolean hasActivePotions() {
      for (Module var2 : BiConsumerImpl.й.getModules()) {
         if (var2.keyBind != 0 && var2.enabled && KeyBindingRegistry.getDisplayName(var2.keyBind) != null) {
            return true;
         }
      }

      return false;
   }

   public void renderCoords(MatrixStack var1) {
      CustomFontRenderer var2 = FontManager.fontsSize18[12];
      int var3 = (int)mc.player.getPosX();
      int var4 = (int)mc.player.getPosY();
      int var5 = (int)mc.player.getPosZ();
      String var6 = "" + var3 + var4 + var5;
      float var7 = keybindsWidthAnimSpeed2;
      float var8 = (float)mc.getMainWindow().getScaledHeight() - keybindsHeightAnimSpeed2;
      var2.drawString(var1, var6, (double)var7, (double)var8, ColorUtil.method5926(255, 255, 255, 255));
   }

   public void renderAvatarPanelDefault(float var1, float var2, float var3, до var4) {
      this.renderAvatarPanel(var1, var2, var3, var4, 1.0F);
   }

   static {
      Ца = "\u0001 сек";
      ЦЯ = "\u0001:\u0001";
      вК = "\u0001:\u0001";
      в2 = "Bps: \u0001";
      в7 = "Coords: X: \u0001 Y: \u0001 Z: \u0001";
      вс = "\u0001:\u0001";
   }
}
