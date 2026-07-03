package sg;

import com.mojang.serialization.Codec;

public class ыП implements Х5 {
   уI particleType;
   йщ blockState;
   Х5$西 DESERIALIZER;

   public static Codec func_239800_a_(уI var0) {
      return йщ.CODEC.xmap(var1 -> new ыП(var0, var1), var0x -> var0x.blockState);
   }

   public ыП(уI var1, йщ var2) {
      this.particleType = var1;
      this.blockState = var2;
   }

   @Override
   public void write(6д var1) {
      var1.writeVarInt(Лм.BLOCK_STATE_IDS.getId(this.blockState));
   }

   public static void Юд() {
      DESERIALIZER = new 必Ш();
   }

   @Override
   public String getParameters() {
      return 2У.PARTICLE_TYPE.getKey(this.getType()) + " " + Фг.toString(this.blockState);
   }

   public йщ getBlockState() {
      return this.blockState;
   }

   @Override
   public уI getType() {
      return this.particleType;
   }
}
