package me.frep.vulcan.spigot.check.impl.movement.step;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Step", type = 'C', complexType = "Motion", description = "Reverse step.")
public class StepC extends AbstractCheck {
   int nearGroundTicks;
   private static String[] Vulcan_S = new String[]{null, null};
   private static final long b = 125086383871331L;

   public StepC(PlayerData playerData) {
      super(playerData);
      getStepCControlState();
      this.nearGroundTicks = 0;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 41786690056951L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;
      getStepCControlState();

      if ((!(this.isPositionEvent((Long)xorValue3, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getPositionTicksExisted() < 30) { return; }

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (this.data.getActionProcessor().getDistanceFromLastBreak() < 1.25
         && this.data.getActionProcessor().getDistanceFromLastBreak() > 0.0) {
         return;
      }

      float var138;
      if (this.data.getPlayer() == null) {
         var138 = 0.0F;
      } else {
         var138 = this.data.getPlayer().getFallDistance();
      }

      float var23 = var138;

      boolean var146 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.WORLD_CHANGE,
            ExemptType.DOOR,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.DEATH,
            ExemptType.JOINED,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.GLIDING,
            ExemptType.EXPLOSION,
            ExemptType.CANCELLED_PLACE,
            ExemptType.ELYTRA,
            ExemptType.LIQUID,
            ExemptType.VEHICLE,
            ExemptType.RIPTIDE,
            ExemptType.FISHING_ROD,
            ExemptType.SLEEPING,
            ExemptType.BLOCK_PLACE,
            ExemptType.VELOCITY,
            ExemptType.FAST,
            ExemptType.GLIDING,
            ExemptType.SLIME,
            ExemptType.ENDER_PEARL,
            ExemptType.ANVIL,
            ExemptType.END_ROD,
            ExemptType.CHAIN,
            ExemptType.DRIPSTONE,
            ExemptType.SERVER_POSITION,
            ExemptType.PISTON,
            ExemptType.JUMP_BOOST,
            ExemptType.CLIMBABLE,
            ExemptType.SCAFFOLDING,
            ExemptType.POWDER_SNOW,
            ExemptType.SNOW
      })) || ((this.data.getPositionProcessor().isNearAmethyst()) || ((this.data.getPositionProcessor().isNearDripstone()) || (!(this.data.getActionProcessor().getSinceCrystalDamageTicks() >= 20))));

      boolean var24 = var146;

      if (this.data.getPositionProcessor().isNearGround((Long)xorValue2)) {
         this.nearGroundTicks++;
      } else {
         this.nearGroundTicks = 0;
      }

      if (!var24) {
         switch (clientAirTicks) {
            case 0:
            if ((!(deltaY < -0.5) || !(this.nearGroundTicks > 5))) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23 + " ng=" + this.nearGroundTicks));
               } }
            break;
            case 1:
            if (!(deltaY < -0.0785F)) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               } }
            break;
            case 2:
            if (!(deltaY < -0.1553F)) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               } }
            break;
            case 3:
            { if (!(deltaY < -0.2306F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 4:
            { if (!(deltaY < -0.3044F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 5:
            { if (!(deltaY < -0.3768F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 6:
            { if (!(deltaY < -0.4475F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 7:
            { if (!(deltaY < -0.5171F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 8:
            { if (!(deltaY < -0.586F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 9:
            { if (!(deltaY < -0.652F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 10:
            { if (!(deltaY < -0.7171F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 11:
            { if (!(deltaY < -0.7812F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 12:
            { if (!(deltaY < -0.844F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 13:
            { if (!(deltaY < -0.9055F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 14:
            { if (!(deltaY < -0.9658F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 15:
            { if (!(deltaY < -1.0249F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 16:
            { if (!(deltaY < -1.0828F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 17:
            { if (!(deltaY < -1.1395F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 18:
            { if (!(deltaY < -1.1951F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 19:
            { if (!(deltaY < -1.2496F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 20:
            { if (!(deltaY < -1.303F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 21:
            { if (!(deltaY < -1.356F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 22:
            { if (!(deltaY < -1.407F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 23:
            { if (!(deltaY < -1.457F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 24:
            { if (!(deltaY < -1.507F)) {
                  this.decayBuffer();
                  break;
               }

               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               }
            }
            case 25:
            if (!(deltaY < -1.555F)) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("ticks=" + clientAirTicks + " deltaY=" + deltaY + " distance=" + var23));
               } }
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setStepCControlState(String[] stringArray) {
      Vulcan_S = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_8c869994b855(String[] stringArray) {
      setStepCControlState(stringArray);
   }

   public static String[] getStepCControlState() {
      return Vulcan_S;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_f08120783dae() {
      return getStepCControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
