package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Thumbnail;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Field;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Author;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Footer;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Image;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class DiscordWebhook$EmbedObject {
   private String title;
   private String description;
   private String url;
   private Color color;
   private DiscordWebhook$EmbedObject$Footer footer;
   private DiscordWebhook$EmbedObject$Thumbnail thumbnail;
   private DiscordWebhook$EmbedObject$Image image;
   private DiscordWebhook$EmbedObject$Author author;
   private List<DiscordWebhook$EmbedObject$Field> fields = new ArrayList<>();

   public String getTitle() {
      return this.title;
   }

   public String getDescription() {
      return this.description;
   }

   public String getUrl() {
      return this.url;
   }

   public Color getColor() {
      return this.color;
   }

   public DiscordWebhook$EmbedObject$Footer getFooter() {
      return this.footer;
   }

   public DiscordWebhook$EmbedObject$Thumbnail getThumbnail() {
      return this.thumbnail;
   }

   public DiscordWebhook$EmbedObject$Image getImage() {
      return this.image;
   }

   public DiscordWebhook$EmbedObject$Author getAuthor() {
      return this.author;
   }

   public List<DiscordWebhook$EmbedObject$Field> getFields() {
      return this.fields;
   }

   public DiscordWebhook$EmbedObject setTitle(String title2) {
      
      this.title = title2;
      return this;
   }

   public DiscordWebhook$EmbedObject setDescription(String description2) {
      
      this.description = description2;
      return this;
   }

   public DiscordWebhook$EmbedObject setUrl(String url2) {
      
      this.url = url2;
      return this;
   }

   public DiscordWebhook$EmbedObject setColor(Color color2) {
      
      this.color = color2;
      return this;
   }

   public DiscordWebhook$EmbedObject setFooter(String var1, String var2) {
      
      this.footer = new DiscordWebhook$EmbedObject$Footer(this, var1, var2, null);
      return this;
   }

   public DiscordWebhook$EmbedObject setThumbnail(String var1) {
      
      this.thumbnail = new DiscordWebhook$EmbedObject$Thumbnail(this, var1, null);
      return this;
   }

   public DiscordWebhook$EmbedObject setImage(String var1) {
      
      this.image = new DiscordWebhook$EmbedObject$Image(this, var1, null);
      return this;
   }

   public DiscordWebhook$EmbedObject setAuthor(String var1, String var2, String var3) {
      
      this.author = new DiscordWebhook$EmbedObject$Author(this, var1, var2, var3, null);
      return this;
   }

   public DiscordWebhook$EmbedObject addField(String var1, String var2, boolean var3) {
      
      this.fields.add(new DiscordWebhook$EmbedObject$Field(this, var1, var2, var3, null));
      return this;
   }
}
