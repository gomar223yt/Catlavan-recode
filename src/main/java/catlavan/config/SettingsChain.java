package catlavan.config;

import catlavan.render.AnimKeyframe;
import java.util.function.Supplier;

final class SettingsChain implements Supplier {
   AnimKeyframe[] entries;
   SettingsChain emptyInstance;
   float weight;

   private boolean isEmpty() {
      return this.entries.length == 0;
   }

   public static void initEmpty() {
      emptyInstance = new SettingsChain(new AnimKeyframe[0], 0.0F);
   }

   private SettingsChain(AnimKeyframe[] var1, float var2) {
      this.entries = var1;
      this.weight = var2;
   }
}
