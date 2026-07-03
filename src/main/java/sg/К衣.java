package sg;

import catlavan.render.RenderSystem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.constant.Constable;
import java.util.stream.Collectors;

public class К衣 implements Constable, Comparable {
   IntList offsets = new IntArrayList();
   ImmutableList elements;
   String name;
   int vertexSize;
   int positionElementOffset = -1;
   int normalElementOffset = -1;
   int colorElementOffset = -1;
   Int2IntMap uvOffsetsById = new Int2IntArrayMap();

   public К衣 duplicate() {
      К衣 var1 = new К衣(ImmutableList.of());
      var1.copyFrom(this);
      return var1;
   }

   public void setupBufferState(long var1) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(() -> this.setupBufferState(var1));
      } else {
         int var3 = this.getSize();
         ImmutableList var4 = this.getElements();

         for (int var5 = 0; var5 < var4.size(); var5++) {
            ((лп)var4.get(var5)).setupBufferState(var1 + (long)this.offsets.getInt(var5), var3);
         }
      }
   }

   public boolean hasPosition() {
      return this.positionElementOffset >= 0;
   }

   public int getSize() {
      return this.vertexSize;
   }

   public int getPositionOffset() {
      return this.positionElementOffset;
   }

   public int getUvOffsetById(int var1) {
      return this.uvOffsetsById.get(var1);
   }

   public String getName() {
      return this.name;
   }

   public К衣(ImmutableList var1) {
      this.elements = var1;
      int var2 = 0;
      UnmodifiableIterator var3 = var1.iterator();

      while (var3.hasNext()) {
         лп var4 = (лп)var3.next();
         this.offsets.add(var2);
         Же var5 = var4.getUsage();
         if (var5 == Же.POSITION) {
            this.positionElementOffset = var2;
         } else if (var5 == Же.NORMAL) {
            this.normalElementOffset = var2;
         } else if (var5 == Же.COLOR) {
            this.colorElementOffset = var2;
         } else if (var5 == Же.UV) {
            this.uvOffsetsById.put(var4.getIndex(), var2);
         }

         var2 += var4.getSize();
      }

      this.vertexSize = var2;
   }

   @Override
   public String toString() {
      return "format: "
         + this.name
         + " "
         + this.elements.size()
         + " elements: "
         + this.elements.stream().map(Object::toString).collect(Collectors.joining(" "));
   }

   public int getOffset(int var1) {
      return this.offsets.getInt(var1);
   }

   public void clearBufferState() {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(this::clearBufferState);
      } else {
         UnmodifiableIterator var1 = this.getElements().iterator();

         while (var1.hasNext()) {
            лп var2 = (лп)var1.next();
            var2.clearBufferState();
         }
      }
   }

   public ImmutableList getElements() {
      return this.elements;
   }

   public int getIntegerSize() {
      return this.getSize() / 4;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void copyFrom(К衣 var1) {
      this.elements = var1.elements;
      this.offsets = var1.offsets;
      this.vertexSize = var1.vertexSize;
      this.name = var1.name;
      this.positionElementOffset = var1.positionElementOffset;
      this.normalElementOffset = var1.normalElementOffset;
      this.colorElementOffset = var1.colorElementOffset;
      this.uvOffsetsById = var1.uvOffsetsById;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         К衣 var2 = (К衣)var1;
         return this.vertexSize != var2.vertexSize ? false : this.elements.equals(var2.elements);
      } else {
         return false;
      }
   }

   public boolean hasUV(int var1) {
      return this.uvOffsetsById.containsKey(var1);
   }

   @Override
   public int hashCode() {
      return this.elements.hashCode();
   }

   public boolean hasColor() {
      return this.colorElementOffset >= 0;
   }

   public int getColorOffset() {
      return this.colorElementOffset;
   }

   public boolean hasNormal() {
      return this.normalElementOffset >= 0;
   }

   public int getNormalOffset() {
      return this.normalElementOffset;
   }
}
