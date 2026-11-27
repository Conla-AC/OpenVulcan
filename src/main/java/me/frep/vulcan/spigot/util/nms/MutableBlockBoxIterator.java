package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.MutableBlockPos;
import me.frep.vulcan.spigot.util.nms.MutableBlockBoxIterable;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import com.google.common.collect.AbstractIterator;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

class MutableBlockBoxIterator extends AbstractIterator {
   private MutableBlockPos Vulcan_p;
   private static final String Vulcan_J;
   final MutableBlockBoxIterable Vulcan_k;
   private static final long a = PermutedKeyState.createTransform(4443746234725207292L, -9059271133317244822L, MethodHandles.lookup().lookupClass()).advanceAndExtract(79453239819221L);

   MutableBlockBoxIterator(MutableBlockBoxIterable mutableBlockBoxIterable) {
      this.Vulcan_k = mutableBlockBoxIterable;
      this.Vulcan_p = null;
   }

   protected MutableBlockPos computeNext0(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      MutableBlockPos mutableBlockPos = this.Vulcan_p;
      if (abstractCheckArray != null) {
         if (this.Vulcan_p == null) {
            int var37 = this.Vulcan_k.Vulcan_T.getX();

            int var38 = this.Vulcan_k.Vulcan_T.getY();
            BlockPos blockPos = this.Vulcan_k.Vulcan_T;

            this.Vulcan_p = new MutableBlockPos(var37, var38, blockPos.getZ(), null);
            return this.Vulcan_p;
         }

         mutableBlockPos = this.Vulcan_p;
      }

      int var26 = (mutableBlockPos.equals(this.Vulcan_k.Vulcan_k) ? 1 : 0);
      if (abstractCheckArray != null) {
         if (var26 != 0) {
            return (MutableBlockPos)this.endOfData();
         }

         mutableBlockPos = this.Vulcan_p;

         var26 = mutableBlockPos.getX();
      }

      int var10;
      int var11;
      int var12;
      {
         var10 = var26;
         mutableBlockPos = this.Vulcan_p;

         var11 = mutableBlockPos.getY();
         mutableBlockPos = this.Vulcan_p;

         var12 = mutableBlockPos.getZ();
         int var30 = var10;
         BlockPos blockPos2 = this.Vulcan_k.Vulcan_k;

         int var34 = blockPos2.getX();
         if (abstractCheckArray != null) {
            if (var10 < var34) {
               var10++;

               this.Vulcan_p.Vulcan_D = var10;
               this.Vulcan_p.Vulcan_f = var11;
               this.Vulcan_p.Vulcan_F = var12;
               return this.Vulcan_p;
            }

            var30 = var11;
            blockPos2 = this.Vulcan_k.Vulcan_k;

            var34 = blockPos2.getY();
         }

         {
            if (abstractCheckArray != null) {
               if (var30 < var34) {
                  var10 = this.Vulcan_k.Vulcan_T.getX();
                  var11++;

                  this.Vulcan_p.Vulcan_D = var10;
                  this.Vulcan_p.Vulcan_f = var11;
                  this.Vulcan_p.Vulcan_F = var12;
                  return this.Vulcan_p;
               }
               var30 = var12;
               {
                  blockPos2 = this.Vulcan_k.Vulcan_k;
                  var34 = blockPos2.getZ();
                  if (var30 >= var34) {
                     this.Vulcan_p.Vulcan_D = var10;
                     this.Vulcan_p.Vulcan_f = var11;
                     this.Vulcan_p.Vulcan_F = var12;
                     return this.Vulcan_p;
                  }
                  BlockPos blockPos4 = this.Vulcan_k.Vulcan_T;
                  var10 = blockPos4.getX();
                  blockPos4 = this.Vulcan_k.Vulcan_T;
                  var30 = blockPos4.getY();
               }
            } else {
               if (var30 >= var34) {
                  this.Vulcan_p.Vulcan_D = var10;
                  this.Vulcan_p.Vulcan_f = var11;
                  this.Vulcan_p.Vulcan_F = var12;
                  return this.Vulcan_p;
               }
               BlockPos blockPos4 = this.Vulcan_k.Vulcan_T;
               var10 = blockPos4.getX();
               blockPos4 = this.Vulcan_k.Vulcan_T;
               var30 = blockPos4.getY();
            }
         }

         var11 = var30;
         var12++;
      }

      this.Vulcan_p.Vulcan_D = var10;
      this.Vulcan_p.Vulcan_f = var11;
      this.Vulcan_p.Vulcan_F = var12;
      return this.Vulcan_p;
   }

   @Override
   protected Object computeNext() {
      long xorValue = (a ^ 7482276910006L) ^ 113279703509768L;

      return this.computeNext0((Long)xorValue);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      Vulcan_J = "CL_00002330";
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
