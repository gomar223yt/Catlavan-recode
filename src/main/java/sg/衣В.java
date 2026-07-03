package sg;

import com.google.gson.JsonObject;

public class 衣В extends эз implements lЫ {
   мд from;
   мд to;

   public boolean test(мд var1, мд var2) {
      return this.from != null && this.from != var1 ? false : this.to == null || this.to == var2;
   }

   public 衣В(дН var1, мд var2, мд var3) {
      super(ея.ID, var1);
      this.from = var2;
      this.to = var3;
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (this.from != null) {
         var2.addProperty("from", this.from.getLocation().toString());
      }

      if (this.to != null) {
         var2.addProperty("to", this.to.getLocation().toString());
      }

      return var2;
   }

   public static 衣В toWorld(мд var0) {
      return new 衣В(дН.ANY_AND, (мд)null, var0);
   }
}
