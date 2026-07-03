package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;

public class l6 implements Вя {
   RootCommandNode root;

   @Override
   public void writePacketData(6д var1) {
      Object2IntMap var2 = func_244292_a(this.root);
      CommandNode[] var3 = func_244293_a(var2);
      var1.writeVarInt(var3.length);

      for (CommandNode var7 : var3) {
         writeCommandNode(var1, var7, var2);
      }

      var1.writeVarInt(var2.get(this.root));
   }

   private static 01 readEntry(6д var0) {
      byte var1 = var0.readByte();
      int[] var2 = var0.readVarIntArray();
      int var3 = (var1 & 8) != 0 ? var0.readVarInt() : 0;
      ArgumentBuilder var4 = readArgumentBuilder(var0, var1);
      return new 01(var4, var1, var3, var2);
   }

   private static void writeCommandNode(6д var0, CommandNode var1, Map var2) {
      byte var3 = 0;
      if (var1.getRedirect() != null) {
         var3 = (byte)(var3 | 8);
      }

      if (var1.getCommand() != null) {
         var3 = (byte)(var3 | 4);
      }

      if (var1 instanceof RootCommandNode) {
         var3 = (byte)(var3 | 0);
      } else if (var1 instanceof ArgumentCommandNode) {
         var3 = (byte)(var3 | 2);
         if (((ArgumentCommandNode)var1).getCustomSuggestions() != null) {
            var3 = (byte)(var3 | 16);
         }
      } else {
         if (!(var1 instanceof LiteralCommandNode)) {
            throw new UnsupportedOperationException("Unknown node type " + var1);
         }

         var3 = (byte)(var3 | 1);
      }

      var0.writeByte(var3);
      var0.writeVarInt(var1.getChildren().size());

      for (CommandNode var5 : var1.getChildren()) {
         var0.writeVarInt((Integer)var2.get(var5));
      }

      if (var1.getRedirect() != null) {
         var0.writeVarInt((Integer)var2.get(var1.getRedirect()));
      }

      if (var1 instanceof ArgumentCommandNode) {
         ArgumentCommandNode var7 = (ArgumentCommandNode)var1;
         var0.writeString(var7.getName());
         Б.serialize(var0, var7.getType());
         if (var7.getCustomSuggestions() != null) {
            var0.writeResourceLocation(ЭБ.getId(var7.getCustomSuggestions()));
         }
      } else if (var1 instanceof LiteralCommandNode) {
         var0.writeString(((LiteralCommandNode)var1).getLiteral());
      }
   }

   public void processPacket(8_ var1) {
      var1.handleCommandList(this);
   }

   private static CommandNode[] func_244293_a(Object2IntMap var0) {
      CommandNode[] var1 = new CommandNode[var0.size()];
      ObjectIterator var2 = Object2IntMaps.fastIterable(var0).iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         var1[var3.getIntValue()] = (CommandNode)var3.getKey();
      }

      return var1;
   }

   public l6(RootCommandNode var1) {
      this.root = var1;
   }

   private static void func_244294_a(01[] var0) {
      ArrayList var1 = Lists.newArrayList(var0);

      while (!var1.isEmpty()) {
         boolean var2 = var1.removeIf(var1x -> var1x.createCommandNode(var0));
         if (!var2) {
            throw new IllegalStateException("Server sent an impossible command tree");
         }
      }
   }

   @Override
   public void readPacketData(6д var1) {
      01[] var2 = new 01[var1.readVarInt()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = readEntry(var1);
      }

      func_244294_a(var2);
      this.root = (RootCommandNode)var2[var1.readVarInt()].node;
   }

   public RootCommandNode getRoot() {
      return this.root;
   }

   private static Object2IntMap func_244292_a(RootCommandNode var0) {
      Object2IntOpenHashMap var1 = new Object2IntOpenHashMap();
      ArrayDeque var2 = Queues.newArrayDeque();
      var2.add(var0);

      CommandNode var3;
      while ((var3 = (CommandNode)var2.poll()) != null) {
         if (!var1.containsKey(var3)) {
            int var4 = var1.size();
            var1.put(var3, var4);
            var2.addAll(var3.getChildren());
            if (var3.getRedirect() != null) {
               var2.add(var3.getRedirect());
            }
         }
      }

      return var1;
   }

   public l6() {
   }

   private static ArgumentBuilder readArgumentBuilder(6д var0, byte var1) {
      int var2 = var1 & 3;
      if (var2 == 2) {
         String var3 = var0.readString(32767);
         ArgumentType var4 = Б.deserialize(var0);
         if (var4 == null) {
            return null;
         } else {
            RequiredArgumentBuilder var5 = RequiredArgumentBuilder.argument(var3, var4);
            if ((var1 & 16) != 0) {
               var5.suggests(ЭБ.get(var0.readResourceLocation()));
            }

            return var5;
         }
      } else {
         return var2 == 1 ? LiteralArgumentBuilder.literal(var0.readString(32767)) : null;
      }
   }
}
