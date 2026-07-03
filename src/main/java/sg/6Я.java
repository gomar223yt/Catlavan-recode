package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 6Я extends рИ implements Consumer {
   ЭЩ main = new ЭЩ(this);

   public _Я/* $VF was: 6Я*/() {
      this(0.0F);
   }

   public _Я/* $VF was: 6Я*/(float var1) {
      byte var2 = 2;
      this.main.setTextureOffset(0, 0).addBox(-4.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(0.0F, -4.0F, 0.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(0.0F, 0.0F, -4.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(2.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(0.0F, 2.0F, 0.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 2.0F, 2.0F, 2.0F, 2.0F, var1);
      this.main.setRotationPoint(0.0F, 0.0F, 0.0F);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.main);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
   }
}
