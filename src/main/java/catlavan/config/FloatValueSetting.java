package catlavan.config;

import catlavan.event.Event;
import java.util.function.Function;
import sg.Ды;

public class FloatValueSetting extends Event implements Function {
   Ды vector;
   float field_F;

   public Ды getVector() {
      return this.vector;
   }

   public float getValue() {
      return this.field_F;
   }

   public FloatValueSetting() {
      this(0.0F, Ды.ZERO);
   }

   public FloatValueSetting(float var1, Ды var2) {
      this.field_F = var1;
      this.vector = var2;
   }
}
