package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$ConstructorAccess;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;

class DiscordWebhook$EmbedObject$Author {
   private String name;
   private String url;
   private String iconUrl;
   final DiscordWebhook$EmbedObject owner;

   private DiscordWebhook$EmbedObject$Author(DiscordWebhook$EmbedObject owner2, String name2, String url2, String iconUrl2) {
      this.owner = owner2;
      this.name = name2;
      this.url = url2;
      this.iconUrl = iconUrl2;
   }

   private String getName() {
      return this.name;
   }

   private String getUrl() {
      return this.url;
   }

   private String getIconUrl() {
      return this.iconUrl;
   }

   static String access$getName(DiscordWebhook$EmbedObject$Author discordWebhook$EmbedObject$Author) {

      return discordWebhook$EmbedObject$Author.getName();
   }

   static String access$getUrl(DiscordWebhook$EmbedObject$Author discordWebhook$EmbedObject$Author2) {

      return discordWebhook$EmbedObject$Author2.getUrl();
   }

   static String access$getIconUrl(DiscordWebhook$EmbedObject$Author discordWebhook$EmbedObject$Author3) {

      return discordWebhook$EmbedObject$Author3.getIconUrl();
   }

   DiscordWebhook$EmbedObject$Author(DiscordWebhook$EmbedObject discordWebhook$EmbedObject, String var2, String var3, String var4, DiscordWebhook$ConstructorAccess discordWebhook$ConstructorAccess) {
      this(discordWebhook$EmbedObject, var2, var3, var4);
   }
}
