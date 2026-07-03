package sg;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.function.Supplier;

public class 诶Л implements Supplier {
   Map bars = Maps.newHashMap();

   public void onPlayerLogin(ГЕ var1) {
      for (3З var3 : this.bars.values()) {
         var3.onPlayerLogin(var1);
      }
   }

   public 3З get(до var1) {
      return (3З)this.bars.get(var1);
   }

   public 3З add(до var1, щЖ var2) {
      3З var3 = new 3З(var1, var2);
      this.bars.put(var1, var3);
      return var3;
   }

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();

      for (3З var3 : this.bars.values()) {
         var1.put(var3.getId().toString(), var3.write());
      }

      return var1;
   }

   public void onPlayerLogout(ГЕ var1) {
      for (3З var3 : this.bars.values()) {
         var3.onPlayerLogout(var1);
      }
   }

   public Collection getBossbars() {
      return this.bars.values();
   }

   public void read(ЛЛ var1) {
      for (String var3 : var1.keySet()) {
         до var4 = new до(var3);
         this.bars.put(var4, 3З.read(var1.getCompound(var3), var4));
      }
   }

   public Collection getIDs() {
      return this.bars.keySet();
   }

   public void remove(3З var1) {
      this.bars.remove(var1.getId());
   }
}
