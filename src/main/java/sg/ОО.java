package sg;

import java.lang.constant.Constable;

public enum ОО implements Constable, Comparable {
   static ОО[] $VALUES = new ОО[]{ОО.CHAT, ОО.SYSTEM, ОО.GAME_INFO};
   byte id;
   boolean interrupts;
   ОО CHAT;
   ОО SYSTEM;
   ОО GAME_INFO;

   private ОО(byte var3, boolean var4) {
      this.id = var3;
      this.interrupts = var4;
   }

   public byte getId() {
      return this.id;
   }

   public static ОО byId(byte var0) {
      for (ОО var4 : values()) {
         if (var0 == var4.id) {
            return var4;
         }
      }

      return CHAT;
   }

   public boolean getInterrupts() {
      return this.interrupts;
   }

   public static void Б0() {
      CHAT = new ОО((byte)0, false);
      SYSTEM = new ОО((byte)1, true);
      GAME_INFO = new ОО((byte)2, true);
      $VALUES = $values();
   }
}
