package sg;

import catlavan.render.RenderSystem;
import java.util.function.Consumer;

public class бп implements Consumer {
   0с GUI_FLAT_DIFFUSE_LIGHTING;
   0с GUI_3D_DIFFUSE_LIGHTING;
   static 0с DEFAULT_LIGHTING;
   static 0с DIFFUSE_LIGHTING;

   public static void setupDiffuseGuiLighting(Ф8 var0) {
      RenderSystem.blendFuncEnum3(GUI_FLAT_DIFFUSE_LIGHTING, GUI_3D_DIFFUSE_LIGHTING, var0);
   }

   public static void setupLevelDiffuseLighting(Ф8 var0) {
      RenderSystem.blendFuncEnum3(DEFAULT_LIGHTING, DIFFUSE_LIGHTING, var0);
   }

   public static void ПХ() {
      DEFAULT_LIGHTING = (0с)诶У.make(new 0с(0.2F, 1.0F, -0.7F), 0с::normalize);
      DIFFUSE_LIGHTING = (0с)诶У.make(new 0с(-0.2F, 1.0F, 0.7F), 0с::normalize);
      GUI_FLAT_DIFFUSE_LIGHTING = (0с)诶У.make(new 0с(0.2F, 1.0F, -0.7F), 0с::normalize);
      GUI_3D_DIFFUSE_LIGHTING = (0с)诶У.make(new 0с(-0.2F, -1.0F, 0.7F), 0с::normalize);
   }

   public static void setupGui3DDiffuseLighting() {
      RenderSystem.blendFuncEnum2(DEFAULT_LIGHTING, DIFFUSE_LIGHTING);
   }

   public static void setupGuiFlatDiffuseLighting() {
      RenderSystem.blendFuncEnumAlt(DEFAULT_LIGHTING, DIFFUSE_LIGHTING);
   }

   public static void disableStandardItemLighting() {
      RenderSystem.enablePolygonOffset();
      RenderSystem.disableRescaleNormal();
   }

   public static void enableStandardItemLighting() {
      RenderSystem.method4816();
      RenderSystem.popMatrix();
      RenderSystem.texParameter2i2(1032, 5634);
   }
}
