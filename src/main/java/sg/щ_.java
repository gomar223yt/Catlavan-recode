package sg;

import java.lang.constant.Constable;

public enum щ_ implements Constable, Comparable {
   static щ_[] $VALUES = new щ_[]{щ_.SERVERBOUND, щ_.CLIENTBOUND};
   щ_ SERVERBOUND;
   щ_ CLIENTBOUND;

   public static void 弟Я() {
      SERVERBOUND = new щ_();
      CLIENTBOUND = new щ_();
      $VALUES = $values();
   }
}
