package sg;

public class ИН implements Вя {
   float zOffset;
   Х5 particle;
   boolean longDistance;
   double xCoord;
   double yCoord;
   double zCoord;
   float xOffset;
   float yOffset;
   float particleSpeed;
   int particleCount;

   public void processPacket(8_ var1) {
      var1.handleParticles(this);
   }

   public float getZOffset() {
      return this.zOffset;
   }

   public ИН(Х5 var1, boolean var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, int var13) {
      this.particle = var1;
      this.longDistance = var2;
      this.xCoord = var3;
      this.yCoord = var5;
      this.zCoord = var7;
      this.xOffset = var9;
      this.yOffset = var10;
      this.zOffset = var11;
      this.particleSpeed = var12;
      this.particleCount = var13;
   }

   public float getYOffset() {
      return this.yOffset;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(2У.PARTICLE_TYPE.getId(this.particle.getType()));
      var1.writeBoolean(this.longDistance);
      var1.writeDouble(this.xCoord);
      var1.writeDouble(this.yCoord);
      var1.writeDouble(this.zCoord);
      var1.writeFloat(this.xOffset);
      var1.writeFloat(this.yOffset);
      var1.writeFloat(this.zOffset);
      var1.writeFloat(this.particleSpeed);
      var1.writeInt(this.particleCount);
      this.particle.write(var1);
   }

   private Х5 readParticle(6д var1, уI var2) {
      return var2.getDeserializer().read(var2, var1);
   }

   public ИН() {
   }

   @Override
   public void readPacketData(6д var1) {
      Object var2 = (уI)2У.PARTICLE_TYPE.getByValue(var1.readInt());
      if (var2 == null) {
         var2 = ъН.BARRIER;
      }

      this.longDistance = var1.readBoolean();
      this.xCoord = var1.readDouble();
      this.yCoord = var1.readDouble();
      this.zCoord = var1.readDouble();
      this.xOffset = var1.readFloat();
      this.yOffset = var1.readFloat();
      this.zOffset = var1.readFloat();
      this.particleSpeed = var1.readFloat();
      this.particleCount = var1.readInt();
      this.particle = this.readParticle(var1, (уI)var2);
   }

   public double getYCoordinate() {
      return this.yCoord;
   }

   public float getParticleSpeed() {
      return this.particleSpeed;
   }

   public int getParticleCount() {
      return this.particleCount;
   }

   public boolean isLongDistance() {
      return this.longDistance;
   }

   public double getZCoordinate() {
      return this.zCoord;
   }

   public float getXOffset() {
      return this.xOffset;
   }

   public Х5 getParticle() {
      return this.particle;
   }

   public double getXCoordinate() {
      return this.xCoord;
   }
}
