package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import java.lang.constant.Constable;

public class Чз implements Constable, Comparable {
   float x;
   щЖ title;
   щЖ description;
   мЕ icon;
   до background;
   юк frame;
   boolean showToast;
   boolean announceToChat;
   boolean hidden;
   float y;

   public float getX() {
      return this.x;
   }

   public Чз(мЕ var1, щЖ var2, щЖ var3, до var4, юк var5, boolean var6, boolean var7, boolean var8) {
      this.title = var2;
      this.description = var3;
      this.icon = var1;
      this.background = var4;
      this.frame = var5;
      this.showToast = var6;
      this.announceToChat = var7;
      this.hidden = var8;
   }

   public мЕ getIcon() {
      return this.icon;
   }

   private JsonObject serializeIcon() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("item", 2У.ITEM.getKey(this.icon.getItem()).toString());
      if (this.icon.hasTag()) {
         var1.addProperty("nbt", this.icon.getTag().toString());
      }

      return var1;
   }

   public JsonElement serialize() {
      JsonObject var1 = new JsonObject();
      var1.add("icon", this.serializeIcon());
      var1.add("title", щЖ$西.toJsonTree(this.title));
      var1.add("description", щЖ$西.toJsonTree(this.description));
      var1.addProperty("frame", this.frame.getName());
      var1.addProperty("show_toast", this.showToast);
      var1.addProperty("announce_to_chat", this.announceToChat);
      var1.addProperty("hidden", this.hidden);
      if (this.background != null) {
         var1.addProperty("background", this.background.toString());
      }

      return var1;
   }

   public void setPosition(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public boolean shouldShowToast() {
      return this.showToast;
   }

   public float getY() {
      return this.y;
   }

   private static мЕ deserializeIcon(JsonObject var0) {
      if (!var0.has("item")) {
         throw new JsonSyntaxException("Unsupported icon type, currently only items are supported (add 'item' key)");
      } else {
         ф9 var1 = 必Ь.getItem(var0, "item");
         if (var0.has("data")) {
            throw new JsonParseException("Disallowed data tag found");
         } else {
            мЕ var2 = new мЕ(var1);
            if (var0.has("nbt")) {
               ЛЛ var3 = 1г.getTagFromJson(必Ь.getString(var0.get("nbt"), "nbt"));
               var2.setTag(var3);
            }

            return var2;
         }
      }
   }

   public юк getFrame() {
      return this.frame;
   }

   public щЖ getTitle() {
      return this.title;
   }

   public static Чз deserialize(JsonObject var0) {
      рЗ var1 = щЖ$西.getComponentFromJson(var0.get("title"));
      рЗ var2 = щЖ$西.getComponentFromJson(var0.get("description"));
      if (var1 != null && var2 != null) {
         мЕ var3 = deserializeIcon(必Ь.getJsonObject(var0, "icon"));
         до var4 = var0.has("background") ? new до(必Ь.getString(var0, "background")) : null;
         юк var5 = var0.has("frame") ? юк.byName(必Ь.getString(var0, "frame")) : юк.TASK;
         boolean var6 = 必Ь.getBoolean(var0, "show_toast", true);
         boolean var7 = 必Ь.getBoolean(var0, "announce_to_chat", true);
         boolean var8 = 必Ь.getBoolean(var0, "hidden", false);
         return new Чз(var3, var1, var2, var4, var5, var6, var7, var8);
      } else {
         throw new JsonSyntaxException("Both title and description must be set");
      }
   }

   public static Чз read(6д var0) {
      щЖ var1 = var0.readTextComponent();
      щЖ var2 = var0.readTextComponent();
      мЕ var3 = var0.readItemStack();
      юк var4 = (юк)var0.readEnumValue(юк.class);
      int var5 = var0.readInt();
      до var6 = (var5 & 1) != 0 ? var0.readResourceLocation() : null;
      boolean var7 = (var5 & 2) != 0;
      boolean var8 = (var5 & 4) != 0;
      Чз var9 = new Чз(var3, var1, var2, var6, var4, var7, false, var8);
      var9.setPosition(var0.readFloat(), var0.readFloat());
      return var9;
   }

   public void write(6д var1) {
      var1.writeTextComponent(this.title);
      var1.writeTextComponent(this.description);
      var1.writeItemStack(this.icon);
      var1.writeEnumValue(this.frame);
      byte var2 = 0;
      if (this.background != null) {
         var2 |= 1;
      }

      if (this.showToast) {
         var2 |= 2;
      }

      if (this.hidden) {
         var2 |= 4;
      }

      var1.writeInt(var2);
      if (this.background != null) {
         var1.writeResourceLocation(this.background);
      }

      var1.writeFloat(this.x);
      var1.writeFloat(this.y);
   }

   public щЖ getDescription() {
      return this.description;
   }

   public boolean shouldAnnounceToChat() {
      return this.announceToChat;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public до getBackground() {
      return this.background;
   }
}
