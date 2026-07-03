package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.ArrayList;

public class Ю衣 implements Вя {
   int transactionId;
   Suggestions suggestions;

   public Ю衣(int var1, Suggestions var2) {
      this.transactionId = var1;
      this.suggestions = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.transactionId = var1.readVarInt();
      int var2 = var1.readVarInt();
      int var3 = var1.readVarInt();
      StringRange var4 = StringRange.between(var2, var2 + var3);
      int var5 = var1.readVarInt();
      ArrayList var6 = Lists.newArrayListWithCapacity(var5);

      for (int var7 = 0; var7 < var5; var7++) {
         String var8 = var1.readString(32767);
         щЖ var9 = var1.readBoolean() ? var1.readTextComponent() : null;
         var6.add(new Suggestion(var4, var8, var9));
      }

      this.suggestions = new Suggestions(var4, var6);
   }

   public Ю衣() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transactionId);
      var1.writeVarInt(this.suggestions.getRange().getStart());
      var1.writeVarInt(this.suggestions.getRange().getLength());
      var1.writeVarInt(this.suggestions.getList().size());

      for (Suggestion var3 : this.suggestions.getList()) {
         var1.writeString(var3.getText());
         var1.writeBoolean(var3.getTooltip() != null);
         if (var3.getTooltip() != null) {
            var1.writeTextComponent(ЯЦ.toTextComponent(var3.getTooltip()));
         }
      }
   }

   public void processPacket(8_ var1) {
      var1.handleTabComplete(this);
   }

   public int getTransactionId() {
      return this.transactionId;
   }

   public Suggestions getSuggestions() {
      return this.suggestions;
   }
}
