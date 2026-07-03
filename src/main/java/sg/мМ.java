package sg;

import com.google.gson.JsonDeserializer;

public interface мМ extends JsonDeserializer {
   default boolean isUvLock() {
      return false;
   }

   default АЫ getRotation() {
      return АЫ.identity();
   }
}
