package sg;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class КЬ implements AutoCloseable {
   Map atlasTextures;

   public Фн getSprite(Жч var1) {
      return ((ХЕ)this.atlasTextures.get(var1.getAtlasLocation())).getSprite(var1.getTextureLocation());
   }

   public ХЕ getAtlasTexture(до var1) {
      return (ХЕ)this.atlasTextures.get(var1);
   }

   public КЬ(Collection var1) {
      this.atlasTextures = var1.stream().collect(Collectors.toMap(ХЕ::getTextureLocation, Function.identity()));
   }

   @Override
   public void close() {
      this.atlasTextures.values().forEach(ХЕ::clear);
      this.atlasTextures.clear();
   }
}
