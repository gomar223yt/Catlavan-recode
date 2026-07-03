package sg;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class жа extends ArrayList implements Iterable, Collection, SequencedCollection, List {
   public зК func_222197_a(мЕ var1, мЕ var2, int var3) {
      if (var3 > 0 && var3 < this.size()) {
         зК var6 = (зК)this.get(var3);
         return var6.matches(var1, var2) ? var6 : null;
      } else {
         for (int var4 = 0; var4 < this.size(); var4++) {
            зК var5 = (зК)this.get(var4);
            if (var5.matches(var1, var2)) {
               return var5;
            }
         }

         return null;
      }
   }

   public жа() {
   }

   public void write(6д var1) {
      var1.writeByte((byte)(this.size() & 0xFF));

      for (int var2 = 0; var2 < this.size(); var2++) {
         зК var3 = (зК)this.get(var2);
         var1.writeItemStack(var3.getBuyingStackFirst());
         var1.writeItemStack(var3.getSellingStack());
         мЕ var4 = var3.getBuyingStackSecond();
         var1.writeBoolean(!var4.isEmpty());
         if (!var4.isEmpty()) {
            var1.writeItemStack(var4);
         }

         var1.writeBoolean(var3.hasNoUsesLeft());
         var1.writeInt(var3.getUses());
         var1.writeInt(var3.getMaxUses());
         var1.writeInt(var3.getGivenExp());
         var1.writeInt(var3.getSpecialPrice());
         var1.writeFloat(var3.getPriceMultiplier());
         var1.writeInt(var3.getDemand());
      }
   }

   public static жа read(6д var0) {
      жа var1 = new жа();
      int var2 = var0.readByte() & 255;

      for (int var3 = 0; var3 < var2; var3++) {
         мЕ var4 = var0.readItemStack();
         мЕ var5 = var0.readItemStack();
         мЕ var6 = мЕ.EMPTY;
         if (var0.readBoolean()) {
            var6 = var0.readItemStack();
         }

         boolean var7 = var0.readBoolean();
         int var8 = var0.readInt();
         int var9 = var0.readInt();
         int var10 = var0.readInt();
         int var11 = var0.readInt();
         float var12 = var0.readFloat();
         int var13 = var0.readInt();
         зК var14 = new зК(var4, var6, var5, var8, var9, var10, var12, var13);
         if (var7) {
            var14.makeUnavailable();
         }

         var14.setSpecialPrice(var11);
         var1.add(var14);
      }

      return var1;
   }

   public жа(ЛЛ var1) {
      Мк var2 = var1.getList("Recipes", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         this.add(new зК(var2.getCompound(var3)));
      }
   }

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();
      Мк var2 = new Мк();

      for (int var3 = 0; var3 < this.size(); var3++) {
         зК var4 = (зК)this.get(var3);
         var2.add(var4.write());
      }

      var1.put("Recipes", var2);
      return var1;
   }
}
