package sg;

import java.util.List;
import java.util.Map;
import java.util.Random;

public class 西р implements Ш必, УI {
   кУ cameraTransforms;
   boolean ambientOcclusion;
   List generalQuads;
   Map faceQuads;
   boolean gui3d;
   boolean isSideLit;
   Фн texture;
   бм itemOverrideList;

   @Override
   public кУ getItemCameraTransforms() {
      return this.cameraTransforms;
   }

   @Override
   public boolean isBuiltInRenderer() {
      return false;
   }

   @Override
   public boolean isAmbientOcclusion() {
      return this.ambientOcclusion;
   }

   public 西р(List var1, Map var2, boolean var3, boolean var4, boolean var5, Фн var6, кУ var7, бм var8) {
      this.generalQuads = var1;
      this.faceQuads = var2;
      this.ambientOcclusion = var3;
      this.gui3d = var5;
      this.isSideLit = var4;
      this.texture = var6;
      this.cameraTransforms = var7;
      this.itemOverrideList = var8;
   }

   @Override
   public бм getOverrides() {
      return this.itemOverrideList;
   }

   @Override
   public Фн getParticleTexture() {
      return this.texture;
   }

   @Override
   public boolean isGui3d() {
      return this.gui3d;
   }

   @Override
   public List getQuads(йщ var1, 弟l var2, Random var3) {
      return var2 == null ? this.generalQuads : (List)this.faceQuads.get(var2);
   }

   @Override
   public boolean isSideLit() {
      return this.isSideLit;
   }
}
