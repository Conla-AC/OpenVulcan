package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$ConstructorAccess;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;

class DiscordWebhook$EmbedObject$Thumbnail {
   private String url;
   final DiscordWebhook$EmbedObject owner;

   private DiscordWebhook$EmbedObject$Thumbnail(DiscordWebhook$EmbedObject owner2, String url2) {
      this.owner = owner2;
      this.url = url2;
   }

   private String getUrl() {
      return this.url;
   }

   static String access$getUrl(DiscordWebhook$EmbedObject$Thumbnail discordWebhook$EmbedObject$Thumbnail) {

      return discordWebhook$EmbedObject$Thumbnail.getUrl();
   }

   DiscordWebhook$EmbedObject$Thumbnail(DiscordWebhook$EmbedObject discordWebhook$EmbedObject, String var2, DiscordWebhook$ConstructorAccess discordWebhook$ConstructorAccess) {
      this(discordWebhook$EmbedObject, var2);
   }
}
