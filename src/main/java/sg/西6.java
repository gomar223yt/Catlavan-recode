package sg;

import java.util.Collections;
import java.util.List;
import java.util.Random;

public class 西6 implements Ш必, УI {
   Фн sprite;
   кУ cameraTransforms;
   бм overrides;
   boolean isSideLit;

   @Override
   public Фн getParticleTexture() {
      return this.sprite;
   }

   @Override
   public List getQuads(йщ var1, 弟l var2, Random var3) {
      return Collections.emptyList();
   }

   @Override
   public boolean isGui3d() {
      return true;
   }

   @Override
   public кУ getItemCameraTransforms() {
      return this.cameraTransforms;
   }

   @Override
   public boolean isAmbientOcclusion() {
      return false;
   }

   public 西6(кУ var1, бм var2, Фн var3, boolean var4) {
      this.cameraTransforms = var1;
      this.overrides = var2;
      this.sprite = var3;
      this.isSideLit = var4;
   }

   @Override
   public бм getOverrides() {
      return this.overrides;
   }

   @Override
   public boolean isBuiltInRenderer() {
      return true;
   }

   @Override
   public boolean isSideLit() {
      return this.isSideLit;
   }
}
