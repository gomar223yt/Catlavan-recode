package sg;

import com.google.common.collect.Lists;
import java.util.List;

public class чН {
   еъ tag;
   ф9 item;
   еу count;
   еу durability;
   List enchantments = Lists.newArrayList();
   List bookEnchantments = Lists.newArrayList();
   хи potion;
   дО nbt;

   public Ют build() {
      return new Ют(
         this.tag,
         this.item,
         this.count,
         this.durability,
         this.enchantments.toArray(ЪК.enchantments),
         this.bookEnchantments.toArray(ЪК.enchantments),
         this.potion,
         this.nbt
      );
   }

   public чН item(Ж弟 var1) {
      this.item = var1.asItem();
      return this;
   }

   public чН nbt(ЛЛ var1) {
      this.nbt = new дО(var1);
      return this;
   }

   private чН() {
      this.count = еу.UNBOUNDED;
      this.durability = еу.UNBOUNDED;
      this.nbt = дО.ANY;
   }

   public чН enchantment(ЪК var1) {
      this.enchantments.add(var1);
      return this;
   }

   public чН tag(еъ var1) {
      this.tag = var1;
      return this;
   }

   public static чН create() {
      return new чН();
   }
}
