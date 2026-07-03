package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Stream;
import sg.ые.西;

public class ые implements Predicate {
   Map loadedContainers = Maps.newHashMap();
   Еш manager;

   public Stream getSavedDataKeys() {
      return this.loadedContainers.entrySet().stream().flatMap(var0 -> ((西)var0.getValue()).getSavedKeys((String)var0.getKey()));
   }

   private static String prefixStorageNamespace(String var0) {
      return "command_storage_" + var0;
   }

   private 西 createContainer(String var1, String var2) {
      西 var3 = new 西(var2);
      this.loadedContainers.put(var1, var3);
      return var3;
   }

   public ые(Еш var1) {
      this.manager = var1;
   }

   public void setData(до var1, ЛЛ var2) {
      String var3 = var1.getNamespace();
      String var4 = prefixStorageNamespace(var3);
      ((西)this.manager.getOrCreate(() -> this.createContainer(var3, var4), var4)).setData(var1.getPath(), var2);
   }

   public ЛЛ getData(до var1) {
      String var2 = var1.getNamespace();
      String var3 = prefixStorageNamespace(var2);
      西 var4 = (西)this.manager.get(() -> this.createContainer(var2, var3), var3);
      return var4 != null ? var4.getData(var1.getPath()) : new ЛЛ();
   }
}
