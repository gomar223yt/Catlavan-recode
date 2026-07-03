package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.SmoothValueAnimation;
import catlavan.util.SoundUtil;
import catlavan.util.Timer;
import java.util.List;
import sg.lЭ;
import sg.М3;
import sg.ММ;
import sg.Ьь;
import sg.еЙ;
import sg.жм;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.ф;
import sg.хЛ;
import sg.ъй;
import sg.西ж;

public class AutoPotionModule extends Module implements McContextHolder {
   boolean needsThrow = false;
   static 西ж mc;
   static BooleanSetting onlyInPvpOption;
   boolean isThrowing = false;
   Timer throwCooldownTimer;
   long THROW_DELAY_MS;
   float LOOK_PITCH;
   static BooleanSetting strengthOption;
   static BooleanSetting speedOption;
   static Timer scanCooldownTimer;
   static long SCAN_INTERVAL_MS = 1000L;
   static MultiBoxSetting settings;
   static BooleanSetting fireResistanceOption;
   String MODULE_NAME_RU;
   String MODULE_NAME_EN;
   String STRENGTH_OPTION_NAME;
   String SPEED_OPTION_NAME;
   String FIRE_RESISTANCE_OPTION_NAME;
   String ONLY_IN_PVP_OPTION_NAME;
   String ONLY_IN_PVP_DESC_RU;
   String ONLY_IN_PVP_DESC_EN;
   String NEAR_PROT4_OPTION_NAME_RU;
   String NEAR_PROT4_OPTION_NAME_EN;
   String AUTO_DISABLE_OPTION_NAME_RU;
   String AUTO_DISABLE_OPTION_NAME_EN;
   String ONLY_ON_GROUND_OPTION_NAME_RU;
   String ONLY_ON_GROUND_OPTION_NAME_EN;
   String NEAR_PROT4_DESC_RU;
   String NEAR_PROT4_DESC_EN;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var2 = (SmoothValueAnimation)var1;
         if (this.needsThrow) {
            if (!mc.player.isOnGround() && onlyInPvpOption.getValue()) {
               return;
            }

            this.isThrowing = true;
            throwCooldownTimer.reset();
            this.needsThrow = false;
         }

         if (this.isThrowing && !throwCooldownTimer.hasElapsed(THROW_DELAY_MS)) {
            var2.setStartValue(LOOK_PITCH);
         } else {
            this.isThrowing = false;
         }
      }

      if (var1 instanceof жм) {
         this.needsThrow = false;
         boolean var11 = false;
         boolean var3 = false;
         boolean var4 = false;
         if (!SoundUtil.isPvpActive() && strengthOption.getValue()) {
            boolean var5 = true;
            if (speedOption.getValue()) {
               for (М3 var7 : mc.world.getPlayers()) {
                  if (var7 != mc.player && !BiConsumerImpl.й.contains(var7.getName().getString())) {
                     if (((мЕ)var7.inventory.armorInventory.get(0)).getItem() == оТ.NETHERITE_BOOTS) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(1)).getItem() == оТ.NETHERITE_LEGGINGS) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(2)).getItem() == оТ.NETHERITE_CHESTPLATE) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(3)).getItem() == оТ.NETHERITE_HELMET) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(0)).getItem() == оТ.DIAMOND_BOOTS) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(1)).getItem() == оТ.DIAMOND_LEGGINGS) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(2)).getItem() == оТ.DIAMOND_CHESTPLATE) {
                        var5 = false;
                        break;
                     }

                     if (((мЕ)var7.inventory.armorInventory.get(3)).getItem() == оТ.DIAMOND_HELMET) {
                        var5 = false;
                        break;
                     }
                  }
               }
            }

            if (var5) {
               return;
            }
         }

         if (mc.player.isInWater() || mc.player.isElytraFlying()) {
            return;
         }

         if (scanCooldownTimer.hasElapsed(SCAN_INTERVAL_MS)) {
            for (int var12 = 0; var12 < 36; var12++) {
               мЕ var13 = mc.player.inventory.getStackInSlot(var12);
               if (var13.getItem() instanceof еЙ) {
                  List var14 = Ьь.getEffectsFromStack(var13);
                  boolean var8 = false;

                  for (хЛ var10 : var14) {
                     if (var10.getPotion() == lЭ.get(5) && !mc.player.isPotionActive(кЕ.STRENGTH) && settings.isCheckedByIndex(0)) {
                        if (!var11) {
                           var8 = true;
                        }

                        if (this.isThrowing) {
                           var11 = true;
                        }
                        break;
                     }

                     if (var10.getPotion() == lЭ.get(1) && !mc.player.isPotionActive(кЕ.SPEED) && settings.isCheckedByIndex(1)) {
                        if (!var3) {
                           var8 = true;
                        }

                        if (this.isThrowing) {
                           var3 = true;
                        }
                        break;
                     }

                     if (var10.getPotion() == lЭ.get(12) && !mc.player.isPotionActive(кЕ.FIRE_RESISTANCE) && settings.isCheckedByIndex(2)) {
                        if (!var4) {
                           var8 = true;
                        }

                        if (this.isThrowing) {
                           var4 = true;
                        }
                        break;
                     }
                  }

                  if (var8) {
                     this.needsThrow = true;
                     if (this.isThrowing) {
                        mc.playerController.windowClick(0, var12 < 9 ? var12 + 36 : var12, 40, ММ.SWAP, mc.player);
                        mc.player.connection.sendPacket(new ъй(ф.OFF_HAND));
                        mc.playerController.windowClick(0, var12 < 9 ? var12 + 36 : var12, 40, ММ.SWAP, mc.player);
                     }
                  }
               }
            }

            if (this.isThrowing) {
               scanCooldownTimer.reset();
            }
         }

         if (fireResistanceOption.getValue() && this.isThrowing) {
            this.toggle();
         }
      }
   }

   public AutoPotionModule() {
      this.addSettings(new AbstractModuleSetting[]{settings, strengthOption, speedOption, fireResistanceOption, onlyInPvpOption});
   }

   public static void initOptions() {
      settings = new MultiBoxSetting(
         MODULE_NAME_RU,
         MODULE_NAME_EN,
         new BooleanSetting(STRENGTH_OPTION_NAME, true, SPEED_OPTION_NAME),
         new BooleanSetting(FIRE_RESISTANCE_OPTION_NAME, true, ONLY_IN_PVP_OPTION_NAME),
         new BooleanSetting(ONLY_IN_PVP_DESC_RU, true, ONLY_IN_PVP_DESC_EN)
      );
      strengthOption = new BooleanSetting(NEAR_PROT4_OPTION_NAME_RU, false, NEAR_PROT4_OPTION_NAME_EN);
      speedOption = new BooleanSetting(AUTO_DISABLE_OPTION_NAME_RU, false, AUTO_DISABLE_OPTION_NAME_EN).setSupplier(() -> strengthOption.getValue());
      fireResistanceOption = new BooleanSetting(ONLY_ON_GROUND_OPTION_NAME_RU, true, ONLY_ON_GROUND_OPTION_NAME_EN);
      onlyInPvpOption = new BooleanSetting(NEAR_PROT4_DESC_RU, true, NEAR_PROT4_DESC_EN);
      scanCooldownTimer = new Timer();
      throwCooldownTimer = new Timer();
   }

   public void onTick() {
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.needsThrow = false;
      this.isThrowing = false;
   }
}
