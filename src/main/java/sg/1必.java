package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.Maps;
import java.util.Map;

public class 1必 implements AutoCloseable {
   Map loadedMaps = Maps.newHashMap();
   цЩ textureManager;
   до TEXTURE_MAP_ICONS;
   Аж field_228085_d_;

   public void renderMap(MatrixStack var1, ЫК var2, м4 var3, boolean var4, int var5) {
      this.getMapRendererInstance(var3).func_228089_a_(var1, var2, var4, var5);
   }

   public тб getMapInstanceIfExists(String var1) {
      return (тб)this.loadedMaps.get(var1);
   }

   public _必/* $VF was: 1必*/(цЩ var1) {
      this.textureManager = var1;
   }

   public м4 getData(тб var1) {
      return var1 != null ? var1.mapData : null;
   }

   public static void ьн() {
      TEXTURE_MAP_ICONS = new до("textures/map/map_icons.png");
      field_228085_d_ = Аж.getText(TEXTURE_MAP_ICONS);
   }

   @Override
   public void close() {
      this.clearLoadedMaps();
   }

   public void clearLoadedMaps() {
      for (тб var2 : this.loadedMaps.values()) {
         var2.close();
      }

      this.loadedMaps.clear();
   }

   public void updateMapTexture(м4 var1) {
      this.getMapRendererInstance(var1).updateMapTexture();
   }

   private тб getMapRendererInstance(м4 var1) {
      тб var2 = (тб)this.loadedMaps.get(var1.getName());
      if (var2 == null) {
         var2 = new тб(this, var1);
         this.loadedMaps.put(var1.getName(), var2);
      }

      return var2;
   }
}
