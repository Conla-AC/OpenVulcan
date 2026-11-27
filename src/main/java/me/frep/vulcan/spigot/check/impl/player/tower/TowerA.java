package me.frep.vulcan.spigot.check.impl.player.tower;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Tower", type = 'A', complexType = "Limit", experimental = false, description = "Towering too quickly.")
public class TowerA extends AbstractCheck {
   private long lastPlace;
   private static int[] Vulcan_e;
   private static final String[] b;

   public TowerA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      int var59;
      int var60 = 0;

      long xorValue = xorInput ^ 88871511921688L;
      long xorValue2 = xorInput ^ 121939903802382L;
      long xorValue3 = xorInput ^ 5985197275844L;
      long xorValue4 = xorInput ^ 36006186289855L;
      long xorValue5 = xorInput ^ 121090834446582L;
      int[] intArray = getTowerAControlState();
      { if (!(event2 instanceof BlockPlaceEvent)) { return; }
         {
            if (this.data.getPlayer() == null) {
               return;
            }

            BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
            boolean var50 = blockPlaceEvent.isCancelled();
            if (intArray != null) {
               if (var50) {
                  return;
               }

               var50 = blockPlaceEvent.getBlock().getType().isSolid();
            }

            if (!var50) {
               return;
            }

            long var23 = System.currentTimeMillis() - this.lastPlace;

            double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

            double deltaY = this.data.getPositionProcessor().getDeltaY();

            int blockX = this.data.getPlayer().getLocation().getBlockX();
            if (intArray != null) {
               blockX = blockX == blockPlaceEvent.getBlock().getLocation().getBlockX() ? 1 : 0;
            }

            int blockX2 = blockX;

            int blockZ = this.data.getPlayer().getLocation().getBlockZ();
            if (intArray != null) {
               blockZ = blockZ == blockPlaceEvent.getBlock().getLocation().getBlockZ() ? 1 : 0;
            }

            int blockZ2 = blockZ;
            BlockFace blockFace = blockPlaceEvent.getBlockAgainst().getFace(blockPlaceEvent.getBlock());

            var59 = (BlockUtil.isScaffoldingBlock((org.bukkit.block.Block)(blockPlaceEvent.getBlock())) ? 1 : 0);
            if (intArray != null) {
               if (var59 == 0) {
                  final java.lang.Long var43Arg0 = xorValue3;
                  final org.bukkit.block.Block block2 = blockPlaceEvent.getBlock();
                  var59 = (BlockUtil.isString(var43Arg0, block2) ? 1 : 0);

                  if (var59 == 0) {
                     final org.bukkit.block.Block block3 = blockPlaceEvent.getBlock();
                     final java.lang.Long var44Arg1 = xorValue5;
                     var59 = (BlockUtil.isTurtleEgg(block3, var44Arg1) ? 1 : 0);

                     if (var59 == 0) {
                        final java.lang.Long var45Arg0 = xorValue;
                        final org.bukkit.block.Block block4 = blockPlaceEvent.getBlock();
                        var59 = (BlockUtil.isClimbableBlock((long)(var45Arg0), (org.bukkit.block.Block)(block4)) ? 1 : 0);

                        if (var59 == 0) {
                           var59 = 0;
                        } else {
                           var59 = 1;
                        }
                     } else {
                        var59 = 1;
                     }
                  } else {
                     var59 = 1;
                  }
               } else {
                  var59 = 1;
               }
            }

            int var32;
            byte var33;
            {
               boolean skipRemaining1 = false;
               {
                  var32 = var59;
                  final java.lang.Long var46Arg0 = xorValue2;
                  final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{
                     ExemptType.CREATIVE,
                     ExemptType.FLIGHT,
                     ExemptType.JUMP_BOOST,
                     ExemptType.CANCELLED_PLACE,
                     ExemptType.LIQUID,
                     ExemptType.TURTLE_EGG,
                     ExemptType.CLIMBABLE,
                     ExemptType.EXPLOSION,
                     ExemptType.ELYTRA,
                     ExemptType.PACKET_EXPLOSION
                  };
                  var33 = (byte)(this.isAnyExempt((long)(var46Arg0), (me.frep.vulcan.spigot.exempt.type.ExemptType[])(exemptTypeArray)) ? 1 : 0);
                  {
                     boolean skipRemaining = false;
                     if (blockFace == BlockFace.UP) {
                        var60 = blockX2;
                        if (intArray != null) {
                           if (blockX2 == 0) {
                              skipRemaining = true;
                           }
                           if (!skipRemaining) {
                              var60 = blockZ2;
                           }
                        }
                        if (!skipRemaining) {
                           if (intArray != null) {
                              if (var60 == 0) {
                                 skipRemaining = true;
                              }
                              if (!skipRemaining) {
                                 long var63;
                                 var60 = (var63 = var23 - 250L) == 0L ? 0 : (var63 < 0L ? -1 : 1);
                              }
                           }
                           if (!skipRemaining) {
                              if (intArray != null) {
                                 if (var60 >= 0) {
                                    skipRemaining = true;
                                 }
                                 if (!skipRemaining) {
                                    double var64;
                                    var60 = (var64 = deltaY - 0.0) == 0.0 ? 0 : (var64 < 0.0 ? -1 : 1);
                                 }
                              }
                              if (!skipRemaining) {
                                 if (intArray != null) {
                                    if (var60 <= 0) {
                                       skipRemaining = true;
                                    }
                                    if (!skipRemaining) {
                                       double var65;
                                       var60 = (var65 = deltaXZ - 0.1) == 0.0 ? 0 : (var65 < 0.0 ? -1 : 1);
                                    }
                                 }
                                 if (!skipRemaining) {
                                    if (intArray == null) {
                                       skipRemaining1 = true;
                                    }
                                    if (!skipRemaining1 && var60 < 0) {
                                       var60 = 1;
                                       skipRemaining1 = true;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  if (!skipRemaining1) {
                     var60 = 0;
                  }
               }
            }

            {
               boolean skipRemaining2 = false;
               {
                  {
                     boolean skipRemaining = false;

                     int var34 = var60;
                     int var61 = var34;
                     if (intArray != null) {
                        if (var34 == 0) {
                           skipRemaining = true;
                        }
                        if (!skipRemaining) {
                           var61 = var33;
                        }
                     }
                     if (!skipRemaining) {
                        if (intArray != null) {
                           if (var61 != 0) {
                              skipRemaining = true;
                           }
                           if (!skipRemaining) {
                              var61 = var32;
                           }
                        }
                        if (!skipRemaining) {
                           if (intArray != null) {
                              if (var61 != 0) {
                                 skipRemaining = true;
                              }
                              if (!skipRemaining) {
                                 double var66;
                                 var61 = (var66 = this.increaseBuffer() - this.MAX_BUFFER) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                              }
                           }
                           if (!skipRemaining) {
                              if (var61 <= 0) {
                                 skipRemaining2 = true;
                              }
                              if (!skipRemaining2) {
                                 this.fail((Long)xorValue4, ("delay=" + var23 + " deltaY=" + deltaY));
                                 if (intArray != null) {
                                    skipRemaining2 = true;
                                 }
                              }
                           }
                        }
                     }
                  }
                  if (!skipRemaining2) {
                     this.decayBuffer();
                  }
               }
            }

            this.lastPlace = System.currentTimeMillis();
         } }
   }

   public static void setTowerAControlState(int[] intArray2) {
      Vulcan_e = intArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_cece2c94fc06(int[] intArray2) {
      setTowerAControlState(intArray2);
   }

   public static int[] getTowerAControlState() {
      return Vulcan_e;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_49562b89abaf() {
      return getTowerAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      setTowerAControlState((int[])(new int[5]));
      b = new String[]{"delay=", " deltaY="};
   }
}
