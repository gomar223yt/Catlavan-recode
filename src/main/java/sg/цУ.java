package sg;

public class цУ implements НЗ {
   су toast;
   х必 tutorial;
   int resetCount;
   щЖ TITLE;
   щЖ DESCRIPTION;
   int timeWaiting;

   @Override
   public void onHitBlock(Э诶 var1, цМ var2, йщ var3, float var4) {
      boolean var5 = var3.isIn(Еи.LOGS);
      if (var5 && var4 > 0.0F) {
         if (this.toast != null) {
            this.toast.setProgress(var4);
         }

         if (var4 >= 1.0F) {
            this.tutorial.setStep(СI.OPEN_INVENTORY);
         }
      } else if (this.toast != null) {
         this.toast.setProgress(0.0F);
      } else if (var5) {
         this.resetCount++;
      }
   }

   public static void ИВ() {
      TITLE = new йа("tutorial.punch_tree.title");
      DESCRIPTION = new йа("tutorial.punch_tree.description", х必.createKeybindComponent("attack"));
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
               if (var1.inventory.hasTag(П_.LOGS)) {
                  this.tutorial.setStep(СI.CRAFT_PLANKS);
                  return;
               }

               if (ыБ.hasPunchedTreesPreviously(var1)) {
                  this.tutorial.setStep(СI.CRAFT_PLANKS);
                  return;
               }
            }
         }

         if ((this.timeWaiting >= 600 || this.resetCount > 3) && this.toast == null) {
            this.toast = new су(ЛЫ.TREE, TITLE, DESCRIPTION, true);
            this.tutorial.getMinecraft().getToastGui().add(this.toast);
         }
      }
   }

   @Override
   public void handleSetSlot(мЕ var1) {
      if (П_.LOGS.contains(var1.getItem())) {
         this.tutorial.setStep(СI.CRAFT_PLANKS);
      }
   }

   public цУ(х必 var1) {
      this.tutorial = var1;
   }

   @Override
   public void onStop() {
      if (this.toast != null) {
         this.toast.hide();
         this.toast = null;
      }
   }
}
