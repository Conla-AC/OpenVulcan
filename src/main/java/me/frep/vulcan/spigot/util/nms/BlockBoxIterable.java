package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.BlockBoxIterator;

import java.util.Iterator;

final class BlockBoxIterable implements Iterable {
   private static final String Vulcan_a;
   final BlockPos Vulcan_A;
   final BlockPos Vulcan_m;

   BlockBoxIterable(BlockPos blockPos, BlockPos blockPos2) {
      this.Vulcan_A = blockPos;
      this.Vulcan_m = blockPos2;
   }

   @Override
   public Iterator iterator() {
      return new BlockBoxIterator(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      Vulcan_a = "CL_00002333";
   }
}
