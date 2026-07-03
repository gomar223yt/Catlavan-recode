package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Map;

public class чШ extends Бн implements Constable, Comparable {
   static Map field_239405_a_;

   public чШ(8у var1) {
      super(var1);
   }

   public void render(MatrixStack var1, ЫК var2, int var3, у诶 var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      до var11 = (до)field_239405_a_.get(var4.func_234240_eM_());
      if (var11 != null && !var4.isInvisible()) {
         5г var12 = var2.getBuffer(Аж.getEntityTranslucent(var11));
         ((ФК)this.getEntityModel()).render(var1, var12, var3, ци.getPackedOverlay(var4, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public static void ПТ() {
      field_239405_a_ = (Map)诶У.make(Maps.newEnumMap(С5.class), var0 -> {
         var0.put(С5.NONE, (до)null);
         var0.put(С5.WHITE, new до("textures/entity/horse/horse_markings_white.png"));
         var0.put(С5.WHITE_FIELD, new до("textures/entity/horse/horse_markings_whitefield.png"));
         var0.put(С5.WHITE_DOTS, new до("textures/entity/horse/horse_markings_whitedots.png"));
         var0.put(С5.BLACK_DOTS, new до("textures/entity/horse/horse_markings_blackdots.png"));
      });
   }
}
