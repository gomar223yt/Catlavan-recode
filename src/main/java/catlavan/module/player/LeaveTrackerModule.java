package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import catlavan.util.ObjectRunnable;
import sg.М3;
import sg.ЪЮ;
import sg.ж诶;
import sg.西ж;

public class LeaveTrackerModule extends Module implements McContextHolder {
   西ж mc;
   float trackingRange;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof ObjectRunnable) {
         ObjectRunnable var2 = (ObjectRunnable)var1;
         this.checkEntity(var2.target);
      }
   }

   public void checkEntity(ЪЮ var1) {
      if (var1 instanceof М3 && var1.getEntityId() != mc.player.getEntityId() && var1 != mc.player) {
         int var2 = (int)var1.getPosX();
         int var3 = (int)var1.getPosY();
         int var4 = (int)var1.getPosZ();
         if (var1 != null && mc.player.getDistance(var1) > trackingRange && var1.getUniqueID().equals(М3.getOfflineUUID(var1.getName().getString()))) {
            ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + var1.getName().getString() + var2 + var3 + var4);
         }
      }
   }

   static {
      Йх = "\u0001Leave Tracker: \u0001 ливнул на x: \u0001 y: \u0001 z: \u0001";
   }
}
