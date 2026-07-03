package catlavan.event;

import catlavan.render.MatrixStack;
import sg.4Щ;
import sg.Б弟;
import sg.П诶;
import sg.Ф8;

public class RenderEventContext extends Event implements Iterable {
   MatrixStack matrixStack;
   long timestamp;
   П诶 position;
   Б弟 bufferSource;
   4Щ lightTexture;
   Ф8 camera;
   float partialTicks;

   public void setMatrixStack(MatrixStack var1) {
      this.matrixStack = var1;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public П诶 getPosition() {
      return this.position;
   }

   public Б弟 getBufferSource() {
      return this.bufferSource;
   }

   public 4Щ getLightTexture() {
      return this.lightTexture;
   }

   public Ф8 getCamera() {
      return this.camera;
   }

   public void setBufferSource(Б弟 var1) {
      this.bufferSource = var1;
   }

   public float getPartialTicks() {
      return this.partialTicks;
   }

   public void setCamera(Ф8 var1) {
      this.camera = var1;
   }

   public void setTimestamp(long var1) {
      this.timestamp = var1;
   }

   public void setPosition(П诶 var1) {
      this.position = var1;
   }

   public MatrixStack getMatrixStack() {
      return this.matrixStack;
   }

   public void setPartialTicks(float var1) {
      this.partialTicks = var1;
   }

   public void setLightTexture(4Щ var1) {
      this.lightTexture = var1;
   }

   public RenderEventContext(Б弟 var1, MatrixStack var2, Ф8 var3, П诶 var4, float var5, long var6, 4Щ var8) {
      this.bufferSource = var1;
      this.matrixStack = var2;
      this.camera = var3;
      this.position = var4;
      this.partialTicks = var5;
      this.timestamp = var6;
      this.lightTexture = var8;
   }
}
