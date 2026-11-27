package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.HashSet;
import java.util.Set;

public class MovementFrame {
   private final double x;
   private final double y;
   private final double z;
   private boolean onGround;
   private boolean Vulcan_Z;
   private boolean teleport;
   private double deltaX;
   private double deltaY;
   private double deltaZ;
   private double deltaXZ;
   private float slipperiness;
   private Set Vulcan_V;
   private static String[] Vulcan_x;
   private static final long a = PermutedKeyState.createTransform(-4858127381157912271L, 4875565283769348995L, MethodHandles.lookup().lookupClass()).advanceAndExtract(192475659610760L);

   public MovementFrame(double x, double y, double z) {
      super();

      this.onGround = false;
      this.Vulcan_Z = false;
      this.teleport = false;
      this.deltaX = 0.0;
      this.deltaY = 0.0;
      this.deltaZ = 0.0;
      this.deltaXZ = 0.0;
      this.slipperiness = 0.6F;
      this.Vulcan_V = new HashSet();
      this.x = x;
      this.y = y;
      this.z = z;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public boolean method_ccbb08cd3b3d() {
      return this.Vulcan_Z;
   }

   public boolean isTeleport() {
      return this.teleport;
   }

   public double getDeltaX() {
      return this.deltaX;
   }

   public double getDeltaY() {
      return this.deltaY;
   }

   public double getDeltaZ() {
      return this.deltaZ;
   }

   public double getDeltaXZ() {
      return this.deltaXZ;
   }

   public float getSlipperiness() {
      return this.slipperiness;
   }

   public Set method_bbf987449ca5() {
      return this.Vulcan_V;
   }

   public void setOnGround(boolean onGround) {
      this.onGround = onGround;
   }

   public void method_00f2eda524d9(boolean var1) {
      this.Vulcan_Z = var1;
   }

   public void setTeleport(boolean teleport) {
      this.teleport = teleport;
   }

   public void setDeltaX(double deltaX) {
      this.deltaX = deltaX;
   }

   public void setDeltaY(double deltaY) {
      this.deltaY = deltaY;
   }

   public void setDeltaZ(double deltaZ) {
      this.deltaZ = deltaZ;
   }

   public void setDeltaXZ(double deltaXZ) {
      this.deltaXZ = deltaXZ;
   }

   public void setSlipperiness(float slipperiness) {
      this.slipperiness = slipperiness;
   }

   public void method_faf46c35252c(Set set) {
      this.Vulcan_V = set;
   }

   public static void setMovementFrameControlState(String[] stringArray) {
      Vulcan_x = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_0621170eb2b6(String[] stringArray) {
      setMovementFrameControlState(stringArray);
   }

   public static String[] getMovementFrameControlState() {
      return Vulcan_x;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_b13b00bf0368() {
      return getMovementFrameControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
