package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Map;

public enum ЦО implements Constable, Comparable {
   ЦО[] $VALUES;
   Map loadedShaders = Maps.newHashMap();
   String shaderName;
   String shaderExtension;
   int shaderMode;
   ЦО VERTEX;
   ЦО FRAGMENT;

   private ЦО(String var3, String var4, int var5) {
      this.shaderName = var3;
      this.shaderExtension = var4;
      this.shaderMode = var5;
   }

   public String getShaderName() {
      return this.shaderName;
   }

   public String getShaderExtension() {
      return this.shaderExtension;
   }

   private int getShaderMode() {
      return this.shaderMode;
   }

   public Map getLoadedShaders() {
      return this.loadedShaders;
   }

   public static void зУ() {
      VERTEX = new ЦО("vertex", ".vsh", 35633);
      FRAGMENT = new ЦО("fragment", ".fsh", 35632);
      $VALUES = $values();
   }
}
