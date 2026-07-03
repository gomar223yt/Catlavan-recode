package sg;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;

public class еЧ implements SuggestionProvider {
   SuggestionProvider provider;
   до id;

   public CompletableFuture getSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return this.provider.getSuggestions(var1, var2);
   }

   public еЧ(до var1, SuggestionProvider var2) {
      this.provider = var2;
      this.id = var1;
   }
}
