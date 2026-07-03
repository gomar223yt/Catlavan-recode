package sg;

public class Ья extends ЮМ implements Runnable {
   public Ья(boolean var1) {
      super("diffuse_lighting", () -> {
         if (var1) {
            бп.enableStandardItemLighting();
         }
      }, () -> {
         if (var1) {
            бп.disableStandardItemLighting();
         }
      }, var1);
   }
}
