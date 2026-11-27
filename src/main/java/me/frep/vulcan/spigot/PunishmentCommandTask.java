/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.clip.placeholderapi.PlaceholderAPI
 *  org.bukkit.entity.Player
 */
package me.frep.vulcan.spigot;

import ac.vulcan.anticheat.UniversalRunnable;
import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import me.frep.vulcan.spigot.util.LogUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.util.MathUtil;
import me.frep.vulcan.spigot.punishment.PunishmentManager;
import org.bukkit.entity.Player;

public class PunishmentCommandTask
extends UniversalRunnable {
    final List<String> Vulcan_l;
    final PlayerData Vulcan_x;
    final int Vulcan_s;
    final AbstractCheck Vulcan_c;
    final PunishmentManager Vulcan_o;
    private static final long b = 25734192533173L;
    private static final String[] c = new String[]{"%server-name%", "%description%", "None", "%category%", "#VULCAN#", "%type%", "Bungee:", "%description%", "%server-name%", "%opponennt%", "bungee:", "bungee:", "%tps%", "%ping%", "%complex-type%", "%type%", "%client-version%", "None", "%player%", "%ping%", "%category%", "%client-brand%", "%punishment-id", "%check%", "%check%", "%opponennt%", "%complex-type%", "%player%", "%client-version%", "%punishment-id", "#VULCAN#", "%tps%", "Bungee:", "%client-brand%"};

    public PunishmentCommandTask(PunishmentManager reflectionManager, List list, PlayerData playerData, int n, AbstractCheck abstractCheck) {
        this.Vulcan_o = reflectionManager;
        this.Vulcan_l = list;
        this.Vulcan_x = playerData;
        this.Vulcan_s = n;
        this.Vulcan_c = abstractCheck;
    }

    @Override
    public void run() {
        this.Vulcan_l.forEach(((java.util.function.Consumer<java.lang.String>) (string -> {
            long l;
            long l2 = l = 0x5103C6C32210L;
            long l3 = l2 ^ 0x35D4F57681FAL;
            long l4 = l2 ^ 0x6AC6D3F880B6L;
            long l5 = l2 ^ 0x36E61064A9DBL;
            long l6 = l2 ^ 0x3900AC2945BBL;
            long l7 = l2 ^ 0x65AB52701369L;
            long l8 = l2 ^ 0x5A27C28AF7D6L;
            int n2 = (int)(l8 >>> 32);
            int n3 = (int)(l8 << 32 >>> 48);
            int n4 = (int)(l8 << 48 >>> 48);
            if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                
                PlaceholderAPI.setPlaceholders(this.Vulcan_x.getPlayer(), string);
            }
            String[] stringArray = c;
            if (string.startsWith("Bungee:") || string.startsWith("bungee:")) {
                String string2;
                
                Player player = this.Vulcan_x.getPlayer();
                String stringBuilder = "";

                java.lang.Long objectArray4Arg0 = null;
                objectArray4Arg0 = l3;
                
                java.lang.Double objectArray6Arg0 = null;
                objectArray6Arg0 = ServerUtil.getTPS(objectArray4Arg0);
                
                String string3 = string.replaceAll("Bungee:", "").replaceAll("bungee:", "").replaceAll("%server-name%", Config.SERVER_NAME).replaceAll("%ping%", Integer.toString(this.Vulcan_x.getConnectionProcessor().getKeepAlivePing())).replaceAll("%tps%", MathUtil.trim(objectArray6Arg0)).replace("%player%", this.Vulcan_x.getPlayer().getName()).replaceAll("%client-version%", this.Vulcan_x.getUser().getClientVersion().getReleaseName()).replaceAll("%client-brand%", this.Vulcan_x.getClientBrand());

                if (this.Vulcan_x.getCombatProcessor().getTrackedPlayer() == null) {
                    string2 = "None";
                } else {

                    string2 = this.Vulcan_x.getCombatProcessor().getTrackedPlayer().getName();
                }
                java.lang.String objectArray14Arg0 = null;
                java.lang.Long objectArray14Arg1 = null;
                objectArray14Arg1 = l4;
                objectArray14Arg0 = this.Vulcan_c.getCategory().toLowerCase();
                
                java.lang.Long objectArray16Arg0 = null;
                objectArray16Arg0 = l6;
                
                java.lang.Long objectArray18Arg0 = null;
                objectArray18Arg0 = l6;
                
                java.lang.Long objectArray20Arg0 = null;
                objectArray20Arg0 = l6;
                
                java.lang.Long objectArray22Arg0 = null;
                objectArray22Arg0 = l6;
                
                java.lang.Integer objectArray24Arg0 = null;
                java.lang.Integer objectArray24Arg1 = null;
                java.lang.String objectArray24Arg2 = null;
                java.lang.Integer objectArray24Arg3 = null;
                objectArray24Arg3 = (int)((short)n4);
                objectArray24Arg2 = string3.replaceAll("%opponennt%", string2).replaceAll("%punishment-id", Integer.toString(this.Vulcan_s)).replaceAll("%category%", LogUtil.capitalize(objectArray14Arg0, objectArray14Arg1)).replaceAll("%complex-type%", this.Vulcan_c.getCheckInfo(objectArray16Arg0).complexType()).replaceAll("%description%", this.Vulcan_c.getCheckInfo(objectArray18Arg0).description()).replaceAll("%check%", this.Vulcan_c.getCheckInfo(objectArray20Arg0).name()).replaceAll("%type%", Character.toString(this.Vulcan_c.getCheckInfo(objectArray22Arg0).type()));
                objectArray24Arg1 = (int)((short)n3);
                objectArray24Arg0 = n2;
                
                me.frep.vulcan.spigot.punishment.PunishmentManager objectArray27Arg0 = null;
                org.bukkit.entity.Player objectArray27Arg1 = null;
                java.lang.String objectArray27Arg2 = null;
                java.lang.Long objectArray27Arg3 = null;
                objectArray27Arg3 = l5;
                objectArray27Arg2 = (stringBuilder + ColorUtil.translate(objectArray24Arg0, objectArray24Arg1, objectArray24Arg2, objectArray24Arg3) + "#VULCAN#" + this.Vulcan_c.getDisplayName() + "#VULCAN#" + this.Vulcan_c.getDisplayType() + "#VULCAN#" + this.Vulcan_c.getVl() + "#VULCAN#" + this.Vulcan_x.getPlayer().getName() + "#VULCAN#" + this.Vulcan_c.getMaxVl());
                objectArray27Arg1 = player;
                objectArray27Arg0 = this.Vulcan_o;
                
                PunishmentManager.method_bedf6ee754da(objectArray27Arg0, objectArray27Arg1, objectArray27Arg2, objectArray27Arg3);
            } else if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                String string4;
                
                Player player = this.Vulcan_x.getPlayer();

                java.lang.Long objectArray33Arg0 = null;
                objectArray33Arg0 = l3;
                
                java.lang.Double objectArray35Arg0 = null;
                objectArray35Arg0 = ServerUtil.getTPS(objectArray33Arg0);
                
                String string5 = string.replace("%player%", this.Vulcan_x.getPlayer().getName()).replaceAll("%client-version%", this.Vulcan_x.getUser().getClientVersion().getReleaseName()).replaceAll("%client-brand%", this.Vulcan_x.getClientBrand()).replaceAll("%ping%", Integer.toString(this.Vulcan_x.getConnectionProcessor().getKeepAlivePing())).replaceAll("%tps%", MathUtil.trim(objectArray35Arg0)).replaceAll("%server-name%", Config.SERVER_NAME);

                if (this.Vulcan_x.getCombatProcessor().getTrackedPlayer() == null) {
                    string4 = "None";
                } else {

                    string4 = this.Vulcan_x.getCombatProcessor().getTrackedPlayer().getName();
                }
                java.lang.String objectArray41Arg0 = null;
                java.lang.Long objectArray41Arg1 = null;
                objectArray41Arg1 = l4;
                objectArray41Arg0 = this.Vulcan_c.getCategory().toLowerCase();
                
                java.lang.Long objectArray43Arg0 = null;
                objectArray43Arg0 = l6;
                
                java.lang.Long objectArray45Arg0 = null;
                objectArray45Arg0 = l6;
                
                java.lang.Long objectArray47Arg0 = null;
                objectArray47Arg0 = l6;
                
                java.lang.Long objectArray49Arg0 = null;
                objectArray49Arg0 = l6;
                
                java.lang.Integer objectArray51Arg0 = null;
                java.lang.Integer objectArray51Arg1 = null;
                java.lang.Object objectArray51Arg2 = null;
                java.lang.Integer objectArray51Arg3 = null;
                objectArray51Arg3 = (int)((short)n4);
                objectArray51Arg2 = PlaceholderAPI.setPlaceholders(player, string5.replaceAll("%opponennt%", string4).replaceAll("%punishment-id", Integer.toString(this.Vulcan_s)).replaceAll("%category%", LogUtil.capitalize(objectArray41Arg0, objectArray41Arg1)).replaceAll("%complex-type%", this.Vulcan_c.getCheckInfo(objectArray43Arg0).complexType()).replaceAll("%description%", this.Vulcan_c.getCheckInfo(objectArray45Arg0).description()).replaceAll("%check%", this.Vulcan_c.getCheckInfo(objectArray47Arg0).name()).replaceAll("%type%", Character.toString(this.Vulcan_c.getCheckInfo(objectArray49Arg0).type())));
                objectArray51Arg1 = (int)((short)n3);
                objectArray51Arg0 = n2;
                
                java.lang.String objectArray53Arg0 = null;
                java.lang.Long objectArray53Arg1 = null;
                objectArray53Arg1 = l7;
                objectArray53Arg0 = ColorUtil.translate(objectArray51Arg0, objectArray51Arg1, (String)objectArray51Arg2, objectArray51Arg3);
                
                ServerUtil.dispatchCommand(objectArray53Arg0, objectArray53Arg1);
            } else {
                String string6;

                java.lang.Long objectArray58Arg0 = null;
                objectArray58Arg0 = l3;
                
                java.lang.Double objectArray60Arg0 = null;
                objectArray60Arg0 = ServerUtil.getTPS(objectArray58Arg0);
                
                String string7 = string.replace("%player%", this.Vulcan_x.getUsername()).replaceAll("%client-version%", this.Vulcan_x.getUser().getClientVersion().getReleaseName()).replaceAll("%client-brand%", this.Vulcan_x.getClientBrand()).replaceAll("%server-name%", Config.SERVER_NAME).replaceAll("%ping%", Integer.toString(this.Vulcan_x.getConnectionProcessor().getKeepAlivePing())).replaceAll("%tps%", MathUtil.trim(objectArray60Arg0));

                if (this.Vulcan_x.getCombatProcessor().getTrackedPlayer() == null) {
                    string6 = "None";
                } else {

                    string6 = this.Vulcan_x.getCombatProcessor().getTrackedPlayer().getName();
                }
                stringArray = c;
                java.lang.String objectArray66Arg0 = null;
                java.lang.Long objectArray66Arg1 = null;
                objectArray66Arg1 = l4;
                objectArray66Arg0 = this.Vulcan_c.getCategory().toLowerCase();
                
                java.lang.Long objectArray68Arg0 = null;
                objectArray68Arg0 = l6;
                
                java.lang.Long objectArray70Arg0 = null;
                objectArray70Arg0 = l6;
                
                java.lang.Long objectArray72Arg0 = null;
                objectArray72Arg0 = l6;
                
                java.lang.Long objectArray74Arg0 = null;
                objectArray74Arg0 = l6;
                
                java.lang.Integer objectArray76Arg0 = null;
                java.lang.Integer objectArray76Arg1 = null;
                java.lang.String objectArray76Arg2 = null;
                java.lang.Integer objectArray76Arg3 = null;
                objectArray76Arg3 = (int)((short)n4);
                objectArray76Arg2 = string7.replaceAll("%opponennt%", string6).replaceAll("%punishment-id", Integer.toString(this.Vulcan_s)).replaceAll("%category%", LogUtil.capitalize(objectArray66Arg0, objectArray66Arg1)).replaceAll("%complex-type%", this.Vulcan_c.getCheckInfo(objectArray68Arg0).complexType()).replaceAll("%description%", this.Vulcan_c.getCheckInfo(objectArray70Arg0).description()).replaceAll("%check%", this.Vulcan_c.getCheckInfo(objectArray72Arg0).name()).replaceAll("%type%", Character.toString(this.Vulcan_c.getCheckInfo(objectArray74Arg0).type()));
                objectArray76Arg1 = (int)((short)n3);
                objectArray76Arg0 = n2;
                
                java.lang.String objectArray78Arg0 = null;
                java.lang.Long objectArray78Arg1 = null;
                objectArray78Arg1 = l7;
                objectArray78Arg0 = ColorUtil.translate(objectArray76Arg0, objectArray76Arg1, objectArray76Arg2, objectArray76Arg3);
                
                ServerUtil.dispatchCommand(objectArray78Arg0, objectArray78Arg1);
            }
        })));
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

}

