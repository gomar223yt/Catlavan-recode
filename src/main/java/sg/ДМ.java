package sg;

import java.util.function.Predicate;

public interface ДМ extends Predicate {
   int getRepeatDelay();

   ой getSound();

   double getY();

   float getPitch();

   А衣 getCategory();

   default boolean shouldPlaySound() {
      return true;
   }

   float getVolume();

   boolean isGlobal();

   до getSoundLocation();

   default boolean canBeSilent() {
      return false;
   }

   кР getAttenuationType();

   boolean canRepeat();

   double getZ();

   double getX();

   Ч6 createAccessor(а9 var1);
}
