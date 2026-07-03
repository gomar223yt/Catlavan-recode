package sg;

class ЛО implements Чм {
   private Х5 read(6д var1, уI var2) {
      return var2.getDeserializer().read(var2, var1);
   }

   public void write(6д var1, Х5 var2) {
      var1.writeVarInt(2У.PARTICLE_TYPE.getId(var2.getType()));
      var2.write(var1);
   }

   public Х5 copyValue(Х5 var1) {
      return var1;
   }

   public Х5 read(6д var1) {
      return this.read(var1, (уI)2У.PARTICLE_TYPE.getByValue(var1.readVarInt()));
   }
}
