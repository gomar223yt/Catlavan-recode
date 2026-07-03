package catlavan.module.movement;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.network.PlayerMovePacket;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import sg.жм;
import sg.西ж;

public class ElytraFlightModule3 extends Module implements McContextHolder {
   static float INITIAL_RISE_SPEED = 0.05F;
   float currentRiseSpeed = INITIAL_RISE_SPEED;
   static ModeSetting field_Lsg;
   static 西ж minecraft;
   float RISE_ACCELERATION;
   double MAX_RISE_SPEED;
   float MAX_RISE_SPEED_F;
   static float RESET_RISE_SPEED = 0.05F;
   String modeLabelRu;
   String modeLabelEn;
   String serverNameLabel;
   String modeValue;

   public ElytraFlightModule3() {
      this.addSettings(new AbstractModuleSetting[]{field_Lsg});
   }

   @Override
   public void onEvent(Event var1) {
      if (field_Lsg.getIndex() == 0) {
         if (var1 instanceof жм && !MovementUtil.isMoving() && minecraft.player.isElytraFlying()) {
            minecraft.player.motion.y = (double)this.currentRiseSpeed;
            this.currentRiseSpeed = this.currentRiseSpeed + RISE_ACCELERATION;
            if ((double)this.currentRiseSpeed > MAX_RISE_SPEED) {
               this.currentRiseSpeed = MAX_RISE_SPEED_F;
            }
         }

         if (var1 instanceof PlayerMovePacket) {
            PlayerMovePacket var2 = (PlayerMovePacket)var1;
            var2.setYaw(0.0F);
            var2.setPitch(0.0F);
         }

         if (var1 instanceof SmoothValueAnimation) {
            SmoothValueAnimation var3 = (SmoothValueAnimation)var1;
            var3.setStartValue(0.0F);
         }

         if (var1 instanceof RenderEventData) {
            minecraft.player.rotationPitch = 0.0F;
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.currentRiseSpeed = RESET_RISE_SPEED;
   }

   public static void initModeOption() {
      field_Lsg = new ModeSetting(modeLabelRu, modeLabelEn, serverNameLabel, modeValue);
   }
}
