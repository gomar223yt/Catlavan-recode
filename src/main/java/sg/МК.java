package sg;

public class МК implements Вя {
   int entityId;
   boolean isMovePacket;
   boolean onGround;
   short posX;
   short posY;
   short posZ;
   byte yaw;
   byte pitch;
   boolean rotating;

   public МК(int var1) {
      this.entityId = var1;
   }

   public static double func_244299_a(long var0) {
      return (double)var0 / 4096.0;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
   }

   public void processPacket(8_ var1) {
      var1.handleEntityMovement(this);
   }

   public static long func_218743_a(double var0) {
      return УХ.lfloor(var0 * 4096.0);
   }

   public static Ды func_218744_a(long var0, long var2, long var4) {
      return new Ды((double)var0, (double)var2, (double)var4).scale(2.4414062E-4F);
   }

   public boolean func_229745_h_() {
      return this.isMovePacket;
   }

   public boolean getOnGround() {
      return this.onGround;
   }

   public Ды func_244300_a(Ды var1) {
      double var2 = this.posX == 0 ? var1.x : func_244299_a(func_218743_a(var1.x) + (long)this.posX);
      double var4 = this.posY == 0 ? var1.y : func_244299_a(func_218743_a(var1.y) + (long)this.posY);
      double var6 = this.posZ == 0 ? var1.z : func_244299_a(func_218743_a(var1.z) + (long)this.posZ);
      return new Ды(var2, var4, var6);
   }

   public МК() {
   }

   public byte getYaw() {
      return this.yaw;
   }

   public byte getPitch() {
      return this.pitch;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
   }

   public boolean isRotating() {
      return this.rotating;
   }

   @Override
   public String toString() {
      return "Entity_" + super.toString();
   }

   public ЪЮ getEntity(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }
}
