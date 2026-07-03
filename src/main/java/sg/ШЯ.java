package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.function.Consumer;

public abstract class ШЯ implements Consumer {
   boolean canOpenDoors;
   Int2ObjectMap pointMap = new Int2ObjectOpenHashMap();
   boolean canEnterDoors;
   O7 blockaccess;
   0Ф entity;
   int entitySizeX;
   int entitySizeY;
   int entitySizeZ;
   boolean canSwim;

   public void setCanOpenDoors(boolean var1) {
      this.canOpenDoors = var1;
   }

   public abstract int func_222859_a(ЖР[] var1, ЖР var2);

   public void setCanEnterDoors(boolean var1) {
      this.canEnterDoors = var1;
   }

   protected ЖР func_237223_a_(цМ var1) {
      return this.openPoint(var1.getX(), var1.getY(), var1.getZ());
   }

   public void func_225578_a_(O7 var1, 0Ф var2) {
      this.blockaccess = var1;
      this.entity = var2;
      this.pointMap.clear();
      this.entitySizeX = УХ.floor(var2.getWidth() + 1.0F);
      this.entitySizeY = УХ.floor(var2.getHeight() + 1.0F);
      this.entitySizeZ = УХ.floor(var2.getWidth() + 1.0F);
   }

   public boolean getCanOpenDoors() {
      return this.canOpenDoors;
   }

   protected ЖР openPoint(int var1, int var2, int var3) {
      return (ЖР)this.pointMap.computeIfAbsent(ЖР.makeHash(var1, var2, var3), var3x -> new ЖР(var1, var2, var3));
   }

   public abstract lМ getPathNodeType(O0 var1, int var2, int var3, int var4, 0Ф var5, int var6, int var7, int var8, boolean var9, boolean var10);

   public abstract ЖР getStart();

   public void postProcess() {
      this.blockaccess = null;
      this.entity = null;
   }

   public abstract lМ getPathNodeType(O0 var1, int var2, int var3, int var4);

   public abstract Мт func_224768_a(double var1, double var3, double var5);

   public boolean getCanEnterDoors() {
      return this.canEnterDoors;
   }

   public boolean getCanSwim() {
      return this.canSwim;
   }

   public void setCanSwim(boolean var1) {
      this.canSwim = var1;
   }
}
