package catlavan.render;

import catlavan.util.McContextHolder;

final class ScreenBoundsTracker implements McContextHolder {
   static float INITIAL_MIN_X = Float.MAX_VALUE;
   float minX = INITIAL_MIN_X;
   static float INITIAL_MIN_Y = Float.MAX_VALUE;
   float minY = INITIAL_MIN_Y;
   static float INITIAL_MAX_X = Float.MIN_VALUE;
   float maxX = INITIAL_MAX_X;
   static float INITIAL_MAX_Y = Float.MIN_VALUE;
   float maxY = INITIAL_MAX_Y;
   static float RESET_MIN_X = Float.MAX_VALUE;
   static float RESET_MIN_Y = Float.MAX_VALUE;
   static float RESET_MAX_X = Float.MIN_VALUE;
   static float RESET_MAX_Y = Float.MIN_VALUE;
   static float DEFAULT_MIN_X = Float.MAX_VALUE;
   static float DEFAULT_MIN_Y = Float.MAX_VALUE;
   static float DEFAULT_MAX_X = Float.MIN_VALUE;
   static float DEFAULT_MAX_Y = Float.MIN_VALUE;

   private ScreenBoundsTracker() {
   }

   private boolean isValid() {
      return this.minX != RESET_MIN_X && this.minY != RESET_MIN_Y && this.maxX != RESET_MAX_X && this.maxY != RESET_MAX_Y;
   }

   private void reset() {
      this.minX = DEFAULT_MIN_X;
      this.minY = DEFAULT_MIN_Y;
      this.maxX = DEFAULT_MAX_X;
      this.maxY = DEFAULT_MAX_Y;
   }

   private void expand(float var1, float var2) {
      this.minX = Math.min(this.minX, var1);
      this.minY = Math.min(this.minY, var2);
      this.maxX = Math.max(this.maxX, var1);
      this.maxY = Math.max(this.maxY, var2);
   }
}
