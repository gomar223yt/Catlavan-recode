package sg;

import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Function;

public class хБ implements Хэ {
   ЪЮ entity;
   SimpleCommandExceptionType DATA_ENTITY_INVALID;
   Function DATA_PROVIDER;

   @Override
   public щЖ getGetMessage(й2 var1, double var2, int var4) {
      return new йа("commands.data.entity.get", var1, this.entity.getDisplayName(), String.format(Locale.ROOT, "%.2f", var2), var4);
   }

   public static void Ат() {
      DATA_ENTITY_INVALID = new SimpleCommandExceptionType(new йа("commands.data.entity.invalid"));
      DATA_PROVIDER = var0 -> new сС(var0);
   }

   @Override
   public щЖ getModifiedMessage() {
      return new йа("commands.data.entity.modified", this.entity.getDisplayName());
   }

   public хБ(ЪЮ var1) {
      this.entity = var1;
   }

   @Override
   public ЛЛ getData() {
      return дО.writeToNBTWithSelectedItem(this.entity);
   }

   @Override
   public щЖ getQueryMessage(衣弟 var1) {
      return new йа("commands.data.entity.query", this.entity.getDisplayName(), var1.toFormattedComponent());
   }

   @Override
   public void mergeData(ЛЛ var1) {
      if (this.entity instanceof М3) {
         throw DATA_ENTITY_INVALID.create();
      } else {
         UUID var2 = this.entity.getUniqueID();
         this.entity.read(var1);
         this.entity.setUniqueId(var2);
      }
   }
}
