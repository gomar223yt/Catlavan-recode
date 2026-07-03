package sg;

import java.util.function.Function;
import java.util.function.Predicate;

public class ЭЙ implements щЮ {
   衣Э statePaletteMap;
   int bits;
   衣衣 paletteResizer;
   Function deserializer;
   цч registry;
   Function serializer;

   public int getPaletteSize() {
      return this.statePaletteMap.size();
   }

   @Override
   public boolean func_230341_a_(Predicate var1) {
      for (int var2 = 0; var2 < this.getPaletteSize(); var2++) {
         if (var1.test(this.statePaletteMap.getByValue(var2))) {
            return true;
         }
      }

      return false;
   }

   @Override
   public int idFor(Object var1) {
      int var2 = this.statePaletteMap.getId(var1);
      if (var2 == -1) {
         var2 = this.statePaletteMap.add(var1);
         if (var2 >= 1 << this.bits) {
            var2 = this.paletteResizer.onResize(this.bits + 1, var1);
         }
      }

      return var2;
   }

   @Override
   public void read(Мк var1) {
      this.statePaletteMap.clear();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         this.statePaletteMap.add(this.deserializer.apply(var1.getCompound(var2)));
      }
   }

   @Override
   public void read(6д var1) {
      this.statePaletteMap.clear();
      int var2 = var1.readVarInt();

      for (int var3 = 0; var3 < var2; var3++) {
         this.statePaletteMap.add(this.registry.getByValue(var1.readVarInt()));
      }
   }

   @Override
   public void write(6д var1) {
      int var2 = this.getPaletteSize();
      var1.writeVarInt(var2);

      for (int var3 = 0; var3 < var2; var3++) {
         var1.writeVarInt(this.registry.getId(this.statePaletteMap.getByValue(var3)));
      }
   }

   public void writePaletteToList(Мк var1) {
      for (int var2 = 0; var2 < this.getPaletteSize(); var2++) {
         var1.add((衣弟)this.serializer.apply(this.statePaletteMap.getByValue(var2)));
      }
   }

   @Override
   public Object get(int var1) {
      return this.statePaletteMap.getByValue(var1);
   }

   public ЭЙ(цч var1, int var2, 衣衣 var3, Function var4, Function var5) {
      this.registry = var1;
      this.bits = var2;
      this.paletteResizer = var3;
      this.deserializer = var4;
      this.serializer = var5;
      this.statePaletteMap = new 衣Э(1 << var2);
   }

   @Override
   public int getSerializedSize() {
      int var1 = 6д.getVarIntSize(this.getPaletteSize());

      for (int var2 = 0; var2 < this.getPaletteSize(); var2++) {
         var1 += 6д.getVarIntSize(this.registry.getId(this.statePaletteMap.getByValue(var2)));
      }

      return var1;
   }
}
