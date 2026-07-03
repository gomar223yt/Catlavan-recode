package sg;

import catlavan.manager.KeybindListenerList;
import catlavan.util.FieldAccessorMixin;
import catlavan.util.NamedFieldResolver;
import catlavan.util.PrimitiveCodecInterface;
import catlavan.util.ReflectClass;
import catlavan.util.Reflector;
import catlavan.util.ReflectorFieldByType;
import java.lang.reflect.Field;

public class Мю implements PrimitiveCodecInterface {
   boolean юЩ;
   Field й;
   FieldAccessorMixin й = null;

   public void _/* $VF was: 1*/(Object var1) {
      Reflector.setField(null, this, var1);
   }

   public Мю(ReflectClass var1, Class var2) {
      this(var1, var2, 0);
   }

   public Field _/* $VF was: 1*/() {
      if (this.юЩ) {
         return this.й;
      } else {
         this.юЩ = true;
         this.й = this.й.getField();
         if (this.й != null) {
            this.й.setAccessible(true);
         }

         return this.й;
      }
   }

   public Мю(FieldAccessorMixin var1) {
      this.юЩ = false;
      this.й = null;
      this.й = var1;
      KeybindListenerList.method4608(this);
   }

   public Object _/* $VF was: 1*/(Object var1) {
      return Reflector.getField(var1, this);
   }

   public boolean ь必() {
      return this.1() != null;
   }

   public Мю(Field var1) {
      this(new ЗЩ(var1));
   }

   public void РД() {
      Field var1 = this.1();
   }

   public void _/* $VF was: 1*/(Object var1, Object var2) {
      Reflector.setField(var1, this, var2);
   }

   public Object _/* $VF was: 1*/() {
      return Reflector.getField(null, this);
   }

   public Мю(ReflectClass var1, Class var2, int var3) {
      this(new ReflectorFieldByType(var1, var2, var3));
   }

   public Мю(ReflectClass var1, String var2) {
      this(new NamedFieldResolver(var1, var2));
   }
}
