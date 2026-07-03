package sg;

import java.lang.constant.Constable;

public enum юк implements Constable, Comparable {
   static юк[] $VALUES = new юк[]{юк.TASK, юк.CHALLENGE, юк.GOAL};
   String name;
   int icon;
   ж诶 format;
   щЖ translatedToast;
   юк TASK;
   юк CHALLENGE;
   юк GOAL;

   private юк(String var3, int var4, ж诶 var5) {
      this.name = var3;
      this.icon = var4;
      this.format = var5;
      this.translatedToast = new йа("advancements.toast." + var3);
   }

   public String getName() {
      return this.name;
   }

   public int getIcon() {
      return this.icon;
   }

   public static юк byName(String var0) {
      for (юк var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Unknown frame type '" + var0 + "'");
   }

   public ж诶 getFormat() {
      return this.format;
   }

   public щЖ getTranslatedToast() {
      return this.translatedToast;
   }

   public static void АГ() {
      TASK = new юк("task", 0, ж诶.GREEN);
      CHALLENGE = new юк("challenge", 26, ж诶.DARK_PURPLE);
      GOAL = new юк("goal", 52, ж诶.GREEN);
      $VALUES = $values();
   }
}
