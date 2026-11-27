package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.MutableBlockBoxIterator;

import java.util.Iterator;

final class MutableBlockBoxIterable implements Iterable {
   private static final String Vulcan_Y;
   final BlockPos Vulcan_T;
   final BlockPos Vulcan_k;

   MutableBlockBoxIterable(BlockPos blockPos, BlockPos blockPos2) {
      this.Vulcan_T = blockPos;
      this.Vulcan_k = blockPos2;
   }

   @Override
   public Iterator iterator() {
      return new MutableBlockBoxIterator(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      Vulcan_Y = "CL_00002331";
   }
}
