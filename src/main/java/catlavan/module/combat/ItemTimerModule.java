package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.render.RenderUtil;
import catlavan.util.ChatMessageUtil;
import catlavan.util.IntValuePredicate;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.WorldToScreenUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArrayList;
import org.lwjgl.opengl.GL11;
import sg.lЭ;
import sg.Ва;
import sg.Вя;
import sg.ЕБ;
import sg.Жэ;
import sg.М3;
import sg.ММ;
import sg.ЪЮ;
import sg.ж诶;
import sg.кШ;
import sg.мЕ;
import sg.оТ;
import sg.уш;
import sg.ф;
import sg.ф9;
import sg.цМ;
import sg.чЛ;
import sg.ъй;
import sg.衣х;
import sg.西ж;

public class ItemTimerModule extends Module implements McContextHolder {
   String effectSpeedName;
   String effectSlownessName;
   String effectNauseaName;
   String effectFatigueName;
   String effectStrengthName;
   String effectInstantHealName;
   String effectInstantDamageName;
   String effectJumpBoostName;
   String effectNauseaName2;
   String effectRegenerationName;
   String effectResistanceName;
   String effectFireResistanceName;
   String effectWaterBreathingName;
   String effectInvisibilityName;
   String effectBlindnessName;
   String effectNightVisionName;
   String effectHungerName;
   String effectWeaknessName;
   String effectPoisonName;
   String effectWitherName;
   String effectHealthBoostName;
   String effectAbsorptionName;
   String effectSaturationName;
   String effectGlowingName;
   String effectLevitationName;
   String effectLuckName;
   String effectBadLuckName;
   String effectSlowFallingName;
   String effectConduitPowerName;
   String effectDolphinGraceName;
   String effectBadOmenName;
   String effectHeroOfVillageName;
   String effectUnknownName;
   西ж mc;
   String btnObviousDustLabel;
   String btnObviousDustTooltip;
   static BindSetting sugarButton;
   String btnGodsAuraLabel;
   String btnGodsAuraTooltip;
   static BindSetting phantomMembraneButton;
   String btnShulkerLabel;
   String btnShulkerTooltip;
   static BindSetting shulkerButton;
   String btnDisorientationLabel;
   String btnDisorientationTooltip;
   static BindSetting enderEyeButton;
   String btnPlastLabel;
   String btnPlastTooltip;
   static BindSetting driedKelpButton;
   String btnTrapLabel;
   String btnTrapTooltip;
   static BindSetting netheriteScrapButton;
   String itemTimerToggleLabel;
   String itemTimerToggleTooltip;
   static BooleanSetting itemTimerToggle;
   String effectMsgToggleLabel;
   String effectMsgToggleTooltip;
   static BooleanSetting effectMsgToggle;
   boolean initialized;
   CopyOnWriteArrayList activeTimers;
   Map field_tilMap = new HashMap();
   Timer effectTimer = new Timer();
   String actionDisorientation;
   String actionPlast;
   String actionTrap;
   String actionObviousDust;
   String actionGodsAura;
   static String soundPistonExtend = "block.piston.extend";
   String trapLabel;
   static String soundAnvilPlace = "block.anvil.place";
   String plastLabel;
   long effectScheduleDelay;
   float timerYOffset;
   String trapTypeKey;
   float trapOffsetX;
   float trapOffsetZ;
   String plastTypeKey;
   float timerMillisPerSecond;
   float timerMillisPerSecondAlt;
   float labelPaddingLeft;
   float labelPaddingRight;
   float boxHeight;
   float iconOffsetX;
   float iconOffsetY;
   float iconScale;
   float boxRounding;
   float textOffsetX;
   float textOffsetY;

   private String method9114(int var1) {
      switch (var1) {
         case 1:
            return effectSpeedName;
         case 2:
            return effectSlownessName;
         case 3:
            return effectNauseaName;
         case 4:
            return effectFatigueName;
         case 5:
            return effectStrengthName;
         case 6:
            return effectInstantHealName;
         case 7:
            return effectInstantDamageName;
         case 8:
            return effectJumpBoostName;
         case 9:
            return effectNauseaName2;
         case 10:
            return effectRegenerationName;
         case 11:
            return effectResistanceName;
         case 12:
            return effectFireResistanceName;
         case 13:
            return effectWaterBreathingName;
         case 14:
            return effectInvisibilityName;
         case 15:
            return effectBlindnessName;
         case 16:
            return effectNightVisionName;
         case 17:
            return effectHungerName;
         case 18:
            return effectWeaknessName;
         case 19:
            return effectPoisonName;
         case 20:
            return effectWitherName;
         case 21:
            return effectHealthBoostName;
         case 22:
            return effectAbsorptionName;
         case 23:
            return effectSaturationName;
         case 24:
            return effectGlowingName;
         case 25:
            return effectLevitationName;
         case 26:
            return effectLuckName;
         case 27:
            return effectBadLuckName;
         case 28:
            return effectSlowFallingName;
         case 29:
            return effectConduitPowerName;
         case 30:
            return effectDolphinGraceName;
         case 31:
            return effectBadOmenName;
         case 32:
            return effectHeroOfVillageName;
         default:
            return effectUnknownName;
      }
   }

