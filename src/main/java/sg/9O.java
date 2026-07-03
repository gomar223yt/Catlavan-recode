package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

public class 9O implements Шс {
   Set conditions;
   Map parameters;
   Oм world;
   Function lootTableManager;
   Set lootTables = Sets.newLinkedHashSet();
   Random random;
   float luck;
   Function field_227499_f_;
   Map field_216037_g;

   public void removeCondition(_Ъ var1) {
      this.conditions.remove(var1);
   }

   public boolean addCondition(_Ъ var1) {
      return this.conditions.add(var1);
   }

   public Object get(Юй var1) {
      return this.parameters.get(var1);
   }

   public Oм getWorld() {
      return this.world;
   }

   public ЬО getLootTable(до var1) {
      return (ЬО)this.lootTableManager.apply(var1);
   }

   private _O/* $VF was: 9O*/(Random var1, float var2, Oм var3, Function var4, Function var5, Map var6, Map var7) {
      this.conditions = Sets.newLinkedHashSet();
      this.random = var1;
      this.luck = var2;
      this.world = var3;
      this.lootTableManager = var4;
      this.field_227499_f_ = var5;
      this.parameters = ImmutableMap.copyOf(var6);
      this.field_216037_g = ImmutableMap.copyOf(var7);
   }

   public Random getRandom() {
      return this.random;
   }

   public void generateDynamicDrop(до var1, Consumer var2) {
      sg.9O.Л var3 = (sg.9O.Л)this.field_216037_g.get(var1);
      if (var3 != null) {
         var3.add(this, var2);
      }
   }

   public _Ъ getLootCondition(до var1) {
      return (_Ъ)this.field_227499_f_.apply(var1);
   }

   public float getLuck() {
      return this.luck;
   }

   public void removeLootTable(ЬО var1) {
      this.lootTables.remove(var1);
   }

   public boolean has(Юй var1) {
      return this.parameters.containsKey(var1);
   }

   public boolean addLootTable(ЬО var1) {
      return this.lootTables.add(var1);
   }
}
