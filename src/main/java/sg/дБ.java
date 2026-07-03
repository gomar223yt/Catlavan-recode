package sg;

public class дБ implements НЗ {
   су toast;
   х必 tutorial;
   int timeWaiting;
   щЖ TITLE;
   щЖ DESCRIPTION;

   @Override
   public void onStop() {
      if (this.toast != null) {
         this.toast.hide();
         this.toast = null;
      }
   }

   public дБ(х必 var1) {
      this.tutorial = var1;
   }

   public static boolean hasCrafted(п7 var0, еъ var1) {
      for (ф9 var3 : var1.getAllElements()) {
         if (var0.getStats().getValue(Oс.ITEM_CRAFTED.get(var3)) > 0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void tick() {
      this.timeWaiting++;
      if (this.tutorial.getGameType() != ТШ.SURVIVAL) {
         this.tutorial.setStep(СI.NONE);
      } else {
         if (this.timeWaiting == 1) {
            п7 var1 = this.tutorial.getMinecraft().player;
            if (var1 != null) {
               if (var1.inventory.hasTag(П_.PLANKS)) {
                  this.tutorial.setStep(СI.NONE);
                  return;
               }

               if (hasCrafted(var1, П_.PLANKS)) {
                  this.tutorial.setStep(СI.NONE);
                  return;
               }
            }
         }

         if (this.timeWaiting >= 1200 && this.toast == null) {
            this.toast = new су(ЛЫ.WOODEN_PLANKS, TITLE, DESCRIPTION, false);
            this.tutorial.getMinecraft().getToastGui().add(this.toast);
         }
      }
   }

   @Override
   public void handleSetSlot(мЕ var1) {
      ф9 var2 = var1.getItem();
      if (П_.PLANKS.contains(var2)) {
         this.tutorial.setStep(СI.NONE);
      }
   }

   public static void ЗЙ() {
      TITLE = new йа("tutorial.craft_planks.title");
      DESCRIPTION = new йа("tutorial.craft_planks.description");
   }
}
