package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableMap;
import java.lang.constant.Constable;
import java.util.Map;

public class ЯЙ extends Бн implements Constable, Comparable {
   Map field_229134_a_;

   public void render(MatrixStack var1, ЫК var2, int var3, ПП var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (!var4.isInvisible()) {
         1Ц var11 = var4.func_226512_l_();
         if (var11 != 1Ц.NONE) {
            до var12 = (до)field_229134_a_.get(var11);
            renderCutoutModel(this.getEntityModel(), var12, var1, var2, var3, var4, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   public ЯЙ(8у var1) {
      super(var1);
   }

   public static void 西西() {
      field_229134_a_ = ImmutableMap.of(
         1Ц.LOW,
         new до("textures/entity/iron_golem/iron_golem_crackiness_low.png"),
         1Ц.MEDIUM,
         new до("textures/entity/iron_golem/iron_golem_crackiness_medium.png"),
         1Ц.HIGH,
         new до("textures/entity/iron_golem/iron_golem_crackiness_high.png")
      );
   }
}
