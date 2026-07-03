package sg;

public class нП implements Вя {
   long totalWorldTime;
   long worldTime;

   @Override
   public void readPacketData(6д var1) {
      this.totalWorldTime = var1.readLong();
      this.worldTime = var1.readLong();
   }

   public long getWorldTime() {
      return this.worldTime;
   }

   public нП(long var1, long var3, boolean var5) {
      this.totalWorldTime = var1;
      this.worldTime = var3;
      if (!var5) {
         this.worldTime = -this.worldTime;
         if (this.worldTime == 0L) {
            this.worldTime = -1L;
         }
      }
   }

   public void processPacket(8_ var1) {
      var1.handleTimeUpdate(this);
   }

   public нП() {
   }

   public long getTotalWorldTime() {
      return this.totalWorldTime;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.totalWorldTime);
      var1.writeLong(this.worldTime);
   }
}
