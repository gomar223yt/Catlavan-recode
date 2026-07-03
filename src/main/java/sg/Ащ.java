package sg;

public interface Ащ {
   default boolean hasCustomName() {
      return this.getCustomName() != null;
   }

   default щЖ getDisplayName() {
      return this.getName();
   }

   default щЖ getCustomName() {
      return null;
   }

   щЖ getName();
}
