package me.frep.vulcan.spigot;

public enum FacingAxisDirection {
   POSITIVE("POSITIVE", 0, 1, "Towards positive"),
   NEGATIVE("NEGATIVE", 1, -1, "Towards negative");

   private final int Vulcan_e;
   private final String Vulcan_Q;
   private static final FacingAxisDirection[] Vulcan_w = new FacingAxisDirection[]{POSITIVE, NEGATIVE};
   private static final String Vulcan_h = "CL_00002320";
   private static final FacingAxisDirection[] Vulcan_I = new FacingAxisDirection[]{POSITIVE, NEGATIVE};

   FacingAxisDirection(String var3, int var4, int var5, String var6) {
      this.Vulcan_e = var5;
      this.Vulcan_Q = var6;
   }

   public int getOffset() {
      return this.Vulcan_e;
   }

   @Override
   public String toString() {
      return this.Vulcan_Q;
   }

   static {
      String[] stringArray = new String[]{"NEGATIVE", "POSITIVE", "Towards negative", "Towards positive", "POSITIVE", "CL_00002320", "NEGATIVE"};
   }
}
