package me.frep.vulcan.spigot.util;

enum ToolMaterial {
   NETHERITE(9),
   DIAMOND(8),
   GOLD(12),
   IRON(6),
   STONE(4),
   WOOD(2);

   private final int Vulcan_Y;
   private static final ToolMaterial[] Vulcan_x = new ToolMaterial[]{NETHERITE, DIAMOND, GOLD, IRON, STONE, WOOD};

   ToolMaterial(int var3) {
      this.Vulcan_Y = var3;
   }

   private int getMultiplier() {
      return this.Vulcan_Y;
   }

   static int getToolMultiplier(ToolMaterial toolMaterial) {
      return toolMaterial.getMultiplier();
   }

   // Legacy entry retained for reflective and external callers.
   static int method_51142be35f58(ToolMaterial toolMaterial) {
      return getToolMultiplier(toolMaterial);
   }

   static {
      String[] stringArray = new String[]{"STONE", "IRON", "WOOD", "GOLD", "NETHERITE", "DIAMOND"};
   }
}
