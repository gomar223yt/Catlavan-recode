package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Фг implements Function {
   BiFunction suggestor;
   StringReader reader;
   boolean tagsAllowed;
   Map properties = Maps.newHashMap();
   Map stringProperties = Maps.newHashMap();
   до blockID = new до("");
   до tag = new до("");
   static BiFunction SUGGEST_NONE;
   SimpleCommandExceptionType STATE_TAGS_NOT_ALLOWED;
   DynamicCommandExceptionType STATE_BAD_ID;
   Dynamic2CommandExceptionType STATE_UNKNOWN_PROPERTY;
   Dynamic2CommandExceptionType STATE_DUPLICATE_PROPERTY;
   Dynamic3CommandExceptionType STATE_INVALID_PROPERTY_VALUE;
   Dynamic2CommandExceptionType STATE_NO_VALUE;
   SimpleCommandExceptionType STATE_UNCLOSED;
   4ч blockStateContainer;
   йщ state;
   int cursorPos;
   ЛЛ nbt;

   public CompletableFuture getSuggestions(SuggestionsBuilder var1, Яе var2) {
      return (CompletableFuture)this.suggestor.apply(var1.createOffset(this.reader.getCursor()), var2);
   }

   private CompletableFuture suggestTagOrBlock(SuggestionsBuilder var1, Яе var2) {
      if (this.tagsAllowed) {
         Фя.suggestIterable(var2.getRegisteredTags(), var1, String.valueOf('#'));
      }

      Фя.suggestIterable(2У.BLOCK.keySet(), var1);
      return var1.buildFuture();
   }

   public Фг(StringReader var1, boolean var2) {
      this.suggestor = SUGGEST_NONE;
      this.reader = var1;
      this.tagsAllowed = var2;
   }

   private CompletableFuture func_212599_i(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         еъ var3 = var2.get(this.tag);
         if (var3 != null) {
            boolean var4 = false;
            boolean var5 = false;

            for (Лм var7 : var3.getAllElements()) {
               var4 |= !var7.getStateContainer().getProperties().isEmpty();
               var5 |= var7.isTileEntityProvider();
               if (var4 && var5) {
                  break;
               }
            }

            if (var4) {
               var1.suggest(String.valueOf('['));
            }

            if (var5) {
               var1.suggest(String.valueOf('{'));
            }
         }
      }

      return this.suggestTag(var1, var2);
   }

   private static void propValToString(StringBuilder var0, ЩФ var1, Comparable var2) {
      var0.append(var1.getName());
      var0.append('=');
      var0.append(var1.getName(var2));
   }

   public static void яш() {
      STATE_TAGS_NOT_ALLOWED = new SimpleCommandExceptionType(new йа("argument.block.tag.disallowed"));
      STATE_BAD_ID = new DynamicCommandExceptionType(var0 -> new йа("argument.block.id.invalid", var0));
      STATE_UNKNOWN_PROPERTY = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.block.property.unknown", var0, var1));
      STATE_DUPLICATE_PROPERTY = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.block.property.duplicate", var1, var0));
      STATE_INVALID_PROPERTY_VALUE = new Dynamic3CommandExceptionType((var0, var1, var2) -> new йа("argument.block.property.invalid", var0, var2, var1));
      STATE_NO_VALUE = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.block.property.novalue", var0, var1));
      STATE_UNCLOSED = new SimpleCommandExceptionType(new йа("argument.block.property.unclosed"));
      SUGGEST_NONE = (var0, var1) -> var0.buildFuture();
   }

   public void readBlock() {
      int var1 = this.reader.getCursor();
      this.blockID = до.read(this.reader);
      Лм var2 = (Лм)2У.BLOCK.getOptional(this.blockID).orElseThrow(() -> {
         this.reader.setCursor(var1);
         return STATE_BAD_ID.createWithContext(this.reader, this.blockID.toString());
      });
      this.blockStateContainer = var2.getStateContainer();
      this.state = var2.getDefaultState();
   }

   public void readTag() {
      if (!this.tagsAllowed) {
         throw STATE_TAGS_NOT_ALLOWED.create();
      } else {
         this.suggestor = this::suggestTag;
         this.reader.expect('#');
         this.cursorPos = this.reader.getCursor();
         this.tag = до.read(this.reader);
      }
   }

   public йщ getState() {
      return this.state;
   }

   private void parseValue(ЩФ var1, String var2, int var3) {
      Optional var4 = var1.parseValue(var2);
      if (var4.isPresent()) {
         this.state = (йщ)this.state.with(var1, (Comparable)var4.get());
         this.properties.put(var1, (Comparable)var4.get());
      } else {
         this.reader.setCursor(var3);
         throw STATE_INVALID_PROPERTY_VALUE.createWithContext(this.reader, this.blockID.toString(), var1.getName(), var2);
      }
   }

   public Фг parse(boolean var1) {
      this.suggestor = this::suggestTagOrBlock;
      if (this.reader.canRead() && this.reader.peek() == '#') {
         this.readTag();
         this.suggestor = this::func_212599_i;
         if (this.reader.canRead() && this.reader.peek() == '[') {
            this.readStringProperties();
            this.suggestor = this::suggestNbt;
         }
      } else {
         this.readBlock();
         this.suggestor = this::suggestPropertyOrNbt;
         if (this.reader.canRead() && this.reader.peek() == '[') {
            this.readProperties();
            this.suggestor = this::suggestNbt;
         }
      }

      if (var1 && this.reader.canRead() && this.reader.peek() == '{') {
         this.suggestor = SUGGEST_NONE;
         this.readNBT();
      }

      return this;
   }

   private CompletableFuture func_239295_a_(SuggestionsBuilder var1, Яе var2, String var3) {
      boolean var4 = false;
      if (this.tag != null && !this.tag.getPath().isEmpty()) {
         еъ var5 = var2.get(this.tag);
         if (var5 != null) {
            for (Лм var7 : var5.getAllElements()) {
               ЩФ var8 = var7.getStateContainer().getProperty(var3);
               if (var8 != null) {
                  suggestValue(var1, var8);
               }

               if (!var4) {
                  for (ЩФ var10 : var7.getStateContainer().getProperties()) {
                     if (!this.stringProperties.containsKey(var10.getName())) {
                        var4 = true;
                        break;
                     }
                  }
               }
            }
         }
      }

      if (var4) {
         var1.suggest(String.valueOf(','));
      }

      var1.suggest(String.valueOf(']'));
      return var1.buildFuture();
   }

   private boolean func_212598_k(Яе var1) {
      if (this.state != null) {
         return this.state.getBlock().isTileEntityProvider();
      } else {
         if (this.tag != null) {
            еъ var2 = var1.get(this.tag);
            if (var2 != null) {
               for (Лм var4 : var2.getAllElements()) {
                  if (var4.isTileEntityProvider()) {
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   private static SuggestionsBuilder suggestValue(SuggestionsBuilder var0, ЩФ var1) {
      for (Comparable var3 : var1.getAllowedValues()) {
         if (var3 instanceof Integer) {
            var0.suggest((Integer)var3);
         } else {
            var0.suggest(var1.getName(var3));
         }
      }

      return var0;
   }

   private CompletableFuture suggestStringPropertyOrEnd(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         var1.suggest(String.valueOf(']'));
      }

      return this.suggestStringProperty(var1, var2);
   }

   public void readNBT() {
      this.nbt = new 1г(this.reader).readStruct();
   }

   private CompletableFuture suggestStringProperty(SuggestionsBuilder var1, Яе var2) {
      String var3 = var1.getRemaining().toLowerCase(Locale.ROOT);
      if (this.tag != null && !this.tag.getPath().isEmpty()) {
         еъ var4 = var2.get(this.tag);
         if (var4 != null) {
            for (Лм var6 : var4.getAllElements()) {
               for (ЩФ var8 : var6.getStateContainer().getProperties()) {
                  if (!this.stringProperties.containsKey(var8.getName()) && var8.getName().startsWith(var3)) {
                     var1.suggest(var8.getName() + "=");
                  }
               }
            }
         }
      }

      return var1.buildFuture();
   }

   private CompletableFuture suggestTag(SuggestionsBuilder var1, Яе var2) {
      return Фя.suggestIterable(var2.getRegisteredTags(), var1.createOffset(this.cursorPos).add(var1));
   }

   public static String toString(йщ var0) {
      StringBuilder var1 = new StringBuilder(2У.BLOCK.getKey(var0.getBlock()).toString());
      if (!var0.getProperties().isEmpty()) {
         var1.append('[');
         boolean var2 = false;

         for (UnmodifiableIterator var3 = var0.getValues().entrySet().iterator(); var3.hasNext(); var2 = true) {
            Entry var4 = (Entry)var3.next();
            if (var2) {
               var1.append(',');
            }

            propValToString(var1, (ЩФ)var4.getKey(), (Comparable)var4.getValue());
         }

         var1.append(']');
      }

      return var1.toString();
   }

   public Map getStringProperties() {
      return this.stringProperties;
   }

   public ЛЛ getNbt() {
      return this.nbt;
   }

   private CompletableFuture suggestPropertyOrNbt(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         if (!this.state.getBlock().getStateContainer().getProperties().isEmpty()) {
            var1.suggest(String.valueOf('['));
         }

         if (this.state.getBlock().isTileEntityProvider()) {
            var1.suggest(String.valueOf('{'));
         }
      }

      return var1.buildFuture();
   }

   public до getTag() {
      return this.tag;
   }

   private CompletableFuture suggestNbt(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty() && this.func_212598_k(var2)) {
         var1.suggest(String.valueOf('{'));
      }

      return var1.buildFuture();
   }

   private CompletableFuture suggestPropertyOrEnd(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         var1.suggest(String.valueOf(']'));
      }

      return this.suggestProperty(var1, var2);
   }

   public Map getProperties() {
      return this.properties;
   }

   public void readStringProperties() {
      this.reader.skip();
      this.suggestor = this::suggestStringPropertyOrEnd;
      int var1 = -1;
      this.reader.skipWhitespace();

      while (this.reader.canRead() && this.reader.peek() != ']') {
         this.reader.skipWhitespace();
         int var2 = this.reader.getCursor();
         String var3 = this.reader.readString();
         if (this.stringProperties.containsKey(var3)) {
            this.reader.setCursor(var2);
            throw STATE_DUPLICATE_PROPERTY.createWithContext(this.reader, this.blockID.toString(), var3);
         }

         this.reader.skipWhitespace();
         if (!this.reader.canRead() || this.reader.peek() != '=') {
            this.reader.setCursor(var2);
            throw STATE_NO_VALUE.createWithContext(this.reader, this.blockID.toString(), var3);
         }

         this.reader.skip();
         this.reader.skipWhitespace();
         this.suggestor = (var2x, var3x) -> this.func_239295_a_(var2x, var3x, var3);
         var1 = this.reader.getCursor();
         String var4 = this.reader.readString();
         this.stringProperties.put(var3, var4);
         this.reader.skipWhitespace();
         if (this.reader.canRead()) {
            var1 = -1;
            if (this.reader.peek() != ',') {
               if (this.reader.peek() != ']') {
                  throw STATE_UNCLOSED.createWithContext(this.reader);
               }
               break;
            }

            this.reader.skip();
            this.suggestor = this::suggestStringProperty;
         }
      }

      if (this.reader.canRead()) {
         this.reader.skip();
      } else {
         if (var1 >= 0) {
            this.reader.setCursor(var1);
         }

         throw STATE_UNCLOSED.createWithContext(this.reader);
      }
   }

   public void readProperties() {
      this.reader.skip();
      this.suggestor = this::suggestPropertyOrEnd;
      this.reader.skipWhitespace();

      while (this.reader.canRead() && this.reader.peek() != ']') {
         this.reader.skipWhitespace();
         int var1 = this.reader.getCursor();
         String var2 = this.reader.readString();
         ЩФ var3 = this.blockStateContainer.getProperty(var2);
         if (var3 == null) {
            this.reader.setCursor(var1);
            throw STATE_UNKNOWN_PROPERTY.createWithContext(this.reader, this.blockID.toString(), var2);
         }

         if (this.properties.containsKey(var3)) {
            this.reader.setCursor(var1);
            throw STATE_DUPLICATE_PROPERTY.createWithContext(this.reader, this.blockID.toString(), var2);
         }

         this.reader.skipWhitespace();
         this.suggestor = this::suggestEquals;
         if (!this.reader.canRead() || this.reader.peek() != '=') {
            throw STATE_NO_VALUE.createWithContext(this.reader, this.blockID.toString(), var2);
         }

         this.reader.skip();
         this.reader.skipWhitespace();
         this.suggestor = (var1x, var2x) -> suggestValue(var1x, var3).buildFuture();
         int var4 = this.reader.getCursor();
         this.parseValue(var3, this.reader.readString(), var4);
         this.suggestor = this::suggestPropertyEndOrContinue;
         this.reader.skipWhitespace();
         if (this.reader.canRead()) {
            if (this.reader.peek() != ',') {
               if (this.reader.peek() != ']') {
                  throw STATE_UNCLOSED.createWithContext(this.reader);
               }
               break;
            }

            this.reader.skip();
            this.suggestor = this::suggestProperty;
         }
      }

      if (this.reader.canRead()) {
         this.reader.skip();
      } else {
         throw STATE_UNCLOSED.createWithContext(this.reader);
      }
   }

   private CompletableFuture suggestPropertyEndOrContinue(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         var1.suggest(String.valueOf(']'));
      }

      if (var1.getRemaining().isEmpty() && this.properties.size() < this.state.getProperties().size()) {
         var1.suggest(String.valueOf(','));
      }

      return var1.buildFuture();
   }

   private CompletableFuture suggestProperty(SuggestionsBuilder var1, Яе var2) {
      String var3 = var1.getRemaining().toLowerCase(Locale.ROOT);

      for (ЩФ var5 : this.state.getProperties()) {
         if (!this.properties.containsKey(var5) && var5.getName().startsWith(var3)) {
            var1.suggest(var5.getName() + "=");
         }
      }

      return var1.buildFuture();
   }

   private CompletableFuture suggestEquals(SuggestionsBuilder var1, Яе var2) {
      if (var1.getRemaining().isEmpty()) {
         var1.suggest(String.valueOf('='));
      }

      return var1.buildFuture();
   }
}
