package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.collect.Sets.SetView;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;

public class 9O$ж implements Function {
   Map lootParameters = Maps.newIdentityHashMap();
   Random rand;
   Oм world;
   float luck;
   Map field_216026_c = Maps.newHashMap();

   public Object get(Юй var1) {
      return this.lootParameters.get(var1);
   }

   public 9O build(б必 var1) {
      SetView var2 = Sets.difference(this.lootParameters.keySet(), var1.getAllParameters());
      if (!var2.isEmpty()) {
         throw new IllegalArgumentException("Parameters not allowed in this parameter set: " + var2);
      } else {
         SetView var3 = Sets.difference(var1.getRequiredParameters(), this.lootParameters.keySet());
         if (!var3.isEmpty()) {
            throw new IllegalArgumentException("Missing required parameters: " + var3);
         } else {
            Random var4 = this.rand;
            if (var4 == null) {
               var4 = new Random();
            }

            ОЮ var5 = this.world.getServer();
            return new 9O(
               var4,
               this.luck,
               this.world,
               var5.getLootTableManager()::getLootTableFromLocation,
               var5.func_229736_aP_()::func_227517_a_,
               this.lootParameters,
               this.field_216026_c
            );
         }
      }
   }

   public 9O$ж withDynamicDrop(до var1, sg.9O.Л var2) {
      sg.9O.Л var3 = this.field_216026_c.put(var1, var2);
      if (var3 != null) {
         throw new IllegalStateException("Duplicated dynamic drop '" + this.field_216026_c + "'");
      } else {
         return this;
      }
   }

   public Oм getWorld() {
      return this.world;
   }

   public 9O$ж withLuck(float var1) {
      this.luck = var1;
      return this;
   }

   public 9O$ж withSeededRandom(long var1, Random var3) {
      if (var1 == 0L) {
         this.rand = var3;
      } else {
         this.rand = new Random(var1);
      }

      return this;
   }

   public _O$ж/* $VF was: 9O$ж*/(Oм var1) {
      this.world = var1;
   }

   public Object assertPresent(Юй var1) {
      Object var2 = this.lootParameters.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("No parameter " + var1);
      } else {
         return var2;
      }
   }

   public 9O$ж withRandom(Random var1) {
      this.rand = var1;
      return this;
   }

   public 9O$ж withNullableParameter(Юй var1, Object var2) {
      if (var2 == null) {
         this.lootParameters.remove(var1);
      } else {
         this.lootParameters.put(var1, var2);
      }

      return this;
   }

   public 9O$ж withSeed(long var1) {
      if (var1 != 0L) {
         this.rand = new Random(var1);
      }

      return this;
   }

   public 9O$ж withParameter(Юй var1, Object var2) {
      this.lootParameters.put(var1, var2);
      return this;
   }
}
