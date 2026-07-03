package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Map;

public enum Дш implements Constable, Comparable {
   Дш[] $VALUES;
   int id;
   Map field_229711_h_;
   Дш[] STATES_BY_ID;
   static Map STATES_BY_CLASS;
   Дш HANDSHAKING;
   Дш PLAY;
   Дш STATUS;
   Дш LOGIN;

   private static IЩ func_229714_b_() {
      return new IЩ();
   }

   private Дш(int var3, IЩ var4) {
      this.id = var3;
      this.field_229711_h_ = var4.field_229722_a_;
   }

   public Integer getPacketId(щ_ var1, Вя var2) {
      return ((ЧЫ)this.field_229711_h_.get(var1)).func_229720_a_(var2.getClass());
   }

   public Вя getPacket(щ_ var1, int var2) {
      return ((ЧЫ)this.field_229711_h_.get(var1)).func_229718_a_(var2);
   }

   public int getId() {
      return this.id;
   }

   public static Дш getById(int var0) {
      return var0 >= -1 && var0 <= 2 ? STATES_BY_ID[var0 - -1] : null;
   }

   public static Дш getFromPacket(Вя var0) {
      return (Дш)STATES_BY_CLASS.get(var0.getClass());
   }

   public static void 弟й() {
      HANDSHAKING = new Дш(-1, func_229714_b_().func_229724_a_(щ_.SERVERBOUND, new ЧЫ().func_229721_a_(Я0.class, Я0::new)));
      PLAY = new Дш(
         0,
         func_229714_b_()
            .func_229724_a_(
               щ_.CLIENTBOUND,
               new ЧЫ()
                  .func_229721_a_(хЩ.class, хЩ::new)
                  .func_229721_a_(тз.class, тз::new)
                  .func_229721_a_(ЮР.class, ЮР::new)
                  .func_229721_a_(Жа.class, Жа::new)
                  .func_229721_a_(Зф.class, Зф::new)
                  .func_229721_a_(Нк.class, Нк::new)
                  .func_229721_a_(Я_.class, Я_::new)
                  .func_229721_a_(必У.class, 必У::new)
                  .func_229721_a_(Ч0.class, Ч0::new)
                  .func_229721_a_(Щх.class, Щх::new)
                  .func_229721_a_(ТМ.class, ТМ::new)
                  .func_229721_a_(еГ.class, еГ::new)
                  .func_229721_a_(Рж.class, Рж::new)
                  .func_229721_a_(рЙ.class, рЙ::new)
                  .func_229721_a_(诶O.class, 诶O::new)
                  .func_229721_a_(Ю衣.class, Ю衣::new)
                  .func_229721_a_(l6.class, l6::new)
                  .func_229721_a_(тт.class, тт::new)
                  .func_229721_a_(о6.class, о6::new)
                  .func_229721_a_(5П.class, 5П::new)
                  .func_229721_a_(Аъ.class, Аъ::new)
                  .func_229721_a_(Тп.class, Тп::new)
                  .func_229721_a_(ЬЯ.class, ЬЯ::new)
                  .func_229721_a_(Ат.class, Ат::new)
                  .func_229721_a_(г_.class, г_::new)
                  .func_229721_a_(59.class, 59::new)
                  .func_229721_a_(Ь4.class, Ь4::new)
                  .func_229721_a_(пэ.class, пэ::new)
                  .func_229721_a_(Iп.class, Iп::new)
                  .func_229721_a_(уБ.class, уБ::new)
                  .func_229721_a_(Ць.class, Ць::new)
                  .func_229721_a_(3ф.class, 3ф::new)
                  .func_229721_a_(рO.class, рO::new)
                  .func_229721_a_(ЮO.class, ЮO::new)
                  .func_229721_a_(ИН.class, ИН::new)
                  .func_229721_a_(ДЩ.class, ДЩ::new)
                  .func_229721_a_(аЮ.class, аЮ::new)
                  .func_229721_a_(Юл.class, Юл::new)
                  .func_229721_a_(ЫЪ.class, ЫЪ::new)
                  .func_229721_a_(фэ.class, фэ::new)
                  .func_229721_a_(НО.class, НО::new)
                  .func_229721_a_(СЩ.class, СЩ::new)
                  .func_229721_a_(МК.class, МК::new)
                  .func_229721_a_(Ьъ.class, Ьъ::new)
                  .func_229721_a_(ЕП.class, ЕП::new)
                  .func_229721_a_(ПВ.class, ПВ::new)
                  .func_229721_a_(ЧБ.class, ЧБ::new)
                  .func_229721_a_(ъО.class, ъО::new)
                  .func_229721_a_(Г7.class, Г7::new)
                  .func_229721_a_(пе.class, пе::new)
                  .func_229721_a_(у西.class, у西::new)
                  .func_229721_a_(ни.class, ни::new)
                  .func_229721_a_(ЛУ.class, ЛУ::new)
                  .func_229721_a_(ДЕ.class, ДЕ::new)
                  .func_229721_a_(А2.class, А2::new)
                  .func_229721_a_(ц9.class, ц9::new)
                  .func_229721_a_(тЪ.class, тЪ::new)
                  .func_229721_a_(зР.class, зР::new)
                  .func_229721_a_(Юч.class, Юч::new)
                  .func_229721_a_(АГ.class, АГ::new)
                  .func_229721_a_(lэ.class, lэ::new)
                  .func_229721_a_(ИД.class, ИД::new)
                  .func_229721_a_(IШ.class, IШ::new)
                  .func_229721_a_(Шж.class, Шж::new)
                  .func_229721_a_(8Е.class, 8Е::new)
                  .func_229721_a_(ъы.class, ъы::new)
                  .func_229721_a_(ЫТ.class, ЫТ::new)
                  .func_229721_a_(Ио.class, Ио::new)
                  .func_229721_a_(ЯХ.class, ЯХ::new)
                  .func_229721_a_(Iь.class, Iь::new)
                  .func_229721_a_(44.class, 44::new)
                  .func_229721_a_(Ще.class, Ще::new)
                  .func_229721_a_(х2.class, х2::new)
                  .func_229721_a_(ЫЗ.class, ЫЗ::new)
                  .func_229721_a_(Нш.class, Нш::new)
                  .func_229721_a_(36.class, 36::new)
                  .func_229721_a_(诶И.class, 诶И::new)
                  .func_229721_a_(ьЙ.class, ьЙ::new)
                  .func_229721_a_(нП.class, нП::new)
                  .func_229721_a_(ГO.class, ГO::new)
                  .func_229721_a_(аР.class, аР::new)
                  .func_229721_a_(ЕБ.class, ЕБ::new)
                  .func_229721_a_(衣и.class, 衣и::new)
                  .func_229721_a_(Ро.class, Ро::new)
                  .func_229721_a_(ФР.class, ФР::new)
                  .func_229721_a_(5Й.class, 5Й::new)
                  .func_229721_a_(о3.class, о3::new)
                  .func_229721_a_(8х.class, 8х::new)
                  .func_229721_a_(Iд.class, Iд::new)
                  .func_229721_a_(Ва.class, Ва::new)
                  .func_229721_a_(Уч.class, Уч::new)
                  .func_229721_a_(лl.class, лl::new)
            )
            .func_229724_a_(
               щ_.SERVERBOUND,
               new ЧЫ()
                  .func_229721_a_(Ку.class, Ку::new)
                  .func_229721_a_(дн.class, дн::new)
                  .func_229721_a_(р8.class, р8::new)
                  .func_229721_a_(щз.class, щз::new)
                  .func_229721_a_(кС.class, кС::new)
                  .func_229721_a_(с6.class, с6::new)
                  .func_229721_a_(西в.class, 西в::new)
                  .func_229721_a_(пб.class, пб::new)
                  .func_229721_a_(иД.class, иД::new)
                  .func_229721_a_(Ьц.class, Ьц::new)
                  .func_229721_a_(Ас.class, Ас::new)
                  .func_229721_a_(Ч3.class, Ч3::new)
                  .func_229721_a_(к7.class, к7::new)
                  .func_229721_a_(о西.class, о西::new)
                  .func_229721_a_(1с.class, 1с::new)
                  .func_229721_a_(чl.class, чl::new)
                  .func_229721_a_(68.class, 68::new)
                  .func_229721_a_(Н_.class, Н_::new)
                  .func_229721_a_(衣Ц.class, 衣Ц::new)
                  .func_229721_a_(9l.class, 9l::new)
                  .func_229721_a_(мъ.class, мъ::new)
                  .func_229721_a_(дР.class, дР::new)
                  .func_229721_a_(К8.class, К8::new)
                  .func_229721_a_(кЫ.class, кЫ::new)
                  .func_229721_a_(ъТ.class, ъТ::new)
                  .func_229721_a_(эР.class, эР::new)
                  .func_229721_a_(уф.class, уф::new)
                  .func_229721_a_(а4.class, а4::new)
                  .func_229721_a_(Иь.class, Иь::new)
                  .func_229721_a_(Сх.class, Сх::new)
                  .func_229721_a_(2Д.class, 2Д::new)
                  .func_229721_a_(ФЬ.class, ФЬ::new)
                  .func_229721_a_(9Е.class, 9Е::new)
                  .func_229721_a_(яТ.class, яТ::new)
                  .func_229721_a_(7э.class, 7э::new)
                  .func_229721_a_(8必.class, 8必::new)
                  .func_229721_a_(Ьс.class, Ьс::new)
                  .func_229721_a_(чЛ.class, чЛ::new)
                  .func_229721_a_(уИ.class, уИ::new)
                  .func_229721_a_(Оъ.class, Оъ::new)
                  .func_229721_a_(ФФ.class, ФФ::new)
                  .func_229721_a_(ТЩ.class, ТЩ::new)
                  .func_229721_a_(2О.class, 2О::new)
                  .func_229721_a_(нЯ.class, нЯ::new)
                  .func_229721_a_(ЭГ.class, ЭГ::new)
                  .func_229721_a_(АУ.class, АУ::new)
                  .func_229721_a_(5Ъ.class, 5Ъ::new)
                  .func_229721_a_(ъй.class, ъй::new)
            )
      );
      STATUS = new Дш(
         1,
         func_229714_b_()
            .func_229724_a_(щ_.SERVERBOUND, new ЧЫ().func_229721_a_(Йи.class, Йи::new).func_229721_a_(ух.class, ух::new))
            .func_229724_a_(щ_.CLIENTBOUND, new ЧЫ().func_229721_a_(ЖЕ.class, ЖЕ::new).func_229721_a_(2с.class, 2с::new))
      );
      LOGIN = new Дш(
         2,
         func_229714_b_()
            .func_229724_a_(
               щ_.CLIENTBOUND,
               new ЧЫ()
                  .func_229721_a_(4Г.class, 4Г::new)
                  .func_229721_a_(ЗЭ.class, ЗЭ::new)
                  .func_229721_a_(Iф.class, Iф::new)
                  .func_229721_a_(Ыщ.class, Ыщ::new)
                  .func_229721_a_(1Й.class, 1Й::new)
            )
            .func_229724_a_(щ_.SERVERBOUND, new ЧЫ().func_229721_a_(ма.class, ма::new).func_229721_a_(СВ.class, СВ::new).func_229721_a_(lБ.class, lБ::new))
      );
      $VALUES = $values();
      STATES_BY_ID = new Дш[4];
      STATES_BY_CLASS = Maps.newHashMap();

      for (Дш var3 : values()) {
         int var4 = var3.getId();
         if (var4 < -1 || var4 > 2) {
            throw new Error("Invalid protocol ID " + Integer.toString(var4));
         }

         STATES_BY_ID[var4 - -1] = var3;
         var3.field_229711_h_
            .forEach(
               (var1, var2) -> var2.func_229717_a_()
                     .forEach(
                        var1x -> {
                           if (STATES_BY_CLASS.containsKey(var1x) && STATES_BY_CLASS.get(var1x) != var3) {
                              throw new IllegalStateException(
                                 "Packet " + var1x + " is already assigned to protocol " + STATES_BY_CLASS.get(var1x) + " - can't reassign to " + var3
                              );
                           } else {
                              STATES_BY_CLASS.put(var1x, var3);
                           }
                        }
                     )
            );
      }
   }
}
