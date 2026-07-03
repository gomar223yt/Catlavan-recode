package sg;

import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Random;

public class КФ implements Constable, Comparable {
   цМ centerOffset;
   List processors;
   ъС chunk;
   сЮ boundingBox;
   Х9 rotation;
   boolean ignoreEntities;
   Random random;
   СЮ mirror = СЮ.NONE;
   boolean field_204765_h;
   int field_204767_m;
   boolean field_215225_l;
   boolean field_237131_l_;

   public цМ getCenterOffset() {
      return this.centerOffset;
   }

   public КФ addProcessor(сБ var1) {
      this.processors.add(var1);
      return this;
   }

   public КФ setCenterOffset(цМ var1) {
      this.centerOffset = var1;
      return this;
   }

   public КФ setChunk(ъС var1) {
      this.chunk = var1;
      return this;
   }

   public сЮ getBoundingBox() {
      if (this.boundingBox == null && this.chunk != null) {
         this.setBoundingBoxFromChunk();
      }

      return this.boundingBox;
   }

   public Х9 getRotation() {
      return this.rotation;
   }

   public КФ removeProcessor(сБ var1) {
      this.processors.remove(var1);
      return this;
   }

   public КФ setIgnoreEntities(boolean var1) {
      this.ignoreEntities = var1;
      return this;
   }

   public КФ setRandom(Random var1) {
      this.random = var1;
      return this;
   }

   void setBoundingBoxFromChunk() {
      if (this.chunk != null) {
         this.boundingBox = this.getBoundingBoxFromChunk(this.chunk);
      }
   }

   public КФ copy() {
      КФ var1 = new КФ();
      var1.mirror = this.mirror;
      var1.rotation = this.rotation;
      var1.centerOffset = this.centerOffset;
      var1.ignoreEntities = this.ignoreEntities;
      var1.chunk = this.chunk;
      var1.boundingBox = this.boundingBox;
      var1.field_204765_h = this.field_204765_h;
      var1.random = this.random;
      var1.field_204767_m = this.field_204767_m;
      var1.processors.addAll(this.processors);
      var1.field_215225_l = this.field_215225_l;
      var1.field_237131_l_ = this.field_237131_l_;
      return var1;
   }

   public КФ setRotation(Х9 var1) {
      this.rotation = var1;
      return this;
   }

   public boolean func_237134_m_() {
      return this.field_237131_l_;
   }

   public КФ clearProcessors() {
      this.processors.clear();
      return this;
   }

   public boolean getIgnoreEntities() {
      return this.ignoreEntities;
   }

   public boolean func_215218_i() {
      return this.field_215225_l;
   }

   public КФ setBoundingBox(сЮ var1) {
      this.boundingBox = var1;
      return this;
   }

   public КФ setMirror(СЮ var1) {
      this.mirror = var1;
      return this;
   }

   public Random getRandom(цМ var1) {
      if (this.random != null) {
         return this.random;
      } else {
         return var1 == null ? new Random(诶У.milliTime()) : new Random(УХ.getPositionRandom(var1));
      }
   }

   public КФ() {
      this.rotation = Х9.NONE;
      this.centerOffset = цМ.ZERO;
      this.field_204765_h = true;
      this.processors = Lists.newArrayList();
   }

   public boolean func_204763_l() {
      return this.field_204765_h;
   }

   public СЮ getMirror() {
      return this.mirror;
   }

   public 9П$Л func_237132_a_(List var1, цМ var2) {
      int var3 = var1.size();
      if (var3 == 0) {
         throw new IllegalStateException("No palettes");
      } else {
         return (9П$Л)var1.get(this.getRandom(var2).nextInt(var3));
      }
   }

   public List getProcessors() {
      return this.processors;
   }

   public КФ func_215223_c(boolean var1) {
      this.field_215225_l = var1;
      return this;
   }

   private сЮ getBoundingBoxFromChunk(ъС var1) {
      if (var1 == null) {
         return this.boundingBox;
      } else {
         int var2 = var1.x * 16;
         int var3 = var1.z * 16;
         return new сЮ(var2, 0, var3, var2 + 16 - 1, 255, var3 + 16 - 1);
      }
   }

   public КФ func_237133_d_(boolean var1) {
      this.field_237131_l_ = var1;
      return this;
   }
}
