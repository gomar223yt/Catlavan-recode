package sg;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonElement;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class 5Ж$ф implements Function {
   String canonicalName;
   boolean allowedInChat;
   Function deserializeFromJSON;
   Function serializeToJSON;
   Function deserializeFromTextComponent;
   Map NAME_MAPPING;
   5Ж$ф SHOW_TEXT;
   5Ж$ф SHOW_ITEM;
   5Ж$ф SHOW_ENTITY;

   public _Ж$ф/* $VF was: 5Ж$ф*/(String var1, boolean var2, Function var3, Function var4, Function var5) {
      this.canonicalName = var1;
      this.allowedInChat = var2;
      this.deserializeFromJSON = var3;
      this.serializeToJSON = var4;
      this.deserializeFromTextComponent = var5;
   }

   @Override
   public String toString() {
      return "<action " + this.canonicalName + ">";
   }

   public 5Ж deserialize(JsonElement var1) {
      Object var2 = this.deserializeFromJSON.apply(var1);
      return var2 == null ? null : new 5Ж(this, var2);
   }

   private Object castParameter(Object var1) {
      return var1;
   }

   public static 5Ж$ф getValueByCanonicalName(String var0) {
      return (5Ж$ф)NAME_MAPPING.get(var0);
   }

   public String getCanonicalName() {
      return this.canonicalName;
   }

   public static void _й/* $VF was: 4й*/() {
      SHOW_TEXT = new 5Ж$ф("show_text", true, щЖ$西::getComponentFromJson, щЖ$西::toJsonTree, Function.identity());
      SHOW_ITEM = new 5Ж$ф("show_item", true, var0 -> 5Ж$西.deserialize(var0), var0 -> var0.serialize(), var0 -> 5Ж$西.deserialize(var0));
      SHOW_ENTITY = new 5Ж$ф("show_entity", true, 5Ж$Л::deserialize, 5Ж$Л::serialize, 5Ж$Л::deserialize);
      NAME_MAPPING = Stream.of(SHOW_TEXT, SHOW_ITEM, SHOW_ENTITY).collect(ImmutableMap.toImmutableMap(5Ж$ф::getCanonicalName, var0 -> var0));
   }

   public boolean shouldAllowInChat() {
      return this.allowedInChat;
   }

   public JsonElement serialize(Object var1) {
      return (JsonElement)this.serializeToJSON.apply(this.castParameter(var1));
   }

   public 5Ж deserialize(щЖ var1) {
      Object var2 = this.deserializeFromTextComponent.apply(var1);
      return var2 == null ? null : new 5Ж(this, var2);
   }
}
