package sg;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.BiConsumer;

public class аУ extends яЫ {
   int value;
   Эю type;

   @Override
   protected void setStringValue(String var1) {
      this.value = parseInt(var1);
   }

   private static int parseInt(String var0) {
      return !var0.isEmpty() ? Integer.parseInt(var0) : 0;
   }

   @Override
   public int intValue() {
      return this.value;
   }

   @Override
   protected void updateValue0(CommandContext var1, String var2) {
      this.value = IntegerArgumentType.getInteger(var1, var2);
   }

   private static Эю create(int var0) {
      return create(var0, (var0x, var1) -> {
      });
   }

   public аУ(Эю var1, int var2) {
      super(var1);
      this.value = var2;
   }

   public int get() {
      return this.value;
   }

   private static Эю create(int var0, BiConsumer var1) {
      return new Эю(IntegerArgumentType::integer, var1x -> new аУ(var1x, var0), var1, Iю::changeInteger);
   }

   protected аУ getValue() {
      return this;
   }

   public void changeValue(аУ var1, ОЮ var2) {
      this.value = var1.value;
      this.notifyChange(var2);
   }

   @Override
   public String stringValue() {
      return Integer.toString(this.value);
   }

   protected аУ clone() {
      return new аУ(this.type, this.value);
   }

   public boolean parseIntValue(String var1) {
      this.value = Integer.parseInt(var1);
      return true;
   }
}
