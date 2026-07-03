package sg;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class НП implements Iterable, Collection, Set {
   boolean[] а = new boolean[Аж.CHUNK_RENDER_TYPES.length];

   @Override
   public Object[] toArray(Object[] var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   public boolean д(Аж var1) {
      this.а[var1.ordinal()] = true;
      return false;
   }

   @Override
   public boolean addAll(Collection var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   public boolean а(Аж var1) {
      return this.а[var1.ordinal()];
   }

   @Override
   public Object[] toArray() {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public boolean containsAll(Collection var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public boolean contains(Object var1) {
      return var1 instanceof Аж ? this.а((Аж)var1) : false;
   }

   @Override
   public boolean isEmpty() {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public boolean retainAll(Collection var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public int size() {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public boolean removeAll(Collection var1) {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public Iterator iterator() {
      throw new UnsupportedOperationException("Not supported");
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException("Not supported");
   }
}
