package sg;

public class к7 implements Вя {
   мЕ stack;
   boolean updateAll;
   int field_244707_c;

   public мЕ getStack() {
      return this.stack;
   }

   public boolean shouldUpdateAll() {
      return this.updateAll;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeItemStack(this.stack);
      var1.writeBoolean(this.updateAll);
      var1.writeVarInt(this.field_244707_c);
   }

   public к7(мЕ var1, boolean var2, int var3) {
      this.stack = var1.copy();
      this.updateAll = var2;
      this.field_244707_c = var3;
   }

   public void processPacket(必к var1) {
      var1.processEditBook(this);
   }

   public int func_244708_d() {
      return this.field_244707_c;
   }

   @Override
   public void readPacketData(6д var1) {
      this.stack = var1.readItemStack();
      this.updateAll = var1.readBoolean();
      this.field_244707_c = var1.readVarInt();
   }

   public к7() {
   }
}
