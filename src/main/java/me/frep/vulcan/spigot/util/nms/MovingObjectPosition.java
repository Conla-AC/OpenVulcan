package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.MovingObjectHitType;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.Vec3;

import org.bukkit.entity.Entity;

public class MovingObjectPosition {
   private BlockPos blockPos;
   public MovingObjectHitType typeOfHit;
   public EnumFacing sideHit;
   public Vec3 hitVec;
   public Entity entityHit;
   
   public MovingObjectPosition(Vec3 vec3, EnumFacing enumFacing, BlockPos blockPos2) {
      this(MovingObjectHitType.BLOCK, vec3, enumFacing, blockPos2);
   }

   public MovingObjectPosition(Vec3 vec3, EnumFacing enumFacing) {
      this(MovingObjectHitType.BLOCK, vec3, enumFacing, BlockPos.ORIGIN);
   }

   public MovingObjectPosition(Entity entity2) {
      this(entity2, new Vec3(entity2.getLocation().getX(), entity2.getLocation().getY(), entity2.getLocation().getZ()));
   }

   public MovingObjectPosition(MovingObjectHitType typeOfHit2, Vec3 vec3, EnumFacing enumFacing, BlockPos blockPos2) {
      this.typeOfHit = typeOfHit2;
      this.blockPos = blockPos2;
      this.sideHit = enumFacing;
      this.hitVec = new Vec3(vec3.xCoord, vec3.yCoord, vec3.zCoord);
   }

   public MovingObjectPosition(Entity entity2, Vec3 vec3) {
      this.typeOfHit = MovingObjectHitType.ENTITY;
      this.entityHit = entity2;
      this.hitVec = vec3;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Override
   public String toString() {

      return ("" + "HitResult{type=" + this.typeOfHit + ", blockpos=" + this.blockPos + ", f=" + this.sideHit + ", pos=" + this.hitVec + ", entity=" + this.entityHit + '}');
   }
}
