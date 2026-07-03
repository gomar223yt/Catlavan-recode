package sg;

public class юO extends ЮМ implements Runnable {
   public юO(boolean var1) {
      super("lightmap", () -> {
         if (var1) {
            西ж.getInstance().gameRenderer.getLightTexture().enableLightmap();
         }
      }, () -> {
         if (var1) {
            西ж.getInstance().gameRenderer.getLightTexture().disableLightmap();
         }
      }, var1);
   }
}
