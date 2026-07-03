package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.BiConsumerImpl;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import sg.9l;
import sg._Ь;
import sg.Ды;
import sg.дР;
import sg.жм;
import sg.м2;
import sg.мЕ;
import sg.оТ;
import sg.ф9;
import sg.西ж;

public class KillAuraModule3 extends Module implements McContextHolder {
   static 西ж mc;
   BooleanSetting elytraChecker;
   int swapCooldownTicks;
   Ды field_Lsg;
   boolean armorSwapped;
   float savedAttackRange;
   FloatSliderSetting attackDistanceSetting;
   static String ATTACK_DISTANCE_LABEL_RU = "Дистанция аттаки";
   static float ATTACK_DISTANCE_DEFAULT = 3.0F;
   static float ATTACK_DISTANCE_MIN = 3.0F;
   static float ATTACK_DISTANCE_MAX = 6.0F;
   static float ATTACK_DISTANCE_STEP = 0.1F;
   static String ATTACK_DISTANCE_LABEL = "Attack distance";
   static String SWAP_CHESTPLATE_LABEL_RU = "Свапнуть на нагрудник";
   static String SWAP_CHESTPLATE_LABEL = "Swap chestplace";
   int MIN_ARMOR_POINTS;
   static double MAX_POSITION_DRIFT = 1.0E-4;

   private void equipBestChestplate() {
      ф9 var1 = this.getBestChestplate();
      if (var1 != null) {
         InventoryUtil.equipItem(var1);
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.applyAttackDistance();
      boolean var1 = ((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA;
      if (var1 && this.elytraChecker.getValue()) {
         this.equipBestChestplate();
         this.swapCooldownTicks = 1;
         this.field_Lsg = null;
      } else {
         this.swapCooldownTicks = 0;
         this.field_Lsg = mc.player.getPositionVec();
      }
   }

   private void restoreElytra() {
      KillAuraModule var1 = this.getTargetEntity();
      if (var1 != null && this.armorSwapped) {
         var1.attackRangeSlider.setValue(this.savedAttackRange);
      }

      this.armorSwapped = false;
   }

   private void applyAttackDistance() {
      KillAuraModule var1 = this.getTargetEntity();
      if (var1 != null) {
         this.savedAttackRange = var1.attackRangeSlider.get().floatValue();
         this.armorSwapped = true;
         var1.attackRangeSlider.setValue(this.attackDistanceSetting.get().floatValue());
      }
   }

   public KillAuraModule3() {
      this.attackDistanceSetting = new FloatSliderSetting(
         ATTACK_DISTANCE_LABEL_RU, ATTACK_DISTANCE_DEFAULT, ATTACK_DISTANCE_MIN, ATTACK_DISTANCE_MAX, ATTACK_DISTANCE_STEP, ATTACK_DISTANCE_LABEL
      );
      this.elytraChecker = new BooleanSetting(SWAP_CHESTPLATE_LABEL_RU, false, SWAP_CHESTPLATE_LABEL);
      this.swapCooldownTicks = 0;
      this.addSettings(new AbstractModuleSetting[]{this.attackDistanceSetting, this.elytraChecker});
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.field_Lsg = null;
      this.swapCooldownTicks = 0;
      this.restoreElytra();
   }

   private ф9 getBestChestplate() {
      ф9 var1 = null;
      int var2 = MIN_ARMOR_POINTS;
      float var3 = Float.NEGATIVE_INFINITY;

      for (int var4 = 0; var4 < 36; var4++) {
         мЕ var5 = mc.player.inventory.getStackInSlot(var4);
         ф9 var6 = var5.getItem();
         if (var6 instanceof _Ь) {
            _Ь var7 = (_Ь)var6;
            if (var7.getEquipmentSlot() == м2.CHEST && var6 != оТ.ELYTRA) {
               int var8 = var7.getDamageReduceAmount();
               float var9 = var7.func_234657_f_();
               if (var8 > var2 || var8 == var2 && var9 > var3) {
                  var2 = var8;
                  var3 = var9;
                  var1 = var6;
               }
            }
         }
      }

      return var1;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.method8538() && var2.getPacket() instanceof дР && this.field_Lsg != null) {
            var2.setCancelled(true);
         }
      }

      if (var1 instanceof жм) {
         this.tickSwapLogic();
         if (this.swapCooldownTicks > 0) {
            this.swapCooldownTicks--;
            if (this.swapCooldownTicks == 0 && this.field_Lsg == null) {
               this.field_Lsg = mc.player.getPositionVec();
            }
         }

         if (this.field_Lsg != null) {
            mc.player.setMotion(Ды.ZERO);
            if (mc.player.getPositionVec().squareDistanceTo(this.field_Lsg) > MAX_POSITION_DRIFT) {
               this.field_Lsg = mc.player.getPositionVec();
            }

            if (mc.player.ticksExisted % 2 == 0) {
               mc.player
                  .connection
                  .sendPacket(
                     new 9l(this.field_Lsg.x, this.field_Lsg.y, this.field_Lsg.z, mc.player.rotationYaw, mc.player.rotationPitch, mc.player.isOnGround())
                  );
            }
         }
      }
   }

   private void tickSwapLogic() {
      KillAuraModule var1 = this.getTargetEntity();
      if (var1 != null) {
         if (!this.armorSwapped) {
            this.savedAttackRange = var1.attackRangeSlider.get().floatValue();
            this.armorSwapped = true;
         }

         var1.attackRangeSlider.setValue(this.attackDistanceSetting.get().floatValue());
      }
   }

   private KillAuraModule getTargetEntity() {
      return mc.player != null && BiConsumerImpl.й != null ? BiConsumerImpl.й.module0 : null;
   }
}
