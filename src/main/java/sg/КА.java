package sg;

public class КА implements Ц2 {
   long[] frames = new long[240];
   int index;
   int lastIndex;
   int counter;

   public long[] getFrames() {
      return this.frames;
   }

   public int getIndex() {
      return this.index;
   }

   public int getLastIndex() {
      return this.lastIndex;
   }

   public void addFrame(long var1) {
      this.frames[this.index] = var1;
      this.index++;
      if (this.index == 240) {
         this.index = 0;
      }

      if (this.counter < 240) {
         this.lastIndex = 0;
         this.counter++;
      } else {
         this.lastIndex = this.parseIndex(this.index + 1);
      }
   }

   public int getLineHeight(long var1, int var3, int var4) {
      double var5 = (double)var1 / (double)(1000000000L / (long)var4);
      return (int)(var5 * (double)var3);
   }

   public int parseIndex(int var1) {
      return var1 % 240;
   }
}
