package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Dynamic;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.SequencedCollection;
import java.util.UUID;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class ЦР implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   Logger LOGGER;

   public static йь func_240626_a_(UUID var0) {
      return new йь(хф.encodeUUID(var0));
   }

   public static ЛЛ update(DataFixer var0, пС var1, ЛЛ var2, int var3) {
      return update(var0, var1, var2, var3, Тщ.getVersion().getWorldVersion());
   }

   public static ЛЛ writeBlockState(йщ var0) {
      ЛЛ var1 = new ЛЛ();
      var1.putString("Name", 2У.BLOCK.getKey(var0.getBlock()).toString());
      ImmutableMap var2 = var0.getValues();
      if (!var2.isEmpty()) {
         ЛЛ var3 = new ЛЛ();
         UnmodifiableIterator var4 = var2.entrySet().iterator();

         while (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            ЩФ var6 = (ЩФ)var5.getKey();
            var3.putString(var6.getName(), getName(var6, (Comparable)var5.getValue()));
         }

         var1.put("Properties", var3);
      }

      return var1;
   }

   public static GameProfile readGameProfile(ЛЛ var0) {
      String var1 = null;
      UUID var2 = null;
      if (var0.contains("Name", 8)) {
         var1 = var0.getString("Name");
      }

      if (var0.hasUniqueId("Id")) {
         var2 = var0.getUniqueId("Id");
      }

      GameProfile var3 = new GameProfile(var2, var1);
      if (var0.contains("Properties", 10)) {
         ЛЛ var4 = var0.getCompound("Properties");

         for (String var6 : var4.keySet()) {
            Мк var7 = var4.getList(var6, 10);

            for (int var8 = 0; var8 < var7.size(); var8++) {
               ЛЛ var9 = var7.getCompound(var8);
               String var10 = var9.getString("Value");
               if (var9.contains("Signature", 8)) {
                  var3.getProperties().put(var6, new Property(var6, var10, var9.getString("Signature")));
               } else {
                  var3.getProperties().put(var6, new Property(var6, var10));
               }
            }
         }
      }

      return var3;
   }

   private static 必Э setValueHelper(必Э var0, ЩФ var1, String var2, ЛЛ var3, ЛЛ var4) {
      Optional var5 = var1.parseValue(var3.getString(var2));
      if (var5.isPresent()) {
         return (必Э)var0.with(var1, (Comparable)var5.get());
      } else {
         LOGGER.warn("Unable to read property: {} with value: {} for blockstate: {}", var2, var3.getString(var2), var4.toString());
         return var0;
      }
   }

   public static цМ readBlockPos(ЛЛ var0) {
      return new цМ(var0.getInt("X"), var0.getInt("Y"), var0.getInt("Z"));
   }

   public static ЛЛ update(DataFixer var0, пС var1, ЛЛ var2, int var3, int var4) {
      return (ЛЛ)var0.update(var1.getTypeReference(), new Dynamic(аб.INSTANCE, var2), var3, var4).getValue();
   }

   public static ЛЛ writeGameProfile(ЛЛ var0, GameProfile var1) {
      if (!ЕУ.isNullOrEmpty(var1.getName())) {
         var0.putString("Name", var1.getName());
      }

      if (var1.getId() != null) {
         var0.putUniqueId("Id", var1.getId());
      }

      if (!var1.getProperties().isEmpty()) {
         ЛЛ var2 = new ЛЛ();

         for (String var4 : var1.getProperties().keySet()) {
            Мк var5 = new Мк();

            for (Property var7 : var1.getProperties().get(var4)) {
               ЛЛ var8 = new ЛЛ();
               var8.putString("Value", var7.getValue());
               if (var7.hasSignature()) {
                  var8.putString("Signature", var7.getSignature());
               }

               var5.add(var8);
            }

            var2.put(var4, var5);
         }

         var0.put("Properties", var2);
      }

      return var0;
   }

   public static void _0() {
      LOGGER = LogManager.getLogger();
   }

   public static UUID readUniqueId(衣弟 var0) {
      if (var0.getType() != йь.TYPE) {
         throw new IllegalArgumentException("Expected UUID-Tag to be of type " + йь.TYPE.getName() + ", but found " + var0.getType().getName() + ".");
      } else {
         int[] var1 = ((йь)var0).getIntArray();
         if (var1.length != 4) {
            throw new IllegalArgumentException("Expected UUID-Array to be of length 4, but found " + var1.length + ".");
         } else {
            return хф.decodeUUID(var1);
         }
      }
   }

   private static String getName(ЩФ var0, Comparable var1) {
      return var0.getName(var1);
   }

   public static ЛЛ writeBlockPos(цМ var0) {
      ЛЛ var1 = new ЛЛ();
      var1.putInt("X", var0.getX());
      var1.putInt("Y", var0.getY());
      var1.putInt("Z", var0.getZ());
      return var1;
   }

   public static йщ readBlockState(ЛЛ var0) {
      if (!var0.contains("Name", 8)) {
         return Рщ.AIR.getDefaultState();
      } else {
         Лм var1 = (Лм)2У.BLOCK.getOrDefault(new до(var0.getString("Name")));
         йщ var2 = var1.getDefaultState();
         if (var0.contains("Properties", 10)) {
            ЛЛ var3 = var0.getCompound("Properties");
            4ч var4 = var1.getStateContainer();

            for (String var6 : var3.keySet()) {
               ЩФ var7 = var4.getProperty(var6);
               if (var7 != null) {
                  var2 = (йщ)setValueHelper(var2, var7, var6, var3, var0);
               }
            }
         }

         return var2;
      }
   }

   public static boolean areNBTEquals(衣弟 var0, 衣弟 var1, boolean var2) {
      if (var0 == var1) {
         return true;
      } else if (var0 == null) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!var0.getClass().equals(var1.getClass())) {
         return false;
      } else if (var0 instanceof ЛЛ) {
         ЛЛ var9 = (ЛЛ)var0;
         ЛЛ var10 = (ЛЛ)var1;

         for (String var12 : var9.keySet()) {
            衣弟 var13 = var9.get(var12);
            if (!areNBTEquals(var13, var10.get(var12), var2)) {
               return false;
            }
         }

         return true;
      } else if (var0 instanceof Мк && var2) {
         Мк var3 = (Мк)var0;
         Мк var4 = (Мк)var1;
         if (var3.isEmpty()) {
            return var4.isEmpty();
         } else {
            for (int var5 = 0; var5 < var3.size(); var5++) {
               衣弟 var6 = var3.get(var5);
               boolean var7 = false;

               for (int var8 = 0; var8 < var4.size(); var8++) {
                  if (areNBTEquals(var6, var4.get(var8), var2)) {
                     var7 = true;
                     break;
                  }
               }

               if (!var7) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var0.equals(var1);
      }
   }
}
