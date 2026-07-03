package sg;

import com.google.common.collect.ForwardingList;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class 西ц extends ForwardingList implements Iterable, Collection, SequencedCollection, List {
   нп hotbarItems = нп.withSize(ЭЯ.getHotbarSize(), мЕ.EMPTY);

   protected List delegate() {
      return this.hotbarItems;
   }

   public void fromTag(Мк var1) {
      List var2 = this.delegate();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         var2.set(var3, мЕ.read(var1.getCompound(var3)));
      }
   }

   public Мк createTag() {
      Мк var1 = new Мк();

      for (мЕ var3 : this.delegate()) {
         var1.add(var3.write(new ЛЛ()));
      }

      return var1;
   }

   @Override
   public boolean isEmpty() {
      for (мЕ var2 : this.delegate()) {
         if (!var2.isEmpty()) {
            return false;
         }
      }

      return true;
   }
}
