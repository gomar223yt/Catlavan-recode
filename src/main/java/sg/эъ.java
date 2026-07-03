package sg;

public abstract class эъ extends 衣д {
   сЮ bounds;

   public эъ(Гь var1, int var2, int var3, сЮ var4, int var5, long var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   protected void recalculateStructureSize() {
      super.recalculateStructureSize();
      byte var1 = 12;
      this.bounds.minX -= 12;
      this.bounds.minY -= 12;
      this.bounds.minZ -= 12;
      this.bounds.maxX += 12;
      this.bounds.maxY += 12;
      this.bounds.maxZ += 12;
   }
}
