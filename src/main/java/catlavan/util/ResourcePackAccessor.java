package catlavan.util;

import java.io.InputStream;
import java.util.Comparator;

public interface ResourcePackAccessor extends Comparator {
   InputStream openStream(String var1);

   void close();

   String getName();

   boolean contains(String var1);
}
