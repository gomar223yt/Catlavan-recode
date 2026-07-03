package sg;

import java.lang.constant.Constable;

public enum еБ implements Constable, Comparable {
   static еБ[] $VALUES = new еБ[]{еБ.FILE, еБ.SOUND_EVENT};
   String name;
   еБ FILE;
   еБ SOUND_EVENT;

   private еБ(String var3) {
      this.name = var3;
   }

   public static еБ getByName(String var0) {
      for (еБ var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static void Ыф() {
      FILE = new еБ("file");
      SOUND_EVENT = new еБ("event");
      $VALUES = $values();
   }
}
