package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public class их implements цЭ {
   boolean tracking;
   юД loggingListener;
   ъС center = new ъС(0, 0);
   int diameter;
   int positionOffset;
   int field_219531_f;
   Long2ObjectOpenHashMap statuses;

   @Override
   public void start(ъС var1) {
      if (this.tracking) {
         this.loggingListener.start(var1);
         this.center = var1;
      }
   }

   public их(int var1) {
      this.loggingListener = new юД(var1);
      this.diameter = var1 * 2 + 1;
      this.positionOffset = var1 + РМ.maxDistance();
      this.field_219531_f = this.positionOffset * 2 + 1;
      this.statuses = new Long2ObjectOpenHashMap();
   }

   public void startTracking() {
      this.tracking = true;
      this.statuses.clear();
   }

   public РМ getStatus(int var1, int var2) {
      return (РМ)this.statuses.get(ъС.asLong(var1 + this.center.x - this.positionOffset, var2 + this.center.z - this.positionOffset));
   }

   public int func_219523_d() {
      return this.field_219531_f;
   }

   @Override
   public void statusChanged(ъС var1, РМ var2) {
      if (this.tracking) {
         this.loggingListener.statusChanged(var1, var2);
         if (var2 == null) {
            this.statuses.remove(var1.asLong());
         } else {
            this.statuses.put(var1.asLong(), var2);
         }
      }
   }

   public int getDiameter() {
      return this.diameter;
   }

   @Override
   public void stop() {
      this.tracking = false;
      this.loggingListener.stop();
   }

   public int getPercentDone() {
      return this.loggingListener.getPercentDone();
   }
}
