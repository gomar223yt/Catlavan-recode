package sg;

import catlavan.render.RenderStateCache;
import catlavan.util.HashUtil;
import it.unimi.dsi.fastutil.Hash.Strategy;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import java.lang.constant.Constable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

final class Эд extends Аж implements Constable, Comparable, Strategy {
   String name;
   Ш renderState;
   static ObjectOpenCustomHashSet TYPES;
   Map mapTextured = new HashMap();
   boolean field_230170_V_;
   int hashCode;
   Optional outlineRenderType;

   @Override
   public String toString() {
      return this.name + ":RenderType[" + this.renderState + ", ]";
   }

   private static Эд getOrCreate(String var0, К衣 var1, int var2, int var3, boolean var4, boolean var5, Ш var6) {
      return (Эд)TYPES.addOrGet(new Эд(var0, var1, var2, var3, var4, var5, var6));
   }

   public static void _А() {
      TYPES = new ObjectOpenCustomHashSet(я7.INSTANCE);
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1;
   }

   public Эд getTextured(до var1) {
      if (var1 == null) {
         return this;
      } else {
         Optional var2 = this.renderState.texture.texture();
         if (!var2.isPresent()) {
            return this;
         } else {
            до var3 = (до)var2.get();
            if (var3 == null) {
               return this;
            } else if (var1.equals(var3)) {
               return this;
            } else {
               Эд var4 = (Эд)this.mapTextured.get(var1);
               if (var4 == null) {
                  зх var5 = this.renderState.getCopyBuilder();
                  var5.texture(new ЯФ(var1, this.renderState.texture.isBlur(), this.renderState.texture.isMipmap()));
                  Ш var6 = var5.build(this.field_230170_V_);
                  var4 = makeType(
                     this.name, this.getVertexFormat(), this.getDrawMode(), this.getBufferSize(), this.isUseDelegate(), this.isNeedsSorting(), var6
                  );
                  this.mapTextured.put(var1, var4);
               }

               return var4;
            }
         }
      }
   }

   @Override
   public int hashCode() {
      return this.hashCode;
   }

   @Override
   public boolean isColoredOutlineBuffer() {
      return this.field_230170_V_;
   }

   @Override
   public Optional getOutline() {
      return this.outlineRenderType;
   }

   @Override
   public до getTextureLocation() {
      Optional var1 = this.renderState.texture.texture();
      return !var1.isPresent() ? null : (до)var1.get();
   }

   private Эд(String var1, К衣 var2, int var3, int var4, boolean var5, boolean var6, Ш var7) {
      super(var1, var2, var3, var4, var5, var6, () -> RenderStateCache.setupStates(var7.renderStates), () -> RenderStateCache.clearStates(var7.renderStates));
      this.renderState = var7;
      this.outlineRenderType = var7.field_230171_p_ == Би.AFFECTS_OUTLINE
         ? var7.texture.texture().map(var1x -> getOutline(var1x, var7.cull))
         : Optional.empty();
      this.field_230170_V_ = var7.field_230171_p_ == Би.IS_OUTLINE;
      this.hashCode = HashUtil.hashIntObject(super.hashCode(), var7);
   }
}
