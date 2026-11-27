package org.apache.commons.lang;

import java.io.File;
import java.io.PrintStream;

public class SystemUtils {
   private static final int JAVA_VERSION_TRIM_SIZE = 3;
   private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
   private static final String USER_HOME_KEY = "user.home";
   private static final String USER_DIR_KEY = "user.dir";
   private static final String JAVA_IO_TMPDIR_KEY = "java.io.tmpdir";
   private static final String JAVA_HOME_KEY = "java.home";
   public static final String AWT_TOOLKIT = getSystemProperty("awt.toolkit");
   public static final String FILE_ENCODING = getSystemProperty("file.encoding");
   public static final String FILE_SEPARATOR = getSystemProperty("file.separator");
   public static final String JAVA_AWT_FONTS = getSystemProperty("java.awt.fonts");
   public static final String JAVA_AWT_GRAPHICSENV = getSystemProperty("java.awt.graphicsenv");
   public static final String JAVA_AWT_HEADLESS = getSystemProperty("java.awt.headless");
   public static final String JAVA_AWT_PRINTERJOB = getSystemProperty("java.awt.printerjob");
   public static final String JAVA_CLASS_PATH = getSystemProperty("java.class.path");
   public static final String JAVA_CLASS_VERSION = getSystemProperty("java.class.version");
   public static final String JAVA_COMPILER = getSystemProperty("java.compiler");
   public static final String JAVA_ENDORSED_DIRS = getSystemProperty("java.endorsed.dirs");
   public static final String JAVA_EXT_DIRS = getSystemProperty("java.ext.dirs");
   public static final String JAVA_HOME = getSystemProperty("java.home");
   public static final String JAVA_IO_TMPDIR = getSystemProperty("java.io.tmpdir");
   public static final String JAVA_LIBRARY_PATH = getSystemProperty("java.library.path");
   public static final String JAVA_RUNTIME_NAME = getSystemProperty("java.runtime.name");
   public static final String JAVA_RUNTIME_VERSION = getSystemProperty("java.runtime.version");
   public static final String JAVA_SPECIFICATION_NAME = getSystemProperty("java.specification.name");
   public static final String JAVA_SPECIFICATION_VENDOR = getSystemProperty("java.specification.vendor");
   public static final String JAVA_SPECIFICATION_VERSION = getSystemProperty("java.specification.version");
   public static final String JAVA_UTIL_PREFS_PREFERENCES_FACTORY = getSystemProperty("java.util.prefs.PreferencesFactory");
   public static final String JAVA_VENDOR = getSystemProperty("java.vendor");
   public static final String JAVA_VENDOR_URL = getSystemProperty("java.vendor.url");
   public static final String JAVA_VERSION = getSystemProperty("java.version");
   public static final String JAVA_VM_INFO = getSystemProperty("java.vm.info");
   public static final String JAVA_VM_NAME = getSystemProperty("java.vm.name");
   public static final String JAVA_VM_SPECIFICATION_NAME = getSystemProperty("java.vm.specification.name");
   public static final String JAVA_VM_SPECIFICATION_VENDOR = getSystemProperty("java.vm.specification.vendor");
   public static final String JAVA_VM_SPECIFICATION_VERSION = getSystemProperty("java.vm.specification.version");
   public static final String JAVA_VM_VENDOR = getSystemProperty("java.vm.vendor");
   public static final String JAVA_VM_VERSION = getSystemProperty("java.vm.version");
   public static final String LINE_SEPARATOR = getSystemProperty("line.separator");
   public static final String OS_ARCH = getSystemProperty("os.arch");
   public static final String OS_NAME = getSystemProperty("os.name");
   public static final String OS_VERSION = getSystemProperty("os.version");
   public static final String PATH_SEPARATOR = getSystemProperty("path.separator");
   public static final String USER_COUNTRY;
   public static final String USER_DIR;
   public static final String USER_HOME;
   public static final String USER_LANGUAGE;
   public static final String USER_NAME;
   public static final String USER_TIMEZONE;
   public static final String JAVA_VERSION_TRIMMED;
   public static final float JAVA_VERSION_FLOAT;
   public static final int JAVA_VERSION_INT;
   public static final boolean IS_JAVA_1_1;
   public static final boolean IS_JAVA_1_2;
   public static final boolean IS_JAVA_1_3;
   public static final boolean IS_JAVA_1_4;
   public static final boolean IS_JAVA_1_5;
   public static final boolean IS_JAVA_1_6;
   public static final boolean IS_JAVA_1_7;
   public static final boolean IS_OS_AIX;
   public static final boolean IS_OS_HP_UX;
   public static final boolean IS_OS_IRIX;
   public static final boolean IS_OS_LINUX;
   public static final boolean IS_OS_MAC;
   public static final boolean IS_OS_MAC_OSX;
   public static final boolean IS_OS_OS2;
   public static final boolean IS_OS_SOLARIS;
   public static final boolean IS_OS_SUN_OS;
   public static final boolean IS_OS_UNIX;
   public static final boolean IS_OS_WINDOWS;
   public static final boolean IS_OS_WINDOWS_2000;
   public static final boolean IS_OS_WINDOWS_95;
   public static final boolean IS_OS_WINDOWS_98;
   public static final boolean IS_OS_WINDOWS_ME;
   public static final boolean IS_OS_WINDOWS_NT;
   public static final boolean IS_OS_WINDOWS_XP;
   public static final boolean IS_OS_WINDOWS_VISTA;
   public static final boolean IS_OS_WINDOWS_7;
   private static final long a = 107729071185698L;

