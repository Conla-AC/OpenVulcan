package me.frep.vulcan.spigot.data;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientHeldItemChange;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import me.clip.placeholderapi.PlaceholderAPI;
import me.frep.vulcan.api.data.IPlayerData;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.tick.TickManager;
import org.bukkit.entity.Player;

public class PlayerData implements IPlayerData {
   private final User user;
   @Nullable
   private Player player;
   private String clientBrand;
   private int entityId;
   private UUID UUID;
   private ClientVersion clientVersion;
   private String username;
   private boolean hasSentClientBrand;
   private boolean Vulcan_f;
   private boolean Vulcan_j;
   private boolean Vulcan_E;
   private int totalViolations;
   private int combatViolations;
   private int movementViolations;
   private int playerViolations;
   private int autoClickerViolations;
   private int scaffoldViolations;
   private int timerViolations;
   private final long joinTime;
   private final int joinTicks;
   private long lastClientBrandAlert;
   private long lastPunishment;
   private WrapperPlayClientPlayerFlying flyingWrapper;
   private WrapperPlayClientInteractEntity useEntityWrapper;
   private WrapperPlayClientPlayerDigging blockDigWrapper;
   private WrapperPlayClientEntityAction entityActionWrapper;
   private WrapperPlayClientHeldItemChange heldItemSlotWrapper;
   private WrapperPlayClientPlayerBlockPlacement Vulcan_V;
   private int pendingTransactions;
   private List<me.frep.vulcan.spigot.check.AbstractCheck> checks;
   private HashSet Vulcan_w;
   private HashSet<Integer> Vulcan_A;
   private final ExemptProcessor exemptProcessor;
   private final CombatProcessor combatProcessor;
   private final ActionProcessor actionProcessor;
   private final ClickProcessor clickProcessor;
   private final PositionProcessor positionProcessor;
   private final RotationProcessor rotationProcessor;
   private final VelocityProcessor velocityProcessor;
   private final ConnectionProcessor connectionProcessor;
   private final ConfirmationProcessor Vulcan_p;
   private final EvictingList Vulcan_M;
   private final EvictingList Vulcan_W;
   private static String Vulcan_m = "anEzq";
   private static final long a = 607260235726L;
   private static final String[] b = new String[]{
      "%player%",
      "Unresolved",
      "%client-brand%",
      "vulcan.bypass.client-brand.whitelist",
      "&cInvalid client brand.",
      "%player%",
      "%client-brand%",
      "&cInvalid client brand.",
      "Unresolved",
      "vulcan.bypass.client-brand-alerts",
      "%client-version%",
      "%client-version%",
      "vulcan.bypass.client-brand.blacklist"
   };

   public PlayerData(User user) {
      this.clientBrand = "Unresolved";

      this.entityId = -42069;
      this.UUID = null;
      this.clientVersion = ClientVersion.UNKNOWN;
      this.username = "Unresolved";
      this.hasSentClientBrand = false;
      this.Vulcan_f = false;
      this.Vulcan_j = false;
      this.Vulcan_E = false;
      this.joinTime = System.currentTimeMillis();
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.joinTicks = tickManager.getTicks();
      this.pendingTransactions = 0;
      this.checks = new ArrayList<>();
      this.Vulcan_w = new HashSet();
      this.Vulcan_A = new HashSet<>();
      this.exemptProcessor = new ExemptProcessor(this);
      this.combatProcessor = new CombatProcessor(this);
      this.actionProcessor = new ActionProcessor(this);
      this.clickProcessor = new ClickProcessor(this);
      this.positionProcessor = new PositionProcessor(this);
      this.rotationProcessor = new RotationProcessor(this);
      this.velocityProcessor = new VelocityProcessor(this);
      this.connectionProcessor = new ConnectionProcessor(this);
      this.Vulcan_p = new ConfirmationProcessor(this);
      this.Vulcan_M = new EvictingList(100);
      this.Vulcan_W = new EvictingList(100);
      this.user = user;
   }

   public boolean is1_17() {
      return PlayerUtil.is1_17(this);
   }

