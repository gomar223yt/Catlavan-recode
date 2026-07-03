package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.0Щ;
import sg.Вя;
import sg.Шж;
import sg.жм;
import sg.пО;
import sg.ф;
import sg.чЛ;
import sg.ъй;
import sg.эл;
import sg.西ж;

public class NoSlowModule extends Module implements McContextHolder {
   static 西ж mc;
   static int useTicksMain = 0;
   static int useTicksAll = 0;
   static ModeSetting modeOption;
   String HOLY_WORLD_MODE;
   static String REALLY_WORLD_MODE = "ReallyWorld";
   Timer timer;
   long TIMER_DELAY_MS;
   String OLD_GRIM_MODE;
   String VANILLA_MODE;
   String modeLabelRu;
   String modeLabelEn;
   String modeReallyWorld;
   String modeOldGrim;
   String modeVanilla;
   String modeHolyWorld;
   String field_String;
   boolean initialized;
   double collisionCheckOffsetY;

   @Override
   public void onEnable() {
      super.onEnable();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (mc.player.isHandActive()) {
            useTicksMain++;
            useTicksAll++;
         } else {
            useTicksMain = 0;
            useTicksAll = 0;
         }
      }

      if (var1 instanceof пО) {
         пО var2 = (пО)var1;
         if (modeOption.is(HOLY_WORLD_MODE) && useTicksAll >= 3) {
            var2.8ф(true);
            useTicksAll = 0;
         }
      }

      if (modeOption.is(REALLY_WORLD_MODE)) {
         if (var1 instanceof пО) {
            пО var5 = (пО)var1;
            if (useTicksMain >= 2) {
               boolean var3 = mc.player.getActiveHand() == ф.OFF_HAND;
               if (mc.player.getActiveHand() == ф.MAIN_HAND) {
                  boolean var4 = mc.player.isInWater();
                  if (mc.player.hurtTime != 0) {
                     timer.reset();
                  }

                  if (!timer.hasElapsed(TIMER_DELAY_MS)) {
                     var4 = true;
                  }

                  if (var4 || useTicksMain >= 3) {
                     var3 = true;
                  }
               }

               if (var3) {
                  var5.8ф(true);
                  useTicksMain = 0;
               }
            }
         }

         if (var1 instanceof PacketEntry) {
            PacketEntry var6 = (PacketEntry)var1;
            Вя var9 = var6.getPacket();
            if (var9 instanceof Шж) {
               Шж var8 = (Шж)var9;
               if (var6.isReceive() && var8.getHeldItemHotbarIndex() != mc.player.inventory.currentItem) {
                  mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem % 8 + 1));
                  mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
                  var6.setCancelled(true);
               }
            }
         }
      }

      if (var1 instanceof пО) {
         пО var7 = (пО)var1;
         if (modeOption.is(OLD_GRIM_MODE)) {
            if (mc.player.getActiveHand() == ф.MAIN_HAND && mc.player.getHeldItemOffhand().getUseAction() == 0Щ.NONE) {
               mc.player.connection.sendPacket(new ъй(ф.OFF_HAND));
               var7.8ф(true);
            }

            if (mc.player.getActiveHand() == ф.OFF_HAND && mc.player.getHeldItemMainhand().getUseAction() == 0Щ.NONE) {
               mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
               var7.8ф(true);
            }
         }

         if (modeOption.is(VANILLA_MODE)) {
            var7.8ф(true);
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      useTicksMain = 0;
      useTicksAll = 0;
   }

   public static void initStatic() {
      modeOption = new ModeSetting(modeLabelRu, modeLabelEn, modeReallyWorld, modeOldGrim, modeVanilla, modeHolyWorld, field_String);
      useTicksMain = 0;
      useTicksAll = 0;
      initialized = false;
      timer = new Timer();
   }

   public NoSlowModule() {
      this.addSettings(new AbstractModuleSetting[]{modeOption});
   }

   public boolean isCollisionClear() {
      эл var1 = mc.player.getBoundingBox().offset(mc.player.getMotion().x, collisionCheckOffsetY, mc.player.getMotion().z);
      return mc.world.getCollisionShapes(mc.player, var1).toList().isEmpty();
   }
}
