package catlavan.util;

import catlavan.network.ViaVersionManager;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import sg.М3;
import sg.ЪЮ;
import sg.ф;
import sg.фУ;
import sg.ч7;
import sg.西ж;

public class CombatUtil implements McContextHolder {
   static 西ж mc;

   public static void swingArm(фУ var0, ф var1) {
      if (var0 != null && var0.getType() != ч7.ENTITY) {
         mc.player.swingArm(var1);
      }
   }

   public static void attackEntity(М3 var0, ЪЮ var1, ф var2) {
      if (ViaVersionManager.getInstance().getActiveVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         mc.player.swingArm(var2);
         mc.playerController.attackEntity(var0, var1);
      } else {
         mc.playerController.attackEntity(var0, var1);
         mc.player.swingArm(var2);
      }
   }
}
