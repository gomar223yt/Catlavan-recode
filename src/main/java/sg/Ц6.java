package sg;

public class Ц6 extends МО implements эж, O0, чы {
   ЪЮ д;
   цМ ы;
   boolean й弟 = false;

   public ЪЮ Л() {
      return this.д;
   }

   public цМ _/* $VF was: 8*/() {
      return this.ы;
   }

   @Override
   public boolean clickBlock(цМ var1, 弟l var2) {
      this.й弟 = true;
      this.ы = var1;
      boolean var3 = super.clickBlock(var1, var2);
      this.й弟 = false;
      return var3;
   }

   public _8 щ(п7 var1, Э诶 var2, ф var3, 8衣 var4) {
      this.й弟 = true;
      this.ы = var4.getPos();
      _8 var5 = super.processRightClickBlock(var1, var2, var3, var4);
      this.й弟 = false;
      return var5;
   }

   public Ц6(西ж var1, Нг var2) {
      super(var1, var2);
      this.ы = null;
      this.д = null;
   }

   @Override
   public _8 interactWithEntity(М3 var1, ЪЮ var2, пк var3, ф var4) {
      this.д = var2;
      return super.interactWithEntity(var1, var2, var3, var4);
   }

   @Override
   public _8 processRightClick(М3 var1, Вг var2, ф var3) {
      this.й弟 = true;
      _8 var4 = super.processRightClick(var1, var2, var3);
      this.й弟 = false;
      return var4;
   }

   @Override
   public boolean onPlayerDamageBlock(цМ var1, 弟l var2) {
      this.й弟 = true;
      this.ы = var1;
      boolean var3 = super.onPlayerDamageBlock(var1, var2);
      this.й弟 = false;
      return var3;
   }

   @Override
   public _8 interactWithEntity(М3 var1, ЪЮ var2, ф var3) {
      this.д = var2;
      return super.interactWithEntity(var1, var2, var3);
   }

   public boolean оя() {
      return this.й弟;
   }
}
