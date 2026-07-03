package catlavan.util;

public class CommandDescriptor {
   String name;
   String description;
   String[] field_String;
   int priority;

   public CommandDescriptor(int var1, String var2, String var3, String... var4) {
      this.name = var2;
      this.description = var3;
      this.field_String = var4;
      this.priority = var1;
   }
}
