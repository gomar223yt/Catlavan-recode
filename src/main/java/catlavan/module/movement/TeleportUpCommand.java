package catlavan.module.movement;

import catlavan.util.AbstractCommand;
import catlavan.util.McContextHolder;
import sg.дР;
import sg.衣Ц;
import sg.西ж;

public class TeleportUpCommand extends AbstractCommand implements McContextHolder {
   西ж client;

   @Override
   public void execute(String[] var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         client.player.connection.sendPacket(new 衣Ц(client.player.getPosX(), client.player.getPosY(), client.player.getPosZ(), false));
         client.player.connection.sendPacket(new дР(client.player.isOnGround()));
         if (var2 == 2) {
            西ж.getInstance().player.setPosition(client.player.getPosX(), client.player.getPosY() + Double.parseDouble(var1[1]), client.player.getPosZ());
         }
      }
   }

   @Override
   public void printUsage() {
   }
}
