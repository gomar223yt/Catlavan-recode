package sg;

import com.mojang.brigadier.StringReader;

public class 西А implements и2 {
   ЕО x;
   ЕО y;
   ЕО z;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof 西А)) {
         return false;
      } else {
         西А var2 = (西А)var1;
         if (!this.x.equals(var2.x)) {
            return false;
         } else {
            return !this.y.equals(var2.y) ? false : this.z.equals(var2.z);
         }
      }
   }

   @Override
   public boolean isYRelative() {
      return this.y.isRelative();
   }

   public static 西А current() {
      return new 西А(new ЕО(true, 0.0), new ЕО(true, 0.0), new ЕО(true, 0.0));
   }

   @Override
   public boolean isXRelative() {
      return this.x.isRelative();
   }

   @Override
   public 衣х getRotation(Эп var1) {
      衣х var2 = var1.getRotation();
      return new 衣х((float)this.x.get((double)var2.x), (float)this.y.get((double)var2.y));
   }

   public static 西А parseDouble(StringReader var0, boolean var1) {
      int var2 = var0.getCursor();
      ЕО var3 = ЕО.parseDouble(var0, var1);
      if (var0.canRead() && var0.peek() == ' ') {
         var0.skip();
         ЕО var4 = ЕО.parseDouble(var0, false);
         if (var0.canRead() && var0.peek() == ' ') {
            var0.skip();
            ЕО var5 = ЕО.parseDouble(var0, var1);
            return new 西А(var3, var4, var5);
         } else {
            var0.setCursor(var2);
            throw РЖ.POS_INCOMPLETE.createWithContext(var0);
         }
      } else {
         var0.setCursor(var2);
         throw РЖ.POS_INCOMPLETE.createWithContext(var0);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.x.hashCode();
      var1 = 31 * var1 + this.y.hashCode();
      return 31 * var1 + this.z.hashCode();
   }

   public static 西А parseInt(StringReader var0) {
      int var1 = var0.getCursor();
      ЕО var2 = ЕО.parseInt(var0);
      if (var0.canRead() && var0.peek() == ' ') {
         var0.skip();
         ЕО var3 = ЕО.parseInt(var0);
         if (var0.canRead() && var0.peek() == ' ') {
            var0.skip();
            ЕО var4 = ЕО.parseInt(var0);
            return new 西А(var2, var3, var4);
         } else {
            var0.setCursor(var1);
            throw РЖ.POS_INCOMPLETE.createWithContext(var0);
         }
      } else {
         var0.setCursor(var1);
         throw РЖ.POS_INCOMPLETE.createWithContext(var0);
      }
   }

   @Override
   public Ды getPosition(Эп var1) {
      Ды var2 = var1.getPos();
      return new Ды(this.x.get(var2.x), this.y.get(var2.y), this.z.get(var2.z));
   }

   public 西А(ЕО var1, ЕО var2, ЕО var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public boolean isZRelative() {
      return this.z.isRelative();
   }
}
