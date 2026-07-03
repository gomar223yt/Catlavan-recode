package sg;

import java.io.InputStream;
import java.util.Collection;
import java.util.Set;
import java.util.function.Predicate;

public interface Ж诶 extends AutoCloseable {
   String getName();

   @Override
   void close();

   boolean resourceExists(ЩС var1, до var2);

   Object getMetadata(Шй var1);

   Collection getAllResourceLocations(ЩС var1, String var2, String var3, int var4, Predicate var5);

   Set getResourceNamespaces(ЩС var1);

   InputStream getResourceStream(ЩС var1, до var2);

   InputStream getRootResourceStream(String var1);
}
