package me.frep.vulcan.spigot.packet.processor;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientStatus;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientTickEnd;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientHeldItemChange;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPong;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientWindowConfirmation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import java.util.Iterator;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.ReceivingPacketSwitchTable;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class ReceivingPacketProcessor {
   private static final long a = 30993628733039L;

   public void handle(PlayerData playerData, long var2, PacketReceiveEvent packetReceiveEvent) {
      int var308;
      com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying;
      boolean var266;
      com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying2;
      me.frep.vulcan.spigot.data.processor.PositionProcessor positionProcessor;
      PlayerData playerData2;

      long xorValue;
      int[] intArray;
      PlayerData playerData3 = null;
      {
         boolean packetBranchComplete3 = false;
         {
            {
               boolean packetBranchComplete1 = false;
               {
                  playerData2 = playerData;
                  long var11 = var2;
                  var11 = a ^ var11;
                  long xorValue13 = var11 ^ 21862800833653L;
                  long xorValue7 = var11 ^ 74324320450619L;
                  long key = var11 ^ 96537035621399L;
                  xorValue = var11 ^ 14630677287479L;
                  long xorValue5 = var11 ^ 25486634311700L;
                  long xorValue15 = var11 ^ 107075569915700L;
                  long xorValue14 = var11 ^ 100690364317651L;
                  long xorValue8 = var11 ^ 119753608140901L;
                  long xorValue16 = var11 ^ 39757394458502L;
                  long xorValue12 = var11 ^ 49716203493551L;
                  long xorValue2 = var11 ^ 58085920187364L;
                  long xorValue17 = var11 ^ 122759317183546L;
                  long xorValue3 = var11 ^ 114436679363368L;
                  long xorValue18 = var11 ^ 120907795781735L;
                  long xorValue19 = var11 ^ 26626758772868L;
                  long xorValue4 = var11 ^ 37847771814730L;
                  long xorValue10 = var11 ^ 41500265865639L;
                  long xorValue20 = var11 ^ 30159896448392L;
                  long xorValue9 = var11 ^ 15397346258527L;
                  long xorValue6 = var11 ^ 38488207568752L;
                  long xorValue21 = var11 ^ 136228396975124L;
                  long xorValue11 = var11 ^ 138659059613080L;
                  intArray = SendingPacketProcessor.getSendingPacketProcessorControlState();
                  final int[] enumSwitchInitialization44_3 = ReceivingPacketSwitchTable.Vulcan_a;
                  switch (((Client)packetReceiveEvent.getPacketType())) {
                     case PLAYER_FLYING:
                     case PLAYER_POSITION:
                     case PLAYER_ROTATION:
                     case PLAYER_POSITION_AND_ROTATION:
                     WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying3;
                     wrapperPlayClientPlayerFlying3 = new WrapperPlayClientPlayerFlying(packetReceiveEvent);
                     final com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying32 = wrapperPlayClientPlayerFlying3;
                     playerData2.setFlyingWrapper(wrapperPlayClientPlayerFlying32);
                     playerData3 = playerData2;
                     if (intArray != null) {
                        {
                           boolean packetBranchComplete = false;
                           if (playerData2.is1_17()) {
                              boolean var260 = wrapperPlayClientPlayerFlying3.hasPositionChanged();
                              if (!var260) {
                                 packetBranchComplete = true;
                              }
                              if (!packetBranchComplete) {
                                 wrapperPlayClientPlayerFlying = wrapperPlayClientPlayerFlying3;
                                 var260 = wrapperPlayClientPlayerFlying3.hasRotationChanged();
                                 if (!var260) {
                                    packetBranchComplete = true;
                                 }
                                 if (!packetBranchComplete) {
                                    wrapperPlayClientPlayerFlying = wrapperPlayClientPlayerFlying3;
                                    double var59 = wrapperPlayClientPlayerFlying.getLocation().getX();
                                    double var61 = wrapperPlayClientPlayerFlying3.getLocation().getY();
                                    double var63 = wrapperPlayClientPlayerFlying3.getLocation().getZ();
                                    double var65 = playerData2.getPositionProcessor().getX();
                                    double var67 = playerData2.getPositionProcessor().getY();
                                    playerData3 = playerData2;
                                    double var69 = playerData2.getPositionProcessor().getZ();
                                    double var71 = Math.abs(var59 - var65);
                                    double var73 = Math.abs(var61 - var67);
                                    double var75 = Math.abs(var63 - var69);
                                    if (var71 == 0.0) {
                                       double var349;
                                       int var265 = (var349 = var73 - 0.0) == 0.0 ? 0 : (var349 < 0.0 ? -1 : 1);

                                       if (var265 == 0) {
                                          double var350;
                                          var265 = (var350 = var75 - 0.0) == 0.0 ? 0 : (var350 < 0.0 ? -1 : 1);
                                          if ((var265 == 0)) {
                                             return;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        playerData3 = playerData2;
                     }
                     {
                        if (intArray != null) {
                           if (playerData3.getPlayer() != null) {
                              var266 = playerData2.isHasSentClientBrand();
                              if (!var266) {
                                 playerData2.method_411645e75058((Long)xorValue15);
                              }
                           }
                           playerData2.getCombatProcessor().handleFlying((Long)xorValue16);
                           playerData2.getConnectionProcessor().handleFlying((Long)xorValue21);
                           playerData2.getPositionProcessor().handleFlying((Long)xorValue19, wrapperPlayClientPlayerFlying3);
                           playerData2.getActionProcessor().handleFlying((Long)xorValue17, wrapperPlayClientPlayerFlying3);
                           playerData2.getVelocityProcessor().handleFlying((Long)key, wrapperPlayClientPlayerFlying3);
                           playerData3 = playerData2;
                           playerData3.getConfirmationProcessor().handleFlying(wrapperPlayClientPlayerFlying3, (Long)xorValue18);
                           var266 = wrapperPlayClientPlayerFlying3.hasRotationChanged();
                        } else {
                           packetBranchComplete3 = true; break;
                        }
                     }
                     if (packetBranchComplete3) { break; }
                     if (!var266) {
                        break;
                     }
                     Object[] objectArray = new Object[0];
                     RotationProcessor rotationProcessor = playerData2.getRotationProcessor();
                     float yaw = wrapperPlayClientPlayerFlying3.getLocation().getYaw();
                     float pitch = wrapperPlayClientPlayerFlying3.getLocation().getPitch();
                     java.lang.Float yaw3 = null;
                     java.lang.Float pitch2 = null;
                     final java.lang.Long var10005Arg2 = xorValue20;
                     pitch2 = pitch;
                     yaw3 = yaw;
                     rotationProcessor.handle(yaw3, pitch2, var10005Arg2);
                     {
                        break;
                     }
                     case CLIENT_TICK_END:
                     WrapperPlayClientClientTickEnd wrapperPlayClientClientTickEnd = new WrapperPlayClientClientTickEnd(packetReceiveEvent);
                     Object[] objectArray2 = new Object[0];
                     VelocityProcessor velocityProcessor2 = playerData2.getVelocityProcessor();
                     final com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientTickEnd wrapperPlayClientClientTickEnd2 = wrapperPlayClientClientTickEnd;
                     velocityProcessor2.handleClientTickEnd(wrapperPlayClientClientTickEnd2);
                     if (intArray != null) {
                        break;
                     }
                     case PONG:
                     WrapperPlayClientPong wrapperPlayClientPong = new WrapperPlayClientPong(packetReceiveEvent);
                     int id = wrapperPlayClientPong.getId();
                     if (intArray != null) {
                        if (id > 0) {
                           return;
                        }

                        playerData2.method_8e6d277c0ab0().add(wrapperPlayClientPong.getId());

                        id = (playerData2.getIgnoredPingIds().remove(wrapperPlayClientPong.getId()) ? 1 : 0);
                     }
                     if (intArray != null) {
                        if (id != 0) {
                           if (Config.Vulcan_CY) {
                              ServerUtil.log(((((("[Vulcan] Successfully ignored pong id " + wrapperPlayClientPong.getId() + " sent before join game packet... for " + playerData2.getUsername() + " pending=")) + playerData2.getIgnoredPingIds().size()))), (Long)xorValue13);
                           }

                           return;
                        }

                        id = wrapperPlayClientPong.getId();
                     }
                     if (intArray != null) {
                        ConfirmationProcessor confirmationProcessor = playerData2.getConfirmationProcessor();

                        if (id == confirmationProcessor.getJoinGameConfirmationId()) {
                           boolean var276 = playerData2.method_2024fca3b7f8();
                           if (!var276) {
                              playerData2.getConfirmationProcessor().method_241c7ed8f8e0((Long)System.currentTimeMillis());

                              playerData2.method_f0d060076202((Boolean)true);
                              if (Config.Vulcan_CY) {
                                 StringBuilder stringBuilder = new StringBuilder().append("Received join game ID=");

                                 confirmationProcessor = playerData2.getConfirmationProcessor();

                                 ServerUtil.log(stringBuilder.append(confirmationProcessor.getJoinGameConfirmationId()).append(" for ").append(playerData2.getUsername()).append("!").toString(), (Long)xorValue13);
                              }

                              return;
                           }
                        }
                        playerData2.method_71a2033b7010().add(wrapperPlayClientPong.getId());
                     }
                     ConfirmationProcessor confirmationProcessor2 = playerData2.getConfirmationProcessor();
                     java.lang.Long var10004Arg0 = null;
                     final java.lang.Integer id2 = wrapperPlayClientPong.getId();
                     var10004Arg0 = xorValue14;
                     confirmationProcessor2.method_da3c67f919b0(var10004Arg0, id2);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case WINDOW_CONFIRMATION:
                     WrapperPlayClientWindowConfirmation wrapperPlayClientWindowConfirmation = new WrapperPlayClientWindowConfirmation(packetReceiveEvent);
                     short actionId = wrapperPlayClientWindowConfirmation.getActionId();
                     if (intArray != null) {
                        if (actionId > 0) {
                           return;
                        }

                        playerData2.method_8e6d277c0ab0().add(Integer.valueOf(wrapperPlayClientWindowConfirmation.getActionId()));

                        actionId = (short)(playerData2.getIgnoredPingIds().remove(Integer.valueOf(wrapperPlayClientWindowConfirmation.getActionId())) ? 1 : 0);
                     }
                     if (intArray != null) {
                        if (actionId != 0) {
                           if (Config.Vulcan_CY) {
                              ServerUtil.log(((((("[Vulcan] Successfully ignored pong id " + wrapperPlayClientWindowConfirmation.getActionId() + " sent before join game packet... for " + playerData2.getUsername() + " pending=")) + playerData2.getIgnoredPingIds().size()))), (Long)xorValue13);
                           }

                           return;
                        }

                        actionId = wrapperPlayClientWindowConfirmation.getActionId();
                     }
                     if (intArray != null) {
                        ConfirmationProcessor confirmationProcessor3 = playerData2.getConfirmationProcessor();

                        if (actionId == confirmationProcessor3.getJoinGameConfirmationId()) {
                           boolean var282 = playerData2.method_2024fca3b7f8();
                           if (!var282) {
                              playerData2.method_f0d060076202((Boolean)true);
                              return;
                           }
                        }
                        playerData2.method_71a2033b7010().add(Integer.valueOf(wrapperPlayClientWindowConfirmation.getActionId()));
                     }
                     ConfirmationProcessor confirmationProcessor4 = playerData2.getConfirmationProcessor();
                     java.lang.Long var343Arg0 = null;
                     final java.lang.Integer actionId2 = Integer.valueOf(wrapperPlayClientWindowConfirmation.getActionId());
                     var343Arg0 = xorValue14;
                     confirmationProcessor4.method_da3c67f919b0(var343Arg0, actionId2);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case ENTITY_ACTION:
                     WrapperPlayClientEntityAction wrapperPlayClientEntityAction = new WrapperPlayClientEntityAction(packetReceiveEvent);
                     playerData2.setEntityActionWrapper(wrapperPlayClientEntityAction);
                     playerData2.getActionProcessor().handleEntityAction(wrapperPlayClientEntityAction, (Long)xorValue12);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case PLAYER_DIGGING:
                     WrapperPlayClientPlayerDigging wrapperPlayClientPlayerDigging = new WrapperPlayClientPlayerDigging(packetReceiveEvent);
                     playerData2.setBlockDigWrapper(wrapperPlayClientPlayerDigging);
                     playerData2.getActionProcessor().handleBlockDig(wrapperPlayClientPlayerDigging, (Long)xorValue10);
                     playerData2.getPositionProcessor().handleBlockDig(wrapperPlayClientPlayerDigging, (Long)xorValue11);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case HELD_ITEM_CHANGE:
                     WrapperPlayClientHeldItemChange wrapperPlayClientHeldItemChange = new WrapperPlayClientHeldItemChange(packetReceiveEvent);
                     playerData2.setHeldItemSlotWrapper(wrapperPlayClientHeldItemChange);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case VEHICLE_MOVE:
                     WrapperPlayClientVehicleMove wrapperPlayClientVehicleMove = new WrapperPlayClientVehicleMove(packetReceiveEvent);
                     playerData2.getPositionProcessor().handleVehicleMove(wrapperPlayClientVehicleMove, (Long)xorValue9);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case CLIENT_STATUS:
                     WrapperPlayClientClientStatus wrapperPlayClientClientStatus = new WrapperPlayClientClientStatus(packetReceiveEvent);
                     playerData2.getActionProcessor().handleClientCommand(wrapperPlayClientClientStatus, (Long)xorValue8);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case KEEP_ALIVE:
                     playerData2.getConnectionProcessor().handleKeepAlive();
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case PLAYER_BLOCK_PLACEMENT:
                     WrapperPlayClientPlayerBlockPlacement wrapperPlayClientPlayerBlockPlacement = new WrapperPlayClientPlayerBlockPlacement(packetReceiveEvent);
                     playerData2.setLastBlockPlacementPacket((com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement)(wrapperPlayClientPlayerBlockPlacement));
                     playerData2.getActionProcessor().handleBlockPlace((Long)xorValue7);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case INTERACT_ENTITY:
                     WrapperPlayClientInteractEntity wrapperPlayClientInteractEntity = new WrapperPlayClientInteractEntity(packetReceiveEvent);
                     playerData2.setUseEntityWrapper(wrapperPlayClientInteractEntity);
                     playerData2.getActionProcessor().handleInteractEntity((com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity)(wrapperPlayClientInteractEntity), (long)((Long)xorValue5));
                     playerData2.getCombatProcessor().handleUseEntity(wrapperPlayClientInteractEntity, (Long)xorValue6);
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case CLICK_WINDOW:
                     playerData2.getActionProcessor().handleWindowClick();
                     if (intArray != null) {
                        packetBranchComplete1 = true; break;
                     }
                     case ANIMATION:
                     playerData2.getClickProcessor().handleArmAnimation((Long)xorValue4);
                     playerData2.getPositionProcessor().handleArmAnimation((Long)xorValue2);
                     playerData2.getActionProcessor().handleArmAnimation((Long)xorValue3);
                     default:
                     break;
                  }
               }
            }
            if (!packetBranchComplete3) {
               playerData3 = playerData2;
            }
         }
      }

      Iterator checksIterator = playerData3.getChecks().iterator();

      while (true) {
         if (checksIterator.hasNext()) {
            AbstractCheck abstractCheck = (AbstractCheck)checksIterator.next();

            abstractCheck.handlePacket((PacketEvent)packetReceiveEvent, (Long)xorValue);
            if (intArray == null) {
               break;
            }

            continue;
         }

         PacketTypeCommon packetType = packetReceiveEvent.getPacketType();
         Client client2 = Client.PLAYER_FLYING;
         if (intArray != null) {
            if (packetType == Client.PLAYER_FLYING) {
               break;
            }

            packetType = packetReceiveEvent.getPacketType();
            client2 = Client.PLAYER_POSITION;
         }

         if (intArray != null) {
            if (packetType == client2) {
               break;
            }

            packetType = packetReceiveEvent.getPacketType();
            client2 = Client.PLAYER_ROTATION;
         }

         if (intArray != null) {
            if (packetType == client2) {
               break;
            }

            packetType = packetReceiveEvent.getPacketType();
            client2 = Client.PLAYER_POSITION_AND_ROTATION;
         }

         if (packetType != client2) {
            return;
         }
         break;
      }

      {
         boolean packetBranchComplete4 = false;
         {
            {
               boolean packetBranchComplete2 = false;
               {
                  {
                     boolean packetBranchComplete = false;

                     wrapperPlayClientPlayerFlying2 = new WrapperPlayClientPlayerFlying(packetReceiveEvent);
                     boolean var302 = ServerUtil.isHigherThan1_13();
                     if (intArray != null) {
                        if (!var302) {
                           packetBranchComplete = true;
                        }
                        if (!packetBranchComplete) {
                           positionProcessor = playerData2.getPositionProcessor();
                           var302 = positionProcessor.isFrozen();
                        }
                     }
                     if (!packetBranchComplete && !var302) {
                        playerData3 = playerData2;
                        if (intArray == null) {
                           packetBranchComplete4 = true;
                        }
                        if (!packetBranchComplete4) {
                           if (playerData2.getPositionProcessor().getBlockBelowModern() == null) {
                              packetBranchComplete2 = true;
                           }
                           if (!packetBranchComplete2) {
                              playerData3 = playerData2;
                              if (playerData2.getPositionProcessor().getBlockBelowModern() == Material.AIR) {
                                 packetBranchComplete2 = true;
                              }
                              if (!packetBranchComplete2) {
                                 var308 = (playerData2.getPositionProcessor().getBlockBelowModern().isBlock() ? 1 : 0);
                                 if (var308 == 0) {
                                    packetBranchComplete2 = true;
                                 }
                                 if (!packetBranchComplete2) {
                                    var308 = (playerData2.getPositionProcessor().isMathematicallyOnGround() ? 1 : 0);
                                    if (var308 == 0) {
                                       packetBranchComplete2 = true;
                                    }
                                    if (!packetBranchComplete2) {
                                       var308 = (BlockUtil.isLiquid(playerData2.getPositionProcessor().getBlockBelowModern()) ? 1 : 0);
                                       if (var308 != 0) {
                                          packetBranchComplete2 = true;
                                       }
                                       if (!packetBranchComplete2) {
                                          var308 = playerData2.getPositionProcessor().getSinceSetbackTicks();
                                          if (var308 <= 5) {
                                             packetBranchComplete2 = true;
                                          }
                                          if (!packetBranchComplete2) {
                                             PositionProcessor positionProcessor10 = playerData2.getPositionProcessor();
                                             double var351;
                                             var308 = (var351 = positionProcessor10.getDeltaXZ() - 5.0) == 0.0 ? 0 : (var351 < 0.0 ? -1 : 1);
                                             if (var308 >= 0) {
                                                packetBranchComplete2 = true;
                                             }
                                             if (!packetBranchComplete2) {
                                                var308 = (playerData2.getActionProcessor().isTeleporting() ? 1 : 0);
                                                if (var308 != 0) {
                                                   packetBranchComplete2 = true;
                                                }
                                                if (!packetBranchComplete2) {
                                                   var308 = playerData2.getPositionProcessor().getTicksSinceGhostBlockSetback();
                                                   if (var308 <= 20) {
                                                      packetBranchComplete2 = true;
                                                   }
                                                   if (!packetBranchComplete2) {
                                                      PositionProcessor positionProcessor12 = playerData2.getPositionProcessor();
                                                      PositionProcessor positionProcessor13 = playerData2.getPositionProcessor();
                                                      positionProcessor12.setSetbackX((Double)positionProcessor13.getX());
                                                      PositionProcessor positionProcessor14 = playerData2.getPositionProcessor();
                                                      positionProcessor13 = playerData2.getPositionProcessor();
                                                      positionProcessor14.setSetbackY((Double)positionProcessor13.getY());
                                                      PositionProcessor positionProcessor15 = playerData2.getPositionProcessor();
                                                      positionProcessor13 = playerData2.getPositionProcessor();
                                                      positionProcessor15.setSetbackZ((Double)positionProcessor13.getZ());
                                                      packetBranchComplete2 = true;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  if (!packetBranchComplete4 && !packetBranchComplete2) {
                     playerData3 = playerData2;
                     if (intArray == null) {
                        packetBranchComplete4 = true;
                     }
                     if (!packetBranchComplete4) {
                        positionProcessor = playerData2.getPositionProcessor();
                        if (positionProcessor.getBlockBelow() != null) {
                           var308 = (playerData2.getPositionProcessor().getBlockBelow().isSolid() ? 1 : 0);

                           if (var308 != 0) {
                              var308 = (playerData2.getPositionProcessor().isMathematicallyOnGround() ? 1 : 0);

                              if (var308 != 0) {
                                 var308 = (BlockUtil.isLiquid(playerData2.getPositionProcessor().getBlockBelow()) ? 1 : 0);

                                 if (var308 == 0) {
                                    var308 = (playerData2.getPositionProcessor().isFrozen() ? 1 : 0);

                                    if (var308 == 0) {
                                       PositionProcessor positionProcessor20 = playerData2.getPositionProcessor();

                                       double var352;
                                       var308 = (var352 = positionProcessor20.getDeltaXZ() - 5.0) == 0.0 ? 0 : (var352 < 0.0 ? -1 : 1);

                                       if (var308 < 0) {
                                          var308 = playerData2.getPositionProcessor().getSinceSetbackTicks();

                                          if (var308 > 5) {
                                             var308 = (playerData2.getActionProcessor().isTeleporting() ? 1 : 0);

                                             if (var308 == 0) {
                                                var308 = playerData2.getPositionProcessor().getTicksSinceGhostBlockSetback();

                                                if (var308 > 20) {
                                                   PositionProcessor positionProcessor23 = playerData2.getPositionProcessor();

                                                   PositionProcessor positionProcessor24 = playerData2.getPositionProcessor();

                                                   positionProcessor23.setSetbackX((Double)positionProcessor24.getX());

                                                   PositionProcessor positionProcessor25 = playerData2.getPositionProcessor();

                                                   positionProcessor24 = playerData2.getPositionProcessor();

                                                   positionProcessor25.setSetbackY((Double)positionProcessor24.getY());

                                                   PositionProcessor positionProcessor26 = playerData2.getPositionProcessor();

                                                   positionProcessor24 = playerData2.getPositionProcessor();

                                                   positionProcessor26.setSetbackZ((Double)positionProcessor24.getZ());
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
            if (!packetBranchComplete4) {
               playerData3 = playerData2;
            }
         }
      }

      var308 = (playerData3.method_c40299a5ea67() ? 1 : 0);

      if (intArray != null) {
         if (var308 != 0) {
            World world = playerData2.getPositionProcessor().getWorld();

            double setbackX = playerData2.getPositionProcessor().getSetbackX();

            double setbackY = playerData2.getPositionProcessor().getSetbackY();

            double setbackZ = playerData2.getPositionProcessor().getSetbackZ();

            float yaw2 = playerData2.getRotationProcessor().getYaw();

            RotationProcessor rotationProcessor2 = playerData2.getRotationProcessor();

            Location location = new Location(world, setbackX, setbackY, setbackZ, yaw2, rotationProcessor2.getPitch());

            if (playerData2.getPlayer() == null) {
               return;
            }

            if (Vulcan.INSTANCE.method_4e4356ff6d51()) {
               WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook = new WrapperPlayServerPlayerPositionAndLook(
                  location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), (byte)0, 69, false
               );

               playerData2.getUser().sendPacket(wrapperPlayServerPlayerPositionAndLook);
            } else {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                     playerData2.getPlayer().teleport(location, TeleportCause.UNKNOWN);
               }))));
            }

            playerData2.method_0d39c1151111((Boolean)false);
         }

         var308 = (wrapperPlayClientPlayerFlying2.hasPositionChanged() ? 1 : 0);
      }

      if (var308 != 0) {
         playerData2.getPositionProcessor().runQueuedPositionTasks();
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