   public static File getJavaHome() {
      return new File(System.getProperty("java.home"));
   }

   public static File getJavaIoTmpDir() {
      return new File(System.getProperty("java.io.tmpdir"));
   }

   /** @deprecated */
   public static float getJavaVersion() {
      return JAVA_VERSION_FLOAT;
   }

   private static float getJavaVersionAsFloat(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue = var5 ^ 35468535944534L;
      long xorValue2 = var5 ^ 75115226433345L;
      String javA_VERSION = JAVA_VERSION;

      java.lang.Integer var10004Arg1 = new Integer(3);

      return toVersionFloat(toJavaVersionIntArray(javA_VERSION, var10004Arg1, xorValue2), xorValue);
   }

   private static int getJavaVersionAsInt(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue3 = var5 ^ 79330927444951L;
      long xorValue4 = var5 ^ 74247789028233L;
      String javA_VERSION2 = JAVA_VERSION;

      java.lang.Integer var10004Arg1_ = new Integer(3);

      return toVersionInt(xorValue3, toJavaVersionIntArray(javA_VERSION2, var10004Arg1_, xorValue4));
   }

   private static boolean getJavaVersionMatches(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue5 = var6 ^ 41561574969942L;

      return isJavaVersionMatch(JAVA_VERSION_TRIMMED, var0, xorValue5);
   }

   private static String getJavaVersionTrimmed(long var0) {
      if (JAVA_VERSION != null) {
         for (int var7 = 0; var7 < JAVA_VERSION.length(); var7++) {
            char var8 = JAVA_VERSION.charAt(var7);
            if (var8 >= '0' && var8 <= '9') {
               return JAVA_VERSION.substring(var7);
            }
         }
      }

      return null;
   }

   private static boolean getOSMatches(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue6 = var9 ^ 134241001439181L;
      int var11 = (int)((var9 ^ 134241001439181L) >>> 48);
      int var12 = (int)(xorValue6 << 16 >>> 32);
      int var13 = (int)(xorValue6 << 48 >>> 48);
      String oS_NAME = OS_NAME;
      String oS_VERSION = OS_VERSION;
      short var10003 = (short)var11;

      final int var10008Arg6 = (int)((char)var13);
      java.lang.Integer var10008Arg5 = new Integer(var12);

      java.lang.Integer var10008Arg3 = new Integer(var10003);

      return isOSMatch(
         oS_NAME, oS_VERSION, var2, var10008Arg3, var3, var10008Arg5, var10008Arg6
      );
   }

   private static boolean getOSMatchesName(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue7 = var6 ^ 80700478558811L;

      return isOSNameMatch(OS_NAME, xorValue7, var2);
   }

