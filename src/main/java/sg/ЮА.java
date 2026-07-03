package sg;

public class ЮА implements Лц {
   Х8 renderChunk;
   弟l facing;
   int setFacing;
   int counter;

   public ЮА(Х8 var1, 弟l var2, int var3) {
      this.renderChunk = var1;
      this.facing = var2;
      this.setFacing = var3;
   }

   public boolean hasDirection(弟l var1) {
      return (this.setFacing & 1 << var1.ordinal()) > 0;
   }

   public void setDirection(byte var1, 弟l var2) {
      this.setFacing = this.setFacing | var1 | 1 << this.facing.ordinal();
   }

   private void initialize(弟l var1, int var2, int var3) {
      this.facing = var1;
      this.setFacing = var2;
      this.counter = var3;
   }
}
