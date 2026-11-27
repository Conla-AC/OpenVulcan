package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$ConstructorAccess;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;

class DiscordWebhook$EmbedObject$Footer {
   private String text;
   private String iconUrl;
   final DiscordWebhook$EmbedObject owner;

   private DiscordWebhook$EmbedObject$Footer(DiscordWebhook$EmbedObject owner2, String text2, String iconUrl2) {
      this.owner = owner2;
      this.text = text2;
      this.iconUrl = iconUrl2;
   }

   private String getText() {
      return this.text;
   }

   private String getIconUrl() {
      return this.iconUrl;
   }

   static String access$getText(DiscordWebhook$EmbedObject$Footer discordWebhook$EmbedObject$Footer) {

      return discordWebhook$EmbedObject$Footer.getText();
   }

   static String access$getIconUrl(DiscordWebhook$EmbedObject$Footer discordWebhook$EmbedObject$Footer2) {

      return discordWebhook$EmbedObject$Footer2.getIconUrl();
   }

   DiscordWebhook$EmbedObject$Footer(DiscordWebhook$EmbedObject discordWebhook$EmbedObject, String var2, String var3, DiscordWebhook$ConstructorAccess discordWebhook$ConstructorAccess) {
      this(discordWebhook$EmbedObject, var2, var3);
   }
}
