package catlavan.event;

import catlavan.render.MatrixStack;
import catlavan.util.McContextHolder;
import sg.П诶;

public class RotationData extends Event implements McContextHolder {
   float partialTicks;
   static RotationData instance;
   float yaw;
   float pitch;
   MatrixStack entity;
   П诶 extraData;
   boolean cancelled;

   public float getPartialTicks() {
      return this.partialTicks;
   }

   public static RotationData getInstance() {
      return instance;
   }

   public void setYaw(float var1) {
      this.yaw = var1;
   }

   public void setPitch(float var1) {
      this.pitch = var1;
   }

   public RotationData(MatrixStack var1, П诶 var2, float var3, float var4, float var5) {
      this.entity = var1;
      this.extraData = var2;
      this.yaw = var3;
      this.pitch = var4;
      this.partialTicks = var5;
   }

   public RotationData() {
   }

   public void set(MatrixStack var1, П诶 var2, float var3, float var4, float var5) {
      this.entity = var1;
      this.extraData = var2;
      this.yaw = var3;
      this.pitch = var4;
      this.partialTicks = var5;
      this.cancelled = false;
   }

   public float getPitch() {
      return this.pitch;
   }

   public MatrixStack method8651() {
      return this.entity;
   }

   public П诶 getExtraData() {
      return this.extraData;
   }

   public float getYaw() {
      return this.yaw;
   }

   public static void createInstance() {
      instance = new RotationData();
   }
}
