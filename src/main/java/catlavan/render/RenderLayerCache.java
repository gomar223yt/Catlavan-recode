package catlavan.render;

import com.google.gson.JsonDeserializer;
import sg.Аж;

public class RenderLayerCache implements JsonDeserializer {
   Аж solid;
   Аж cutoutMipped;
   Аж cutout;
   Аж translucent;
   Аж translucentNoCrumbling;
   Аж leash;
   Аж waterMask;
   Аж glint;
   Аж entityGlint;
   Аж lightning;
   Аж lines;

   public static void init() {
      solid = Аж.getSolid();
      cutoutMipped = Аж.getCutoutMipped();
      cutout = Аж.getCutout();
      translucent = Аж.getTranslucent();
      translucentNoCrumbling = Аж.getTranslucentNoCrumbling();
      leash = Аж.getLeash();
      waterMask = Аж.getWaterMask();
      glint = Аж.getGlint();
      entityGlint = Аж.getEntityGlint();
      lightning = Аж.getLightning();
      lines = Аж.getLines();
   }
}
