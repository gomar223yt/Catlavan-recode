package catlavan.util;

import sg.ж诶;

public class AutoRegionCommand extends AbstractCommand implements McContextHolder {
   int regionX;
   int regionZ;
   int regionRadius;
   String regionName;
   String playerNick;

   @Override
   public void printUsage() {
      ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + "");
      ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
   }

   @Override
   public void execute(String[] var1) {
      boolean var2 = false;
      if (!var1[1].isEmpty()) {
         regionX = Integer.parseInt(var1[1]);
         var2 = true;
      }

      if (!var1[2].isEmpty()) {
         regionZ = Integer.parseInt(var1[2]);
         var2 = true;
      }

      if (!var1[3].isEmpty()) {
         regionRadius = Integer.parseInt(var1[3]);
         var2 = true;
      }

      if (!var1[4].isEmpty()) {
         regionName = var1[4];
         var2 = true;
      }

      if (var2) {
         ChatMessageUtil.sendPrefixedMessage(ж诶.GREEN + "");
      }

      if (!var1[5].isEmpty()) {
         playerNick = var1[5];
         var2 = true;
      }
   }

   static {
      03 = "\u0001Данные для функции ''Auto Region'' были обновлены";
      0衣 = "\u0001Ошибка в использовании";
      0С = ".autorg \u0001<x>, <z>, <radius>, <название рг>, <ник, не обязательно>";
   }
}