   public static void pickAndUseItem(int var0, String var1) {
      if (InventoryUtil.findEmptyHotbarSlot() != -1) {
         mc.playerController.pickItem(var0);
         method1477(var1);
      } else if (InventoryUtil.findEmptyHotbarSlot() == -1) {
         mc.playerController.pickItem(var0);
         method1477(var1);
         mc.playerController.pickItem(var0);
      }
   }

   public static void initStatic() {
      sugarButton = new BindSetting(btnObviousDustLabel, 0, btnObviousDustTooltip, оТ.SUGAR);
      phantomMembraneButton = new BindSetting(btnGodsAuraLabel, 0, btnGodsAuraTooltip, оТ.PHANTOM_MEMBRANE);
      shulkerButton = new BindSetting(btnShulkerLabel, 0, btnShulkerTooltip, оТ.SHULKER_BOX);
      enderEyeButton = new BindSetting(btnDisorientationLabel, 0, btnDisorientationTooltip, оТ.ENDER_EYE);
      driedKelpButton = new BindSetting(btnPlastLabel, 0, btnPlastTooltip, оТ.DRIED_KELP);
      netheriteScrapButton = new BindSetting(btnTrapLabel, 0, btnTrapTooltip, оТ.NETHERITE_SCRAP);
      itemTimerToggle = new BooleanSetting(itemTimerToggleLabel, true, itemTimerToggleTooltip);
      effectMsgToggle = new BooleanSetting(effectMsgToggleLabel, true, effectMsgToggleTooltip);
      initialized = false;
      activeTimers = new CopyOnWriteArrayList();
   }

