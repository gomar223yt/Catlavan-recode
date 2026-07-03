package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.BlockStateList;
import catlavan.util.MutableBlockPos;
import it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.function.Supplier;
import sg.Аж;
import sg.ац;
import sg.вТ;
import sg.зЦ;
import sg.йщ;
import sg.фч;
import sg.цМ;
import sg.弟l;

public class BlockRenderContext implements Supplier {
   boolean[] quadFlags;
   int isFluidCached;
   List quadList;
   зЦ[] quadBuffer4;
   йщ blockState;
   цМ blockPos;
   int blockIdCached = -1;
   int metaCached = -1;
   int isTransparentCached;
   BitSet stateFlags;
   зЦ[] quadBuffer1;
   вТ blockColors;
   boolean hasOverlay;
   List quadScratchList;
   фч renderLayer;
   float[] quadUvData;
   MutableBlockPos chunkPos;
   boolean[] faceVisibility;
   boolean[] field_Z;
   弟l[] directionQuads;
   зЦ[] quadBuffer2;
   зЦ[] quadBuffer3;
   BlockStateList[] renderTypeBuffers;
   Long2ByteLinkedOpenHashMap faceCacheMap;

   public boolean[] getQuadFlags() {
      if (this.quadFlags == null) {
         this.quadFlags = new boolean[4];
      }

      return this.quadFlags;
   }

   public boolean isFluid() {
      return this.isFluidCached == 1;
   }

   public List getQuadList() {
      return this.quadList;
   }

   public зЦ[] setQuad4(зЦ var1, зЦ var2, зЦ var3, зЦ var4) {
      this.quadBuffer4[0] = var1;
      this.quadBuffer4[1] = var2;
      this.quadBuffer4[2] = var3;
      this.quadBuffer4[3] = var4;
      return this.quadBuffer4;
   }

   public void setBlockContext(йщ var1, цМ var2) {
      if (this.blockState != var1 || this.blockPos != var2) {
         this.blockState = var1;
         this.blockPos = var2;
         this.blockIdCached = -1;
         this.metaCached = -1;
         this.isFluidCached = -1;
         this.isTransparentCached = -1;
         this.stateFlags.clear();
      }
   }

   public зЦ[] setQuad1(зЦ var1) {
      this.quadBuffer1[0] = var1;
      return this.quadBuffer1;
   }

   public int getBlockId() {
      if (this.blockIdCached < 0) {
         this.blockIdCached = this.blockState.getBlockId();
      }

      return this.blockIdCached;
   }

   public йщ getBlockState() {
      return this.blockState;
   }

   public вТ getBlockColors() {
      return this.blockColors;
   }

   public boolean isFluidBlock(зЦ var1) {
      if (this.isFluidCached < 0) {
         if (var1 instanceof RetexturedBakedQuad) {
            this.isFluidCached = 1;
         } else {
            this.isFluidCached = 0;
         }
      }

      return this.isFluidCached == 1;
   }

   public void setHasOverlay(boolean var1) {
      this.hasOverlay = var1;
   }

   public List setQuadArray(зЦ[] var1) {
      this.quadScratchList.clear();
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            зЦ var3 = var1[var2];
            this.quadScratchList.add(var3);
         }
      }

      return this.quadScratchList;
   }

   public void setRenderLayer(фч var1) {
      this.renderLayer = var1;
   }

   public int getMetadata() {
      if (this.metaCached < 0) {
         this.metaCached = this.blockState.getMetadata();
      }

      return this.metaCached;
   }

   public BlockRenderContext(йщ var1, цМ var2) {
      this.isFluidCached = -1;
      this.isTransparentCached = -1;
      this.quadUvData = new float[弟l.VALUES.length * 2];
      this.stateFlags = new BitSet(3);
      this.blockColors = new вТ();
      this.chunkPos = null;
      this.faceVisibility = null;
      this.field_Z = null;
      this.quadFlags = null;
      this.directionQuads = null;
      this.quadList = new ArrayList();
      this.quadScratchList = new ArrayList();
      this.quadBuffer1 = new зЦ[1];
      this.quadBuffer2 = new зЦ[2];
      this.quadBuffer3 = new зЦ[3];
      this.quadBuffer4 = new зЦ[4];
      this.renderLayer = null;
      this.renderTypeBuffers = new BlockStateList[Аж.CHUNK_RENDER_TYPES.length];
      this.hasOverlay = false;
      this.faceCacheMap = new Long2ByteLinkedOpenHashMap();
      this.blockState = var1;
      this.blockPos = var2;
   }

   public boolean isTransparentBlock() {
      if (this.isTransparentCached == -1) {
         if (Config.isFancyTrees() && this.blockState.getBlock() instanceof ац) {
            this.isTransparentCached = 1;
         } else {
            this.isTransparentCached = 0;
         }
      }

      return this.isTransparentCached == 1;
   }

   public BlockStateList getRenderTypeBuffer(Аж var1) {
      BlockStateList var2 = this.renderTypeBuffers[var1.ordinal()];
      if (var2 == null) {
         var2 = new BlockStateList();
         this.renderTypeBuffers[var1.ordinal()] = var2;
      }

      return var2;
   }

   public boolean[] getFaceVisibility() {
      if (this.faceVisibility == null) {
         this.faceVisibility = new boolean[4];
      }

      return this.faceVisibility;
   }

   public boolean[] getQuadBuffer3Flags() {
      if (this.field_Z == null) {
         this.field_Z = new boolean[4];
      }

      return this.field_Z;
   }

   public Long2ByteLinkedOpenHashMap getFaceCacheMap() {
      return this.faceCacheMap;
   }

   public boolean isFluidList(List var1) {
      if (this.isFluidCached == -1 && var1.size() > 0) {
         if (var1.get(0) instanceof RetexturedBakedQuad) {
            this.isFluidCached = 1;
         } else {
            this.isFluidCached = 0;
         }
      }

      return this.isFluidCached == 1;
   }

   public float[] getQuadUvData() {
      return this.quadUvData;
   }

   public 弟l[] setDirectionQuads4(弟l var1, 弟l var2, 弟l var3, 弟l var4) {
      弟l[] var5 = this.getDirectionQuads();
      var5[0] = var1;
      var5[1] = var2;
      var5[2] = var3;
      var5[3] = var4;
      return var5;
   }

   public зЦ[] setQuad3(зЦ var1, зЦ var2, зЦ var3) {
      this.quadBuffer3[0] = var1;
      this.quadBuffer3[1] = var2;
      this.quadBuffer3[2] = var3;
      return this.quadBuffer3;
   }

   public зЦ[] setQuad2(зЦ var1, зЦ var2) {
      this.quadBuffer2[0] = var1;
      this.quadBuffer2[1] = var2;
      return this.quadBuffer2;
   }

   public BitSet getStateFlags() {
      return this.stateFlags;
   }

   public 弟l[] getDirectionQuads() {
      if (this.directionQuads == null) {
         this.directionQuads = new 弟l[4];
      }

      return this.directionQuads;
   }

   public фч getRenderLayer() {
      return this.renderLayer;
   }

   public MutableBlockPos getChunkPos() {
      if (this.chunkPos == null) {
         this.chunkPos = new MutableBlockPos(0, 0, 0);
      }

      return this.chunkPos;
   }

   public boolean hasOverlay() {
      return this.hasOverlay;
   }

   static {
      тц = 0;
      тШ = 0;
      тЗ = 0;
   }
}
