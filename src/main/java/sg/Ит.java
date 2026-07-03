package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Map;

public class Ит implements Constable, Comparable {
   Map builderFaceQuads;
   List builderGeneralQuads = Lists.newArrayList();
   бм builderItemOverrideList;
   boolean builderAmbientOcclusion;
   boolean isSideLit;
   boolean builderGui3d;
   кУ builderCameraTransforms;
   Фн builderTexture;

   public Ит addFaceQuad(弟l var1, зЦ var2) {
      ((List)this.builderFaceQuads.get(var1)).add(var2);
      return this;
   }

   public Ит(вЬ var1, бм var2, boolean var3) {
      this(var1.isAmbientOcclusion(), var1.getGuiLight().isSideLit(), var3, var1.getAllTransforms(), var2);
   }

   private Ит(boolean var1, boolean var2, boolean var3, кУ var4, бм var5) {
      this.builderFaceQuads = Maps.newEnumMap(弟l.class);

      for (弟l var9 : 弟l.values()) {
         this.builderFaceQuads.put(var9, Lists.newArrayList());
      }

      this.builderItemOverrideList = var5;
      this.builderAmbientOcclusion = var1;
      this.isSideLit = var2;
      this.builderGui3d = var3;
      this.builderCameraTransforms = var4;
   }

   public Ит addGeneralQuad(зЦ var1) {
      this.builderGeneralQuads.add(var1);
      return this;
   }

   public Ит setTexture(Фн var1) {
      this.builderTexture = var1;
      return this;
   }

   public УI build() {
      if (this.builderTexture == null) {
         throw new RuntimeException("Missing particle!");
      } else {
         return new 西р(
            this.builderGeneralQuads,
            this.builderFaceQuads,
            this.builderAmbientOcclusion,
            this.isSideLit,
            this.builderGui3d,
            this.builderTexture,
            this.builderCameraTransforms,
            this.builderItemOverrideList
         );
      }
   }
}
