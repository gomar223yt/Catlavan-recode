package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.function.Consumer;

public class 西0$西 implements Consumer {
   Map attributeMap = Maps.newHashMap();
   boolean edited;

   public 西0$西 createMutableAttribute(Фч var1, double var2) {
      лр var4 = this.createAttributeInstance(var1);
      var4.setBaseValue(var2);
      return this;
   }

   public 西0$西 createMutableAttribute(Фч var1) {
      this.createAttributeInstance(var1);
      return this;
   }

   public 西0 create() {
      this.edited = true;
      return new 西0(this.attributeMap);
   }

   private лр createAttributeInstance(Фч var1) {
      лр var2 = new лр(var1, var2x -> {
         if (this.edited) {
            throw new UnsupportedOperationException("Tried to change value for default attribute instance: " + 2У.ATTRIBUTE.getKey(var1));
         }
      });
      this.attributeMap.put(var1, var2);
      return var2;
   }
}
