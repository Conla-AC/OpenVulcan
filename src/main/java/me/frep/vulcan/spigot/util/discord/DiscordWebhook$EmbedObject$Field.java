package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$ConstructorAccess;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;

class DiscordWebhook$EmbedObject$Field {
   private String name;
   private String value;
   private boolean inline;
   final DiscordWebhook$EmbedObject owner;

   private DiscordWebhook$EmbedObject$Field(DiscordWebhook$EmbedObject owner2, String name2, String value2, boolean inline2) {
      this.owner = owner2;
      this.name = name2;
      this.value = value2;
      this.inline = inline2;
   }

   private String getName() {
      return this.name;
   }

   private String getValue() {
      return this.value;
   }

   private boolean isInline() {
      return this.inline;
   }

   static String access$getName(DiscordWebhook$EmbedObject$Field discordWebhook$EmbedObject$Field) {

      return discordWebhook$EmbedObject$Field.getName();
   }

   static String access$getValue(DiscordWebhook$EmbedObject$Field discordWebhook$EmbedObject$Field2) {

      return discordWebhook$EmbedObject$Field2.getValue();
   }

   static boolean access$isInline(DiscordWebhook$EmbedObject$Field discordWebhook$EmbedObject$Field3) {

      return discordWebhook$EmbedObject$Field3.isInline();
   }

   DiscordWebhook$EmbedObject$Field(DiscordWebhook$EmbedObject discordWebhook$EmbedObject, String var2, String var3, boolean var4, DiscordWebhook$ConstructorAccess discordWebhook$ConstructorAccess) {
      this(discordWebhook$EmbedObject, var2, var3, var4);
   }
}
