package sg;

public interface Жl extends ИЧ {
   @Override
   default boolean keyReleased(int var1, int var2, int var3) {
      return false;
   }

   @Override
   default boolean charTyped(char var1, int var2) {
      return false;
   }

   @Override
   default boolean isMouseOver(double var1, double var3) {
      return false;
   }

   @Override
   default boolean mouseScrolled(double var1, double var3, double var5) {
      return false;
   }

   @Override
   default boolean keyPressed(int var1, int var2, int var3) {
      return false;
   }

   @Override
   default void mouseMoved(double var1, double var3) {
   }

   @Override
   default boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   @Override
   default boolean changeFocus(boolean var1) {
      return false;
   }

   @Override
   default boolean mouseClicked(double var1, double var3, int var5) {
      return false;
   }

   @Override
   default boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return false;
   }
}
