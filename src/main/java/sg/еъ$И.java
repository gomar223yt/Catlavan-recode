package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableSet.Builder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import sg.еъ.ж;

public class еъ$И implements Function {
   List proxyTags = Lists.newArrayList();

   public Optional build(Function var1, Function var2) {
      Builder var3 = ImmutableSet.builder();

      for (еъ$м var5 : this.proxyTags) {
         if (!var5.getEntry().matches(var1, var2, var3::add)) {
            return Optional.empty();
         }
      }

      return Optional.of(еъ.getTagOf(var3.build()));
   }

   private static еъ$Л deserializeTagEntry(JsonElement var0) {
      String var1;
      boolean var2;
      if (var0.isJsonObject()) {
         JsonObject var3 = var0.getAsJsonObject();
         var1 = 必Ь.getString(var3, "id");
         var2 = 必Ь.getBoolean(var3, "required", true);
      } else {
         var1 = 必Ь.getString(var0, "id");
         var2 = true;
      }

      if (var1.startsWith("#")) {
         до var5 = new до(var1.substring(1));
         return (еъ$Л)(var2 ? new еъ$Б(var5) : new ж(var5));
      } else {
         до var4 = new до(var1);
         return (еъ$Л)(var2 ? new еъ$西(var4) : new sg.еъ.ф(var4));
      }
   }

   public Stream getProxyStream() {
      return this.proxyTags.stream();
   }

   public Stream getProxyTags(Function var1, Function var2) {
      return this.getProxyStream().filter(var2x -> !var2x.getEntry().matches(var1, var2, var0x -> {
         }));
   }

   public еъ$И addProxyTag(еъ$м var1) {
      this.proxyTags.add(var1);
      return this;
   }

   public еъ$И addTag(еъ$Л var1, String var2) {
      return this.addProxyTag(new еъ$м(var1, var2));
   }

   public еъ$И addItemEntry(до var1, String var2) {
      return this.addTag(new еъ$西(var1), var2);
   }

   public еъ$И addTagEntry(до var1, String var2) {
      return this.addTag(new еъ$Б(var1), var2);
   }

   public static еъ$И create() {
      return new еъ$И();
   }

   public еъ$И deserialize(JsonObject var1, String var2) {
      JsonArray var3 = 必Ь.getJsonArray(var1, "values");
      ArrayList var4 = Lists.newArrayList();

      for (JsonElement var6 : var3) {
         var4.add(deserializeTagEntry(var6));
      }

      if (必Ь.getBoolean(var1, "replace", false)) {
         this.proxyTags.clear();
      }

      var4.forEach(var2x -> this.proxyTags.add(new еъ$м(var2x, var2)));
      return this;
   }

   public JsonObject serialize() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (еъ$м var4 : this.proxyTags) {
         var4.getEntry().addAdditionalData(var2);
      }

      var1.addProperty("replace", false);
      var1.add("values", var2);
      return var1;
   }
}
