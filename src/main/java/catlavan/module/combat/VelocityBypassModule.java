package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.network.PlayerMovePacket;
import catlavan.util.McContextHolder;
import sg.44;
import sg.Вя;
import sg.жм;
import sg.西ж;

public class VelocityBypassModule extends Module implements McContextHolder {
   String nameRu;
   String nameEn;
   String modeReallyWorld;
   String modeHolyWorld;
   String modeFunTime;
   String modeLabelBypass;
   String defaultMode;
   static ModeSetting field_Lsg;
   static String modeMatrix = "Matrix (Vanilla)";
   static 西ж mc;
   static String modeReallyWorld2 = "ReallyWorld";
   static String modeHolyWorld2 = "HolyWorld";
   static String modeFunTime2 = "FunTime";
   boolean wasKnocked = false;
   long knockTime;
   boolean wasHurt = false;
   long knockbackDuration;

   public static void initModeEnum() {
      field_Lsg = new ModeSetting(nameRu, nameEn, modeReallyWorld, modeHolyWorld, modeFunTime, modeLabelBypass, defaultMode);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (field_Lsg.is(modeMatrix)) {
            Вя var4 = var2.getPacket();
            if (var4 instanceof 44) {
               44 var3 = (44)var4;
               if (var3.getEntityID() == mc.player.getEntityId()) {
                  var2.setCancelled(true);
               }
            }
         }
      }

      if (field_Lsg.is(modeReallyWorld2) || field_Lsg.is(modeHolyWorld2) || field_Lsg.is(modeFunTime2)) {
         if (var1 instanceof PacketEntry) {
            PacketEntry var5 = (PacketEntry)var1;
            if (var5.isReceive()) {
               Вя var8 = var5.getPacket();
               if (var8 instanceof 44) {
                  44 var7 = (44)var8;
                  if (!mc.player.isElytraFlying() && !mc.player.isInWater() && var7.getEntityID() == mc.player.getEntityId()) {
                     if (mc.player.isOnGround() && !mc.gameSettings.keyBindJump.isKeyDown()) {
                        mc.player.jump();
                     }

                     this.wasKnocked = true;
                     this.knockTime = System.currentTimeMillis();
                  }
               }
            }
         }

         if (var1 instanceof жм) {
            if (mc.player.hurtTime != 0) {
               this.wasHurt = true;
            } else {
               this.wasHurt = false;
            }
         }

         if (var1 instanceof PlayerMovePacket) {
            PlayerMovePacket var6 = (PlayerMovePacket)var1;
            if (this.wasKnocked && this.wasHurt) {
               if (System.currentTimeMillis() - this.knockTime <= knockbackDuration) {
                  var6.setYaw(1.0F);
               } else {
                  this.wasKnocked = false;
               }
            }
         }
      }
   }

   public VelocityBypassModule() {
      this.knockTime = 0L;
      this.addSettings(new AbstractModuleSetting[]{field_Lsg});
   }

   static {
      юЧ = 0L;
   }
}
