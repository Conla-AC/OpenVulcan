package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.Vec3i;

public final class MutableBlockPos extends BlockPos {
   public int Vulcan_D;
   public int Vulcan_f;
   public int Vulcan_F;
   private static final String Vulcan_W;

   private MutableBlockPos(int var1, int var2, int var3) {
      super(0, 0, 0);
      this.Vulcan_D = var1;
      this.Vulcan_f = var2;
      this.Vulcan_F = var3;
   }

   @Override
   public int getX() {
      return this.Vulcan_D;
   }

   @Override
   public int getY() {
      return this.Vulcan_f;
   }

   @Override
   public int getZ() {
      return this.Vulcan_F;
   }

   @Override
   public Vec3i crossProduct(Vec3i vec3i) {
      
      return super.crossProductBP(vec3i);
   }

   MutableBlockPos(int var1, int var2, int var3, Object var4) {
      this(var1, var2, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      Vulcan_W = "CL_00002329";
   }
}
