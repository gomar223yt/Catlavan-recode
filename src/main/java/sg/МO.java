package sg;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;

public class МO implements Function {
   StringReader reader;
   ф9 item;
   до tag;
   int readerCursor;
   boolean allowTags;
   Map field_197336_d = Maps.newHashMap();
   static BiFunction DEFAULT_SUGGESTIONS_BUILDER;
   BiFunction suggestionsBuilder;
   SimpleCommandExceptionType ITEM_TAGS_NOT_ALLOWED;
   ЛЛ nbt;
   static DynamicCommandExceptionType ITEM_BAD_ID;

   public void readItem() {
      int var1 = this.reader.getCursor();
      до var2 = до.read(this.reader);
      this.item = (ф9)2У.ITEM.getOptional(var2).orElseThrow(() -> {
         this.reader.setCursor(var1);
         return ITEM_BAD_ID.createWithContext(this.reader, var2.toString());
      });
   }

   public до getTag() {
      return this.tag;
   }

   private CompletableFuture suggestTag(SuggestionsBuilder var1, Яе var2) {
      return Фя.suggestIterable(var2.getRegisteredTags(), var1.createOffset(this.readerCursor));
   }

   private CompletableFuture suggestTagOrItem(SuggestionsBuilder var1, Яе var2) {
      if (this.allowTags) {
         Фя.suggestIterable(var2.getRegisteredTags(), var1, String.valueOf('#'));
      }

      return Фя.suggestIterable(2У.ITEM.keySet(), var1);
   }

   public МO(StringReader var1, boolean var2) {
      this.tag = new до("");
      this.suggestionsBuilder = DEFAULT_SUGGESTIONS_BUILDER;
      this.reader = var1;
      this.allowTags = var2;
   }

   public void readTag() {
      if (!this.allowTags) {
         throw ITEM_TAGS_NOT_ALLOWED.create();
      } else {
         this.suggestionsBuilder = this::suggestTag;
         this.reader.expect('#');
         this.readerCursor = this.reader.getCursor();
         this.tag = до.read(this.reader);
      }
   }

   public void readNBT() {
      this.nbt = new 1г(this.reader).readStruct();
   }

   public static void чп() {
      ITEM_TAGS_NOT_ALLOWED = new SimpleCommandExceptionType(new йа("argument.item.tag.disallowed"));
      ITEM_BAD_ID = new DynamicCommandExceptionType(var0 -> new йа("argument.item.id.invalid", var0));
      DEFAULT_SUGGESTIONS_BUILDER = (var0, var1) -> var0.buildFuture();
   }

   private CompletableFuture suggestItem(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         var1.suggest(String.valueOf('{'));
      }

      return var1.buildFuture();
   }

   public ф9 getItem() {
      return this.item;
   }

   public ЛЛ getNbt() {
      return this.nbt;
   }

   public МO parse() {
      this.suggestionsBuilder = this::suggestTagOrItem;
      if (this.reader.canRead() && this.reader.peek() == '#') {
         this.readTag();
      } else {
         this.readItem();
         this.suggestionsBuilder = this::suggestItem;
      }

      if (this.reader.canRead() && this.reader.peek() == '{') {
         this.suggestionsBuilder = DEFAULT_SUGGESTIONS_BUILDER;
         this.readNBT();
      }

      return this;
   }

   public CompletableFuture fillSuggestions(SuggestionsBuilder var1, Яе var2) {
      return (CompletableFuture)this.suggestionsBuilder.apply(var1.createOffset(this.reader.getCursor()), var2);
   }
}
