package sg;

import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class Тъ implements Function {
   Set spriteLocations;
   int width;
   int height;
   int mipmapLevel;
   List sprites;

   public Тъ(Set var1, int var2, int var3, int var4, List var5) {
      this.spriteLocations = var1;
      this.width = var2;
      this.height = var3;
      this.mipmapLevel = var4;
      this.sprites = var5;
   }
}
