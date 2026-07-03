package sg;

import java.util.Objects;

public class 衣8 implements Comparable {
   static 衣8 EMPTY;
   Boolean bold;
   5Ж hoverEvent;
   Boolean obfuscated;
   г必 color;
   Boolean underlined;
   Boolean strikethrough;
   Ню clickEvent;
   String insertion;
   до fontId;
   Boolean italic;
   static до DEFAULT_FONT;

   public boolean isEmpty() {
      return this == EMPTY;
   }

   public boolean getBold() {
      return this.bold == Boolean.TRUE;
   }

   public 5Ж getHoverEvent() {
      return this.hoverEvent;
   }

   public boolean getObfuscated() {
      return this.obfuscated == Boolean.TRUE;
   }

   public 衣8 setFormatting(ж诶 var1) {
      return this.setColor(var1 != null ? г必.fromTextFormatting(var1) : null);
   }

   public 衣8 setItalic(Boolean var1) {
      return new 衣8(
         this.color, this.bold, var1, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.fontId
      );
   }

   public 衣8 setInsertion(String var1) {
      return new 衣8(
         this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, var1, this.fontId
      );
   }

   public static void _0/* $VF was: 60*/() {
      EMPTY = new 衣8((г必)null, (Boolean)null, (Boolean)null, (Boolean)null, (Boolean)null, (Boolean)null, (Ню)null, (5Ж)null, (String)null, (до)null);
      DEFAULT_FONT = new до("minecraft", "default");
   }

   public 衣8 setFontId(до var1) {
      return new 衣8(
         this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, var1
      );
   }

   public г必 getColor() {
      return this.color;
   }

   public boolean getUnderlined() {
      return this.underlined == Boolean.TRUE;
   }

   public до getFontId() {
      return this.fontId != null ? this.fontId : DEFAULT_FONT;
   }

   public 衣8 mergeStyle(衣8 var1) {
      if (this == EMPTY) {
         return var1;
      } else {
         return var1 == EMPTY
            ? this
            : new 衣8(
               this.color != null ? this.color : var1.color,
               this.bold != null ? this.bold : var1.bold,
               this.italic != null ? this.italic : var1.italic,
               this.underlined != null ? this.underlined : var1.underlined,
               this.strikethrough != null ? this.strikethrough : var1.strikethrough,
               this.obfuscated != null ? this.obfuscated : var1.obfuscated,
               this.clickEvent != null ? this.clickEvent : var1.clickEvent,
               this.hoverEvent != null ? this.hoverEvent : var1.hoverEvent,
               this.insertion != null ? this.insertion : var1.insertion,
               this.fontId != null ? this.fontId : var1.fontId
            );
      }
   }

