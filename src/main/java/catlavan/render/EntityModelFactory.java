package catlavan.render;

import catlavan.util.Either;
import java.util.ArrayList;
import java.util.function.Function;
import sg.1Х;
import sg.З3;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;

public abstract class EntityModelFactory implements Function {
   String name;
   Either entityType;
   String[] textures;
   float shadowSize;

   public abstract ЭЩ getModelPart(З3 var1, String var2);

   public ЭЩ[] getAllModelParts(З3 var1) {
      String[] var2 = this.getPartNames();
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         ЭЩ var6 = this.getModelPart(var1, var5);
         if (var6 != null) {
            var3.add(var6);
         }
      }

      return var3.toArray(new ЭЩ[var3.size()]);
   }

   public EntityModelFactory(ЮЮ var1, String var2, float var3) {
      this(Either.ofRight(var1), var2, var3, (String[])null);
   }

   public EntityModelFactory(ЮЮ var1, String var2, float var3, String[] var4) {
      this(Either.ofRight(var1), var2, var3, var4);
   }

   public EntityModelFactory(1Х var1, String var2, float var3, String[] var4) {
      this(Either.ofLeft(var1), var2, var3, var4);
   }

   public String method6364() {
      return this.name;
   }

   public Either getEntityType() {
      return this.entityType;
   }

   public String[] getTextures() {
      return this.textures;
   }

   public EntityModelFactory(1Х var1, String var2, float var3) {
      this(Either.ofLeft(var1), var2, var3, (String[])null);
   }

   public abstract З3 createModel();

   public abstract String[] getPartNames();

   public abstract уъ createRenderer(З3 var1, float var2);

   public float getShadowSize() {
      return this.shadowSize;
   }

   public EntityModelFactory(Either var1, String var2, float var3, String[] var4) {
      this.entityType = var1;
      this.name = var2;
      this.shadowSize = var3;
      this.textures = var4;
   }
}
