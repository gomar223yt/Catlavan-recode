package sg;

import com.google.common.collect.Lists;
import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

class Уб extends AbstractList implements Iterable, Collection, SequencedCollection, List {
   List field_216871_b;
   ьн this$0;

   @Override
   public int size() {
      return this.field_216871_b.size();
   }

   public void add(int var1, Б3 var2) {
      this.field_216871_b.add(var1, var2);
      this.this$0.func_238480_f_(var2);
   }

   public Б3 get(int var1) {
      return (Б3)this.field_216871_b.get(var1);
   }

   public Б3 remove(int var1) {
      return (Б3)this.field_216871_b.remove(var1);
   }

   private Уб(ьн var1) {
      this.this$0 = var1;
      super();
      this.field_216871_b = Lists.newArrayList();
   }

   public Б3 set(int var1, Б3 var2) {
      Б3 var3 = this.field_216871_b.set(var1, var2);
      this.this$0.func_238480_f_(var2);
      return var3;
   }
}
