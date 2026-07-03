package sg;

public class жх implements НЗ {
   int timeWaiting;
   х必 tutorial;
   су toast;
   щЖ TITLE;
   щЖ DESCRIPTION;

   @Override
   public void tick() {
      this.timeWaiting++;
      if (this.tutorial.getGameType() != ТШ.SURVIVAL) {
         this.tutorial.setStep(СI.NONE);
      } else if (this.timeWaiting >= 600 && this.toast == null) {
         this.toast = new су(ЛЫ.RECIPE_BOOK, TITLE, DESCRIPTION, false);
         this.tutorial.getMinecraft().getToastGui().add(this.toast);
      }
   }

   public жх(х必 var1) {
      this.tutorial = var1;
   }

   @Override
   public void onStop() {
      if (this.toast != null) {
         this.toast.hide();
         this.toast = null;
      }
   }

   @Override
   public void openInventory() {
      this.tutorial.setStep(СI.CRAFT_PLANKS);
   }

   public static void Ве() {
      TITLE = new йа("tutorial.open_inventory.title");
      DESCRIPTION = new йа("tutorial.open_inventory.description", х必.createKeybindComponent("inventory"));
   }
}
