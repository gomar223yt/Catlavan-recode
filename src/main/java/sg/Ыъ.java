package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.Lifecycle;
import java.util.Optional;
import java.util.Random;

public class Ыъ extends 弟Ш implements Encoder, Decoder, Iterable, Codec, Keyable, йй {
   до defaultValueKey;
   Object defaultValue;

   public до getDefaultKey() {
      return this.defaultValueKey;
   }

   @Override
   public Object getOrDefault(до var1) {
      Object var2 = super.getOrDefault(var1);
      return var2 == null ? this.defaultValue : var2;
   }

   @Override
   public Object register(int var1, мд var2, Object var3, Lifecycle var4) {
      if (this.defaultValueKey.equals(var2.getLocation())) {
         this.defaultValue = var3;
      }

      return super.register(var1, var2, var3, var4);
   }

   @Override
   public Optional getOptional(до var1) {
      return Optional.ofNullable(super.getOrDefault(var1));
   }

   @Override
   public int getId(Object var1) {
      int var2 = super.getId(var1);
      return var2 == -1 ? super.getId(this.defaultValue) : var2;
   }

   @Override
   public Object getRandom(Random var1) {
      Object var2 = super.getRandom(var1);
      return var2 == null ? this.defaultValue : var2;
   }

   public Ыъ(String var1, мд var2, Lifecycle var3) {
      super(var2, var3);
      this.defaultValueKey = new до(var1);
   }

   @Override
   public Object getByValue(int var1) {
      Object var2 = super.getByValue(var1);
      return var2 == null ? this.defaultValue : var2;
   }

   @Override
   public до getKey(Object var1) {
      до var2 = super.getKey(var1);
      return var2 == null ? this.defaultValueKey : var2;
   }
}
