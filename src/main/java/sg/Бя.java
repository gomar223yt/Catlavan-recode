package sg;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.BiConsumer;

public class Бя extends яЫ implements BiConsumer {
   boolean value;
   Эю type;

   private static Эю create(boolean var0) {
      return create(var0, (var0x, var1) -> {
      });
   }

   @Override
   public String stringValue() {
      return Boolean.toString(this.value);
   }

   public void changeValue(Бя var1, ОЮ var2) {
      this.value = var1.value;
      this.notifyChange(var2);
   }

   @Override
   public int intValue() {
      return this.value ? 1 : 0;
   }

   @Override
   protected void setStringValue(String var1) {
      this.value = Boolean.parseBoolean(var1);
   }

   public boolean get() {
      return this.value;
   }

   private static Эю create(boolean var0, BiConsumer var1) {
      return new Эю(BoolArgumentType::bool, var1x -> new Бя(var1x, var0), var1, Iю::changeBoolean);
   }

   public void set(boolean var1, ОЮ var2) {
      this.value = var1;
      this.notifyChange(var2);
   }

   protected Бя getValue() {
      return this;
   }

   public Бя(Эю var1, boolean var2) {
      super(var1);
      this.value = var2;
   }

   @Override
   protected void updateValue0(CommandContext var1, String var2) {
      this.value = BoolArgumentType.getBool(var1, var2);
   }

   protected Бя clone() {
      return new Бя(this.type, this.value);
   }
}
