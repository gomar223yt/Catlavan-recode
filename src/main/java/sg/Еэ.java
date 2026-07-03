package sg;

import com.mojang.serialization.Codec;

public class Еэ implements Х5 {
   уI particleType;
   мЕ itemStack;
   Х5$西 DESERIALIZER;

   public static Codec func_239809_a_(уI var0) {
      return мЕ.CODEC.xmap(var1 -> new Еэ(var0, var1), var0x -> var0x.itemStack);
   }

   @Override
   public уI getType() {
      return this.particleType;
   }

   public мЕ getItemStack() {
      return this.itemStack;
   }

   @Override
   public void write(6д var1) {
      var1.writeItemStack(this.itemStack);
   }

   @Override
   public String getParameters() {
      return 2У.PARTICLE_TYPE.getKey(this.getType()) + " " + new йП(this.itemStack.getItem(), this.itemStack.getTag()).serialize();
   }

   public Еэ(уI var1, мЕ var2) {
      this.particleType = var1;
      this.itemStack = var2;
   }

   public static void з5() {
      DESERIALIZER = new Бц();
   }
}
