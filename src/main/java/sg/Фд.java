package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Фд extends ыц implements 1р {
   static Logger field_237000_d_;
   уО jigsawPiece;
   ЗД templateManager;
   цМ pos;
   Х9 rotation;
   List junctions = Lists.newArrayList();
   int groundLevelDelta;
   сЮ boundingBox;

   public static void ьи() {
      field_237000_d_ = LogManager.getLogger();
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      return this.func_237001_a_(var1, var2, var3, var4, var5, var7, false);
   }

   public boolean func_237001_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, цМ var6, boolean var7) {
      return this.jigsawPiece.func_230378_a_(this.templateManager, var1, var2, var3, this.pos, var6, this.rotation, var5, var4, var7);
   }

   public цМ getPos() {
      return this.pos;
   }

   public Фд(ЗД var1, ЛЛ var2) {
      super(1р.field_242786_ad, var2);
      this.templateManager = var1;
      this.pos = new цМ(var2.getInt("PosX"), var2.getInt("PosY"), var2.getInt("PosZ"));
      this.groundLevelDelta = var2.getInt("ground_level_delta");
      this.jigsawPiece = уО.field_236847_e_.parse(аб.INSTANCE, var2.getCompound("pool_element")).resultOrPartial(field_237000_d_::error).orElse(РЧ.INSTANCE);
      this.rotation = Х9.valueOf(var2.getString("rotation"));
      this.boundingBox = this.jigsawPiece.getBoundingBox(var1, this.pos, this.rotation);
      Мк var3 = var2.getList("junctions", 10);
      this.junctions.clear();
      var3.forEach(var1x -> this.junctions.add(Рх.func_236819_a_(new Dynamic(аб.INSTANCE, var1x))));
   }

   @Override
   public String toString() {
      return String.format("<%s | %s | %s | %s>", this.getClass().getSimpleName(), this.pos, this.rotation, this.jigsawPiece);
   }

   public void addJunction(Рх var1) {
      this.junctions.add(var1);
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      var1.putInt("PosX", this.pos.getX());
      var1.putInt("PosY", this.pos.getY());
      var1.putInt("PosZ", this.pos.getZ());
      var1.putInt("ground_level_delta", this.groundLevelDelta);
      уО.field_236847_e_.encodeStart(аб.INSTANCE, this.jigsawPiece).resultOrPartial(field_237000_d_::error).ifPresent(var1x -> var1.put("pool_element", var1x));
      var1.putString("rotation", this.rotation.name());
      Мк var2 = new Мк();

      for (Рх var4 : this.junctions) {
         var2.add((衣弟)var4.func_236820_a_(аб.INSTANCE).getValue());
      }

      var1.put("junctions", var2);
   }

   @Override
   public Х9 getRotation() {
      return this.rotation;
   }

   public уО getJigsawPiece() {
      return this.jigsawPiece;
   }

   public int getGroundLevelDelta() {
      return this.groundLevelDelta;
   }

   @Override
   public void offset(int var1, int var2, int var3) {
      super.offset(var1, var2, var3);
      this.pos = this.pos.add(var1, var2, var3);
   }

   public Фд(ЗД var1, уО var2, цМ var3, int var4, Х9 var5, сЮ var6) {
      super(1р.field_242786_ad, 0);
      this.templateManager = var1;
      this.jigsawPiece = var2;
      this.pos = var3;
      this.groundLevelDelta = var4;
      this.rotation = var5;
      this.boundingBox = var6;
   }

   public List getJunctions() {
      return this.junctions;
   }
}