   public boolean is1_13() {
      return PlayerUtil.is1_13(this);
   }

   public boolean is1_9() {
      return PlayerUtil.is1_9(this);
   }

   public boolean method_8dfe7a094fea() {
      return this.clientVersion.isOlderThan(ClientVersion.V_1_9);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isClientOlderThan1_9() {
      return method_8dfe7a094fea();
   }

   public boolean method_3b0264c2e8d0(long var1) {
      return this.clientVersion.isNewerThanOrEquals(ClientVersion.V_1_21_2)
      && ServerUtil.method_70fde569966f();
   }

   public boolean method_4bd3d2e297f0() {
      return this.clientVersion.isOlderThanOrEquals(ClientVersion.V_1_8);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isClientAtMost1_8() {
      return method_4bd3d2e297f0();
   }

   public List getExemptions(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 107490052192439L;
      ArrayList exemptions = new ArrayList();
      ExemptType[] exemptTypeArray = ExemptType.values();

      for (ExemptType exemptType : exemptTypeArray) {
         if (this.exemptProcessor.isExempt((Long)xorValue, exemptType)) {
            exemptions.add(exemptType.toString());
         }
      }

      return exemptions;
   }

   public void method_411645e75058(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 125401480494223L;
      long xorValue3 = var7 ^ 99657320175221L;
      int var11 = (int)((var7 ^ 99657320175221L) >>> 32);
      int var12 = (int)(xorValue3 << 32 >>> 48);
      int var13 = (int)(xorValue3 << 48 >>> 48);
      { if (this.player == null) { return; }
         {
            String var15 = (String)Vulcan.INSTANCE.method_e7847aa0a26f().get(this.player.getUniqueId());
            if (var15 != null) {
               if (this.clientBrand.length() > 55 || this.clientBrand.contains("\n")) {
                  Player player2 = this.player;
                  short var45 = (short)var12;
                  java.lang.Integer var46Arg0 = null;
                  java.lang.Integer var46Arg1 = null;
                  final java.lang.String var46Arg2 = "&cInvalid client brand.";
                  final java.lang.Integer var46Arg3 = Integer.valueOf((short)var13);
                  var46Arg1 = Integer.valueOf(var45);
                  var46Arg0 = var11;

                  player2.sendMessage(ColorUtil.translate(var46Arg0, var46Arg1, "&cInvalid client brand.", var46Arg3));
                  final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> {
                        long var10001x = 0xB240449D5C6L;
                        int var3 = (int)((0xB240449D5C6L) >>> 32);
                        int var4 = (int)(var10001x << 32 >>> 48);
                        int var5 = (int)(var10001x << 48 >>> 48);
                        Player var10000x = this.player;
                        short var10002x = (short)var4;
                        java.lang.Integer var10006xArg0 = null;
                        java.lang.Integer var10006xArg1 = null;
                        final java.lang.String var10006xArg2 = "&cInvalid client brand.";
                        final java.lang.Integer var10006xArg3 = Integer.valueOf((short)var5);
                        var10006xArg1 = Integer.valueOf(var10002x);
                        var10006xArg0 = var3;

                        var10000x.kickPlayer(
                        ColorUtil.translate(var10006xArg0, var10006xArg1, "&cInvalid client brand.", var10006xArg3)
                     );
                  }));
                  SchedulerUtil.runTask(runnable);
               } else if ((this.clientBrand.contains("%") || this.clientBrand.contains("$"))) {
                  final java.lang.Runnable runnable4 = ((java.lang.Runnable) (() -> {
                        long var10001x = 0xB240449D5C6L;
                        int var3 = (int)((0xB240449D5C6L) >>> 32);
                        int var4 = (int)(var10001x << 32 >>> 48);
                        int var5 = (int)(var10001x << 48 >>> 48);
                        Player var10000x = this.player;
                        short var10002x = (short)var4;
                        java.lang.Integer var10006xArg0__ = null;
                        java.lang.Integer var10006xArg1__ = null;
                        final java.lang.String var10006xArg2__ = "&cInvalid client brand.";
                        final java.lang.Integer var10006xArg3__ = Integer.valueOf((short)var5);
                        var10006xArg1__ = Integer.valueOf(var10002x);
                        var10006xArg0__ = var3;

                        var10000x.kickPlayer(
                        ColorUtil.translate(var10006xArg0__, var10006xArg1__, "&cInvalid client brand.", var10006xArg3__)
                     );
                  }));
                  SchedulerUtil.runTask(runnable4);
               } else { if (!this.hasSentClientBrand && System.currentTimeMillis() - this.lastClientBrandAlert >= 10000L) {
                     this.setClientBrand(var15);

                     if (!this.player.hasPermission("vulcan.bypass.client-brand.blacklist")) {
                        for (String var17 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.BLOCKED_CLIENT_BRANDS)) {
                           if (this.clientBrand.toLowerCase().contains(var17.toLowerCase())) {
                              Player player3 = this.player;
                              String var10002 = Config.UNALLOWED_CLIENT_BRAND.replaceAll("%client-brand%", this.clientBrand);
                              short var10004 = (short)var12;
                              java.lang.Integer var10006Arg0 = null;
                              java.lang.Integer var10006Arg1 = null;

                              final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var13);
                              var10006Arg1 = Integer.valueOf(var10004);
                              var10006Arg0 = var11;

                              player3.sendMessage(
                                 ColorUtil.translate(var10006Arg0, var10006Arg1, var10002, var10006Arg3)
                              );
                              final java.lang.Runnable runnable2 = ((java.lang.Runnable) (() -> {
                                    long var10001x = 0xB240449D5C6L;
                                    int var3 = (int)((0xB240449D5C6L) >>> 32);
                                    int var4 = (int)(var10001x << 32 >>> 48);
                                    int var5 = (int)(var10001x << 48 >>> 48);
                                    Player var10000x = this.player;
                                    String var10002x = Config.UNALLOWED_CLIENT_BRAND.replaceAll("%client-brand%", this.clientBrand);
                                    short var10004x = (short)var4;
                                    java.lang.Integer var10006xArg0_ = null;
                                    java.lang.Integer var10006xArg1_ = null;
                                    final java.lang.String var10006xArg2_ = var10002x;
                                    final java.lang.Integer var10006xArg3_ = Integer.valueOf((short)var5);
                                    var10006xArg1_ = Integer.valueOf(var10004x);
                                    var10006xArg0_ = var3;

                                    var10000x.kickPlayer(
                                    ColorUtil.translate(var10006xArg0_, var10006xArg1_, var10006xArg2_, var10006xArg3_)
                                 );
                              }));
                              SchedulerUtil.runTask(runnable2);
                           }
                        }
                     }

                     if (Config.CLIENT_BRAND_WHITELIST_ENABLED && !this.player.hasPermission("vulcan.bypass.client-brand.whitelist")) {
                        boolean var34 = false;

                        for (String var18 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.WHITELISTED_CLIENT_BRANDS)) {
                           if (this.clientBrand.toLowerCase().contains(var18.toLowerCase())) {
                              var34 = true;
                              break;
                           }
                        }

                        if (!var34) {
                           final java.lang.Runnable runnable3 = ((java.lang.Runnable) (() -> {
                                 long var10001x = 0xB240449D5C6L;
                                 int var3 = (int)((0xB240449D5C6L) >>> 32);
                                 int var4 = (int)(var10001x << 32 >>> 48);
                                 int var5 = (int)(var10001x << 48 >>> 48);
                                 Player var10000x = this.player;

                                 String var10002x = Config.UNALLOWED_CLIENT_BRAND.replaceAll("%client-brand%", this.clientBrand);
                                 short var10004x = (short)var4;
                                 Object[] objectArray = new Object[]{null, null, var10002x, Integer.valueOf((short)var5)};
                                 objectArray[1] = Integer.valueOf(var10004x);
                                 objectArray[0] = var3;
                                 Object[] objectArray2 = objectArray;
                                 var10000x.sendMessage(
                                 ColorUtil.translate((Integer)objectArray2[0], (Integer)objectArray2[1], (String)objectArray2[2], (Integer)objectArray2[3])
                              );
                                 var10000x = this.player;
                                 var10002x = Config.UNALLOWED_CLIENT_BRAND.replaceAll("%client-brand%", this.clientBrand);
                                 var10004x = (short)var4;
                                 objectArray = new Object[]{null, null, var10002x, Integer.valueOf((short)var5)};
                                 objectArray[1] = Integer.valueOf(var10004x);
                                 objectArray[0] = var3;
                                 Object[] objectArray3 = objectArray;
                                 var10000x.kickPlayer(
                                 ColorUtil.translate((Integer)objectArray3[0], (Integer)objectArray3[1], (String)objectArray3[2], (Integer)objectArray3[3])
                              );
                           }));
                           SchedulerUtil.runTask(runnable3);
                        }
                     }

                     if (Config.CLIENT_BRAND_ALERTS) {
                        Iterator clienT_BRAND_IGNORE_LISTIterator = Config.CLIENT_BRAND_IGNORE_LIST.iterator();

                        String var39;
                        do {
                           if (!clienT_BRAND_IGNORE_LISTIterator.hasNext()) {
                              if (System.currentTimeMillis() - this.lastClientBrandAlert >= 10000L) {
                                 if (Config.CLIENT_BRAND_CONSOLE) {
                                    String var44 = Config.CLIENT_BRAND_CONSOLE_MESSAGE
                                    .replaceAll("%player%", this.player.getName())
                                    .replaceAll("%client-version%", this.user.getClientVersion().getReleaseName())
                                    .replaceAll("%client-brand%", this.clientBrand);
                                    short var10003 = (short)var12;
                                    java.lang.Integer var10005Arg0 = null;
                                    java.lang.Integer var10005Arg1 = null;

                                    final java.lang.Integer var10005Arg3 = Integer.valueOf((short)var13);
                                    var10005Arg1 = Integer.valueOf(var10003);
                                    var10005Arg0 = var11;

                                    ServerUtil.log(ColorUtil.translate(var10005Arg0, var10005Arg1, var44, var10005Arg3), (Long)xorValue2);
                                 }

                                 if (!this.player.hasPermission("vulcan.bypass.client-brand-alerts")) {
                                    if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                       String var36 = Config.CLIENT_BRAND_ALERT_MESSAGE
                                       .replaceAll("%player%", this.player.getName())
                                       .replaceAll("%client-version%", this.user.getClientVersion().getReleaseName())
                                       .replaceAll("%client-brand%", this.clientBrand);
                                       final String brandAlertMessage = PlaceholderAPI.setPlaceholders(this.player, var36);
                                       var39 = brandAlertMessage;

                                       SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                                             Vulcan.INSTANCE.getAlertManager().sendMessage(brandAlertMessage);
                                       }))));
                                    } else {
                                       SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                                             Vulcan.INSTANCE.getAlertManager().sendMessage(Config.CLIENT_BRAND_ALERT_MESSAGE
                                             .replaceAll("%player%", this.player.getName())
                                             .replaceAll("%client-version%", this.user.getClientVersion().getReleaseName())
                                             .replaceAll("%client-brand%", this.clientBrand));
                                       }))));
                                    }

                                    this.setLastClientBrandAlert((Long)System.currentTimeMillis());
                                 }
                              }
                              break;
                           }

                           var39 = (String)clienT_BRAND_IGNORE_LISTIterator.next();
                        } while (!this.clientBrand.toLowerCase().contains(var39.toLowerCase()));
                     }

                     this.setHasSentClientBrand((Boolean)true);
                     Vulcan.INSTANCE.method_e7847aa0a26f().remove(this.player.getUniqueId());
                  } }
            }
         } }
   }

   public User getUser() {
      return this.user;
   }

   @Nullable
   public Player getPlayer() {
      return this.player;
   }

   @Override
   public String getClientBrand() {
      return this.clientBrand;
   }

   public int getEntityId() {
      return this.entityId;
   }

   public UUID method_8290e1c422d9() {
      return this.UUID;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public UUID getUUID() {
      return method_8290e1c422d9();
   }

   public ClientVersion getClientVersion() {
      return this.clientVersion;
   }

   public String getUsername() {
      return this.username;
   }

   public boolean isHasSentClientBrand() {
      return this.hasSentClientBrand;
   }

   public boolean method_c40299a5ea67() {
      return this.Vulcan_f;
   }

   public boolean method_2024fca3b7f8() {
      return this.Vulcan_j;
   }

   public boolean method_80d0cfc559d8() {
      return this.Vulcan_E;
   }

   @Override
   public int getTotalViolations() {
      return this.totalViolations;
   }

   @Override
   public int getCombatViolations() {
      return this.combatViolations;
   }

   @Override
   public int getMovementViolations() {
      return this.movementViolations;
   }

   @Override
   public int getPlayerViolations() {
      return this.playerViolations;
   }

   @Override
   public int getAutoClickerViolations() {
      return this.autoClickerViolations;
   }

   @Override
   public int getScaffoldViolations() {
      return this.scaffoldViolations;
   }

   @Override
   public int getTimerViolations() {
      return this.timerViolations;
   }

   @Override
   public long getJoinTime() {
      return this.joinTime;
   }

   @Override
   public int getJoinTicks() {
      return this.joinTicks;
   }

   @Override
   public long getLastClientBrandAlert() {
      return this.lastClientBrandAlert;
   }

   public long getLastPunishment() {
      return this.lastPunishment;
   }

   public WrapperPlayClientPlayerFlying getFlyingWrapper() {
      return this.flyingWrapper;
   }

   public WrapperPlayClientInteractEntity getUseEntityWrapper() {
      return this.useEntityWrapper;
   }

   public WrapperPlayClientPlayerDigging getBlockDigWrapper() {
      return this.blockDigWrapper;
   }

   public WrapperPlayClientEntityAction getEntityActionWrapper() {
      return this.entityActionWrapper;
   }

   public WrapperPlayClientHeldItemChange getHeldItemSlotWrapper() {
      return this.heldItemSlotWrapper;
   }

   public WrapperPlayClientPlayerBlockPlacement method_31d4fffd692a() {
      return this.Vulcan_V;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public WrapperPlayClientPlayerBlockPlacement getLastBlockPlacementPacket() {
      return method_31d4fffd692a();
   }

   public int getPendingTransactions() {
      return this.pendingTransactions;
   }

   public List<me.frep.vulcan.spigot.check.AbstractCheck> getChecks() {
      return this.checks;
   }

   public HashSet method_c476f08974da() {
      return this.Vulcan_w;
   }

   public HashSet<Integer> method_caeb16697850() {
      return this.Vulcan_A;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashSet<Integer> getIgnoredPingIds() {
      return method_caeb16697850();
   }

   public ExemptProcessor getExemptProcessor() {
      return this.exemptProcessor;
   }

   public CombatProcessor getCombatProcessor() {
      return this.combatProcessor;
   }

   public ActionProcessor getActionProcessor() {
      return this.actionProcessor;
   }

   public ClickProcessor getClickProcessor() {
      return this.clickProcessor;
   }

   public PositionProcessor getPositionProcessor() {
      return this.positionProcessor;
   }

   public RotationProcessor getRotationProcessor() {
      return this.rotationProcessor;
   }

   public VelocityProcessor getVelocityProcessor() {
      return this.velocityProcessor;
   }

   public ConnectionProcessor getConnectionProcessor() {
      return this.connectionProcessor;
   }

   public ConfirmationProcessor method_4272afb19584() {
      return this.Vulcan_p;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ConfirmationProcessor getConfirmationProcessor() {
      return method_4272afb19584();
   }

   public EvictingList method_71a2033b7010() {
      return this.Vulcan_M;
   }

   public EvictingList method_8e6d277c0ab0() {
      return this.Vulcan_W;
   }

   public void setPlayer(@Nullable Player player2) {
      this.player = player2;
   }

   public void setClientBrand(String clientBrand2) {
      this.clientBrand = clientBrand2;
   }

   public void setEntityId(int entityId) {
      this.entityId = entityId;
   }

   public void setUUID(UUID uuid) {
      this.UUID = uuid;
   }

   public void setClientVersion(ClientVersion clientVersion2) {
      this.clientVersion = clientVersion2;
   }

   public void setUsername(String username2) {
      this.username = username2;
   }

   public void setHasSentClientBrand(boolean hasSentClientBrand) {
      this.hasSentClientBrand = hasSentClientBrand;
   }

   public void method_0d39c1151111(boolean var1) {
      this.Vulcan_f = var1;
   }

   public void method_f0d060076202(boolean var1) {
      this.Vulcan_j = var1;
   }

   public void method_1f8856d7b392(boolean var1) {
      this.Vulcan_E = var1;
   }

   public void setTotalViolations(int totalViolations) {
      this.totalViolations = totalViolations;
   }

   public void setCombatViolations(int combatViolations) {
      this.combatViolations = combatViolations;
   }

   public void setMovementViolations(int movementViolations) {
      this.movementViolations = movementViolations;
   }

   public void setPlayerViolations(int playerViolations) {
      this.playerViolations = playerViolations;
   }

   public void setAutoClickerViolations(int autoClickerViolations) {
      this.autoClickerViolations = autoClickerViolations;
   }

   public void setScaffoldViolations(int scaffoldViolations) {
      this.scaffoldViolations = scaffoldViolations;
   }

   public void setTimerViolations(int timerViolations) {
      this.timerViolations = timerViolations;
   }

   public void setLastClientBrandAlert(long lastClientBrandAlert) {
      this.lastClientBrandAlert = lastClientBrandAlert;
   }

   public void setLastPunishment(long lastPunishment) {
      this.lastPunishment = lastPunishment;
   }

   public void setFlyingWrapper(WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying) {
      this.flyingWrapper = wrapperPlayClientPlayerFlying;
   }

   public void setUseEntityWrapper(WrapperPlayClientInteractEntity wrapperPlayClientInteractEntity) {
      this.useEntityWrapper = wrapperPlayClientInteractEntity;
   }

   public void setBlockDigWrapper(WrapperPlayClientPlayerDigging wrapperPlayClientPlayerDigging) {
      this.blockDigWrapper = wrapperPlayClientPlayerDigging;
   }

   public void setEntityActionWrapper(WrapperPlayClientEntityAction wrapperPlayClientEntityAction) {
      this.entityActionWrapper = wrapperPlayClientEntityAction;
   }

   public void setHeldItemSlotWrapper(WrapperPlayClientHeldItemChange wrapperPlayClientHeldItemChange) {
      this.heldItemSlotWrapper = wrapperPlayClientHeldItemChange;
   }

   public void method_da3c67f919b0(WrapperPlayClientPlayerBlockPlacement wrapperPlayClientPlayerBlockPlacement) {
      this.Vulcan_V = wrapperPlayClientPlayerBlockPlacement;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setLastBlockPlacementPacket(WrapperPlayClientPlayerBlockPlacement wrapperPlayClientPlayerBlockPlacement) {
      method_da3c67f919b0(wrapperPlayClientPlayerBlockPlacement);
   }

   public void setPendingTransactions(int pendingTransactions) {
      this.pendingTransactions = pendingTransactions;
   }

   public void setChecks(List<me.frep.vulcan.spigot.check.AbstractCheck> checks2) {
      this.checks = checks2;
   }

   public void method_98d05d341c3b(HashSet hashSet) {
      this.Vulcan_w = hashSet;
   }

   public void method_241c7ed8f8e0(HashSet<Integer> hashSet2) {
      this.Vulcan_A = hashSet2;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setIgnoredPingIds(HashSet<Integer> hashSet2) {
      method_241c7ed8f8e0(hashSet2);
   }

   public static void setPlayerDataControlState(String var0) {
      Vulcan_m = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_e8614a681d46(String var0) {
      setPlayerDataControlState(var0);
   }

   public static String getPlayerDataControlState() {
      return Vulcan_m;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_a3f056d711d2() {
      return getPlayerDataControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
