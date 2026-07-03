package sg;

import java.util.Objects;
import java.util.UUID;

public interface Iж extends 1Х$西 {
   ск getAttackTarget();

   int getAngerTime();

   void setAngerTime(int var1);

   default void writeAngerNBT(ЛЛ var1) {
      var1.putInt("AngerTime", this.getAngerTime());
      if (this.getAngerTarget() != null) {
         var1.putUniqueId("AngryAt", this.getAngerTarget());
      }
   }

   default boolean func_233680_b_(ск var1) {
      if (!诶А.CAN_HOSTILE_AI_TARGET.test(var1)) {
         return false;
      } else {
         return var1.getType() == 1Х.PLAYER && this.func_241357_a_(var1.world) ? true : var1.getUniqueID().equals(this.getAngerTarget());
      }
   }

   void func_230258_H__();

   void func_230246_e_(М3 var1);

   default boolean func_241357_a_(Вг var1) {
      return var1.getGameRules().getBoolean(вЯ.UNIVERSAL_ANGER) && this.func_233678_J__() && this.getAngerTarget() == null;
   }

   UUID getAngerTarget();

   default void func_241355_J__() {
      this.func_241356_K__();
      this.func_230258_H__();
   }

   default void func_241359_a_(Oм var1, boolean var2) {
      ск var3 = this.getAttackTarget();
      UUID var4 = this.getAngerTarget();
      if ((var3 == null || var3.getShouldBeDead()) && var4 != null && var1.getEntityByUuid(var4) instanceof 0Ф) {
         this.func_241356_K__();
      } else {
         if (var3 != null && !Objects.equals(var4, var3.getUniqueID())) {
            this.setAngerTarget(var3.getUniqueID());
            this.func_230258_H__();
         }

         if (this.getAngerTime() > 0 && (var3 == null || var3.getType() != 1Х.PLAYER || !var2)) {
            this.setAngerTime(this.getAngerTime() - 1);
            if (this.getAngerTime() == 0) {
               this.func_241356_K__();
            }
         }
      }
   }

   default void readAngerNBT(Oм var1, ЛЛ var2) {
      this.setAngerTime(var2.getInt("AngerTime"));
      if (!var2.hasUniqueId("AngryAt")) {
         this.setAngerTarget((UUID)null);
      } else {
         UUID var3 = var2.getUniqueId("AngryAt");
         this.setAngerTarget(var3);
         ЪЮ var4 = var1.getEntityByUuid(var3);
         if (var4 != null) {
            if (var4 instanceof 0Ф) {
               this.setRevengeTarget((0Ф)var4);
            }

            if (var4.getType() == 1Х.PLAYER) {
               this.func_230246_e_((М3)var4);
            }
         }
      }
   }

   default void func_233681_b_(М3 var1) {
      if (var1.world.getGameRules().getBoolean(вЯ.FORGIVE_DEAD_PLAYERS) && var1.getUniqueID().equals(this.getAngerTarget())) {
         this.func_241356_K__();
      }
   }

   void setAngerTarget(UUID var1);

   default boolean func_233678_J__() {
      return this.getAngerTime() > 0;
   }

   void setRevengeTarget(ск var1);

   default void func_241356_K__() {
      this.setRevengeTarget((ск)null);
      this.setAngerTarget((UUID)null);
      this.setAttackTarget((ск)null);
      this.setAngerTime(0);
   }

   void setAttackTarget(ск var1);
}
