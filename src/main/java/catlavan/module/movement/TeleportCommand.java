package catlavan.module.movement;

import catlavan.util.AbstractCommand;
import catlavan.util.McContextHolder;
import sg.Ды;
import sg.西ж;

public class TeleportCommand extends AbstractCommand implements McContextHolder {
   西ж client;

   @Override
   public void execute(String[] var1) {
      Ды var2 = 西ж.getInstance().player.getLook(1.0F).mul(Double.parseDouble(var1[1]), 0.0, Double.parseDouble(var1[1]));
      西ж.getInstance().player.setPosition(client.player.getPosX() + var2.getX(), client.player.getPosY(), client.player.getPosZ() + var2.getZ());
   }

   @Override
   public void printUsage() {
   }
}
