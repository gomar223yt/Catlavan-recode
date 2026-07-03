package sg;

class Р诶 implements Чм {
   public ОЫ copyValue(ОЫ var1) {
      return var1;
   }

   public void write(6д var1, ОЫ var2) {
      var1.writeVarInt(2У.VILLAGER_TYPE.getId(var2.getType()));
      var1.writeVarInt(2У.VILLAGER_PROFESSION.getId(var2.getProfession()));
      var1.writeVarInt(var2.getLevel());
   }

   public ОЫ read(6д var1) {
      return new ОЫ((кЧ)2У.VILLAGER_TYPE.getByValue(var1.readVarInt()), (СХ)2У.VILLAGER_PROFESSION.getByValue(var1.readVarInt()), var1.readVarInt());
   }
}
