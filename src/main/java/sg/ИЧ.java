package sg;

import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public interface ИЧ extends Жl {
   @Override
   List getEventListeners();

   @Override
   default boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return this.getListener() != null && this.isDragging() && var5 == 0 ? this.getListener().mouseDragged(var1, var3, var5, var6, var8) : false;
   }

   @Override
   void setListener(Жl var1);

   @Override
   default boolean mouseScrolled(double var1, double var3, double var5) {
      return this.getEventListenerForPos(var1, var3).filter(var6 -> var6.mouseScrolled(var1, var3, var5)).isPresent();
   }

   @Override
   boolean isDragging();

   @Override
   default Optional getEventListenerForPos(double var1, double var3) {
      for (Жl var6 : this.getEventListeners()) {
         if (var6.isMouseOver(var1, var3)) {
            return Optional.of(var6);
         }
      }

      return Optional.empty();
   }

   @Override
   default boolean keyReleased(int var1, int var2, int var3) {
      return this.getListener() != null && this.getListener().keyReleased(var1, var2, var3);
   }

   @Override
   default boolean mouseReleased(double var1, double var3, int var5) {
      this.setDragging(false);
      return this.getEventListenerForPos(var1, var3).filter(var5x -> var5x.mouseReleased(var1, var3, var5)).isPresent();
   }

   @Override
   default boolean charTyped(char var1, int var2) {
      return this.getListener() != null && this.getListener().charTyped(var1, var2);
   }

   @Override
   default boolean keyPressed(int var1, int var2, int var3) {
      return this.getListener() != null && this.getListener().keyPressed(var1, var2, var3);
   }

   @Override
   default boolean mouseClicked(double var1, double var3, int var5) {
      for (Жl var7 : this.getEventListeners()) {
         if (var7.mouseClicked(var1, var3, var5)) {
            this.setListener(var7);
            if (var5 == 0) {
               this.setDragging(true);
            }

            return true;
         }
      }

      return false;
   }

   @Override
   default void setFocusedDefault(Жl var1) {
      this.setListener(var1);
      var1.changeFocus(true);
   }

   @Override
   default boolean changeFocus(boolean var1) {
      Жl var2 = this.getListener();
      boolean var3 = var2 != null;
      if (var3 && var2.changeFocus(var1)) {
         return true;
      } else {
         List var4 = this.getEventListeners();
         int var5 = var4.indexOf(var2);
         int var6;
         if (var3 && var5 >= 0) {
            var6 = var5 + (var1 ? 1 : 0);
         } else if (var1) {
            var6 = 0;
         } else {
            var6 = var4.size();
         }

         ListIterator var7 = var4.listIterator(var6);
         BooleanSupplier var8 = var1 ? var7::hasNext : var7::hasPrevious;
         Supplier var9 = var1 ? var7::next : var7::previous;

         while (var8.getAsBoolean()) {
            Жl var10 = (Жl)var9.get();
            if (var10.changeFocus(var1)) {
               this.setListener(var10);
               return true;
            }
         }

         this.setListener((Жl)null);
         return false;
      }
   }

   @Override
   default void setListenerDefault(Жl var1) {
      this.setListener(var1);
   }

   @Override
   Жl getListener();

   @Override
   void setDragging(boolean var1);
}
