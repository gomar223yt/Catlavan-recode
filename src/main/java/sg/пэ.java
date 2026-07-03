package sg;

import com.google.common.collect.Lists;
import java.util.List;

public class пэ implements Вя {
   float motionX;
   float strength;
   float motionZ;
   double posX;
   double posY;
   double posZ;
   List affectedBlockPositions;
   float motionY;

   public float getMotionX() {
      return this.motionX;
   }

   public float getStrength() {
      return this.strength;
   }

   public float getMotionZ() {
      return this.motionZ;
   }

   public пэ(double var1, double var3, double var5, float var7, List var8, Ды var9) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      this.strength = var7;
      this.affectedBlockPositions = Lists.newArrayList(var8);
      if (var9 != null) {
         this.motionX = (float)var9.x;
         this.motionY = (float)var9.y;
         this.motionZ = (float)var9.z;
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.posX = (double)var1.readFloat();
      this.posY = (double)var1.readFloat();
      this.posZ = (double)var1.readFloat();
      this.strength = var1.readFloat();
      int var2 = var1.readInt();
      this.affectedBlockPositions = Lists.newArrayListWithCapacity(var2);
      int var3 = УХ.floor(this.posX);
      int var4 = УХ.floor(this.posY);
      int var5 = УХ.floor(this.posZ);

      for (int var6 = 0; var6 < var2; var6++) {
         int var7 = var1.readByte() + var3;
         int var8 = var1.readByte() + var4;
         int var9 = var1.readByte() + var5;
         this.affectedBlockPositions.add(new цМ(var7, var8, var9));
      }

      this.motionX = var1.readFloat();
      this.motionY = var1.readFloat();
      this.motionZ = var1.readFloat();
   }

   public double getZ() {
      return this.posZ;
   }

   public void processPacket(8_ var1) {
      var1.handleExplosion(this);
   }

   public double getY() {
      return this.posY;
   }

   public пэ() {
   }

   public float getMotionY() {
      return this.motionY;
   }

   public List getAffectedBlockPositions() {
      return this.affectedBlockPositions;
   }

   public double getX() {
      return this.posX;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeFloat((float)this.posX);
      var1.writeFloat((float)this.posY);
      var1.writeFloat((float)this.posZ);
      var1.writeFloat(this.strength);
      var1.writeInt(this.affectedBlockPositions.size());
      int var2 = УХ.floor(this.posX);
      int var3 = УХ.floor(this.posY);
      int var4 = УХ.floor(this.posZ);

      for (цМ var6 : this.affectedBlockPositions) {
         int var7 = var6.getX() - var2;
         int var8 = var6.getY() - var3;
         int var9 = var6.getZ() - var4;
         var1.writeByte(var7);
         var1.writeByte(var8);
         var1.writeByte(var9);
      }

      var1.writeFloat(this.motionX);
      var1.writeFloat(this.motionY);
      var1.writeFloat(this.motionZ);
   }
}
