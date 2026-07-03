package sg;

import catlavan.render.EmissiveTextureManager;
import catlavan.render.RenderBufferFlusher;
import java.util.Objects;
import java.util.function.Function;

public class Жч implements Function {
   до atlasLocation;
   до textureLocation;
   Аж renderType;

   @Override
   public String toString() {
      return "Material{atlasLocation=" + this.atlasLocation + ", texture=" + this.textureLocation + "}";
   }

   public Жч(до var1, до var2) {
      this.atlasLocation = var1;
      this.textureLocation = var2;
   }

   public Фн getSprite() {
      Фн var1 = (Фн)西ж.getInstance().getAtlasSpriteGetter(this.getAtlasLocation()).apply(this.getTextureLocation());
      if (EmissiveTextureManager.isEmissiveEnabled()) {
         var1 = EmissiveTextureManager.resolveEmissiveSprite(var1);
      }

      return var1;
   }

   public 5г getBuffer(ЫК var1, Function var2) {
      Фн var3 = this.getSprite();
      Аж var4 = this.getRenderType(var2);
      if (var3.isSpriteEmissive && var4.isEntitySolid()) {
         RenderBufferFlusher.flushBuffers();
         var4 = Аж.getEntityCutout(this.atlasLocation);
      }

      return var3.wrapBuffer(var1.getBuffer(var4));
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.atlasLocation, this.textureLocation);
   }

   public 5г getItemRendererBuffer(ЫК var1, Function var2, boolean var3) {
      return this.getSprite().wrapBuffer(2я.getEntityGlintVertexBuilder(var1, this.getRenderType(var2), true, var3));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Жч var2 = (Жч)var1;
         return this.atlasLocation.equals(var2.atlasLocation) && this.textureLocation.equals(var2.textureLocation);
      } else {
         return false;
      }
   }

   public до getAtlasLocation() {
      return this.atlasLocation;
   }

   public Аж getRenderType(Function var1) {
      if (this.renderType == null) {
         this.renderType = (Аж)var1.apply(this.atlasLocation);
      }

      return this.renderType;
   }

   public до getTextureLocation() {
      return this.textureLocation;
   }
}
