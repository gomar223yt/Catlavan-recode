package sg;

import java.util.Random;

public class вР extends гл implements 1р {
   до field_236995_d_;
   Х9 field_236996_e_;
   цМ templatePosition;
   9П template;
   КФ placeSettings;

   @Override
   protected void handleDataMarker(String var1, цМ var2, э必 var3, Random var4, сЮ var5) {
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putString("Template", this.field_236995_d_.toString());
      var1.putString("Rot", this.field_236996_e_.name());
   }

   public вР(ЗД var1, ЛЛ var2) {
      super(1р.NETHER_FOSSIL, var2);
      this.field_236995_d_ = new до(var2.getString("Template"));
      this.field_236996_e_ = Х9.valueOf(var2.getString("Rot"));
      this.func_236997_a_(var1);
   }

   private void func_236997_a_(ЗД var1) {
      9П var2 = var1.getTemplateDefaulted(this.field_236995_d_);
      КФ var3 = new КФ().setRotation(this.field_236996_e_).setMirror(СЮ.NONE).addProcessor(яр.AIR_AND_STRUCTURE_BLOCK);
      this.setup(var2, this.templatePosition, var3);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      var5.expandTo(this.template.getMutableBoundingBox(this.placeSettings, this.templatePosition));
      return super.func_230383_a_(var1, var2, var3, var4, var5, var6, var7);
   }

   public вР(ЗД var1, до var2, цМ var3, Х9 var4) {
      super(1р.NETHER_FOSSIL, 0);
      this.field_236995_d_ = var2;
      this.templatePosition = var3;
      this.field_236996_e_ = var4;
      this.func_236997_a_(var1);
   }
}
