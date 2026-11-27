package me.frep.vulcan.spigot;

public enum MovingObjectHitType {
   MISS,
   BLOCK,
   ENTITY;

   private static final MovingObjectHitType[] Vulcan_S = new MovingObjectHitType[]{MISS, BLOCK, ENTITY};

   static {
      String[] stringArray = new String[]{"ENTITY", "BLOCK", "MISS"};
   }
}