   private static String getSystemProperty(String var0) {
      try {
         return System.getProperty(var0);
      } catch (SecurityException securityException) {
         PrintStream err2 = System.err;
         StringBuffer stringBuffer = new StringBuffer();

         err2.println(
            stringBuffer.append("Caught a SecurityException reading the system property '")
            .append(var0)
            .append("'; the SystemUtils property value will default to null.")
            .toString()
         );
         return null;
      }
   }

   public static File getUserDir() {
      return new File(System.getProperty("user.dir"));
   }

   public static File getUserHome() {
      return new File(System.getProperty("user.home"));
   }

   public static boolean isJavaAwtHeadless(long var0) {
      return JAVA_AWT_HEADLESS != null ? JAVA_AWT_HEADLESS.equals(Boolean.TRUE.toString()) : false;
   }

   public static boolean method_7790f1e1264b(long var0, float var2) {
      return JAVA_VERSION_FLOAT >= var2;
   }

   public static boolean isJavaVersionAtLeast(int var0, long var1) {
      return JAVA_VERSION_INT >= var0;
   }

   static boolean isJavaVersionMatch(String var0, String var1, long var2) {
      return var0 == null ? false : var0.startsWith(var1);
   }

   static boolean isOSMatch(String var0, String var1, String var2, int var3, String var4, int var5, int var6) {
      return var0 != null && var1 != null ? var0.startsWith(var2) && var1.startsWith(var4) : false;
   }

   static boolean isOSNameMatch(String var0, long var1, String var3) {
      return var0 == null ? false : var0.startsWith(var3);
   }

   static float toJavaVersionFloat(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue8 = var6 ^ 137337668107807L;
      long xorValue9 = var6 ^ 27467992804360L;

      java.lang.Integer var10004Arg1__ = new Integer(3);

      return toVersionFloat(toJavaVersionIntArray(var2, var10004Arg1__, xorValue9), xorValue8);
   }

   static int toJavaVersionInt(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 29326384493372L;
      long xorValue11 = var7 ^ 18750056026978L;

      java.lang.Integer var10004Arg1___ = new Integer(3);

      return toVersionInt(xorValue10, toJavaVersionIntArray(var0, var10004Arg1___, xorValue11));
   }

   static int[] method_ce71113f15e4(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue12 = var6 ^ 48761778865870L;

      java.lang.Integer var10004Arg1____ = new Integer(Integer.MAX_VALUE);

      return toJavaVersionIntArray(var0, var10004Arg1____, xorValue12);
   }

