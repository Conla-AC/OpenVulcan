package me.frep.vulcan.spigot.util.reach;
import me.frep.vulcan.spigot.MovingPointHitType;
import me.frep.vulcan.spigot.util.reach.Point;

import org.bukkit.entity.Entity;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.EnumFacing;

public class MovingPoint {
   private BlockPos blockPos;
   public MovingPointHitType typeOfHit;
   public EnumFacing sideHit;
   public Point hitVec;
   public Entity entityHit;
   
   public MovingPoint(Point point, EnumFacing enumFacing, BlockPos blockPos2) {
      this(MovingPointHitType.BLOCK, point, enumFacing, blockPos2);
   }

   public MovingPoint(Point point, EnumFacing enumFacing) {
      this(MovingPointHitType.BLOCK, point, enumFacing, BlockPos.ORIGIN);
   }

   public MovingPoint(Entity entity2) {
      this(entity2, new Point(entity2.getLocation().getX(), entity2.getLocation().getY(), entity2.getLocation().getZ()));
   }

   public MovingPoint(MovingPointHitType typeOfHit2, Point point, EnumFacing enumFacing, BlockPos blockPos2) {
      this.typeOfHit = typeOfHit2;
      this.blockPos = blockPos2;
      this.sideHit = enumFacing;
      
      double var10003 = point.getX();
      
      double var10004 = point.getY();
      
      this.hitVec = new Point(var10003, var10004, point.getZ());
   }

   public MovingPoint(Entity entity2, Point point) {
      this.typeOfHit = MovingPointHitType.ENTITY;
      this.entityHit = entity2;
      this.hitVec = point;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Override
   public String toString() {

      return ("" + "HitResult{type=" + this.typeOfHit + ", blockpos=" + this.blockPos + ", f=" + this.sideHit + ", pos=" + this.hitVec + ", entity=" + this.entityHit + '}');
   }
}
