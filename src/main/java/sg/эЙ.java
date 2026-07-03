package sg;

import java.io.File;
import java.lang.constant.Constable;
import java.net.URI;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import org.apache.commons.io.IOUtils;

public enum эЙ implements Constable, Comparable {
   эЙ[] $VALUES;
   эЙ LINUX;
   эЙ SOLARIS;
   эЙ WINDOWS;
   эЙ OSX;
   эЙ UNKNOWN;

   public void openURL(URL var1) {
      Process var2 = AccessController.doPrivileged((PrivilegedExceptionAction<Process>)(() -> Runtime.getRuntime().exec(this.getOpenCommandLine(var1))));

      for (String var4 : IOUtils.readLines(var2.getErrorStream())) {
         诶У.LOGGER.error(var4);
      }

      var2.getInputStream().close();
      var2.getErrorStream().close();
      var2.getOutputStream().close();
   }

   public void openURI(URI var1) {
      this.openURL(var1.toURL());
   }

   public void openFile(File var1) {
      this.openURL(var1.toURI().toURL());
   }

   protected String[] getOpenCommandLine(URL var1) {
      String var2 = var1.toString();
      if ("file".equals(var1.getProtocol())) {
         var2 = var2.replace("file:", "file://");
      }

      return new String[]{"xdg-open", var2};
   }

   public void openURI(String var1) {
      this.openURL(new URI(var1).toURL());
   }

   public static void цЪ() {
      LINUX = new эЙ();
      SOLARIS = new эЙ();
      WINDOWS = new ор();
      OSX = new фЫ();
      UNKNOWN = new эЙ();
      $VALUES = $values();
   }
}