   private static int[] toJavaVersionIntArray(String var0, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue13 = var8 ^ 108011495478036L;
      if (var0 == null) {
         return ArrayUtils.EMPTY_INT_ARRAY;
      }

      final java.lang.String var18Arg2 = "._- ";
      String[] stringArray = StringUtils.split(xorValue13, var0, "._- ");
      int[] intArray = new int[Math.min(var1, stringArray.length)];
      int var15 = 0;

      for (int var16 = 0; var16 < stringArray.length && var15 < var1; var16++) {
         String var17 = stringArray[var16];
         if (var17.length() > 0) {
            try {
               intArray[var15] = Integer.parseInt(var17);
               var15++;
            } catch (Exception exception2) {
            }
         }
      }

      if (intArray.length > var15) {
         int[] intArray2 = new int[var15];
         System.arraycopy(intArray, 0, intArray2, 0, var15);
         intArray = intArray2;
      }

      return intArray;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static float toVersionFloat(int[] intArray3, long var1) {
      java.lang.StringBuffer stringBuffer2;

      long var6 = var1;
      var6 = a ^ var6;
      if (intArray3 != null) {
         int var10000 = intArray3.length;
         if (var6 > 0L) {
            if (var10000 == 0) {
               return 0.0F;
            }

            var10000 = intArray3.length;
         }

         if (var6 >= 0L) {
            if (var10000 != 1) {
               StringBuffer stringBuffer3 = new StringBuffer();
               stringBuffer3.append(intArray3[0]);
               stringBuffer3.append('.');
               int var10 = 1;

               while (true) {
                  if (var10 >= intArray3.length) {
                     try {
                        stringBuffer2 = stringBuffer3;
                        break;
                     } catch (Exception exception3) {
                        return 0.0F;
                     }
                  }

                  stringBuffer2 = stringBuffer3.append(intArray3[var10]);
                  if (var6 <= 0L) {
                     break;
                  }

                  var10++;
               }

               try {
                  return Float.parseFloat(stringBuffer2.toString());
               } catch (Exception exception4) {
                  return 0.0F;
               }
            }

            var10000 = intArray3[0];
         }

         return var10000;
      }

      return 0.0F;
   }

   private static int toVersionInt(long var0, int[] intArray4) {
      long var7 = var0;

      var7 = a ^ var7;
      if (intArray4 == null) {
         return 0;
      }

      int var9 = 0;
      int length2 = intArray4.length;

      byte var10001 = 1;
      if (var7 > 0L) {
         if (length2 >= 1) {
            var9 = intArray4[0] * 100;
         }

         var10001 = 2;
      }

      if (var7 >= 0L) {
         if (length2 >= var10001) {
            var9 += intArray4[1] * 10;
         }

         var10001 = 3;
      }

      if (length2 >= var10001) {
         var9 += intArray4[2];
      }

      return var9;
   }

   static {
      boolean iS_OS_LINUX;
      long var10 = 78270407451693L;
      long var12 = 127803973413086L;
      long var14 = 6453984847136L;
      long var16 = 100041108358115L;
      long var18 = 127451663109142L;
      long var20 = 271970493765L;

      String useR_COUNTRY;
      if (getSystemProperty("user.country") == null) {
         useR_COUNTRY = getSystemProperty("user.region");
      } else {
         useR_COUNTRY = getSystemProperty("user.country");
      }

      {
         USER_COUNTRY = useR_COUNTRY;

         USER_DIR = getSystemProperty("user.dir");

         USER_HOME = getSystemProperty("user.home");

         USER_LANGUAGE = getSystemProperty("user.language");

         USER_NAME = getSystemProperty("user.name");

         USER_TIMEZONE = getSystemProperty("user.timezone");

         JAVA_VERSION_TRIMMED = getJavaVersionTrimmed(var14);

         JAVA_VERSION_FLOAT = getJavaVersionAsFloat(var12);

         JAVA_VERSION_INT = getJavaVersionAsInt(var18);
         final java.lang.String var69Arg0 = "1.1";
         final long var69Arg1 = var20;
         IS_JAVA_1_1 = getJavaVersionMatches("1.1", var69Arg1);
         final java.lang.String var70Arg0 = "1.2";
         final long var70Arg1 = var20;
         IS_JAVA_1_2 = getJavaVersionMatches("1.2", var70Arg1);
         final java.lang.String var71Arg0 = "1.3";
         final long var71Arg1 = var20;
         IS_JAVA_1_3 = getJavaVersionMatches("1.3", var71Arg1);
         final java.lang.String var72Arg0 = "1.4";
         final long var72Arg1 = var20;
         IS_JAVA_1_4 = getJavaVersionMatches("1.4", var72Arg1);
         final java.lang.String var73Arg0 = "1.5";
         final long var73Arg1 = var20;
         IS_JAVA_1_5 = getJavaVersionMatches("1.5", var73Arg1);
         final java.lang.String var74Arg0 = "1.6";
         final long var74Arg1 = var20;
         IS_JAVA_1_6 = getJavaVersionMatches("1.6", var74Arg1);
         final java.lang.String var75Arg0 = "1.7";
         final long var75Arg1 = var20;
         IS_JAVA_1_7 = getJavaVersionMatches("1.7", var75Arg1);
         final long var76Arg0 = var10;
         final java.lang.String var76Arg1 = "AIX";
         IS_OS_AIX = getOSMatchesName(var76Arg0, "AIX");
         final long var77Arg0 = var10;
         final java.lang.String var77Arg1 = "HP-UX";
         IS_OS_HP_UX = getOSMatchesName(var77Arg0, "HP-UX");
         final long var78Arg0 = var10;
         final java.lang.String var78Arg1 = "Irix";
         IS_OS_IRIX = getOSMatchesName(var78Arg0, "Irix");
         final long var79Arg0 = var10;
         final java.lang.String var79Arg1 = "Linux";
         if (!getOSMatchesName(var79Arg0, "Linux")) {
            final long var80Arg0 = var10;
            final java.lang.String var80Arg1 = "LINUX";
            iS_OS_LINUX = (getOSMatchesName(var80Arg0, "LINUX"));
         } else { iS_OS_LINUX = true; }
      }

      IS_OS_LINUX = iS_OS_LINUX;
      final long var81Arg0 = var10;
      final java.lang.String var81Arg1 = "Mac";
      IS_OS_MAC = getOSMatchesName(var81Arg0, "Mac");
      final long var82Arg0 = var10;
      final java.lang.String var82Arg1 = "Mac OS X";
      IS_OS_MAC_OSX = getOSMatchesName(var82Arg0, "Mac OS X");
      final long var83Arg0 = var10;
      final java.lang.String var83Arg1 = "OS/2";
      IS_OS_OS2 = getOSMatchesName(var83Arg0, "OS/2");
      final long var84Arg0 = var10;
      final java.lang.String var84Arg1 = "Solaris";
      IS_OS_SOLARIS = getOSMatchesName(var84Arg0, "Solaris");
      final long var85Arg0 = var10;
      final java.lang.String var85Arg1 = "SunOS";
      IS_OS_SUN_OS = getOSMatchesName(var85Arg0, "SunOS");
      IS_OS_UNIX = IS_OS_AIX || IS_OS_HP_UX || IS_OS_IRIX || IS_OS_LINUX || IS_OS_MAC_OSX || IS_OS_SOLARIS || IS_OS_SUN_OS;

      final long var86Arg0 = var10;
      final java.lang.String var86Arg1 = "Windows";
      IS_OS_WINDOWS = getOSMatchesName(var86Arg0, "Windows");
      final long var87Arg0 = var16;
      final java.lang.String var87Arg1 = "Windows";
      final java.lang.String var87Arg2 = "5.0";
      IS_OS_WINDOWS_2000 = getOSMatches(var87Arg0, "Windows", "5.0");
      final long var88Arg0 = var16;
      final java.lang.String var88Arg1 = "Windows 9";
      final java.lang.String var88Arg2 = "4.0";
      IS_OS_WINDOWS_95 = getOSMatches(var88Arg0, "Windows 9", "4.0");
      final long var89Arg0 = var16;
      final java.lang.String var89Arg1 = "Windows 9";
      final java.lang.String var89Arg2 = "4.1";
      IS_OS_WINDOWS_98 = getOSMatches(var89Arg0, "Windows 9", "4.1");
      final long var90Arg0 = var16;
      final java.lang.String var90Arg1 = "Windows";
      final java.lang.String var90Arg2 = "4.9";
      IS_OS_WINDOWS_ME = getOSMatches(var90Arg0, "Windows", "4.9");
      final long var91Arg0 = var10;
      final java.lang.String var91Arg1 = "Windows NT";
      IS_OS_WINDOWS_NT = getOSMatchesName(var91Arg0, "Windows NT");
      final long var92Arg0 = var16;
      final java.lang.String var92Arg1 = "Windows";
      final java.lang.String var92Arg2 = "5.1";
      IS_OS_WINDOWS_XP = getOSMatches(var92Arg0, "Windows", "5.1");
      final long var93Arg0 = var16;
      final java.lang.String var93Arg1 = "Windows";
      final java.lang.String var93Arg2 = "6.0";
      IS_OS_WINDOWS_VISTA = getOSMatches(var93Arg0, "Windows", "6.0");
      final long var94Arg0 = var16;
      final java.lang.String var94Arg1 = "Windows";
      final java.lang.String var94Arg2 = "6.1";
      IS_OS_WINDOWS_7 = getOSMatches(var94Arg0, "Windows", "6.1");
   }

   private static Exception a(Exception exception5) {
      return exception5;
   }
}
