package sg;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import sg._Я.ж;
import sg._Я.西;

public class ЖЕ implements Вя {
   Gson GSON;
   _Я response;

   public static void шщ() {
      GSON = new GsonBuilder()
         .registerTypeAdapter(_Я$И.class, new sg._Я.ф())
         .registerTypeAdapter(_Я$Л.class, new ж())
         .registerTypeAdapter(_Я.class, new 西())
         .registerTypeHierarchyAdapter(щЖ.class, new щЖ$西())
         .registerTypeHierarchyAdapter(衣8.class, new 衣8$西())
         .registerTypeAdapterFactory(new 衣Ф())
         .create();
   }

   public ЖЕ() {
   }

   public void processPacket(Ла var1) {
      var1.handleServerInfo(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(GSON.toJson(this.response));
   }

   public ЖЕ(_Я var1) {
      this.response = var1;
   }

   public _Я getResponse() {
      return this.response;
   }

   @Override
   public void readPacketData(6д var1) {
      this.response = (_Я)必Ь.fromJson(GSON, var1.readString(32767), _Я.class);
   }
}
