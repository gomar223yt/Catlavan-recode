package catlavan.module.world;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BlockInfoEntry;
import catlavan.util.BotManager;
import catlavan.util.McContextHolder;
import sg.Iн;
import sg.OЯ;
import sg.Вг;
import sg.Ды;
import sg.М3;
import sg.УХ;
import sg.ЭГ;
import sg.а4;
import sg.дЖ;
import sg.йщ;
import sg.ф;
import sg.цМ;
import sg.цМ$Л;
import sg.弟l;
import sg.必И;

public class FastBreakModule extends Module implements McContextHolder {
   弟l targetFace;
   цМ$Л targetBlockPos;
   int tickCounter;
   static int INVALID_Y_MIN = Integer.MIN_VALUE;
   int prevTickCounter;
   static int INVALID_Y_MAX = Integer.MIN_VALUE;
   int blockedY;
   float defaultRange;
   double BLOCK_OFFSET_X;
   double BLOCK_OFFSET_Y;
   double BLOCK_OFFSET_Z;
   double EYE_OFFSET_X;
   double EYE_OFFSET_Y;
   double EYE_OFFSET_Z;
   double RAD_TO_DEG;
   float YAW_OFFSET;
   double RAD_TO_DEG_PITCH;
   float PITCH_MIN;
   float PITCH_MAX;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof BlockInfoEntry) {
         BlockInfoEntry var2 = (BlockInfoEntry)var1;
         this.targetFace = var2.getData();
         this.targetBlockPos.setPos(var2.getBlockPos());
      }

      if (var1 instanceof дЖ) {
         if (this.tickCounter >= 0) {
            for (Iн var3 : BotManager.botList) {
               if (var3 != null && var3.ы != null && var3.ы.й != null && var3.ы.О() != null && this.method2152(var3)) {
                  弟l var4 = this.targetFace == null ? 弟l.UP : this.targetFace;
                  method7377(var3.ы.й, this.targetBlockPos);
                  var3.ы.Ц(new а4(必И.STOP_DESTROY_BLOCK, this.targetBlockPos, var4));
                  var3.ы.Ц(new ЭГ(ф.MAIN_HAND));
               }
            }
         } else {
            this.tickCounter++;
         }
      }
   }

   private static boolean method5502(Вг var0, цМ var1, boolean var2) {
      if (var0 == null) {
         return false;
      } else {
         йщ var3 = var0.getBlockState(var1);
         if (var3 == null) {
            return false;
         } else {
            return !var2 && var3.getBlockHardness(var0, var1) < 0.0F ? false : var3.getShape(var0, var1) != OЯ.empty();
         }
      }
   }

   public FastBreakModule() {
      this.targetBlockPos = new цМ$Л(0, INVALID_Y_MIN, 0);
   }

   @Override
   public void onEnable() {
      this.tickCounter = 0;
      this.prevTickCounter = 999;
      this.targetBlockPos.setPos(0, INVALID_Y_MAX, 0);
      this.targetFace = null;
      super.onEnable();
   }

   private boolean method2152(Iн var1) {
      if (var1 != null && var1.ы != null && var1.ы.й != null && var1.ы.О() != null) {
         if (this.targetBlockPos.getY() == blockedY) {
            return false;
         } else if (this.targetBlockPos.getY() >= 0 && this.targetBlockPos.getY() < 256) {
            float var2 = var1.ы.й != null ? var1.ы.й.зэ() : defaultRange;
            double var3 = var1.ы
               .й
               .getPositionVec()
               .distanceTo(
                  new Ды(
                     (double)this.targetBlockPos.getX() + BLOCK_OFFSET_X,
                     (double)this.targetBlockPos.getY() + BLOCK_OFFSET_Y,
                     (double)this.targetBlockPos.getZ() + BLOCK_OFFSET_Z
                  )
               );
            if (var3 > (double)var2) {
               return false;
            } else {
               boolean var5 = var1.ы.й != null && var1.ы.й.зТ();
               return method5502(var1.ы.О(), this.targetBlockPos, var5);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void method7377(М3 var0, цМ var1) {
      Ды var2 = var0.getEyePosition(1.0F);
      Ды var3 = new Ды((double)var1.getX() + EYE_OFFSET_X, (double)var1.getY() + EYE_OFFSET_Y, (double)var1.getZ() + EYE_OFFSET_Z);
      Ды var4 = var3.subtract(var2);
      double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
      float var7 = (float)(УХ.atan2(var4.z, var4.x) * RAD_TO_DEG) - YAW_OFFSET;
      float var8 = (float)(-(УХ.atan2(var4.y, var5) * RAD_TO_DEG_PITCH));
      var7 = УХ.wrapDegrees(var7);
      var8 = УХ.clamp(var8, PITCH_MIN, PITCH_MAX);
      var0.rotationYaw = var7;
      var0.rotationPitch = var8;
      var0.rotationYawHead = var7;
      var0.renderYawOffset = var7;
   }
}
