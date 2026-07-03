package sg;

public class цМ$Л extends цМ implements Comparable {
   public цМ$Л move(弟l var1) {
      return this.move(var1, 1);
   }

   public цМ$Л() {
      this(0, 0, 0);
   }

   public цМ$Л(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public цМ func_241872_a(弟l$ы var1, int var2) {
      return super.func_241872_a(var1, var2).toImmutable();
   }

   public цМ$Л setPos(int var1, int var2, int var3) {
      this.setX(var1);
      this.setY(var2);
      this.setZ(var3);
      return this;
   }

   @Override
   public цМ add(int var1, int var2, int var3) {
      return super.add(var1, var2, var3).toImmutable();
   }

   @Override
   public void setY(int var1) {
      super.setY(var1);
   }

   public цМ$Л move(弟l var1, int var2) {
      return this.setPos(this.getX() + var1.getXOffset() * var2, this.getY() + var1.getYOffset() * var2, this.getZ() + var1.getZOffset() * var2);
   }

   @Override
   public цМ toImmutable() {
      return new цМ(this);
   }

   @Override
   public void setZ(int var1) {
      super.setZ(var1);
   }

   public цМ$Л(double var1, double var3, double var5) {
      this(УХ.floor(var1), УХ.floor(var3), УХ.floor(var5));
   }

   public цМ$Л setPos(Цу var1, int var2, int var3, int var4) {
      return this.setPos(
         var1.getCoordinate(var2, var3, var4, 弟l$ы.X), var1.getCoordinate(var2, var3, var4, 弟l$ы.Y), var1.getCoordinate(var2, var3, var4, 弟l$ы.Z)
      );
   }

   public цМ$Л setPos(double var1, double var3, double var5) {
      return this.setPos(УХ.floor(var1), УХ.floor(var3), УХ.floor(var5));
   }

   public цМ$Л func_243531_h(3й var1) {
      return this.setPos(this.getX() + var1.getX(), this.getY() + var1.getY(), this.getZ() + var1.getZ());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public цМ$Л clampAxisCoordinate(弟l$ы var1, int var2, int var3) {
      switch (sg.цМ.И.$SwitchMap$net$minecraft$util$Direction$Axis[var1.ordinal()]) {
         case 1:
            return this.setPos(УХ.clamp(this.getX(), var2, var3), this.getY(), this.getZ());
         case 2:
            return this.setPos(this.getX(), УХ.clamp(this.getY(), var2, var3), this.getZ());
         case 3:
            return this.setPos(this.getX(), this.getY(), УХ.clamp(this.getZ(), var2, var3));
         default:
            throw new IllegalStateException("Unable to clamp axis " + var1);
      }
   }

   @Override
   public цМ rotate(Х9 var1) {
      return super.rotate(var1).toImmutable();
   }

   @Override
   public цМ add(double var1, double var3, double var5) {
      return super.add(var1, var3, var5).toImmutable();
   }

   @Override
   public цМ offset(弟l var1, int var2) {
      return super.offset(var1, var2).toImmutable();
   }

   public цМ$Л setAndOffset(3й var1, int var2, int var3, int var4) {
      return this.setPos(var1.getX() + var2, var1.getY() + var3, var1.getZ() + var4);
   }

   public цМ$Л setPos(3й var1) {
      return this.setPos(var1.getX(), var1.getY(), var1.getZ());
   }

   public цМ$Л setPos(long var1) {
      return this.setPos(unpackX(var1), unpackY(var1), unpackZ(var1));
   }

   public цМ$Л setAndMove(3й var1, 弟l var2) {
      return this.setPos(var1.getX() + var2.getXOffset(), var1.getY() + var2.getYOffset(), var1.getZ() + var2.getZOffset());
   }

   public цМ$Л move(int var1, int var2, int var3) {
      return this.setPos(this.getX() + var1, this.getY() + var2, this.getZ() + var3);
   }

   @Override
   public void setX(int var1) {
      super.setX(var1);
   }
}
