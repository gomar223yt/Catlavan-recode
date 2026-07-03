package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class Тб extends рИ implements Consumer {
   ЭЩ[] segments = new ЭЩ[8];
   ImmutableList field_228271_f_;
   ЭЩ core;

   public void setLivingAnimations(05 var1, float var2, float var3, float var4) {
      float var5 = УХ.lerp(var4, var1.prevSquishFactor, var1.squishFactor);
      if (var5 < 0.0F) {
         var5 = 0.0F;
      }

      for (int var6 = 0; var6 < this.segments.length; var6++) {
         this.segments[var6].rotationPointY = (float)(-(4 - var6)) * var5 * 1.7F;
      }
   }

   public ImmutableList getParts() {
      return this.field_228271_f_;
   }

   public void setRotationAngles(05 var1, float var2, float var3, float var4, float var5, float var6) {
   }

   public Тб() {
      for (int var1 = 0; var1 < this.segments.length; var1++) {
         byte var2 = 0;
         int var3 = var1;
         if (var1 == 2) {
            var2 = 24;
            var3 = 10;
         } else if (var1 == 3) {
            var2 = 24;
            var3 = 19;
         }

         this.segments[var1] = new ЭЩ(this, var2, var3);
         this.segments[var1].addBox(-4.0F, (float)(16 + var1), -4.0F, 8.0F, 1.0F, 8.0F);
      }

      this.core = new ЭЩ(this, 0, 16);
      this.core.addBox(-2.0F, 18.0F, -2.0F, 4.0F, 4.0F, 4.0F);
      Builder var4 = ImmutableList.builder();
      var4.add(this.core);
      var4.addAll(Arrays.asList(this.segments));
      this.field_228271_f_ = var4.build();
   }
}