   public Ню getClickEvent() {
      return this.clickEvent;
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion
      );
   }

   @Override
   public String toString() {
      return "Style{ color="
         + this.color
         + ", bold="
         + this.bold
         + ", italic="
         + this.italic
         + ", underlined="
         + this.underlined
         + ", strikethrough="
         + this.strikethrough
         + ", obfuscated="
         + this.obfuscated
         + ", clickEvent="
         + this.getClickEvent()
         + ", hoverEvent="
         + this.getHoverEvent()
         + ", insertion="
         + this.getInsertion()
         + ", font="
         + this.getFontId()
         + "}";
   }

   public boolean getItalic() {
      return this.italic == Boolean.TRUE;
   }

   public 衣8 applyFormatting(ж诶 var1) {
      г必 var2 = this.color;
      Boolean var3 = this.bold;
      Boolean var4 = this.italic;
      Boolean var5 = this.strikethrough;
      Boolean var6 = this.underlined;
      Boolean var7 = this.obfuscated;
      switch (衣8$ф.$SwitchMap$net$minecraft$util$text$TextFormatting[var1.ordinal()]) {
         case 1:
            var7 = true;
            break;
         case 2:
            var3 = true;
            break;
         case 3:
            var5 = true;
            break;
         case 4:
            var6 = true;
            break;
         case 5:
            var4 = true;
            break;
         case 6:
            return EMPTY;
         default:
            var2 = г必.fromTextFormatting(var1);
      }

      return new 衣8(var2, var3, var4, var6, var5, var7, this.clickEvent, this.hoverEvent, this.insertion, this.fontId);
   }

   public 衣8 setColor(г必 var1) {
      return new 衣8(
         var1, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.fontId
      );
   }

   public 衣8 setClickEvent(Ню var1) {
      return new 衣8(
         this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, var1, this.hoverEvent, this.insertion, this.fontId
      );
   }

   public 衣8 setBold(Boolean var1) {
      return new 衣8(
         this.color, var1, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.fontId
      );
   }

   public 衣8 func_244282_c(Boolean var1) {
      return new 衣8(
         this.color, this.bold, this.italic, var1, this.strikethrough, this.obfuscated, this.clickEvent, this.hoverEvent, this.insertion, this.fontId
      );
   }

   public 衣8 forceFormatting(ж诶 var1) {
      г必 var2 = this.color;
      Boolean var3 = this.bold;
      Boolean var4 = this.italic;
      Boolean var5 = this.strikethrough;
      Boolean var6 = this.underlined;
      Boolean var7 = this.obfuscated;
      switch (衣8$ф.$SwitchMap$net$minecraft$util$text$TextFormatting[var1.ordinal()]) {
         case 1:
            var7 = true;
            break;
         case 2:
            var3 = true;
            break;
         case 3:
            var5 = true;
            break;
         case 4:
            var6 = true;
            break;
         case 5:
            var4 = true;
            break;
         case 6:
            return EMPTY;
         default:
            var7 = false;
            var3 = false;
            var5 = false;
            var6 = false;
            var4 = false;
            var2 = г必.fromTextFormatting(var1);
      }

      return new 衣8(var2, var3, var4, var6, var5, var7, this.clickEvent, this.hoverEvent, this.insertion, this.fontId);
   }

   public 衣8 createStyleFromFormattings(ж诶... var1) {
      г必 var2 = this.color;
      Boolean var3 = this.bold;
      Boolean var4 = this.italic;
      Boolean var5 = this.strikethrough;
      Boolean var6 = this.underlined;
      Boolean var7 = this.obfuscated;

      for (ж诶 var11 : var1) {
         switch (衣8$ф.$SwitchMap$net$minecraft$util$text$TextFormatting[var11.ordinal()]) {
            case 1:
               var7 = true;
               break;
            case 2:
               var3 = true;
               break;
            case 3:
               var5 = true;
               break;
            case 4:
               var6 = true;
               break;
            case 5:
               var4 = true;
               break;
            case 6:
               return EMPTY;
            default:
               var2 = г必.fromTextFormatting(var11);
         }
      }

      return new 衣8(var2, var3, var4, var6, var5, var7, this.clickEvent, this.hoverEvent, this.insertion, this.fontId);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof 衣8)) {
         return false;
      } else {
         衣8 var2 = (衣8)var1;
         return this.getBold() == var2.getBold()
            && Objects.equals(this.getColor(), var2.getColor())
            && this.getItalic() == var2.getItalic()
            && this.getObfuscated() == var2.getObfuscated()
            && this.getStrikethrough() == var2.getStrikethrough()
            && this.getUnderlined() == var2.getUnderlined()
            && Objects.equals(this.getClickEvent(), var2.getClickEvent())
            && Objects.equals(this.getHoverEvent(), var2.getHoverEvent())
            && Objects.equals(this.getInsertion(), var2.getInsertion())
            && Objects.equals(this.getFontId(), var2.getFontId());
      }
   }

   private 衣8(г必 var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6, Ню var7, 5Ж var8, String var9, до var10) {
      this.color = var1;
      this.bold = var2;
      this.italic = var3;
      this.underlined = var4;
      this.strikethrough = var5;
      this.obfuscated = var6;
      this.clickEvent = var7;
      this.hoverEvent = var8;
      this.insertion = var9;
      this.fontId = var10;
   }

   public boolean getStrikethrough() {
      return this.strikethrough == Boolean.TRUE;
   }

   public 衣8 setHoverEvent(5Ж var1) {
      return new 衣8(
         this.color, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated, this.clickEvent, var1, this.insertion, this.fontId
      );
   }

   public String getInsertion() {
      return this.insertion;
   }
}
