package sg;

import java.util.function.Function;
import java.util.function.Predicate;

public class НН implements щЮ {
   Object[] states;
   Function deserializer;
   int arraySize;
   цч registry;
   int bits;
   衣衣 resizeHandler;

   @Override
   public void read(Мк var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         this.states[var2] = this.deserializer.apply(var1.getCompound(var2));
      }

      this.arraySize = var1.size();
   }

   @Override
   public boolean func_230341_a_(Predicate var1) {
      for (int var2 = 0; var2 < this.arraySize; var2++) {
         if (var1.test(this.states[var2])) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void read(6д var1) {
      this.arraySize = var1.readVarInt();

      for (int var2 = 0; var2 < this.arraySize; var2++) {
         this.states[var2] = this.registry.getByValue(var1.readVarInt());
      }
   }

   @Override
   public Object get(int var1) {
      return var1 >= 0 && var1 < this.arraySize ? this.states[var1] : null;
   }

   public НН(цч var1, int var2, 衣衣 var3, Function var4) {
      this.registry = var1;
      this.states = new Object[1 << var2];
      this.bits = var2;
      this.resizeHandler = var3;
      this.deserializer = var4;
   }

   public int getPaletteSize() {
      return this.arraySize;
   }

   @Override
   public void write(6д var1) {
      var1.writeVarInt(this.arraySize);

      for (int var2 = 0; var2 < this.arraySize; var2++) {
         var1.writeVarInt(this.registry.getId(this.states[var2]));
      }
   }

   @Override
   public int getSerializedSize() {
      int var1 = 6д.getVarIntSize(this.getPaletteSize());

      for (int var2 = 0; var2 < this.getPaletteSize(); var2++) {
         var1 += 6д.getVarIntSize(this.registry.getId(this.states[var2]));
      }

      return var1;
   }

   @Override
   public int idFor(Object var1) {
      for (int var2 = 0; var2 < this.arraySize; var2++) {
         if (this.states[var2] == var1) {
            return var2;
         }
      }

      int var3 = this.arraySize;
      if (var3 < this.states.length) {
         this.states[var3] = var1;
         this.arraySize++;
         return var3;
      } else {
         return this.resizeHandler.onResize(this.bits + 1, var1);
      }
   }
}
