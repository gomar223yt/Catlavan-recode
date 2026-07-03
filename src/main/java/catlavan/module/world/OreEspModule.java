package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ModeSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import java.awt.Color;
import java.util.ArrayList;
import sg.5э;
import sg.АГ;
import sg.Вя;
import sg.Рщ;
import sg.жм;
import sg.йщ;
import sg.мЕ;
import sg.цМ;
import sg.西ж;

public class OreEspModule extends Module implements McContextHolder {
   static 西ж mc;
   Timer toolDamageTimer;
   long toolWarnCooldown;
   String toolBrokenMessage;
   static BooleanSetting notifyOnBreakSetting;
   ArrayList ancientDebrisPositions = new ArrayList();
   static MultiBoxSetting oreTypeSetting;
   static ModeSetting field_Lsg;
   static BooleanSetting unknownSetting1;
   String bypassModeLabel;
   String bypassModeValue;
   String tntExplosionLabel;
   String oresGroupLabel;
   String oresGroupValue;
   String diamondOreLabel;
   String diamondOreValue;
   String goldOreLabel;
   String goldOreValue;
   String ironOreLabel;
   String ironOreValue;
   String coalOreLabel;
   String coalOreValue;
   String netherDebrisLabel;
   String netherDebrisValue;
   String emeraldOreLabel;
   String emeraldOreValue;
   String redstoneOreLabel;
   String redstoneOreValue;
   String glowstoneLabel;
   String glowstoneValue;
   String quartzOreLabel;
   String quartzOreValue;
   String notifyOnBreakLabel;
   String notifyOnBreakValue;
   String blockAttackOnBreakLabel;
   String blockAttackOnBreakValue;
   String blockAttackOnBreakToggleLabel;
   String blockAttackOnBreakToggleValue;
   String blockAttackOnBreakOption;

