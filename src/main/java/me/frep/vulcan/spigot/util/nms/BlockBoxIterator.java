package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.BlockBoxIterable;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import com.google.common.collect.AbstractIterator;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

class BlockBoxIterator extends AbstractIterator {
   private BlockPos Vulcan_c;
   private static final String Vulcan_M;
   final BlockBoxIterable Vulcan_q;
   private static final long a = PermutedKeyState.createTransform(7492637493438871502L, 7034743946428463525L, MethodHandles.lookup().lookupClass()).advanceAndExtract(31930699848691L);

   BlockBoxIterator(BlockBoxIterable blockBoxIterable) {
      this.Vulcan_q = blockBoxIterable;
      this.Vulcan_c = null;
   }

   protected BlockPos computeNext0(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      BlockPos blockPos = this.Vulcan_c;
      if (abstractCheckArray != null) {
         if (this.Vulcan_c == null) {
            this.Vulcan_c = this.Vulcan_q.Vulcan_A;
            return this.Vulcan_c;
         }

         blockPos = this.Vulcan_c;
      }

      int var23 = (blockPos.equals(this.Vulcan_q.Vulcan_m) ? 1 : 0);
      if (abstractCheckArray != null) {
         if (var23 != 0) {
            return (BlockPos)this.endOfData();
         }

         blockPos = this.Vulcan_c;

         var23 = blockPos.getX();
      }

      int var10 = var23;
      blockPos = this.Vulcan_c;
      int var11 = blockPos.getY();
      blockPos = this.Vulcan_c;
      int var12 = blockPos.getZ();
      int var27 = var10;
      BlockPos blockPos2 = this.Vulcan_q.Vulcan_m;
      int var31 = blockPos2.getX();
      if (abstractCheckArray != null) {
         if (var10 < var31) {
            var10++;
         } else {
            var27 = var11;
            blockPos2 = this.Vulcan_q.Vulcan_m;
            var31 = blockPos2.getY();

            if (var27 < var31) {
               blockPos = this.Vulcan_q.Vulcan_A;
               var10 = blockPos.getX();
               var11++;
            } else {
               var27 = var12;

               blockPos2 = this.Vulcan_q.Vulcan_m;
               var31 = blockPos2.getZ();
               if (!(var27 >= var31)) {
                  blockPos = this.Vulcan_q.Vulcan_A;
                  var10 = blockPos.getX();
                  blockPos = this.Vulcan_q.Vulcan_A;
                  var27 = blockPos.getY();
                  var11 = var27;
                  var12++;
               }
            }
         }
      } else {
         if (!(var27 >= var31)) {
            blockPos = this.Vulcan_q.Vulcan_A;
            var10 = blockPos.getX();
            blockPos = this.Vulcan_q.Vulcan_A;
            var27 = blockPos.getY();
            var11 = var27;
            var12++;
         }
      }

      this.Vulcan_c = new BlockPos(var10, var11, var12);
      return this.Vulcan_c;
   }

   @Override
   protected Object computeNext() {
      long xorValue = (a ^ 108131069586010L) ^ 51924461050374L;

      return this.computeNext0((Long)xorValue);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      Vulcan_M = "CL_00002332";
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
