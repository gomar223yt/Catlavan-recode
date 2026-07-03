package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import sg.тЖ.ж;

public class тЖ implements Consumer {
   public sg.тЖ.Л[] getEntries() {
      return this.entries;
   }

   public тЖ(до var1, sg.тЖ.Л[] var2) {
      this.id = var1;
      this.entries = var2;
   }

   public до getId() {
      return this.id;
   }

   public static тЖ func_237140_a_(до var0, CommandDispatcher var1, Эп var2, List var3) {
      ArrayList var4 = Lists.newArrayListWithCapacity(var3.size());

      for (int var5 = 0; var5 < var3.size(); var5++) {
         int var6 = var5 + 1;
         String var7 = ((String)var3.get(var5)).trim();
         StringReader var8 = new StringReader(var7);
         if (var8.canRead() && var8.peek() != '#') {
            if (var8.peek() == '/') {
               var8.skip();
               if (var8.peek() == '/') {
                  throw new IllegalArgumentException(
                     "Unknown or invalid command '" + var7 + "' on line " + var6 + " (if you intended to make a comment, use '#' not '//')"
                  );
               }

               String var10 = var8.readUnquotedString();
               throw new IllegalArgumentException(
                  "Unknown or invalid command '" + var7 + "' on line " + var6 + " (did you mean '" + var10 + "'? Do not use a preceding forwards slash.)"
               );
            }

            ParseResults var9 = var1.parse(var8, var2);
            if (var9.getReader().canRead()) {
               throw Ез.func_227481_a_(var9);
            }

            var4.add(new ж(var9));
         }
      }

      return new тЖ(var0, var4.toArray(new sg.тЖ.Л[0]));
   }
}
