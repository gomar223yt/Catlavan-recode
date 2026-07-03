package sg;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class Гд extends 3й implements Comparable {
   public ъС asChunkPos() {
      return new ъС(this.getSectionX(), this.getSectionZ());
   }

   public static long toSectionColumnPos(long var0) {
      return var0 & -1048576L;
   }

   public Stream allBlocksWithin() {
      return цМ.getAllInBox(this.getWorldStartX(), this.getWorldStartY(), this.getWorldStartZ(), this.getWorldEndX(), this.getWorldEndY(), this.getWorldEndZ());
   }

   public int getWorldStartZ() {
      return this.getSectionZ() << 4;
   }

   public long asLong() {
      return asLong(this.getSectionX(), this.getSectionY(), this.getSectionZ());
   }

   public static int extractZ(long var0) {
      return (int)(var0 << 22 >> 42);
   }

   public static short toRelativeOffset(цМ var0) {
      int var1 = mask(var0.getX());
      int var2 = mask(var0.getY());
      int var3 = mask(var0.getZ());
      return (short)(var1 << 8 | var3 << 4 | var2 << 0);
   }

   public int getWorldEndY() {
      return (this.getSectionY() << 4) + 15;
   }

   public static long withOffset(long var0, 弟l var2) {
      return withOffset(var0, var2.getXOffset(), var2.getYOffset(), var2.getZOffset());
   }

   public static Гд from(ъС var0, int var1) {
      return new Гд(var0.x, var1, var0.z);
   }

   public int getWorldStartY() {
      return this.getSectionY() << 4;
   }

   public static Гд of(int var0, int var1, int var2) {
      return new Гд(var0, var1, var2);
   }

   public static Гд from(long var0) {
      return new Гд(extractX(var0), extractY(var0), extractZ(var0));
   }

   public static Гд from(цМ var0) {
      return new Гд(toChunk(var0.getX()), toChunk(var0.getY()), toChunk(var0.getZ()));
   }

   public static Stream getAllInBox(int var0, int var1, int var2, int var3, int var4, int var5) {
      return StreamSupport.stream(new Гд$西((long)((var3 - var0 + 1) * (var4 - var1 + 1) * (var5 - var2 + 1)), 64, var0, var1, var2, var3, var4, var5), false);
   }

   public int getSectionZ() {
      return this.getZ();
   }

   public static int mask(int var0) {
      return var0 & 15;
   }

   public static int func_243642_b(short var0) {
      return var0 >>> 0 & 15;
   }

   public static long asLong(int var0, int var1, int var2) {
      long var3 = 0L;
      var3 |= ((long)var0 & 4194303L) << 42;
      var3 |= ((long)var1 & 1048575L) << 0;
      return var3 | ((long)var2 & 4194303L) << 20;
   }

   public int getWorldEndX() {
      return (this.getSectionX() << 4) + 15;
   }

   public static Гд from(ЪЮ var0) {
      return new Гд(toChunk(УХ.floor(var0.getPosX())), toChunk(УХ.floor(var0.getPosY())), toChunk(УХ.floor(var0.getPosZ())));
   }

   private Гд(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public static int func_243643_c(short var0) {
      return var0 >>> 4 & 15;
   }

   public static int toWorld(int var0) {
      return var0 << 4;
   }

   public static Stream getAllInBox(Гд var0, int var1) {
      int var2 = var0.getSectionX();
      int var3 = var0.getSectionY();
      int var4 = var0.getSectionZ();
      return getAllInBox(var2 - var1, var3 - var1, var4 - var1, var2 + var1, var3 + var1, var4 + var1);
   }

   public static int func_243641_a(short var0) {
      return var0 >>> 8 & 15;
   }

   public static int toChunk(int var0) {
      return var0 >> 4;
   }

   public static long withOffset(long var0, int var2, int var3, int var4) {
      return asLong(extractX(var0) + var2, extractY(var0) + var3, extractZ(var0) + var4);
   }

   public цМ getCenter() {
      byte var1 = 8;
      return this.asBlockPos().add(8, 8, 8);
   }

   public цМ func_243647_g(short var1) {
      return new цМ(this.func_243644_d(var1), this.func_243645_e(var1), this.func_243646_f(var1));
   }

   public int func_243646_f(short var1) {
      return this.getWorldStartZ() + func_243643_c(var1);
   }

   public int getSectionY() {
      return this.getY();
   }

   public цМ asBlockPos() {
      return new цМ(toWorld(this.getSectionX()), toWorld(this.getSectionY()), toWorld(this.getSectionZ()));
   }

   public static int extractY(long var0) {
      return (int)(var0 << 44 >> 44);
   }

   public int func_243644_d(short var1) {
      return this.getWorldStartX() + func_243641_a(var1);
   }

   public int getWorldEndZ() {
      return (this.getSectionZ() << 4) + 15;
   }

   public int getSectionX() {
      return this.getX();
   }

   public static Stream func_229421_b_(ъС var0, int var1) {
      int var2 = var0.x;
      int var3 = var0.z;
      return getAllInBox(var2 - var1, 0, var3 - var1, var2 + var1, 15, var3 + var1);
   }

   public static long worldToSection(long var0) {
      return asLong(toChunk(цМ.unpackX(var0)), toChunk(цМ.unpackY(var0)), toChunk(цМ.unpackZ(var0)));
   }

   public static int extractX(long var0) {
      return (int)(var0 << 0 >> 42);
   }

   public int func_243645_e(short var1) {
      return this.getWorldStartY() + func_243642_b(var1);
   }

   public int getWorldStartX() {
      return this.getSectionX() << 4;
   }
}
