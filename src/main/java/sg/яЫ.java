package sg;

import com.mojang.brigadier.context.CommandContext;
import java.util.function.BiConsumer;

public abstract class яЫ implements BiConsumer {
   Эю type;

   protected abstract яЫ getValue();

   public abstract void changeValue(яЫ var1, ОЮ var2);

   protected abstract яЫ clone();

   public abstract String stringValue();

   protected abstract void updateValue0(CommandContext var1, String var2);

   protected abstract void setStringValue(String var1);

   protected void notifyChange(ОЮ var1) {
      if (var1 != null) {
         this.type.changeListener.accept(var1, this.getValue());
      }
   }

   @Override
   public String toString() {
      return this.stringValue();
   }

   public abstract int intValue();

   public void updateValue(CommandContext var1, String var2) {
      this.updateValue0(var1, var2);
      this.notifyChange(((Эп)var1.getSource()).getServer());
   }

   public яЫ(Эю var1) {
      this.type = var1;
   }
}
