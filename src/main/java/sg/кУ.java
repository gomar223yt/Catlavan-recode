package sg;

import com.google.gson.JsonDeserializer;

public class кУ implements JsonDeserializer {
   вИ thirdperson_left;
   вИ thirdperson_right;
   вИ firstperson_left;
   вИ firstperson_right;
   вИ head;
   вИ gui;
   вИ ground;
   вИ fixed;
   кУ DEFAULT;

   public кУ(кУ var1) {
      this.thirdperson_left = var1.thirdperson_left;
      this.thirdperson_right = var1.thirdperson_right;
      this.firstperson_left = var1.firstperson_left;
      this.firstperson_right = var1.firstperson_right;
      this.head = var1.head;
      this.gui = var1.gui;
      this.ground = var1.ground;
      this.fixed = var1.fixed;
   }

   private кУ() {
      this(вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT, вИ.DEFAULT);
   }

   public кУ(вИ var1, вИ var2, вИ var3, вИ var4, вИ var5, вИ var6, вИ var7, вИ var8) {
      this.thirdperson_left = var1;
      this.thirdperson_right = var2;
      this.firstperson_left = var3;
      this.firstperson_right = var4;
      this.head = var5;
      this.gui = var6;
      this.ground = var7;
      this.fixed = var8;
   }

   public вИ getTransform(В3 var1) {
      switch (лч.$SwitchMap$net$minecraft$client$renderer$model$ItemCameraTransforms$TransformType[var1.ordinal()]) {
         case 1:
            return this.thirdperson_left;
         case 2:
            return this.thirdperson_right;
         case 3:
            return this.firstperson_left;
         case 4:
            return this.firstperson_right;
         case 5:
            return this.head;
         case 6:
            return this.gui;
         case 7:
            return this.ground;
         case 8:
            return this.fixed;
         default:
            return вИ.DEFAULT;
      }
   }

   public static void м衣() {
      DEFAULT = new кУ();
   }

   public boolean hasCustomTransform(В3 var1) {
      return this.getTransform(var1) != вИ.DEFAULT;
   }
}