   public ItemTimerModule() {
      this.addSettings(
         new AbstractModuleSetting[]{
            sugarButton, phantomMembraneButton, shulkerButton, enderEyeButton, driedKelpButton, netheriteScrapButton, itemTimerToggle, effectMsgToggle
         }
      );
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var2 = (IntValuePredicate)var1;
         if (var2.value == enderEyeButton.getKeyCode()) {
            useItemByType(оТ.ENDER_EYE, actionDisorientation);
         }

         if (var2.value == driedKelpButton.getKeyCode()) {
            useItemByType(оТ.DRIED_KELP, actionPlast);
         }

         if (var2.value == netheriteScrapButton.getKeyCode()) {
            useItemByType(оТ.NETHERITE_SCRAP, actionTrap);
         }

         if (var2.value == sugarButton.getKeyCode()) {
            useItemByType(оТ.SUGAR, actionObviousDust);
         }

         if (var2.value == phantomMembraneButton.getKeyCode()) {
            useItemByType(оТ.PHANTOM_MEMBRANE, actionGodsAura);
         }

         if (var2.value == shulkerButton.getKeyCode()) {
            for (int var3 = 0; var3 < 36; var3++) {
               if (mc.player.inventory.getStackInSlot(var3).getItem() == оТ.SHULKER_BOX) {
                  int var4 = var3;
                  if (var3 < 9 && var3 != -1) {
                     var4 = var3 + 36;
                  }

                  mc.playerController.windowClick(0, var4, 1, ММ.PICKUP, mc.player);
                  break;
               }
            }
         }
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var14 = (PacketEntry)var1;
         Вя var18 = var14.getPacket();
         if (var18 instanceof ЕБ) {
            ЕБ var16 = (ЕБ)var18;
            float var19 = (float)((ЕБ)var14.getPacket()).getX();
            float var5 = (float)((ЕБ)var14.getPacket()).getY();
            float var6 = (float)((ЕБ)var14.getPacket()).getZ();
            if (var16.getSound().getName().getPath().equals(soundPistonExtend)) {
               activeTimers.add(new уш(15000, var19, var5, var6, trapLabel, оТ.NETHERITE_SCRAP));
            } else if (var16.getSound().getName().getPath().equals(soundAnvilPlace)) {
               activeTimers.add(new уш(20000, var19, var5, var6, plastLabel, оТ.DRIED_KELP));
            }
         }
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var15 = (PacketEntry)var1;
         if (effectMsgToggle.getValue()) {
            Вя var20 = var15.getPacket();
            if (var20 instanceof Ва) {
               Ва var17 = (Ва)var20;
               ЪЮ var21 = mc.world.getEntityByID(var17.getEntityId());
               if (var21 instanceof М3) {
                  М3 var22 = (М3)var21;
                  lЭ var23 = lЭ.get(var17.getEffectId());
                  int var7 = var17.getAmplifier() + 1;
                  int var8 = var17.getDuration() / 20;
                  int var9 = var17.getDuration();
                  int var10 = var9 / 20;
                  int var11 = var10 / 60;
                  int var12 = var10 % 60;
                  String var13 = ж诶.RED + this.method9114(var17.getEffectId()) + ж诶.GRAY + var7 + var11 + var12;
                  this.field_tilMap.computeIfAbsent(var17.getEntityId(), var0 -> new ArrayList<>()).add(var13);
                  this.effectTimer.schedule(new Жэ(this, var17, var22), effectScheduleDelay);
               }
            }
         }
      }
   }

   public static void renderTimers(RenderEventData var0) {
      if (var0.is2D() && !activeTimers.isEmpty()) {
         for (уш var2 : activeTimers) {
            if (System.currentTimeMillis() - var2.л > (long)var2.фе) {
               activeTimers.remove(var2);
            }

            float var3 = var2.к西;
            float var4 = var2.кц + timerYOffset;
            float var5 = var2.кШ;
            if (var2.ЪВ == trapTypeKey) {
               var3 += trapOffsetX;
               var5 += trapOffsetZ;
            } else if (var2.ЪВ == plastTypeKey) {
            }

            衣х var6 = WorldToScreenUtil.worldToScreen((double)var3, (double)var4, (double)var5);
            float var7 = (float)((long)var2.фе - (System.currentTimeMillis() - var2.л));
            int var8 = (int)(var7 / timerMillisPerSecond);
            String var9 = String.valueOf(var8);
            int var10 = var9.length();
            String var11 = String.valueOf(var7 / timerMillisPerSecondAlt);
            String var12 = var11.substring(0, Math.min(var11.length(), var10));
            new цМ((double)var2.к西, (double)var2.кц, (double)var2.кШ);
            if (var6 != null) {
               GL11.glPushMatrix();
               CustomFontRenderer var14 = FontManager.fontsSize18[17];
               String var15 = var2.ЪВ + ж诶.RED + var12;
               float var16 = var14.measureStringWidth(var15) + labelPaddingLeft + labelPaddingRight;
               float var17 = boxHeight;
               float var18 = var6.x - var16 / 2.0F;
               float var19 = var6.y;
               int var20 = new Color(8, 8, 8, 168).getRGB();
               мЕ var21 = new мЕ(var2.я);
               кШ.О(var21, var18 + iconOffsetX, var19 + iconOffsetY, false, true, iconScale);
               RenderUtil.drawRoundedRectWithRadius(var18, var19, var16, var17, boxRounding, var20, 1.0F);
               int var22 = new Color(255, 255, 255, 255).getRGB();
               var14.drawString(var0.renderType, var15, (double)(var18 + textOffsetX), (double)(var19 + var17 / 2.0F - textOffsetY), var22);
               GL11.glPopMatrix();
            }
         }
      }
   }

   public static void method1477(String var0) {
      mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
      ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + var0);
   }

   public static void useItemByType(ф9 var0, String var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < 36; var3++) {
         if (mc.player.inventory.getStackInSlot(var3).getItem() == var0) {
            if (mc.player.getCooldownTracker().hasCooldown(var0)) {
               ChatMessageUtil.sendPrefixedMessage(ж诶.RED + var1 + ж诶.RED);
               return;
            }

            if (var3 >= 9) {
               pickAndUseItem(var3, (String)var1);
            } else {
               if (var3 <= 8) {
                  if (var3 != mc.player.inventory.currentItem) {
                     mc.player.connection.sendPacket(new чЛ(var3));
                  }

                  method1477((String)var1);
                  if (var3 != mc.player.inventory.currentItem) {
                     mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
                  }
               }

               var2 = true;
            }
            break;
         }
      }
   }

   static {
      Ещ = "\u0001\u0001\u0001 \u0001 [\u0001m \u0001s]";
      Ем = "\u0001 \u0001\u0001с";
      ЕЭ = "\u0001Предмет ''\u0001'' находится на \u0001перезарядке";
      Ег = "\u0001Предмет: \u0001 был успешно использован!";
   }
}
