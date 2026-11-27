package org.apache.commons.lang;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

public class SerializationUtils {
   private static final long a = 112515881240629L;
   
   public static Object clone(long var0, Serializable serializable) {
      long var6 = var0;
      
      var6 = a ^ var6;
      long xorValue = var6 ^ 73573135421663L;
      long xorValue2 = var6 ^ 51441572299214L;
      
      return method_605daa510e66(xorValue2, method_579b2a496263(serializable, xorValue));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void serialize(Serializable serializable2, long var1, OutputStream outputStream) {
      
      if (outputStream == null) {
         throw new IllegalArgumentException("The OutputStream must not be null");
      }

      ObjectOutputStream objectOutputStream = null;
      boolean var19 = false /* VF: Semaphore variable */;

      try {
         var19 = true;
         objectOutputStream = new ObjectOutputStream(outputStream);
         objectOutputStream.writeObject(serializable2);
         var19 = false;
      } catch (IOException ioException) {
         throw new SerializationException(ioException);
      } finally {
         if (var19) {
            try {
               if (objectOutputStream != null) {
                  objectOutputStream.close();
               }
            } catch (IOException ioException2) {
            }
         }
      }

      try {
         if (objectOutputStream != null) {
            objectOutputStream.close();
         }
      } catch (IOException ioException3) {
      }
   }

   public static byte[] method_579b2a496263(Serializable serializable3, long var1) {
      
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue3 = var6 ^ 4770216849187L;
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
      
      serialize(serializable3, xorValue3, (OutputStream)byteArrayOutputStream);
      return byteArrayOutputStream.toByteArray();
   }

   public static Object deserialize(InputStream inputStream, long var1) {
      
      if (inputStream == null) {
         throw new IllegalArgumentException("The InputStream must not be null");
      }

      ObjectInputStream objectInputStream = null;

      try {
         objectInputStream = new ObjectInputStream(inputStream);
         return objectInputStream.readObject();
      } catch (ClassNotFoundException classNotFoundException) {
         throw new SerializationException(classNotFoundException);
      } catch (IOException ioException4) {
         throw new SerializationException(ioException4);
      } finally {
         try {
            if (objectInputStream != null) {
               objectInputStream.close();
            }
         } catch (IOException ioException5) {
         }
      }
   }

   public static Object method_605daa510e66(long var0, byte[] byteArray) {
      long var6 = var0;
      
      var6 = a ^ var6;
      long xorValue4 = var6 ^ 18533316508828L;
      
      return deserialize((InputStream)new ByteArrayInputStream(byteArray), xorValue4);
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
