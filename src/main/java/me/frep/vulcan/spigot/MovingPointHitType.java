package me.frep.vulcan.spigot;

public enum MovingPointHitType {
   MISS,
   BLOCK,
   ENTITY;

   private static final MovingPointHitType[] Vulcan_f = new MovingPointHitType[]{MISS, BLOCK, ENTITY};

   static {
      String[] stringArray = new String[]{"BLOCK", "ENTITY", "MISS"};
   }
}
