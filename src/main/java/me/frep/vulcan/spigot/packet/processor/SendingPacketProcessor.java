package me.frep.vulcan.spigot.packet.processor;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerChangeGameState;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEffect;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMove;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityVelocity;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerExplosion;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerJoinGame;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPing;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerAbilities;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerRemoveEntityEffect;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowConfirmation;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.frep.vulcan.spigot.SendingPacketSwitchTable;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;

public class SendingPacketProcessor {
   private static int[] Vulcan_a;
   private static final long a = 60121452691605L;
   private static final String[] b;

   public void handle(PlayerData playerData, PacketSendEvent packetSendEvent) {
      long var5;
      WrapperPlayServerPing wrapperPlayServerPing;
      int var108 = 0;
      {
         boolean packetBranchComplete = false;
         {
            var5 = 0x238A0DD03F3CL;
            long key = 0x4BD95DA2B596L;
            long var9 = 0x3D2621F8917EL;
            long var11 = 0x4FAFA0E9CED3L;
            long var13 = 0x1B7D02269E48L;
            long var15 = 0x10FB2FDEB363L;
            long var17 = 0xCC284BEFDAL;
            long var19 = 0x4A1A29B2C97CL;
            long key2 = 0x3CF1C91D295BL;
            long var23 = 0x482B734093CL;
            long var25 = 0x328513AE646BL;
            long var27 = 0x1ED8C4DF9DBCL;
            long var29 = 0x6D8E2073F119L;
            long var31 = 0x419A3B9E2576L;
            int[] intArray = getSendingPacketProcessorControlState();
            final int[] enumSwitchInitialization44_4 = SendingPacketSwitchTable.Vulcan_s;
            switch (((Server)packetSendEvent.getPacketType())) {
               case JOIN_GAME:
               WrapperPlayServerJoinGame wrapperPlayServerJoinGame = new WrapperPlayServerJoinGame(packetSendEvent);
               final java.lang.Integer entityId2 = wrapperPlayServerJoinGame.getEntityId();
               playerData.setEntityId(entityId2);
               packetSendEvent.getTasksAfterSend()
               .add(
                  ((java.lang.Runnable) (() -> {
                     long var3x;
                     PacketWrapper packetWrapper = null;
                     int var7x;
                     {
                        boolean packetBranchComplete1 = false;
                        {
                           var3x = 0x238A0DD03F3CL;
                           int[] var10000x = getSendingPacketProcessorControlState();
                           var7x = ThreadLocalRandom.current().nextInt(-11500, -11000);
                           int[] intArray2 = var10000x;
                           if (ServerUtil.isHigherThan1_17()) {
                              packetWrapper = new WrapperPlayServerPing(var7x);
                              if (intArray2 != null) {
                                 packetBranchComplete1 = true;
                           }
                        }
                           if (!packetBranchComplete1) {
                              packetWrapper = new WrapperPlayServerWindowConfirmation(0, (short)var7x, false);
                        }
                     }
                  }

                     if (Config.Vulcan_CY) {
                        ServerUtil.log(((((("Join game PING sent with ID=" + var7x + " for ")) + playerData.getUsername()))), (Long)var3x);
                  }

                     playerData.getConfirmationProcessor().setJoinGameConfirmationId((int)(Integer.valueOf((short)var7x)));

                     playerData.getUser().sendPacket(packetWrapper);
               }))
               );
               if (intArray != null) {
                  return;
               }
               case PING:
               {
                  wrapperPlayServerPing = new WrapperPlayServerPing(packetSendEvent);
                  int id = wrapperPlayServerPing.getId();
                  if (intArray != null) {
                     if (id > 0) {
                        return;
                     }

                     id = (playerData.method_2024fca3b7f8() ? 1 : 0);
                  }
                  if (id == 0) {
                     var108 = wrapperPlayServerPing.getId();
                     if (intArray == null) {
                        packetBranchComplete = true; break;
                     }
                     if (packetBranchComplete) { break; }
                     ConfirmationProcessor confirmationProcessor = playerData.getConfirmationProcessor();
                     if (var108 != confirmationProcessor.getJoinGameConfirmationId()) {
                        playerData.getIgnoredPingIds().add(wrapperPlayServerPing.getId());
                        var108 = (Config.Vulcan_CY ? 1 : 0);
                        packetBranchComplete = true; break;
                     }
                  }
               }
               if (packetBranchComplete) { break; }
               Object[] objectArray = new Object[0];
               ConfirmationProcessor confirmationProcessor2 = playerData.getConfirmationProcessor();
               int id2 = wrapperPlayServerPing.getId();
               java.lang.Integer id22 = null;
               final java.lang.Long var10004Arg1 = var27;
               id22 = id2;
               confirmationProcessor2.method_c5804d4998a8(id22, var10004Arg1);
               if (intArray != null) {
                  return;
               }
               case WINDOW_CONFIRMATION:
               WrapperPlayServerWindowConfirmation wrapperPlayServerWindowConfirmation = new WrapperPlayServerWindowConfirmation(packetSendEvent);
               short actionId = wrapperPlayServerWindowConfirmation.getActionId();
               if (intArray != null) {
                  if (actionId > 0) {
                     return;
                  }

                  actionId = (short)(playerData.method_2024fca3b7f8() ? 1 : 0);
               }
               if (intArray != null) {
                  if (actionId == 0) {
                     actionId = wrapperPlayServerWindowConfirmation.getActionId();
                     ConfirmationProcessor confirmationProcessor3 = playerData.getConfirmationProcessor();
                     if (actionId != confirmationProcessor3.getJoinGameConfirmationId()) {
                        playerData.getIgnoredPingIds().add(Integer.valueOf(wrapperPlayServerWindowConfirmation.getActionId()));
                        if (Config.Vulcan_CY) {
                           ServerUtil.log(((((("[Vulcan] Attempting to ignore ping id " + wrapperPlayServerWindowConfirmation.getActionId() + " sent before join game packet for ")) + playerData.getUsername() + "..."))), (Long)var5);
                        }

                        return;
                     }
                  }
                  actionId = (short)(wrapperPlayServerWindowConfirmation.isAccepted() ? 1 : 0);
               }
               {
                  if (intArray != null) {
                     if (actionId != 0) {
                        return;
                     }

                     actionId = (short)(playerData.method_2024fca3b7f8() ? 1 : 0);
                  }

                  if (actionId == 0) {
                     return;
                  }
               }
               Object[] objectArray2 = new Object[0];
               ConfirmationProcessor confirmationProcessor4 = playerData.getConfirmationProcessor();
               short actionId2 = wrapperPlayServerWindowConfirmation.getActionId();
               java.lang.Integer actionId22 = null;
               final java.lang.Long var138Arg1 = var27;
               actionId22 = Integer.valueOf(actionId2);
               confirmationProcessor4.method_c5804d4998a8(actionId22, var138Arg1);
               if (intArray != null) {
                  return;
               }
               case ENTITY_VELOCITY:
               WrapperPlayServerEntityVelocity wrapperPlayServerEntityVelocity = new WrapperPlayServerEntityVelocity(packetSendEvent);
               if (intArray != null) {
                  var108 = wrapperPlayServerEntityVelocity.getEntityId();

                  if (var108 != playerData.getEntityId()) {
                     return;
                  }

                  playerData.getVelocityProcessor().handleEntityVelocity(wrapperPlayServerEntityVelocity, packetSendEvent, (Long)key2);
               }
               if (intArray != null) {
                  return;
               }
               case EXPLOSION:
               WrapperPlayServerExplosion wrapperPlayServerExplosion = new WrapperPlayServerExplosion(packetSendEvent);
               playerData.getVelocityProcessor().handleExplosion((Long)key, wrapperPlayServerExplosion, packetSendEvent);
               if (intArray != null) {
                  return;
               }
               case PLAYER_POSITION_AND_LOOK:
               WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook = new WrapperPlayServerPlayerPositionAndLook(packetSendEvent);
               playerData.getActionProcessor().handleServerPosition(wrapperPlayServerPlayerPositionAndLook, packetSendEvent, (Long)var25);
               playerData.getCombatProcessor().handleServerPosition();
               for (AbstractCheck abstractCheck : ((java.lang.Iterable<AbstractCheck>) (java.lang.Iterable<?>) playerData.getChecks())) {
                  abstractCheck.handlePacket((PacketEvent)packetSendEvent, (Long)var9);
                  if (intArray == null) {
                     return;
                  }
               }
               if (intArray != null) {
                  return;
               }
               case ENTITY_METADATA:
               WrapperPlayServerEntityMetadata wrapperPlayServerEntityMetadata = new WrapperPlayServerEntityMetadata(packetSendEvent);
               int entityId = wrapperPlayServerEntityMetadata.getEntityId();
               if (intArray != null) {
                  if (entityId != playerData.getEntityId()) {
                     return;
                  }

                  entityId = (ServerUtil.isHigherThan1_14() ? 1 : 0);
               }
               if (entityId != 0) {
                  List entityMetadata = wrapperPlayServerEntityMetadata.getEntityMetadata();
                  entityMetadata.removeIf(((java.util.function.Predicate<com.github.retrooper.packetevents.protocol.entity.data.EntityData>) (entityData -> {
                        int[] var3x = getSendingPacketProcessorControlState();
                        int var10000x = entityData.getIndex();
                        if (var3x != null) {
                           var10000x = var10000x == 6 ? 1 : 0;
                     }

                        return ((var10000x & 1) != 0);
                  })));
                  wrapperPlayServerEntityMetadata.setEntityMetadata(entityMetadata);
                  packetSendEvent.markForReEncode(true);
               }
               playerData.getActionProcessor().handleMetaData((Long)var29, wrapperPlayServerEntityMetadata);
               if (intArray != null) {
                  return;
               }
               case UPDATE_ATTRIBUTES:
               WrapperPlayServerUpdateAttributes wrapperPlayServerUpdateAttributes = new WrapperPlayServerUpdateAttributes(packetSendEvent);
               if (intArray != null) {
                  var108 = wrapperPlayServerUpdateAttributes.getEntityId();

                  if (var108 != playerData.getEntityId()) {
                     return;
                  }

                  playerData.getActionProcessor().handleUpdateAttributes((Long)var13, wrapperPlayServerUpdateAttributes);
               }
               if (intArray != null) {
                  return;
               }
               case PLAYER_ABILITIES:
               WrapperPlayServerPlayerAbilities wrapperPlayServerPlayerAbilities = new WrapperPlayServerPlayerAbilities(packetSendEvent);
               playerData.getActionProcessor().handleAbilities(wrapperPlayServerPlayerAbilities);
               playerData.getPositionProcessor().handleAbilities(wrapperPlayServerPlayerAbilities, (Long)var15);
               if (intArray != null) {
                  return;
               }
               case HELD_ITEM_CHANGE:
               playerData.getActionProcessor().method_268c598e7883((Integer)0);
               if (intArray != null) {
                  return;
               }
               case ENTITY_EFFECT:
               WrapperPlayServerEntityEffect wrapperPlayServerEntityEffect = new WrapperPlayServerEntityEffect(packetSendEvent);
               if (intArray != null) {
                  var108 = wrapperPlayServerEntityEffect.getEntityId();

                  if (var108 != playerData.getEntityId()) {
                     return;
                  }

                  playerData.getActionProcessor().handleEntityEffect((Long)var19, wrapperPlayServerEntityEffect);
               }
               if (intArray != null) {
                  return;
               }
               case REMOVE_ENTITY_EFFECT:
               WrapperPlayServerRemoveEntityEffect wrapperPlayServerRemoveEntityEffect = new WrapperPlayServerRemoveEntityEffect(packetSendEvent);
               if (intArray != null) {
                  var108 = wrapperPlayServerRemoveEntityEffect.getEntityId();

                  if (var108 != playerData.getEntityId()) {
                     return;
                  }

                  playerData.getActionProcessor().handleRemoveEntityEffect(wrapperPlayServerRemoveEntityEffect, (Long)var11);
               }
               if (intArray != null) {
                  return;
               }
               case CHANGE_GAME_STATE:
               WrapperPlayServerChangeGameState wrapperPlayServerChangeGameState = new WrapperPlayServerChangeGameState(packetSendEvent);
               playerData.getActionProcessor().handleGameStateChange(wrapperPlayServerChangeGameState, (Long)var17);
               if (intArray != null) {
                  return;
               }
               case ENTITY_RELATIVE_MOVE:
               WrapperPlayServerEntityRelativeMove wrapperPlayServerEntityRelativeMove = new WrapperPlayServerEntityRelativeMove(packetSendEvent);
               playerData.getCombatProcessor().handleRelEntityMove(wrapperPlayServerEntityRelativeMove, (Long)var31);
               if (intArray != null) {
                  return;
               }
               case ENTITY_RELATIVE_MOVE_AND_ROTATION:
               WrapperPlayServerEntityRelativeMoveAndRotation wrapperPlayServerEntityRelativeMoveAndRotation = new WrapperPlayServerEntityRelativeMoveAndRotation(packetSendEvent);
               playerData.getCombatProcessor().handleRelEntityMoveAndRotation((long)((Long)var23), (com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation)(wrapperPlayServerEntityRelativeMoveAndRotation));
               if (intArray != null) {
                  return;
               }
               case ENTITY_ANIMATION:
               var108 = new WrapperPlayServerEntityAnimation(packetSendEvent).getEntityId();
               if (var108 == playerData.getEntityId()) {
               }
               return;
               default:
               return;
            }
         }
      }

      if (var108 != 0) {
         ServerUtil.log(((((("[Vulcan] Attempting to ignore ping id " + wrapperPlayServerPing.getId() + " sent before join game packet for ")) + playerData.getUsername() + "..."))), (Long)var5);
      }
   }

   public static void setSendingPacketProcessorControlState(int[] intArray3) {
      Vulcan_a = intArray3;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_5d14c8fdf304(int[] intArray3) {
      setSendingPacketProcessorControlState(intArray3);
   }

   public static int[] getSendingPacketProcessorControlState() {
      return Vulcan_a;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_190533dd24bb() {
      return getSendingPacketProcessorControlState();
   }

   static {
      setSendingPacketProcessorControlState((int[])(new int[5]));
      b = new String[]{
         "Join game PING sent with ID=",
         "...",
         " for ",
         "[Vulcan] Attempting to ignore ping id ",
         " sent before join game packet for ",
         "...",
         " sent before join game packet for ",
         "[Vulcan] Attempting to ignore ping id "
      };
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
