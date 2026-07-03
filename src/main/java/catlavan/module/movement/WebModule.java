package catlavan.module.movement;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import sg.Ды;
import sg.Рщ;
import sg.УХ;
import sg.жм;
import sg.цМ;
import sg.эл;
import sg.西ж;

public class WebModule extends Module implements McContextHolder {
   static 西ж mc;
   double RISE_SPEED;
   double SINK_SPEED;
   double MOVE_SPEED;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         эл var2 = mc.player.getBoundingBox();
         boolean var3 = false;

         for (цМ var5 : цМ.getAllInBoxMutable(
            УХ.floor(var2.minX), УХ.floor(var2.minY), УХ.floor(var2.minZ), УХ.floor(var2.maxX), УХ.floor(var2.maxY), УХ.floor(var2.maxZ)
         )) {
            if (mc.world.getBlockState(var5).getBlock().equals(Рщ.COBWEB)) {
               var3 = true;
               break;
            }
         }

         if (!var3) {
            return;
         }

         if (mc.gameSettings.keyBindJump.isKeyDown()) {
            mc.player.setMotion(new Ды(0.0, RISE_SPEED, 0.0));
         } else if (mc.gameSettings.keyBindSneak.isKeyDown()) {
            mc.player.setMotion(new Ды(0.0, SINK_SPEED, 0.0));
         } else {
            mc.player.setMotion(new Ды(0.0, 0.0, 0.0));
         }

         MovementUtil.setMotionByYaw(MOVE_SPEED);
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }
}
