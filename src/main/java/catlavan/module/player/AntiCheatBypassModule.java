package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.module.combat.KillAuraModule;
import catlavan.network.ViaVersionManager;
import catlavan.util.ChatMessageUtil;
import catlavan.util.EntityConsumerNode;
import catlavan.util.McContextHolder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import sg.9l;
import sg.Рщ;
import sg.УХ;
import sg.жм;
import sg.цМ;
import sg.эл;
import sg.西ж;

public class AntiCheatBypassModule extends Module implements McContextHolder {
   西ж mc;
   String CATEGORY_LABEL_RU;
   String CATEGORY_LABEL;
   String MODE_REALLYWORLD;
   String KEY_BYPASS_SERVER;
   String VAL_BYPASS_SERVER;
   static ModeSetting modeSetting;
   static String MODE_GRIM_KEY = "Grim";
   static String NO_1_17_MSG = "У вас отсутствует 1.17+ версия!";
   String MODE_GRIM_FALL;
   float grimFallDistance;
   double grimFallOffset;
   String MODE_REALLYWORLD_KEY;
   float cobwebFallDistance;
   double cobwebPositionOffset;

   public boolean isConnectedVia1_17() {
      if (!ViaVersionManager.getInstance().getActiveVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         return false;
      } else {
         for (UserConnection var2 : Via.getManager().getConnectionManager().getConnections()) {
            if (var2 == null) {
               return false;
            }

            if (var2.getProtocolInfo().getUsername().equalsIgnoreCase(mc.session.getProfile().getName())) {
               return true;
            }
         }

         return false;
      }
   }

   public static void initModeSetting() {
      modeSetting = new ModeSetting(CATEGORY_LABEL_RU, CATEGORY_LABEL, MODE_REALLYWORLD, KEY_BYPASS_SERVER, VAL_BYPASS_SERVER);
   }

   public AntiCheatBypassModule() {
      this.addSettings(new AbstractModuleSetting[]{modeSetting});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && modeSetting.is(MODE_GRIM_KEY) && !this.isConnectedVia1_17()) {
         ChatMessageUtil.sendPrefixedMessage(NO_1_17_MSG);
         this.toggle();
      }

      if (var1 instanceof EntityConsumerNode) {
         EntityConsumerNode var2 = (EntityConsumerNode)var1;
         if (modeSetting.is(MODE_GRIM_FALL)
            && !mc.player.isElytraFlying()
            && !mc.player.isInWater()
            && !mc.player.isOnGround()
            && mc.player.fallDistance == 0.0F) {
            mc.player.fallDistance = grimFallDistance;
            mc.player
               .connection
               .sendPacket(
                  new 9l(mc.player.getPosX(), mc.player.getPosY() - grimFallOffset, mc.player.getPosZ(), mc.player.rotationYaw, mc.player.rotationPitch, false)
               );
         }

         if (modeSetting.is(MODE_REALLYWORLD_KEY)
            && KillAuraModule.getCurrentTarget() != null
            && var2.target == KillAuraModule.getCurrentTarget()
            && !mc.player.isOnGround()
            && !mc.player.isElytraFlying()
            && !mc.player.isInWater()) {
            эл var3 = mc.player.getBoundingBox();
            boolean var4 = false;

            for (цМ var6 : цМ.getAllInBoxMutable(
               УХ.floor(var3.minX), УХ.floor(var3.minY), УХ.floor(var3.minZ), УХ.floor(var3.maxX), УХ.floor(var3.maxY), УХ.floor(var3.maxZ)
            )) {
               if (mc.world.getBlockState(var6).getBlock().equals(Рщ.COBWEB)) {
                  var4 = true;
                  break;
               }
            }

            if (var4) {
               mc.player.fallDistance = cobwebFallDistance;
               mc.player
                  .connection
                  .sendPacket(
                     new 9l(
                        mc.player.getPosX(),
                        mc.player.getPosY() + cobwebPositionOffset,
                        mc.player.getPosZ(),
                        mc.player.rotationYaw,
                        mc.player.rotationPitch,
                        false
                     )
                  );
            }
         }
      }
   }
}
