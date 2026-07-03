package sg;

import com.mojang.serialization.Codec;

public class Эь extends уI implements Х5 {
   static Х5$西 DESERIALIZER;
   Codec field_239825_b_ = Codec.unit(this::getType);

   protected Эь(boolean var1) {
      super(var1, DESERIALIZER);
   }

   @Override
   public Codec func_230522_e_() {
      return this.field_239825_b_;
   }

   public Эь getType() {
      return this;
   }

   public static void lЙ() {
      DESERIALIZER = new Кс();
   }

   @Override
   public String getParameters() {
      return 2У.PARTICLE_TYPE.getKey(this).toString();
   }

   @Override
   public void write(6д var1) {
   }
}
