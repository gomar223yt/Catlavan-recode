package sg;

import com.mojang.serialization.DynamicLike;

public class пг$西 implements чр {
   double centerX;
   double centerZ;
   double size;
   long sizeLerpTime;
   double sizeLerpTarget;
   double damageBuffer;
   double damagePerBlock;
   int warningDistance;
   int warningTime;

   public static пг$西 deserialize(DynamicLike var0, пг$西 var1) {
      double var2 = var0.get("BorderCenterX").asDouble(var1.centerX);
      double var4 = var0.get("BorderCenterZ").asDouble(var1.centerZ);
      double var6 = var0.get("BorderSize").asDouble(var1.size);
      long var8 = var0.get("BorderSizeLerpTime").asLong(var1.sizeLerpTime);
      double var10 = var0.get("BorderSizeLerpTarget").asDouble(var1.sizeLerpTarget);
      double var12 = var0.get("BorderSafeZone").asDouble(var1.damageBuffer);
      double var14 = var0.get("BorderDamagePerBlock").asDouble(var1.damagePerBlock);
      int var16 = var0.get("BorderWarningBlocks").asInt(var1.warningDistance);
      int var17 = var0.get("BorderWarningTime").asInt(var1.warningTime);
      return new пг$西(var2, var4, var14, var12, var16, var17, var6, var8, var10);
   }

   public double getSize() {
      return this.size;
   }

   public double getDamageBuffer() {
      return this.damageBuffer;
   }

   public double getCenterX() {
      return this.centerX;
   }

   private пг$西(double var1, double var3, double var5, double var7, int var9, int var10, double var11, long var13, double var15) {
      this.centerX = var1;
      this.centerZ = var3;
      this.damagePerBlock = var5;
      this.damageBuffer = var7;
      this.warningDistance = var9;
      this.warningTime = var10;
      this.size = var11;
      this.sizeLerpTime = var13;
      this.sizeLerpTarget = var15;
   }

   private пг$西(пг var1) {
      this.centerX = var1.getCenterX();
      this.centerZ = var1.getCenterZ();
      this.damagePerBlock = var1.getDamagePerBlock();
      this.damageBuffer = var1.getDamageBuffer();
      this.warningDistance = var1.getWarningDistance();
      this.warningTime = var1.getWarningTime();
      this.size = var1.getDiameter();
      this.sizeLerpTime = var1.getTimeUntilTarget();
      this.sizeLerpTarget = var1.getTargetSize();
   }

   public double getCenterZ() {
      return this.centerZ;
   }

   public int getWarningDistance() {
      return this.warningDistance;
   }

   public double getDamagePerBlock() {
      return this.damagePerBlock;
   }

   public void serialize(ЛЛ var1) {
      var1.putDouble("BorderCenterX", this.centerX);
      var1.putDouble("BorderCenterZ", this.centerZ);
      var1.putDouble("BorderSize", this.size);
      var1.putLong("BorderSizeLerpTime", this.sizeLerpTime);
      var1.putDouble("BorderSafeZone", this.damageBuffer);
      var1.putDouble("BorderDamagePerBlock", this.damagePerBlock);
      var1.putDouble("BorderSizeLerpTarget", this.sizeLerpTarget);
      var1.putDouble("BorderWarningBlocks", (double)this.warningDistance);
      var1.putDouble("BorderWarningTime", (double)this.warningTime);
   }

   public long getSizeLerpTime() {
      return this.sizeLerpTime;
   }

   public int getWarningTime() {
      return this.warningTime;
   }

   public double getSizeLerpTarget() {
      return this.sizeLerpTarget;
   }
}
