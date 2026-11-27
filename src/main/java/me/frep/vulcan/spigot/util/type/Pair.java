package me.frep.vulcan.spigot.util.type;

public final class Pair {
   private Object x;
   private Object y;
   private static final long a = 86643426171912L;

   public Object getX() {
      return this.x;
   }

   public Object getY() {
      return this.y;
   }

   public void setX(Object var1) {
      this.x = var1;
   }

   public void setY(Object var1) {
      this.y = var1;
   }

   @Override
   public boolean equals(Object var1) { if (var1 == this) {
         return true;
      }
      if (!(var1 instanceof Pair)) {
         return false;
      }

      Pair pair = (Pair)var1;

      Object var6 = this.getX();

      Object var7 = pair.getX();
      if (var6 == null ? var7 == null : var6.equals(var7)) {
         Object var8 = this.getY();

         Object var9 = pair.getY();
         return var8 == null ? var9 == null : var8.equals(var9);
      }

      return false;
   }

   @Override
   public int hashCode() {
      int var5 = 1;

      Object var6 = this.getX();
      var5 = var5 * 59 + (var6 == null ? 43 : var6.hashCode());

      Object var7 = this.getY();
      return var5 * 59 + (var7 == null ? 43 : var7.hashCode());
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder().append("Pair(x=");

      stringBuilder = stringBuilder.append(this.getX()).append(", y=");

      return stringBuilder.append(this.getY()).append(")").toString();
   }

   public Pair(Object var1, Object var2) {
      this.x = var1;
      this.y = var2;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
