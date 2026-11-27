package org.apache.commons.lang.text;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;

public class CompositeFormat extends Format {
   private static final long serialVersionUID = -4329119827877627683L;
   private final Format parser;
   private final Format formatter;

   public CompositeFormat(Format parser2, Format formatter2) {
      this.parser = parser2;
      this.formatter = formatter2;
   }

   public StringBuffer format(Object var1, StringBuffer stringBuffer, FieldPosition fieldPosition) {
      return this.formatter.format(var1, stringBuffer, fieldPosition);
   }

   public Object parseObject(String var1, ParsePosition parsePosition) {
      return this.parser.parseObject(var1, parsePosition);
   }

   public Format getParser() {
      return this.parser;
   }

   public Format getFormatter() {
      return this.formatter;
   }

   public String reformat(String var1) throws java.text.ParseException {
      
      return this.format(this.parseObject(var1));
   }
}
