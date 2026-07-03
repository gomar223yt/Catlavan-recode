package catlavan.util;

import sg.Пх;

public class ComparableChecker implements Comparable {
   public static boolean isEnabled(Пх var0) {
      if (var0 instanceof ExtendedChunk) {
         ExtendedChunk var1 = (ExtendedChunk)var0;
         return var1.isLoaded();
      } else {
         return false;
      }
   }

   public static boolean isDisabled(Пх var0) {
      if (var0 instanceof ExtendedChunk) {
         ExtendedChunk var1 = (ExtendedChunk)var0;
         return var1.hasEntitiesAdded();
      } else {
         return true;
      }
   }
}
