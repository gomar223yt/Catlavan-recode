package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.66;
import sg.АЗ;
import sg.З3;
import sg.УД;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.衣Б;

public class LecternBookModelProvider extends EntityModelFactory implements Consumer {
   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof УД)) {
         return null;
      } else {
         УД var3 = (УД)var1;
         if (var2.equals("cover_right")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 0);
         } else if (var2.equals("cover_left")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 1);
         } else if (var2.equals("pages_right")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 2);
         } else if (var2.equals("pages_left")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 3);
         } else if (var2.equals("flipping_page_right")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 4);
         } else if (var2.equals("flipping_page_left")) {
            return (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 5);
         } else {
            return var2.equals("book_spine") ? (ЭЩ)Reflector.vertexBufferEnumGroup.getElement(var3, 6) : null;
         }
      }
   }

   public LecternBookModelProvider() {
      super(ЮЮ.LECTERN, "lectern_book", 0.0F);
   }

   @Override
   public З3 createModel() {
      return new УД();
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"cover_right", "cover_left", "pages_right", "pages_left", "flipping_page_right", "flipping_page_left", "book_spine"};
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.LECTERN);
      if (!(var4 instanceof 66)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new 66(var3);
         }

         if (!Reflector.clientChunkCacheStorageField2.ь必()) {
            Config.warn("Field not found: TileEntityLecternRenderer.modelBook");
            return null;
         } else {
            Reflector.setField(var4, Reflector.clientChunkCacheStorageField2, var1);
            return (уъ)var4;
         }
      }
   }
}
