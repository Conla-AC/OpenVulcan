package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.PropertyModifier;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.PropertyModifier.Operation;
import java.util.ArrayList;
import me.frep.vulcan.spigot.check.AbstractCheck;

public final class AttributeValueUtil {
   private static AbstractCheck[] Vulcan_M = null;
   private static final long a = 129982191051576L;

   public static double method_b893f4b949d0(Property property, long var1) {
      ArrayList arrayList = new ArrayList<>(property.getModifiers());
      double value = property.getValue();

      for (PropertyModifier propertyModifier : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList)) {
         if (propertyModifier.getOperation() == Operation.ADDITION) {
            value += propertyModifier.getAmount();
         }
      }

      double value2 = value;

      for (PropertyModifier propertyModifier2 : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList)) {
         if (propertyModifier2.getOperation() == Operation.MULTIPLY_BASE) {
            value2 += value * propertyModifier2.getAmount();
         }
      }

      for (PropertyModifier propertyModifier3 : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList)) {
         if (propertyModifier3.getOperation() == Operation.MULTIPLY_TOTAL) {
            value2 *= 1.0 + propertyModifier3.getAmount();
         }
      }

      return value2;
   }

   public static double method_9ee3a36c73d8(Property property, long var1) {
      ArrayList arrayList2 = new ArrayList<>(property.getModifiers());
      arrayList2.removeIf(
         ((java.util.function.Predicate<com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.PropertyModifier>) (var0x -> var0x.getUUID().toString().equals("662a6b8d-da3e-4c1c-8813-96ea6097278d")
         || var0x.getUUID().toString().equals("19156c30-b575-3f85-a869-c0a29ccaa5fa")
         || var0x.getName().toString().toLowerCase().contains("sprint")))
      );

      double value = property.getValue();

      for (PropertyModifier propertyModifier : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList2)) {
         if (propertyModifier.getOperation() == Operation.ADDITION) {
            value += propertyModifier.getAmount();
         }
      }

      double value3 = value;

      for (PropertyModifier propertyModifier2 : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList2)) {
         if (propertyModifier2.getOperation() == Operation.MULTIPLY_BASE) {
            value3 += value * propertyModifier2.getAmount();
         }
      }

      for (PropertyModifier propertyModifier3 : ((java.lang.Iterable<PropertyModifier>) (java.lang.Iterable<?>) arrayList2)) {
         if (propertyModifier3.getOperation() == Operation.MULTIPLY_TOTAL) {
            value3 *= 1.0 + propertyModifier3.getAmount();
         }
      }

      return value3;
   }

   private AttributeValueUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setAttributeValueUtilControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_M = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_b192bfe927b7(AbstractCheck[] abstractCheckArray) {
      setAttributeValueUtilControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getAttributeValueUtilControlState() {
      return Vulcan_M;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_cf8b2fe6b225() {
      return getAttributeValueUtilControlState();
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
