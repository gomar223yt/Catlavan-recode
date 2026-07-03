package sg;

public class Ух implements иЦ {
   int frameIndex;
   int frameTime;

   public Ух(int var1) {
      this(var1, -1);
   }

   public Ух(int var1, int var2) {
      this.frameIndex = var1;
      this.frameTime = var2;
   }

   public int getFrameIndex() {
      return this.frameIndex;
   }

   public boolean hasNoTime() {
      return this.frameTime == -1;
   }

   public int getFrameTime() {
      return this.frameTime;
   }
}
