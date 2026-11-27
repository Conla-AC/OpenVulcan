package me.frep.vulcan.spigot;

public interface KeyState {
   void appendState(KeyState appendedState);

   int[] getPermutation();

   long advanceAndExtract(long inputKey);

   void setXorMask(long maskValue);

   boolean comesBefore(KeyState otherState);
}
