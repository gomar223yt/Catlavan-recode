package sg;

import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Locale;
import java.util.function.Function;

public class фе implements Хэ {
   ев tileEntity;
   цМ pos;
   SimpleCommandExceptionType DATA_BLOCK_INVALID_EXCEPTION;
   Function DATA_PROVIDER;

   @Override
   public ЛЛ getData() {
      return this.tileEntity.write(new ЛЛ());
   }

   @Override
   public void mergeData(ЛЛ var1) {
      var1.putInt("x", this.pos.getX());
      var1.putInt("y", this.pos.getY());
      var1.putInt("z", this.pos.getZ());
      йщ var2 = this.tileEntity.getWorld().getBlockState(this.pos);
      this.tileEntity.read(var2, var1);
      this.tileEntity.markDirty();
      this.tileEntity.getWorld().notifyBlockUpdate(this.pos, var2, var2, 3);
   }

   @Override
   public щЖ getQueryMessage(衣弟 var1) {
      return new йа("commands.data.block.query", this.pos.getX(), this.pos.getY(), this.pos.getZ(), var1.toFormattedComponent());
   }

   @Override
   public щЖ getModifiedMessage() {
      return new йа("commands.data.block.modified", this.pos.getX(), this.pos.getY(), this.pos.getZ());
   }

   @Override
   public щЖ getGetMessage(й2 var1, double var2, int var4) {
      return new йа("commands.data.block.get", var1, this.pos.getX(), this.pos.getY(), this.pos.getZ(), String.format(Locale.ROOT, "%.2f", var2), var4);
   }

   public фе(ев var1, цМ var2) {
      this.tileEntity = var1;
      this.pos = var2;
   }

   public static void _к/* $VF was: 6к*/() {
      DATA_BLOCK_INVALID_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.data.block.invalid"));
      DATA_PROVIDER = var0 -> new фИ(var0);
   }
}
