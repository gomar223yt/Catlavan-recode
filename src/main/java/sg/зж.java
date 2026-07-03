package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.codecs.BaseMapCodec;
import java.util.stream.Collectors;

public class зж implements Encoder, Decoder, BaseMapCodec, Codec {
   static ца manager;

   public static void йлщ() {
      manager = ца.getTagCollectionSupplier(
         Яе.getTagCollectionFromMap(Еи.getAllTags().stream().collect(Collectors.toMap(еъ$ы::getName, var0 -> (еъ)var0))),
         Яе.getTagCollectionFromMap(П_.getAllTags().stream().collect(Collectors.toMap(еъ$ы::getName, var0 -> (еъ)var0))),
         Яе.getTagCollectionFromMap(оI.getAllTags().stream().collect(Collectors.toMap(еъ$ы::getName, var0 -> (еъ)var0))),
         Яе.getTagCollectionFromMap(7ч.getAllTags().stream().collect(Collectors.toMap(еъ$ы::getName, var0 -> (еъ)var0)))
      );
   }

   public static void setManager(ца var0) {
      manager = var0;
   }

   public static ца getManager() {
      return manager;
   }
}
