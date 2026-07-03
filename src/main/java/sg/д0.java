package sg;

public class д0 extends ЮМ implements Runnable {
   public д0(boolean var1) {
      super("overlay", () -> {
         if (var1) {
            西ж.getInstance().gameRenderer.getOverlayTexture().setupOverlayColor();
         }
      }, () -> {
         if (var1) {
            西ж.getInstance().gameRenderer.getOverlayTexture().teardownOverlayColor();
         }
      }, var1);
   }
}
