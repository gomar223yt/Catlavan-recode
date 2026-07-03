package catlavan.render;

import catlavan.event.Event;
import java.util.function.Supplier;
import sg.Б弟;
import sg.П诶;
import sg.Ф8;

public class BlockRenderData extends Event implements Supplier {
   float partialTick;
   double posX;
   MatrixStack blockRenderView;
   Ф8 blockPos;
   П诶 fluidState;
   Б弟 blockState;
   long timestamp;
   double posY;
   double posZ;

   public float getPartialTick() {
      return this.partialTick;
   }

   public double getPosX() {
      return this.posX;
   }

   public BlockRenderData(MatrixStack var1, Ф8 var2, П诶 var3, Б弟 var4, float var5, long var6, double var8, double var10, double var12) {
      this.blockRenderView = var1;
      this.blockPos = var2;
      this.fluidState = var3;
      this.blockState = var4;
      this.partialTick = var5;
      this.timestamp = var6;
      this.posX = var8;
      this.posY = var10;
      this.posZ = var12;
   }

   public double getPosZ() {
      return this.posZ;
   }

   public MatrixStack getBlockRenderView() {
      return this.blockRenderView;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public Ф8 getBlockPos() {
      return this.blockPos;
   }

   public Б弟 getBlockState() {
      return this.blockState;
   }

   public П诶 getFluidState() {
      return this.fluidState;
   }

   public double getPosY() {
      return this.posY;
   }
}
