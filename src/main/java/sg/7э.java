package sg;

public class 7э implements Вя {
   л7 action;
   до tab;

   public static 7э closedScreen() {
      return new 7э(л7.CLOSED_SCREEN, (до)null);
   }

   public _э/* $VF was: 7э*/() {
   }

   public _э/* $VF was: 7э*/(л7 var1, до var2) {
      this.action = var1;
      this.tab = var2;
   }

   public до getTab() {
      return this.tab;
   }

   public static 7э openedTab(6а var0) {
      return new 7э(л7.OPENED_TAB, var0.getId());
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.action);
      if (this.action == л7.OPENED_TAB) {
         var1.writeResourceLocation(this.tab);
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.action = (л7)var1.readEnumValue(л7.class);
      if (this.action == л7.OPENED_TAB) {
         this.tab = var1.readResourceLocation();
      }
   }

   public л7 getAction() {
      return this.action;
   }

   public void processPacket(必к var1) {
      var1.handleSeenAdvancements(this);
   }
}
