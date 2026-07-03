package sg;

import it.unimi.dsi.fastutil.shorts.ShortIterator;
import it.unimi.dsi.fastutil.shorts.ShortSet;
import java.util.function.BiConsumer;

public class АГ implements Вя {
   short[] field_244306_b;
   йщ[] field_244307_c;
   Гд field_244305_a;
   boolean field_244308_d;

   private void func_244309_a(int var1) {
      this.field_244306_b = new short[var1];
      this.field_244307_c = new йщ[var1];
   }

   public void processPacket(8_ var1) {
      var1.handleMultiBlockChange(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.field_244305_a.asLong());
      var1.writeBoolean(this.field_244308_d);
      var1.writeVarInt(this.field_244306_b.length);

      for (int var2 = 0; var2 < this.field_244306_b.length; var2++) {
         var1.writeVarLong((long)(Лм.getStateId(this.field_244307_c[var2]) << 12 | this.field_244306_b[var2]));
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_244305_a = Гд.from(var1.readLong());
      this.field_244308_d = var1.readBoolean();
      int var2 = var1.readVarInt();
      this.func_244309_a(var2);

      for (int var3 = 0; var3 < this.field_244306_b.length; var3++) {
         long var4 = var1.readVarLong();
         this.field_244306_b[var3] = (short)((int)(var4 & 4095L));
         this.field_244307_c[var3] = (йщ)Лм.BLOCK_STATE_IDS.getByValue((int)(var4 >>> 12));
      }
   }

   public АГ() {
   }

   public void func_244310_a(BiConsumer var1) {
      цМ$Л var2 = new цМ$Л();

      for (int var3 = 0; var3 < this.field_244306_b.length; var3++) {
         short var4 = this.field_244306_b[var3];
         var2.setPos(this.field_244305_a.func_243644_d(var4), this.field_244305_a.func_243645_e(var4), this.field_244305_a.func_243646_f(var4));
         var1.accept(var2, this.field_244307_c[var3]);
      }
   }

   public АГ(Гд var1, ShortSet var2, кН var3, boolean var4) {
      this.field_244305_a = var1;
      this.field_244308_d = var4;
      this.func_244309_a(var2.size());
      int var5 = 0;

      for (ShortIterator var6 = var2.iterator(); var6.hasNext(); var5++) {
         short var7 = (Short)var6.next();
         this.field_244306_b[var5] = var7;
         this.field_244307_c[var5] = var3.getBlockState(Гд.func_243641_a(var7), Гд.func_243642_b(var7), Гд.func_243643_c(var7));
      }
   }

   public boolean func_244311_b() {
      return this.field_244308_d;
   }
}
