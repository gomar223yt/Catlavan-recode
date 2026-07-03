package catlavan.util;

import java.io.InputStream;

public class NullResourceProvider implements ResourcePackAccessor {
   @Override
   public boolean contains(String var1) {
      return false;
   }

   @Override
   public String getName() {
      return "OFF";
   }

   @Override
   public void close() {
   }

   @Override
   public InputStream openStream(String var1) {
      return null;
   }
}
