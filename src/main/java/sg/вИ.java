package sg;

import catlavan.render.MatrixStack;
import com.google.gson.JsonDeserializer;

public class вИ implements JsonDeserializer {
   static вИ DEFAULT;
   0с rotation;
   0с translation;
   0с scale;

   public void apply(boolean var1, MatrixStack var2) {
      if (this != DEFAULT) {
         float var3 = this.rotation.getX();
         float var4 = this.rotation.getY();
         float var5 = this.rotation.getZ();
         if (var1) {
            var4 = -var4;
            var5 = -var5;
         }

         int var6 = var1 ? -1 : 1;
         var2.translate((double)((float)var6 * this.translation.getX()), (double)this.translation.getY(), (double)this.translation.getZ());
         var2.multiply(new ъO(var3, var4, var5, true));
         var2.scale(this.scale.getX(), this.scale.getY(), this.scale.getZ());
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         вИ var2 = (вИ)var1;
         return this.rotation.equals(var2.rotation) && this.scale.equals(var2.scale) && this.translation.equals(var2.translation);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.rotation.hashCode();
      var1 = 31 * var1 + this.translation.hashCode();
      return 31 * var1 + this.scale.hashCode();
   }

   public static void Ц2() {
      DEFAULT = new вИ(new 0с(), new 0с(), new 0с(1.0F, 1.0F, 1.0F));
   }

   public вИ(0с var1, 0с var2, 0с var3) {
      this.rotation = var1.copy();
      this.translation = var2.copy();
      this.scale = var3.copy();
   }
}
