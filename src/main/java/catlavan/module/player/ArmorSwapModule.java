package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import sg._Ь;
import sg.ММ;
import sg.Пъ;
import sg.ЯО;
import sg.жм;
import sg.м2;
import sg.мЕ;
import sg.оТ;
import sg.西ж;

public class ArmorSwapModule extends Module implements McContextHolder {
   static 西ж mc;
   static Timer field_Lsg;
   static FloatSliderSetting delaySlider;
   String sliderName;
   float sliderDefault;
   float sliderMax;
   float sliderMin;
   String sliderLabel;

   private boolean isValidArmorStack(мЕ var1) {
      return var1 != null && !var1.isEmpty();
   }

   private int scoreArmorItem(_Ь var1, мЕ var2) {
      int var3 = ЯО.getEnchantmentLevel(Пъ.PROTECTION, var2);
      int var4 = var1.getArmorMaterial().getDamageReductionAmount(var1.getEquipmentSlot());
      float var5 = var1.getArmorMaterial().getToughness();
      return var1.getDamageReduceAmount() * 20 + var3 * 12 + (int)(var5 * 2.0F) + var4 * 5 >> 3;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (mc.player == null || mc.world == null) {
            return;
         }

         if (mc.currentScreen != null) {
            return;
         }

         if (field_Lsg.hasElapsed((long)delaySlider.get().intValue())) {
            мЕ[] var2 = new мЕ[4];
            int[] var3 = new int[4];
            int[] var4 = new int[4];

            for (int var5 = 0; var5 < 4; var5++) {
               var2[var5] = mc.player.inventory.armorItemInSlot(var5);
               var3[var5] = -1;
               if (this.isValidArmorStack(var2[var5]) && var2[var5].getItem() instanceof _Ь) {
                  var4[var5] = this.scoreArmorItem((_Ь)var2[var5].getItem(), var2[var5]);
               } else {
                  var4[var5] = -1;
               }
            }

            boolean var11 = this.isValidArmorStack(var2[2]) && var2[2].getItem() == оТ.ELYTRA;

            for (int var6 = 0; var6 < 36; var6++) {
               мЕ var7 = mc.player.inventory.getStackInSlot(var6);
               if (this.isValidArmorStack(var7) && var7.getItem() instanceof _Ь) {
                  _Ь var8 = (_Ь)var7.getItem();
                  int var9 = var8.getEquipmentSlot().getIndex();
                  if (!var11 || var9 != м2.CHEST.getIndex()) {
                     int var10 = this.scoreArmorItem(var8, var7);
                     if (var10 > var4[var9]) {
                        var3[var9] = var6;
                        var4[var9] = var10;
                     }
                  }
               }
            }

            ArrayList var12 = new ArrayList<>(Arrays.asList(0, 1, 2, 3));
            Collections.shuffle(var12);

            for (int var14 : var12) {
               if (!var11 || var14 != м2.CHEST.getIndex()) {
                  int var15 = var3[var14];
                  if (var15 != -1 && (!this.isValidArmorStack(var2[var14]) || mc.player.inventory.getFirstEmptyStack() != -1)) {
                     int var16 = var15 < 9 ? var15 + 36 : var15;
                     if (this.isValidArmorStack(var2[var14])) {
                        mc.playerController.windowClick(0, 8 - var14, 0, ММ.QUICK_MOVE, mc.player);
                     }

                     mc.playerController.windowClick(0, var16, 0, ММ.QUICK_MOVE, mc.player);
                     field_Lsg.reset();
                     break;
                  }
               }
            }
         }
      }
   }

   public ArmorSwapModule() {
      this.addSettings(new AbstractModuleSetting[]{delaySlider});
   }

   public static void initSlider() {
      delaySlider = new FloatSliderSetting(sliderName, sliderDefault, 0.0F, sliderMax, sliderMin, sliderLabel);
      field_Lsg = new Timer();
   }
}
