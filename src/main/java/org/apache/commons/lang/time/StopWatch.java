package org.apache.commons.lang.time;

public class StopWatch {
   private static final int STATE_UNSTARTED = 0;
   private static final int STATE_RUNNING = 1;
   private static final int STATE_STOPPED = 2;
   private static final int STATE_SUSPENDED = 3;
   private static final int STATE_UNSPLIT = 10;
   private static final int STATE_SPLIT = 11;
   private int runningState = 0;
   private int splitState = 10;
   private long startTime = -1L;
   private long stopTime = -1L;
   private static final long a = 134632937427593L;

   public void start(int var1, int var2, int var3) {
      if (this.runningState == 2) {
         throw new IllegalStateException("Stopwatch must be reset before being restarted. ");
      }

      if (var2 <= 0) { return; }

      if (this.runningState != 0) {
         throw new IllegalStateException("Stopwatch already started. ");
      }

      this.stopTime = -1L;
      this.startTime = System.currentTimeMillis();
      this.runningState = 1;
   }

   public void stop(long var1) {
      int runningState2;
      byte var10001;

      long var7 = var1;
      var7 = a ^ var7;
      if (this.runningState != 1) {
         runningState2 = this.runningState;
         var10001 = 3;
         if (!(var7 <= 0L)) {
            if (this.runningState != 3) {
               throw new IllegalStateException("Stopwatch is not running. ");
            }

            runningState2 = this.runningState;
            var10001 = 1;
         }
      } else {
         if (var7 < 0L) {
            return;
         }
         runningState2 = this.runningState;
         var10001 = 1;
      }

      if (runningState2 == var10001) {
         this.stopTime = System.currentTimeMillis();
      }

      this.runningState = 2;
   }

   public void reset() {
      this.runningState = 0;
      this.splitState = 10;
      this.startTime = -1L;
      this.stopTime = -1L;
   }

   public void split(long var1) {
      if (this.runningState != 1) {
         throw new IllegalStateException("Stopwatch is not running. ");
      }

      this.stopTime = System.currentTimeMillis();
      this.splitState = 11;
   }

   public void unsplit(long var1) {
      if (this.splitState != 11) {
         throw new IllegalStateException("Stopwatch has not been split. ");
      }

      this.stopTime = -1L;
      this.splitState = 10;
   }

   public void suspend(long var1) {
      if (this.runningState != 1) {
         throw new IllegalStateException("Stopwatch must be running to suspend. ");
      }

      this.stopTime = System.currentTimeMillis();
      this.runningState = 3;
   }

   public void resume(long var1) {
      if (this.runningState != 3) {
         throw new IllegalStateException("Stopwatch must be suspended to resume. ");
      }

      this.startTime = this.startTime + (System.currentTimeMillis() - this.stopTime);
      this.stopTime = -1L;
      this.runningState = 1;
   }

   public long getTime(long var1) { if (this.runningState == 2 || this.runningState == 3) {
         return this.stopTime - this.startTime;
      }
      if (this.runningState == 0) {
         return 0L;
      }
      if (this.runningState == 1) {
         return System.currentTimeMillis() - this.startTime;
      }

      throw new RuntimeException("Illegal running state has occured. ");
   }

   public long getSplitTime(long var1) { if (this.splitState != 11) {
         throw new IllegalStateException("Stopwatch must be split to get the split time. ");
      }

      return this.stopTime - this.startTime;
   }

   public long getStartTime(long var1) { if (this.runningState == 0) {
         throw new IllegalStateException("Stopwatch has not been started");
      }

      return this.startTime;
   }

   public String toString() {
      long xorValue = a ^ 35442680429547L;
      long xorValue2 = xorValue ^ 75750839133561L;
      long xorValue3 = xorValue ^ 114094896401027L;

      long time2 = this.getTime(xorValue3);

      java.lang.Long var10003Arg0 = new Long(time2);

      return DurationFormatUtils.formatDurationHMS(var10003Arg0, xorValue2);
   }

   public String toSplitString(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 65643531842134L;
      long xorValue5 = var7 ^ 24773504158128L;

      long splitTime = this.getSplitTime(xorValue5);

      java.lang.Long var10003Arg0_ = new Long(splitTime);

      return DurationFormatUtils.formatDurationHMS(var10003Arg0_, xorValue4);
   }

   private static IllegalStateException a(IllegalStateException illegalStateException) {
      return illegalStateException;
   }
}
