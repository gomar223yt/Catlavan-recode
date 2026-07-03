package sg;

import java.util.UUID;

public class 诶O implements Вя {
   щЖ chatComponent;
   ОО type;
   UUID field_240809_c_;

   @Override
   public void readPacketData(6д var1) {
      this.chatComponent = var1.readTextComponent();
      this.type = ОО.byId(var1.readByte());
      this.field_240809_c_ = var1.readUniqueId();
   }

   public UUID func_240810_e_() {
      return this.field_240809_c_;
   }

   public 诶O() {
   }

   public void processPacket(8_ var1) {
      var1.handleChat(this);
   }

   public щЖ getChatComponent() {
      return this.chatComponent;
   }

   public boolean isSystem() {
      return this.type == ОО.SYSTEM || this.type == ОО.GAME_INFO;
   }

   public 诶O(щЖ var1, ОО var2, UUID var3) {
      this.chatComponent = var1;
      this.type = var2;
      this.field_240809_c_ = var3;
   }

   public ОО getType() {
      return this.type;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeTextComponent(this.chatComponent);
      var1.writeByte(this.type.getId());
      var1.writeUniqueId(this.field_240809_c_);
   }

   @Override
   public boolean shouldSkipErrors() {
      return true;
   }
}
