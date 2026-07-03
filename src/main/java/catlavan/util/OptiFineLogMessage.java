package catlavan.util;

class OptiFineLogMessage implements PrimitiveCodecInterface {
   String message;

   @Override
   public void log() {
      Reflector.LOGGER.info("[OptiFine] " + this.message);
   }

   OptiFineLogMessage(String var1) {
      this.message = var1;
      super();
   }
}
