package sg;

import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Х1 implements ют$西 {
   int[][] field_196996_c;
   EnumSet field_196995_b = EnumSet.noneOf(ЬЦ.class);
   Logger LOGGER;
   Х1 EMPTY;
   static ЬЦ[] field_208832_b;
   Map field_196997_d;
   static Set FIXERS;

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();
      ЛЛ var2 = new ЛЛ();

      for (int var3 = 0; var3 < this.field_196996_c.length; var3++) {
         String var4 = String.valueOf(var3);
         if (this.field_196996_c[var3] != null && this.field_196996_c[var3].length != 0) {
            var2.putIntArray(var4, this.field_196996_c[var3]);
         }
      }

      if (!var2.isEmpty()) {
         var1.put("Indices", var2);
      }

      int var6 = 0;

      for (ЬЦ var5 : this.field_196995_b) {
         var6 |= 1 << var5.ordinal();
      }

      var1.putByte("Sides", (byte)var6);
      return var1;
   }

   private static void func_196991_a(Пх var0, ЬЦ var1) {
      Вг var2 = var0.getWorld();
      if (var0.getUpgradeData().field_196995_b.remove(var1)) {
         Set var3 = var1.getDirections();
         boolean var4 = false;
         byte var5 = 15;
         boolean var6 = var3.contains(弟l.EAST);
         boolean var7 = var3.contains(弟l.WEST);
         boolean var8 = var3.contains(弟l.SOUTH);
         boolean var9 = var3.contains(弟l.NORTH);
         boolean var10 = var3.size() == 1;
         ъС var11 = var0.getPos();
         int var12 = var11.getXStart() + (!var10 || !var9 && !var8 ? (var7 ? 0 : 15) : 1);
         int var13 = var11.getXStart() + (!var10 || !var9 && !var8 ? (var7 ? 0 : 15) : 14);
         int var14 = var11.getZStart() + (!var10 || !var6 && !var7 ? (var9 ? 0 : 15) : 1);
         int var15 = var11.getZStart() + (!var10 || !var6 && !var7 ? (var9 ? 0 : 15) : 14);
         弟l[] var16 = 弟l.values();
         цМ$Л var17 = new цМ$Л();

         for (цМ var19 : цМ.getAllInBoxMutable(var12, 0, var14, var13, var2.getHeight() - 1, var15)) {
            йщ var20 = var2.getBlockState(var19);
            йщ var21 = var20;

            for (弟l var25 : var16) {
               var17.setAndMove(var19, var25);
               var21 = func_196987_a(var21, var25, var2, var19, var17);
            }

            Лм.replaceBlock(var20, var21, var2, var19, 18);
         }
      }
   }

   public static void Ф8() {
      LOGGER = LogManager.getLogger();
      EMPTY = new Х1();
      field_208832_b = ЬЦ.values();
      field_196997_d = new IdentityHashMap();
      FIXERS = Sets.newHashSet();
   }

   public boolean isEmpty() {
      for (int[] var4 : this.field_196996_c) {
         if (var4 != null) {
            return false;
         }
      }

      return this.field_196995_b.isEmpty();
   }

   private void func_196989_a(Пх var1) {
      цМ$Л var2 = new цМ$Л();
      цМ$Л var3 = new цМ$Л();
      ъС var4 = var1.getPos();
      Вг var5 = var1.getWorld();

      for (int var6 = 0; var6 < 16; var6++) {
         кН var7 = var1.getSections()[var6];
         int[] var8 = this.field_196996_c[var6];
         this.field_196996_c[var6] = null;
         if (var7 != null && var8 != null && var8.length > 0) {
            弟l[] var9 = 弟l.values();
            5衣 var10 = var7.getData();

            for (int var14 : var8) {
               int var15 = var14 & 15;
               int var16 = var14 >> 8 & 15;
               int var17 = var14 >> 4 & 15;
               var2.setPos(var4.getXStart() + var15, (var6 << 4) + var16, var4.getZStart() + var17);
               йщ var18 = (йщ)var10.get(var14);
               йщ var19 = var18;

               for (弟l var23 : var9) {
                  var3.setAndMove(var2, var23);
                  if (var2.getX() >> 4 == var4.x && var2.getZ() >> 4 == var4.z) {
                     var19 = func_196987_a(var19, var23, var5, var2, var3);
                  }
               }

               Лм.replaceBlock(var18, var19, var5, var2, 18);
            }
         }
      }

      for (int var24 = 0; var24 < this.field_196996_c.length; var24++) {
         if (this.field_196996_c[var24] != null) {
            LOGGER.warn("Discarding update data for section {} for chunk ({} {})", var24, var4.x, var4.z);
         }

         this.field_196996_c[var24] = null;
      }
   }

   public Х1(ЛЛ var1) {
      this();
      if (var1.contains("Indices", 10)) {
         ЛЛ var2 = var1.getCompound("Indices");

         for (int var3 = 0; var3 < this.field_196996_c.length; var3++) {
            String var4 = String.valueOf(var3);
            if (var2.contains(var4, 11)) {
               this.field_196996_c[var3] = var2.getIntArray(var4);
            }
         }
      }

      int var7 = var1.getInt("Sides");

      for (ЬЦ var6 : ЬЦ.values()) {
         if ((var7 & 1 << var6.ordinal()) != 0) {
            this.field_196995_b.add(var6);
         }
      }
   }

   private static йщ func_196987_a(йщ var0, 弟l var1, 西Б var2, цМ var3, цМ var4) {
      return ((Х1$西)field_196997_d.getOrDefault(var0.getBlock(), sg.Х1.И.DEFAULT)).func_196982_a(var0, var1, var2.getBlockState(var4), var2, var3, var4);
   }

   private Х1() {
      this.field_196996_c = new int[16][];
   }

   public void postProcessChunk(Пх var1) {
      this.func_196989_a(var1);

      for (ЬЦ var5 : field_208832_b) {
         func_196991_a(var1, var5);
      }

      Вг var6 = var1.getWorld();
      FIXERS.forEach(var1x -> var1x.func_208826_a(var6));
   }
}