   public void checkToolDamage() {
      мЕ var1 = mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem);
      float var2 = (float)var1.getDamage();
      float var3 = (float)(var1.getMaxDamage() / 5);
      if (var2 > (float)var1.getMaxDamage() - var3 && var1.getItem() instanceof 5э) {
         if (toolDamageTimer.hasElapsed(toolWarnCooldown)) {
            ChatMessageUtil.sendPrefixedMessage(toolBrokenMessage);
            toolDamageTimer.reset();
         }

         if (notifyOnBreakSetting.getValue()) {
            mc.gameSettings.keyBindAttack.setPressed(false);
         }
      }
   }

   public void method7606(RenderEventData var1) {
      MatrixStack var2 = var1.renderType;
      цМ var3 = mc.player.getPosition();

      for (int var4 = var3.getX() - 35; var4 <= var3.getX() + 35; var4++) {
         for (int var5 = var3.getY() - 35; var5 <= var3.getY() + 35; var5++) {
            for (int var6 = var3.getZ() - 35; var6 <= var3.getZ() + 35; var6++) {
               цМ var7 = new цМ(var4, var5, var6);
               йщ var8 = mc.world.getBlockState(var7);
               int var9 = new Color(255, 0, 0, 255).getRGB();
               if (var8.getBlock() == Рщ.DIAMOND_ORE && oreTypeSetting.isCheckedByIndex(0)) {
                  var9 = new Color(8, 138, 230, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.GOLD_ORE && oreTypeSetting.isCheckedByIndex(1)) {
                  var9 = new Color(188, 246, 13, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.IRON_ORE && oreTypeSetting.isCheckedByIndex(2)) {
                  var9 = new Color(255, 255, 255, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.COAL_ORE && oreTypeSetting.isCheckedByIndex(3)) {
                  var9 = new Color(16, 16, 16, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.ANCIENT_DEBRIS && oreTypeSetting.isCheckedByIndex(4)) {
                  var9 = new Color(189, 13, 230, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.EMERALD_ORE && oreTypeSetting.isCheckedByIndex(5)) {
                  var9 = new Color(0, 255, 38, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.REDSTONE_ORE && oreTypeSetting.isCheckedByIndex(6)) {
                  var9 = new Color(255, 0, 0, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.GLOWSTONE && oreTypeSetting.isCheckedByIndex(7)) {
                  var9 = new Color(237, 235, 3, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.NETHER_QUARTZ_ORE && oreTypeSetting.isCheckedByIndex(8)) {
                  var9 = new Color(255, 255, 255, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }
            }
         }
      }
   }

   public OreEspModule() {
      this.addSettings(new AbstractModuleSetting[]{field_Lsg, oreTypeSetting, unknownSetting1, notifyOnBreakSetting});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (field_Lsg.getIndex() == 0) {
            Вя var4 = var2.getPacket();
            if (var4 instanceof АГ) {
               АГ var3 = (АГ)var4;
               var3.func_244310_a((var1x, var2x) -> {
                  цМ var3x = var1x.add(0, 0, 0);
                  if (var2x.getBlock().equals(Рщ.ANCIENT_DEBRIS) && !this.ancientDebrisPositions.contains(var3x)) {
                     this.ancientDebrisPositions.add(var3x);
                  }
               });
            }
         } else if (!this.ancientDebrisPositions.isEmpty()) {
            this.ancientDebrisPositions.clear();
         }
      }

      if (var1 instanceof RenderEventData) {
         RenderEventData var5 = (RenderEventData)var1;
         if (var5.is3D()) {
            if (field_Lsg.getIndex() == 1) {
               this.scanOres(var5);
            }

            if (field_Lsg.getIndex() == 2) {
               this.method7606(var5);
            }

            this.ancientDebrisPositions.removeIf(var0 -> !mc.world.getBlockState(var0).getBlock().equals(Рщ.ANCIENT_DEBRIS));
            this.ancientDebrisPositions
               .forEach(var0 -> RenderUtil.drawBlockOutline(new цМ(var0.getX(), var0.getY(), var0.getZ()), new Color(255, 255, 255, 255).getRGB()));
         }
      }

      if (var1 instanceof жм && unknownSetting1.getValue()) {
         this.checkToolDamage();
      }
   }

   public void scanOres(RenderEventData var1) {
      MatrixStack var2 = var1.renderType;
      цМ var3 = mc.player.getPosition();

      for (int var4 = var3.getX() - 25; var4 <= var3.getX() + 25; var4++) {
         for (int var5 = var3.getY() - 25; var5 <= var3.getY() + 25; var5++) {
            for (int var6 = var3.getZ() - 25; var6 <= var3.getZ() + 25; var6++) {
               цМ var7 = new цМ(var4, var5, var6);
               йщ var8 = mc.world.getBlockState(var7);
               int var9 = new Color(255, 0, 0, 255).getRGB();
               if (var8.getBlock() == Рщ.ANCIENT_DEBRIS) {
                  RenderUtil.drawBlockOutline(var7, var9);
               }

               if (var8.getBlock() == Рщ.DIAMOND_ORE) {
                  var9 = new Color(8, 138, 230, 255).getRGB();
                  RenderUtil.drawBlockOutline(var7, var9);
               }
            }
         }
      }
   }

   public static void initSettings() {
      field_Lsg = new ModeSetting(bypassModeLabel, bypassModeValue, tntExplosionLabel, oresGroupLabel, oresGroupValue, diamondOreLabel);
      oreTypeSetting = new MultiBoxSetting(
            diamondOreValue,
            goldOreLabel,
            new BooleanSetting(goldOreValue, false, ironOreLabel),
            new BooleanSetting(ironOreValue, true, coalOreLabel),
            new BooleanSetting(coalOreValue, true, netherDebrisLabel),
            new BooleanSetting(netherDebrisValue, true, emeraldOreLabel),
            new BooleanSetting(emeraldOreValue, true, redstoneOreLabel),
            new BooleanSetting(redstoneOreValue, true, glowstoneLabel),
            new BooleanSetting(glowstoneValue, true, quartzOreLabel),
            new BooleanSetting(quartzOreValue, true, notifyOnBreakLabel),
            new BooleanSetting(notifyOnBreakValue, true, blockAttackOnBreakLabel)
         )
         .setVisibilitySupplier(() -> field_Lsg.getIndex() == 2);
      unknownSetting1 = new BooleanSetting(blockAttackOnBreakValue, true, blockAttackOnBreakToggleLabel);
      notifyOnBreakSetting = new BooleanSetting(blockAttackOnBreakToggleValue, true, blockAttackOnBreakOption);
      toolDamageTimer = new Timer();
   }
}
