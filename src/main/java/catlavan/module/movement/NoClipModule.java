package catlavan.module.movement;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.ComparableNode;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import catlavan.util.Timer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.68;
import sg.Вя;
import sg.Ды;
import sg.дР;
import sg.жм;
import sg.эл;
import sg.西ж;

public class NoClipModule extends Module implements McContextHolder {
   static 西ж mc;
   String bypassServerLabelRu;
   String bypassServerLabelEn;
   String oldMatrixMode;
   String mode2Label;
   String mode3Label;
   static ModeSetting modeOption;
   static Timer timer;
   int tickCount;
   double FALL_MOTION_Y;
   List bufferedPackets = new CopyOnWriteArrayList();
   double COLLISION_SHRINK;
   float CLIP_DISTANCE;
   эл savedBoundingBox;
   Ды savedPosition;

   private void onPacketSend(ComparableNode var1) {
      if (this.isEnabled() && mc.player != null) {
         int var2 = (int)Math.floor(mc.player.getPosY());
         if (var1.getNode().getY() >= var2 || mc.gameSettings.keyBindSneak.isKeyDown()) {
            var1.setCancelled(true);
         }
      }
   }

   public static void initStatic() {
      modeOption = new ModeSetting(bypassServerLabelRu, bypassServerLabelEn, oldMatrixMode, mode2Label, mode3Label);
      timer = new Timer();
   }

   private void onMove(жм var1) {
      if (mc.player != null && mc.world != null) {
         this.tickCount++;
      }
   }

   private boolean hasCollision(эл var1) {
      return !mc.world.getCollisionShapes(mc.player, var1.shrink(FALL_MOTION_Y)).toList().isEmpty();
   }

   @Override
   public void onDisable() {
      if (mc.player != null && mc.player.connection != null) {
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();

         for (Вя var4 : this.bufferedPackets) {
            if (var4 instanceof дР) {
               var1.add(var4);
            } else {
               var2.add(var4);
            }
         }

         for (Вя var7 : var2) {
            mc.player.connection.getNetworkManager().sendPacket(var7);
         }

         if (!var1.isEmpty()) {
            for (Вя var8 : var1) {
               mc.player.connection.getNetworkManager().sendPacket(var8);
            }
         }

         this.bufferedPackets.clear();
      } else {
         this.bufferedPackets.clear();
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         this.onPacketReceive((PacketEntry)var1);
      } else if (var1 instanceof жм) {
         if (modeOption.getIndex() == 0) {
            MovementUtil.setMotionByYaw(COLLISION_SHRINK);
            mc.player.motion.y = 0.0;
         }

         this.onMove((жм)var1);
      } else if (var1 instanceof ComparableNode) {
         this.onPacketSend((ComparableNode)var1);
      } else if (var1 instanceof SmoothValueAnimation && mc.player.collidedHorizontally) {
         float var2 = CLIP_DISTANCE;
         Ды var3 = 西ж.getInstance().player.getLook(1.0F).mul((double)var2, 0.0, (double)var2);
         西ж.getInstance().player.setPosition(mc.player.getPosX() + var3.getX(), mc.player.getPosY(), mc.player.getPosZ() + var3.getZ());
      }
   }

   public NoClipModule() {
      this.addSettings(new AbstractModuleSetting[]{modeOption});
   }

   private void onPacketReceive(PacketEntry var1) {
      if (mc.player != null && mc.world != null && this.isEnabled() && var1.method8538() && !(var1.getPacket() instanceof 68) && var1.getPacket() instanceof дР
         )
       {
         this.bufferedPackets.add(var1.getPacket());
         var1.setCancelled(true);
      }
   }

   @Override
   public void onEnable() {
      if (mc.player != null) {
         this.savedBoundingBox = mc.player.getBoundingBox();
         this.tickCount = 0;
         this.savedPosition = mc.player.getPositionVec();
         timer.reset();
      }
   }
}
