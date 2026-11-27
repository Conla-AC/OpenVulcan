package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.MathHelper;
import me.frep.vulcan.spigot.util.nms.Vec3;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.Vec3i;
import me.frep.vulcan.spigot.util.nms.BlockBoxIterable;
import me.frep.vulcan.spigot.util.nms.MutableBlockBoxIterable;

import java.lang.invoke.MethodHandles;
import org.bukkit.entity.Entity;

public class BlockPos extends Vec3i {
   public static final BlockPos ORIGIN;
   private static final int field_177990_b;
   private static final int field_177991_c;
   private static final int field_177989_d;
   private static final int field_177987_f;
   private static final int field_177988_g;
   private static final long field_177994_h;
   private static final long field_177995_i;
   private static final long field_177993_j;
   private static final String __OBFID;
   private static final String[] b;

   public BlockPos(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public BlockPos(double var1, double d2, double d3) {
      super(var1, d2, d3);
   }

   public BlockPos(Entity entity2) {
      this(entity2.getLocation().getX(), entity2.getLocation().getY(), entity2.getLocation().getZ());
   }

   public BlockPos(Vec3 vec3) {
      this(vec3.xCoord, vec3.yCoord, vec3.zCoord);
   }

   public BlockPos(Vec3i recovered_9a6243beb4) {
      this(recovered_9a6243beb4.getX(), recovered_9a6243beb4.getY(), recovered_9a6243beb4.getZ());
   }

   public BlockPos add(double var1, double var3, double var5) {
      double var10002 = this.getX() + var1;

      double var10003 = this.getY() + var3;

      return new BlockPos(var10002, var10003, this.getZ() + var5);
   }

   public BlockPos method_8c0e571d6531(int var1, int var2, int var3) {
      int var10002 = this.getX() + var1;

      int var10003 = this.getY() + var2;

      return new BlockPos(var10002, var10003, this.getZ() + var3);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos add(int var1, int var2, int var3) {
      return method_8c0e571d6531(var1, var2, var3);
   }

   public BlockPos method_eb2d3b38fa02(Vec3i vec3i) {
      int var10002 = this.getX();

      var10002 += vec3i.getX();

      int var10003 = this.getY();

      var10003 += vec3i.getY();

      int var10004 = this.getZ();

      return new BlockPos(var10002, var10003, var10004 + vec3i.getZ());
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos add(Vec3i vec3i) {
      return method_eb2d3b38fa02(vec3i);
   }

   public BlockPos subtract(Vec3i vec3i) {
      int var10002 = this.getX();

      var10002 -= vec3i.getX();

      int var10003 = this.getY();

      var10003 -= vec3i.getY();

      int var10004 = this.getZ();

      return new BlockPos(var10002, var10003, var10004 - vec3i.getZ());
   }

   public BlockPos multiply(int var1) {
      int var10002 = this.getX() * var1;

      int var10003 = this.getY() * var1;

      return new BlockPos(var10002, var10003, this.getZ() * var1);
   }

   public BlockPos offsetUp() {
      return this.offsetUp((int)((Integer)1));
   }

   public static String spigot() {
      return b[3];
   }

   public static String nonce() {
      return b[1];
   }

   public static String resource() {
      return b[2];
   }

   public BlockPos method_98bfc241160a(int var1) {
      return this.offset(EnumFacing.UP, (Integer)var1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetUp(int var1) {
      return method_98bfc241160a(var1);
   }

   public BlockPos offsetDown() {
      return this.offsetDown((int)((Integer)1));
   }

   public BlockPos method_4c9985f5864d(int var1) {
      return this.offset(EnumFacing.DOWN, (Integer)var1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetDown(int var1) {
      return method_4c9985f5864d(var1);
   }

   public BlockPos method_5d66278b7329() {
      return this.offsetNorth((Integer)1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetNorth() {
      return method_5d66278b7329();
   }

   public BlockPos offsetNorth(int var1) {
      return this.offset(EnumFacing.NORTH, (Integer)var1);
   }

   public BlockPos offsetSouth() {
      return this.offsetSouth((int)((Integer)1));
   }

   public BlockPos method_ad00881d88dc(int var1) {
      return this.offset(EnumFacing.SOUTH, (Integer)var1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetSouth(int var1) {
      return method_ad00881d88dc(var1);
   }

   public BlockPos method_6002b7c35883() {
      return this.offsetWest((Integer)1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetWest() {
      return method_6002b7c35883();
   }

   public BlockPos offsetWest(int var1) {
      return this.offset(EnumFacing.WEST, (Integer)var1);
   }

   public BlockPos offsetEast() {
      return this.offsetEast((int)((Integer)1));
   }

   public BlockPos method_4d83250bb668(int var1) {
      return this.offset(EnumFacing.EAST, (Integer)var1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offsetEast(int var1) {
      return method_4d83250bb668(var1);
   }

   public BlockPos method_732807ab35a2(EnumFacing enumFacing) {
      return this.offset(enumFacing, (Integer)1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public BlockPos offset(EnumFacing enumFacing) {
      return method_732807ab35a2(enumFacing);
   }

   public BlockPos offset(EnumFacing enumFacing, int var2) {
      int var10002 = this.getX() + enumFacing.getFrontOffsetX() * var2;

      int var10003 = this.getY() + enumFacing.getFrontOffsetY() * var2;

      return new BlockPos(var10002, var10003, this.getZ() + enumFacing.getFrontOffsetZ() * var2);
   }

   public BlockPos crossProductBP(Vec3i vec3i) {
      int var10002 = this.getY();

      var10002 *= vec3i.getZ();

      int var10003 = this.getZ();

      var10002 -= var10003 * vec3i.getY();

      var10003 = this.getZ();

      var10003 *= vec3i.getX();

      int var10004 = this.getX();

      var10003 -= var10004 * vec3i.getZ();

      var10004 = this.getX();

      var10004 *= vec3i.getY();

      int var10005 = this.getY();

      return new BlockPos(var10002, var10003, var10004 - var10005 * vec3i.getX());
   }

   public long toLong() {
      long var10000 = (this.getX() & field_177994_h) << field_177988_g;

      var10000 |= (this.getY() & field_177995_i) << field_177987_f;

      return var10000 | (this.getZ() & field_177993_j) << 0;
   }

   public static BlockPos fromLong(long var0) {
      int var7 = (int)(var0 << 64 - field_177988_g - field_177990_b >> 64 - field_177990_b);
      int var8 = (int)(var0 << 64 - field_177987_f - field_177989_d >> 64 - field_177989_d);
      int var9 = (int)(var0 << 64 - field_177991_c >> 64 - field_177991_c);
      return new BlockPos(var7, var8, var9);
   }

   public static Iterable getAllInBox(BlockPos blockPos, BlockPos blockPos2) {
      int var10002 = blockPos.getX();

      var10002 = Math.min(var10002, blockPos2.getX());

      int var10003 = blockPos.getY();

      var10003 = Math.min(var10003, blockPos2.getY());

      int var10004 = blockPos.getZ();

      BlockPos blockPos5 = new BlockPos(var10002, var10003, Math.min(var10004, blockPos2.getZ()));

      var10002 = blockPos.getX();

      var10002 = Math.max(var10002, blockPos2.getX());

      var10003 = blockPos.getY();

      var10003 = Math.max(var10003, blockPos2.getY());

      var10004 = blockPos.getZ();

      BlockPos blockPos6 = new BlockPos(var10002, var10003, Math.max(var10004, blockPos2.getZ()));
      return new BlockBoxIterable(blockPos5, blockPos6);
   }

   public static Iterable getAllInBoxMutable(BlockPos blockPos, BlockPos blockPos2) {
      int var10002 = blockPos.getX();

      var10002 = Math.min(var10002, blockPos2.getX());

      int var10003 = blockPos.getY();

      var10003 = Math.min(var10003, blockPos2.getY());

      int var10004 = blockPos.getZ();

      BlockPos blockPos5 = new BlockPos(var10002, var10003, Math.min(var10004, blockPos2.getZ()));

      var10002 = blockPos.getX();

      var10002 = Math.max(var10002, blockPos2.getX());

      var10003 = blockPos.getY();

      var10003 = Math.max(var10003, blockPos2.getY());

      var10004 = blockPos.getZ();

      BlockPos blockPos6 = new BlockPos(var10002, var10003, Math.max(var10004, blockPos2.getZ()));
      return new MutableBlockBoxIterable(blockPos5, blockPos6);
   }

   @Override
   public Vec3i crossProduct(Vec3i vec3i) {
      return this.crossProductBP(vec3i);
   }

   static {
      try {
         // Keep the registration call: its arithmetic runtime state is shared by later classes.
         long classKey = PermutedKeyState.createTransform(-997612175689065151L, -6137809475537843243L, MethodHandles.lookup().lookupClass())
         .advanceAndExtract(75901452607167L) ^ 11042922481950L;
         long bitWidthKey = classKey ^ 13990806839182L;
         // Decoded from this JAR after the superclass's key registration, not copied from another version.
         b = new String[]{"CL_00002334", "%%__NONCE__%%", "%%__RESOURCE__%%", "%%__USER__%%"};
         __OBFID = b[0];
         ORIGIN = new BlockPos(0, 0, 0);
         field_177990_b = 1 + MathHelper.calculateLogBaseTwo(bitWidthKey,
            MathHelper.roundUpToPowerOfTwo(30000000));
         field_177991_c = field_177990_b;
         field_177989_d = 64 - field_177990_b - field_177991_c;
         field_177987_f = field_177991_c;
         field_177988_g = field_177987_f + field_177989_d;
         field_177994_h = (1L << field_177990_b) - 1L;
         field_177995_i = (1L << field_177989_d) - 1L;
         field_177993_j = (1L << field_177991_c) - 1L;
      } catch (Exception initializationFailure) {
         throw new ExceptionInInitializerError(initializationFailure);
      }
   }
}
