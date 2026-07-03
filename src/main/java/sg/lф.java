package sg;

import java.util.List;
import java.util.Random;

public class lф implements Ш必, УI {
   List models;
   int totalWeight;
   УI baseModel;

   @Override
   public List getQuads(йщ var1, 弟l var2, Random var3) {
      return ((2в)цВ.getRandomItem(this.models, Math.abs((int)var3.nextLong()) % this.totalWeight)).model.getQuads(var1, var2, var3);
   }

   @Override
   public Фн getParticleTexture() {
      return this.baseModel.getParticleTexture();
   }

   @Override
   public boolean isSideLit() {
      return this.baseModel.isSideLit();
   }

   @Override
   public boolean isBuiltInRenderer() {
      return this.baseModel.isBuiltInRenderer();
   }

   @Override
   public кУ getItemCameraTransforms() {
      return this.baseModel.getItemCameraTransforms();
   }

   @Override
   public boolean isGui3d() {
      return this.baseModel.isGui3d();
   }

   public lф(List var1) {
      this.models = var1;
      this.totalWeight = цВ.getTotalWeight(var1);
      this.baseModel = ((2в)var1.get(0)).model;
   }

   @Override
   public бм getOverrides() {
      return this.baseModel.getOverrides();
   }

   @Override
   public boolean isAmbientOcclusion() {
      return this.baseModel.isAmbientOcclusion();
   }
}
