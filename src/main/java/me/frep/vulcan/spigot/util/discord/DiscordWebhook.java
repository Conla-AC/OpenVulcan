package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Thumbnail;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Field;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Author;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Footer;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$JSONObject;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject$Image;

import java.awt.Color;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class DiscordWebhook {
   private final String url;
   private String content;
   private String username;
   private String avatarUrl;
   private boolean tts;
   private List<DiscordWebhook$EmbedObject> embeds = new ArrayList<>();
   private static AbstractCheck[] Vulcan_P = null;
   private static final long a = 37598849684406L;
   private static final String[] b = new String[]{
      "title",
      "text",
      "name",
      "embeds",
      "url",
      "name",
      "avatar_url",
      "tts",
      "Set content or add at least one EmbedObject",
      "color",
      "username",
      "thumbnail",
      "fields",
      "application/json",
      "VulcanWebhook",
      "icon_url",
      "POST",
      "inline",
      "icon_url",
      "description",
      "User-Agent",
      "footer",
      "Content-Type",
      "content",
      "url",
      "author",
      "image",
      "value"
   };

   public DiscordWebhook(String url2) {
      this.url = url2;
   }

   public void setContent(String content2) {
      this.content = content2;
   }

   public void setUsername(String username2) {
      this.username = username2;
   }

   public void setAvatarUrl(String avatarUrl2) {
      this.avatarUrl = avatarUrl2;
   }

   public void setTts(boolean tts2) {
      this.tts = tts2;
   }

   public void addEmbed(DiscordWebhook$EmbedObject discordWebhook$EmbedObject) {
      this.embeds.add(discordWebhook$EmbedObject);
   }

   public void execute(long var1) throws java.io.IOException, java.net.MalformedURLException, java.net.ProtocolException {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 17231255001014L;
      if (this.content == null && this.embeds.isEmpty()) {
         throw new IllegalArgumentException("Set content or add at least one EmbedObject");
      }

      DiscordWebhook$JSONObject discordWebhook$JSONObject = new DiscordWebhook$JSONObject(this, null);

      final java.lang.String var27Arg0 = "content";
      final java.lang.String content3 = this.content;
      final java.lang.Long var27Arg2 = xorValue;
      discordWebhook$JSONObject.put("content", ((java.lang.Object) content3), var27Arg2);
      final java.lang.String var28Arg0 = "username";
      final java.lang.String username3 = this.username;
      final java.lang.Long var28Arg2 = xorValue;
      discordWebhook$JSONObject.put("username", ((java.lang.Object) username3), var28Arg2);
      final java.lang.String var29Arg0 = "avatar_url";
      final java.lang.String avatarUrl3 = this.avatarUrl;
      final java.lang.Long var29Arg2 = xorValue;
      discordWebhook$JSONObject.put("avatar_url", ((java.lang.Object) avatarUrl3), var29Arg2);
      final java.lang.String var30Arg0 = "tts";
      final java.lang.Boolean tts3 = this.tts;
      final java.lang.Long var30Arg2 = xorValue;
      discordWebhook$JSONObject.put("tts", ((java.lang.Object) tts3), var30Arg2);
      if (!this.embeds.isEmpty()) {
         ArrayList arrayList = new ArrayList();

         for (DiscordWebhook$EmbedObject discordWebhook$EmbedObject2 : ((java.lang.Iterable<DiscordWebhook$EmbedObject>) (java.lang.Iterable<?>) this.embeds)) {
            DiscordWebhook$JSONObject discordWebhook$JSONObject2 = new DiscordWebhook$JSONObject(this, null);

            final java.lang.String var32Arg0 = "title";
            final java.lang.String title2 = discordWebhook$EmbedObject2.getTitle();
            final java.lang.Long var32Arg2 = xorValue;
            discordWebhook$JSONObject2.put("title", ((java.lang.Object) title2), var32Arg2);

            final java.lang.String var34Arg0 = "description";
            final java.lang.String description2 = discordWebhook$EmbedObject2.getDescription();
            final java.lang.Long var34Arg2 = xorValue;
            discordWebhook$JSONObject2.put("description", ((java.lang.Object) description2), var34Arg2);

            final java.lang.String var36Arg0 = "url";
            final java.lang.String url3 = discordWebhook$EmbedObject2.getUrl();
            final java.lang.Long var36Arg2 = xorValue;
            discordWebhook$JSONObject2.put("url", ((java.lang.Object) url3), var36Arg2);

            if (discordWebhook$EmbedObject2.getColor() != null) {
               Color color2 = discordWebhook$EmbedObject2.getColor();
               int red = color2.getRed();
               red = (red << 8) + color2.getGreen();
               red = (red << 8) + color2.getBlue();

               final java.lang.String var39Arg0 = "color";
               final java.lang.Integer red2 = red;
               final java.lang.Long var39Arg2 = xorValue;
               discordWebhook$JSONObject2.put("color", ((java.lang.Object) red2), var39Arg2);
            }

            DiscordWebhook$EmbedObject$Footer footer2 = discordWebhook$EmbedObject2.getFooter();

            DiscordWebhook$EmbedObject$Image image2 = discordWebhook$EmbedObject2.getImage();

            DiscordWebhook$EmbedObject$Thumbnail thumbnail2 = discordWebhook$EmbedObject2.getThumbnail();

            DiscordWebhook$EmbedObject$Author author2 = discordWebhook$EmbedObject2.getAuthor();

            List<DiscordWebhook$EmbedObject$Field> fields2 = discordWebhook$EmbedObject2.getFields();
            if (footer2 != null) {
               DiscordWebhook$JSONObject discordWebhook$JSONObject3 = new DiscordWebhook$JSONObject(this, null);

               final java.lang.String var46Arg0 = "text";
               final java.lang.String var46Arg1 = DiscordWebhook$EmbedObject$Footer.access$getText(footer2);
               final java.lang.Long var46Arg2 = xorValue;
               discordWebhook$JSONObject3.put("text", ((java.lang.Object) var46Arg1), var46Arg2);

               final java.lang.String var48Arg0 = "icon_url";
               final java.lang.String var48Arg1 = DiscordWebhook$EmbedObject$Footer.access$getIconUrl(footer2);
               final java.lang.Long var48Arg2 = xorValue;
               discordWebhook$JSONObject3.put("icon_url", ((java.lang.Object) var48Arg1), var48Arg2);
               final java.lang.String var49Arg0 = "footer";

               final java.lang.Long var49Arg2 = xorValue;
               discordWebhook$JSONObject2.put("footer", ((java.lang.Object) discordWebhook$JSONObject3), var49Arg2);
            }

            if (image2 != null) {
               DiscordWebhook$JSONObject discordWebhook$JSONObject4 = new DiscordWebhook$JSONObject(this, null);

               final java.lang.String var51Arg0 = "url";
               final java.lang.String var51Arg1 = DiscordWebhook$EmbedObject$Image.access$getUrl(image2);
               final java.lang.Long var51Arg2 = xorValue;
               discordWebhook$JSONObject4.put("url", ((java.lang.Object) var51Arg1), var51Arg2);
               final java.lang.String var52Arg0 = "image";

               final java.lang.Long var52Arg2 = xorValue;
               discordWebhook$JSONObject2.put("image", ((java.lang.Object) discordWebhook$JSONObject4), var52Arg2);
            }

            if (thumbnail2 != null) {
               DiscordWebhook$JSONObject discordWebhook$JSONObject5 = new DiscordWebhook$JSONObject(this, null);

               final java.lang.String var54Arg0 = "url";
               final java.lang.String var54Arg1 = DiscordWebhook$EmbedObject$Thumbnail.access$getUrl(thumbnail2);
               final java.lang.Long var54Arg2 = xorValue;
               discordWebhook$JSONObject5.put("url", ((java.lang.Object) var54Arg1), var54Arg2);
               final java.lang.String var55Arg0 = "thumbnail";

               final java.lang.Long var55Arg2 = xorValue;
               discordWebhook$JSONObject2.put("thumbnail", ((java.lang.Object) discordWebhook$JSONObject5), var55Arg2);
            }

            if (author2 != null) {
               DiscordWebhook$JSONObject discordWebhook$JSONObject6 = new DiscordWebhook$JSONObject(this, null);

               final java.lang.String var57Arg0 = "name";
               final java.lang.String var57Arg1 = DiscordWebhook$EmbedObject$Author.access$getName(author2);
               final java.lang.Long var57Arg2 = xorValue;
               discordWebhook$JSONObject6.put("name", ((java.lang.Object) var57Arg1), var57Arg2);

               final java.lang.String var59Arg0 = "url";
               final java.lang.String var59Arg1 = DiscordWebhook$EmbedObject$Author.access$getUrl(author2);
               final java.lang.Long var59Arg2 = xorValue;
               discordWebhook$JSONObject6.put("url", ((java.lang.Object) var59Arg1), var59Arg2);

               final java.lang.String var61Arg0 = "icon_url";
               final java.lang.String var61Arg1 = DiscordWebhook$EmbedObject$Author.access$getIconUrl(author2);
               final java.lang.Long var61Arg2 = xorValue;
               discordWebhook$JSONObject6.put("icon_url", ((java.lang.Object) var61Arg1), var61Arg2);
               final java.lang.String var62Arg0 = "author";

               final java.lang.Long var62Arg2 = xorValue;
               discordWebhook$JSONObject2.put("author", ((java.lang.Object) discordWebhook$JSONObject6), var62Arg2);
            }

            ArrayList arrayList2 = new ArrayList();

            for (DiscordWebhook$EmbedObject$Field discordWebhook$EmbedObject$Field : ((java.lang.Iterable<DiscordWebhook$EmbedObject$Field>) (java.lang.Iterable<?>) fields2)) {
               DiscordWebhook$JSONObject discordWebhook$JSONObject7 = new DiscordWebhook$JSONObject(this, null);

               final java.lang.String var64Arg0 = "name";
               final java.lang.String var64Arg1 = DiscordWebhook$EmbedObject$Field.access$getName(discordWebhook$EmbedObject$Field);
               final java.lang.Long var64Arg2 = xorValue;
               discordWebhook$JSONObject7.put("name", ((java.lang.Object) var64Arg1), var64Arg2);

               final java.lang.String var66Arg0 = "value";
               final java.lang.String var66Arg1 = DiscordWebhook$EmbedObject$Field.access$getValue(discordWebhook$EmbedObject$Field);
               final java.lang.Long var66Arg2 = xorValue;
               discordWebhook$JSONObject7.put("value", ((java.lang.Object) var66Arg1), var66Arg2);

               final java.lang.String var68Arg0 = "inline";
               final java.lang.Boolean var68Arg1 = DiscordWebhook$EmbedObject$Field.access$isInline(discordWebhook$EmbedObject$Field);
               final java.lang.Long var68Arg2 = xorValue;
               discordWebhook$JSONObject7.put("inline", ((java.lang.Object) var68Arg1), var68Arg2);
               arrayList2.add(discordWebhook$JSONObject7);
            }

            final java.lang.String var69Arg0 = "fields";
            final java.lang.Object[] objectArray = arrayList2.toArray();
            final java.lang.Long var69Arg2 = xorValue;
            discordWebhook$JSONObject2.put("fields", ((java.lang.Object) objectArray), var69Arg2);
            arrayList.add(discordWebhook$JSONObject2);
         }

         final java.lang.String var70Arg0 = "embeds";
         final java.lang.Object[] objectArray2 = arrayList.toArray();
         final java.lang.Long var70Arg2 = xorValue;
         discordWebhook$JSONObject.put("embeds", ((java.lang.Object) objectArray2), var70Arg2);
      }

      HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(this.url).openConnection();

      httpsURLConnection.addRequestProperty("Content-Type", "application/json");
      httpsURLConnection.addRequestProperty("User-Agent", "VulcanWebhook");
      httpsURLConnection.setDoOutput(true);
      httpsURLConnection.setRequestMethod("POST");
      OutputStream outputStream = httpsURLConnection.getOutputStream();
      outputStream.write(discordWebhook$JSONObject.toString().getBytes());
      outputStream.flush();
      outputStream.close();
      httpsURLConnection.getInputStream().close();
      httpsURLConnection.disconnect();
   }

   public static void setDiscordWebhookControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_P = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c9cf22d89dc6(AbstractCheck[] abstractCheckArray) {
      setDiscordWebhookControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getDiscordWebhookControlState() {
      return Vulcan_P;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_e41b670430dd() {
      return getDiscordWebhookControlState();
   }

   private static IOException a(IOException ioException) {
      return ioException;
   }
}
