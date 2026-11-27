package me.frep.vulcan.spigot;

import java.util.ArrayList;
import java.util.Vector;

public class PermutedKeyState implements KeyState {
   private long state;
   private int[] permutation;
   private KeyState nextState;
   private long xorMask;
   private long[] masks;
   private static long[] BIT_MASKS = new long[64];
   static int[] activePermutation;
   private static ArrayList<KeyState> nodes;
   private static Vector<Object> markers;
   private static int indexedNodeCount;
   private static Object token;
   private static int indexStartBit = 52;
   private static int permutationCloneInterval = 128;
   private static int sortDepthLimit = 17;

   public static Object getToken() {
      return token;
   }

   public static KeyState createTransform(long lookupSeed, long rememberedSeed, Object marker) {
      KeyStateRouter.setPositiveSeed(lookupSeed > 0L);
      KeyState lookupState = createNode(lookupSeed);
      KeyState rememberedState = createNode(rememberedSeed);
      KeyState routedState = KeyStateRouter.route(lookupState, rememberedState);
      if (marker != null) {
         markers.add(marker);
      }

      return routedState;
   }

   static KeyState resolveNode(long nodeSeed) {
      int nodeIndex = (int)permuteExtract(nodeSeed, indexStartBit, 63, activePermutation);
      if (nodeIndex < indexedNodeCount) {
         return (KeyState)nodes.get(nodeIndex);
      }

      if (nodes.size() % permutationCloneInterval == 0) {
         activePermutation = activePermutation.clone();
      }

      PermutedKeyState createdNode = new PermutedKeyState(nodeSeed);
      nodes.add(createdNode);
      return createdNode;
   }

   private static KeyState createNode(long nodeSeed) {
      return new PermutedKeyState(nodeSeed);
   }

   static void finishBootstrap(KeyStateRouter router) {
      indexedNodeCount = nodes.size();
      sortNodes();
      router.initializePermutations();
   }

   static void configureRouter(KeyStateRouter router) {
      sortNodes();
      int[] configuredPermutation = activePermutation = new int[64];
      configuredPermutation[0] = -23;
      configuredPermutation[1] = -62;
      configuredPermutation[2] = -28;
      configuredPermutation[3] = -31;
      configuredPermutation[4] = -54;
      configuredPermutation[5] = -26;
      configuredPermutation[6] = -31;
      configuredPermutation[7] = -3;
      configuredPermutation[8] = -3;
      configuredPermutation[9] = -4;
      configuredPermutation[10] = 3;
      configuredPermutation[11] = 3;
      configuredPermutation[12] = -36;
      configuredPermutation[13] = 4;
      configuredPermutation[14] = -36;
      configuredPermutation[15] = -14;
      configuredPermutation[16] = -1;
      configuredPermutation[17] = 1;
      configuredPermutation[18] = -9;
      configuredPermutation[19] = -24;
      configuredPermutation[20] = -5;
      configuredPermutation[21] = -1;
      configuredPermutation[22] = 1;
      configuredPermutation[23] = 23;
      configuredPermutation[24] = -20;
      configuredPermutation[25] = 5;
      configuredPermutation[26] = -15;
      configuredPermutation[27] = 9;
      configuredPermutation[28] = -32;
      configuredPermutation[29] = 14;
      configuredPermutation[30] = 28;
      configuredPermutation[31] = 26;
      configuredPermutation[32] = -1;
      configuredPermutation[33] = 1;
      configuredPermutation[34] = 31;
      configuredPermutation[35] = -14;
      configuredPermutation[36] = -26;
      configuredPermutation[37] = 31;
      configuredPermutation[38] = -18;
      configuredPermutation[39] = -18;
      configuredPermutation[40] = -5;
      configuredPermutation[41] = 15;
      configuredPermutation[42] = -19;
      configuredPermutation[43] = 24;
      configuredPermutation[44] = 20;
      configuredPermutation[45] = 5;
      configuredPermutation[46] = -5;
      configuredPermutation[47] = -8;
      configuredPermutation[48] = 36;
      configuredPermutation[49] = 14;
      configuredPermutation[50] = 36;
      configuredPermutation[51] = 5;
      configuredPermutation[52] = -7;
      configuredPermutation[53] = -1;
      configuredPermutation[54] = 1;
      configuredPermutation[55] = 8;
      configuredPermutation[56] = 18;
      configuredPermutation[57] = 18;
      configuredPermutation[58] = 54;
      configuredPermutation[59] = 7;
      configuredPermutation[60] = 32;
      configuredPermutation[61] = 19;
      configuredPermutation[62] = 26;
      configuredPermutation[63] = 62;
      router.initializeLinksAndMasks();
   }

   private PermutedKeyState(long initialState) {
      this.state = initialState;
      this.permutation = activePermutation;
      this.masks = BIT_MASKS;
   }

   @Override
   public long advanceAndExtract(long inputKey) {
      long extractedValue = this.extractRange(8, 55);
      long updatedState = this.state ^ inputKey ^ this.xorMask;
      this.state = updatedState;
      if (this.nextState != null) {
         this.nextState.advanceAndExtract(inputKey);
      }

      return extractedValue;
   }

   @Override
   public void setXorMask(long maskValue) {
      this.xorMask = maskValue;
   }

   @Override
   public void appendState(KeyState appendedState) {
      if (this != appendedState) {
         if (this.nextState == null) {
            this.nextState = appendedState;
         } else {
            this.nextState.appendState(appendedState);
         }
      }
   }

   @Override
   public int hashCode() {
      return (int)this.extractLowBits(8);
   }

   @Override
   public boolean equals(Object other) {
      if (this == other) {
         return true;
      } else {
         return other instanceof PermutedKeyState ? this.extractLowBits(56) == ((PermutedKeyState)other).extractLowBits(56) : false;
      }
   }

   @Override
   public boolean comesBefore(KeyState otherState) {
      if (this == otherState) {
         return true;
      } else {
         return otherState instanceof PermutedKeyState ? this.extractRange(56, 63) - ((PermutedKeyState)otherState).extractRange(56, 63) <= 0L : true;
      }
   }

   @Override
   public int[] getPermutation() {
      return this.permutation;
   }

   private long extractLowBits(int bitCount) {
      return this.extractRange(0, bitCount - 1);
   }

   private long extractRange(int firstBit, int lastBit) {
      return permuteExtract(this.state, firstBit, lastBit, this.permutation);
   }

   private static long permuteExtract(long inputBits, int firstBit, int lastBit, int[] bitShifts, long[] unusedMaskTable) {
      // Preserve the original reflective descriptor; the final argument is never read.
      return permuteExtract(inputBits, firstBit, lastBit, bitShifts);
   }

   private static long permuteExtract(long inputBits, int firstBit, int lastBit, int[] bitShifts) {
      long permutedBits = 0L;
      int permutationLength = bitShifts.length;

      for (int bitIndex = 0; bitIndex < permutationLength; bitIndex++) {
         long selectedBit = inputBits & BIT_MASKS[bitIndex];
         long shiftDistance = (long)bitShifts[bitIndex];
         if (selectedBit != 0L) {
            if (shiftDistance > 0) {
               selectedBit >>>= shiftDistance;
            } else if (shiftDistance < 0) {
               selectedBit <<= ~shiftDistance + 1;
            }

            permutedBits |= selectedBit;
         }
      }

      byte wordBits = 64;
      long extractedBits = permutedBits;
      long leftShift = (long)(wordBits - 1 - lastBit);
      if (leftShift > 0) {
         extractedBits <<= leftShift;
      }

      long rightShift = (long)(firstBit + wordBits - 1 - lastBit);
      if (rightShift > 0) {
         extractedBits >>>= rightShift;
      }

      return extractedBits;
   }

   private static void sortNodes() {
      byte initialDepth = 0;
      mergeSortNodes(0, nodes.size() - 1, nodes, new ArrayList<>(nodes), initialDepth);
   }

   private static void mergeSortNodes(int leftIndex, int rightIndex, ArrayList<KeyState> nodesToSort, ArrayList<KeyState> scratchNodes, int depth) {
      if (leftIndex < rightIndex) {
         int middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
         if (++depth < sortDepthLimit) {
            mergeSortNodes(leftIndex, middleIndex, nodesToSort, scratchNodes, depth);
            mergeSortNodes(middleIndex + 1, rightIndex, nodesToSort, scratchNodes, depth);
         }

         mergeNodes(leftIndex, middleIndex, rightIndex, nodesToSort, scratchNodes);
      }
   }

   private static void mergeNodes(int writeIndex, int middleIndex, int rightIndex, ArrayList nodesToSort, ArrayList scratchNodes) {
      int leftReadIndex = writeIndex;
      int rightReadIndex = middleIndex + 1;

      for (int copyIndex = writeIndex; copyIndex <= rightIndex; copyIndex++) {
         scratchNodes.set(copyIndex, nodesToSort.get(copyIndex));
      }

      while (leftReadIndex <= middleIndex && rightReadIndex <= rightIndex) {
         KeyState selectedNode;
         if (((KeyState)scratchNodes.get(leftReadIndex)).comesBefore((KeyState)scratchNodes.get(rightReadIndex))) {
            selectedNode = (KeyState)scratchNodes.get(leftReadIndex++);
         } else {
            selectedNode = (KeyState)scratchNodes.get(rightReadIndex++);
         }

         nodesToSort.set(writeIndex, selectedNode);
         writeIndex++;
      }

      while (leftReadIndex <= middleIndex) {
         nodesToSort.set(writeIndex, scratchNodes.get(leftReadIndex));
         writeIndex++;
         leftReadIndex++;
      }
   }

   static {
      long bitMask = 1L;

      for (int bitIndex = 0; bitIndex < 64; bitIndex++) {
         BIT_MASKS[bitIndex] = bitMask;
         bitMask <<= 1;
      }

      token = new Object();
      markers = new Vector<>();
      nodes = new ArrayList<>();
      loadInitialPool();
      indexedNodeCount = nodes.size();
      sortNodes();
   }

   private static void loadInitialPool() {
      activePermutation = new int[]{
         -12,
         -23,
         -53,
         -34,
         -54,
         -38,
         -7,
         -40,
         -17,
         -30,
         -13,
         -38,
         12,
         7,
         -4,
         -1,
         1,
         -44,
         4,
         -3,
         -39,
         -13,
         3,
         13,
         23,
         17,
         -10,
         -14,
         -23,
         -27,
         -15,
         -32,
         -3,
         -24,
         13,
         3,
         10,
         34,
         -16,
         30,
         -20,
         14,
         -2,
         38,
         2,
         15,
         -6,
         40,
         -14,
         38,
         -3,
         23,
         6,
         3,
         16,
         53,
         27,
         24,
         54,
         39,
         20,
         44,
         14,
         32
      };
      nodes.add(new PermutedKeyState(-8568594210286159048L));
      nodes.add(new PermutedKeyState(-3865525017013779605L));
      nodes.add(new PermutedKeyState(2529979403915711817L));
      nodes.add(new PermutedKeyState(7371410643760575299L));
      nodes.add(new PermutedKeyState(7371410650203157315L));
      nodes.add(new PermutedKeyState(-3649974145336287263L));
      nodes.add(new PermutedKeyState(-4613118226042782662L));
      nodes.add(new PermutedKeyState(-7653299257139774413L));
      nodes.add(new PermutedKeyState(-3409174350335789007L));
      nodes.add(new PermutedKeyState(6291891558490348792L));
      nodes.add(new PermutedKeyState(-3301349141828675326L));
      nodes.add(new PermutedKeyState(-7954099733285601399L));
      nodes.add(new PermutedKeyState(4035576890016636161L));
      nodes.add(new PermutedKeyState(-850426843448168143L));
      nodes.add(new PermutedKeyState(1331631463661737489L));
      nodes.add(new PermutedKeyState(5354933405143379784L));
      nodes.add(new PermutedKeyState(6197179860125646496L));
      nodes.add(new PermutedKeyState(6485822871317669681L));
      nodes.add(new PermutedKeyState(-1951239177346938669L));
      nodes.add(new PermutedKeyState(9108089086510294425L));
      nodes.add(new PermutedKeyState(-1949688211082825335L));
      nodes.add(new PermutedKeyState(-4879879191386899054L));
      nodes.add(new PermutedKeyState(1209195509871297785L));
      nodes.add(new PermutedKeyState(6772393474494860019L));
      nodes.add(new PermutedKeyState(-7850871968765517511L));
      nodes.add(new PermutedKeyState(2609497259183061178L));
      nodes.add(new PermutedKeyState(-4806186750180832120L));
      nodes.add(new PermutedKeyState(-6494407769738665527L));
      nodes.add(new PermutedKeyState(2888402144998066800L));
      nodes.add(new PermutedKeyState(-547405794283702472L));
      nodes.add(new PermutedKeyState(8403766864568596385L));
      nodes.add(new PermutedKeyState(4048238448026339497L));
      nodes.add(new PermutedKeyState(-4109684760456903333L));
      nodes.add(new PermutedKeyState(-4848081350704521808L));
      nodes.add(new PermutedKeyState(-5281901178041009368L));
      nodes.add(new PermutedKeyState(887042369804459305L));
      nodes.add(new PermutedKeyState(5103871247422123032L));
      nodes.add(new PermutedKeyState(-1755051642697164511L));
      nodes.add(new PermutedKeyState(-2342896306611938413L));
      nodes.add(new PermutedKeyState(4236712587346292680L));
      nodes.add(new PermutedKeyState(2228479187259034001L));
      nodes.add(new PermutedKeyState(4516583896885564048L));
      nodes.add(new PermutedKeyState(-6811296429713557022L));
      nodes.add(new PermutedKeyState(-2828117163302090686L));
      nodes.add(new PermutedKeyState(-7969652174211475311L));
      nodes.add(new PermutedKeyState(9005180497381419827L));
      nodes.add(new PermutedKeyState(6039668746681025243L));
      nodes.add(new PermutedKeyState(4380743274375395810L));
      nodes.add(new PermutedKeyState(7921721191717479802L));
      nodes.add(new PermutedKeyState(5223117000620873091L));
      nodes.add(new PermutedKeyState(6875595561017339658L));
      nodes.add(new PermutedKeyState(-6704262740066596160L));
      nodes.add(new PermutedKeyState(5502508170970916104L));
      nodes.add(new PermutedKeyState(4332927451612246857L));
      nodes.add(new PermutedKeyState(6662642605816190720L));
      nodes.add(new PermutedKeyState(1232496749765824145L));
      nodes.add(new PermutedKeyState(-2790922218107423590L));
      nodes.add(new PermutedKeyState(2943184978930095907L));
      nodes.add(new PermutedKeyState(3243904048916206009L));
      nodes.add(new PermutedKeyState(755803991229738536L));
      nodes.add(new PermutedKeyState(-4423025425603036647L));
      nodes.add(new PermutedKeyState(-3330226361620935943L));
      nodes.add(new PermutedKeyState(-1754770159667259087L));
      nodes.add(new PermutedKeyState(4388171906620797721L));
      nodes.add(new PermutedKeyState(7502130036563321928L));
      nodes.add(new PermutedKeyState(-1900445170328415727L));
      nodes.add(new PermutedKeyState(8978148554900589320L));
      nodes.add(new PermutedKeyState(-2133863083963909383L));
      nodes.add(new PermutedKeyState(-2549028381039842838L));
      nodes.add(new PermutedKeyState(1086057905570032640L));
      nodes.add(new PermutedKeyState(-6445109946328599288L));
      nodes.add(new PermutedKeyState(-1663179239562098014L));
      nodes.add(new PermutedKeyState(2416922656226580458L));
      nodes.add(new PermutedKeyState(8932265962386511450L));
      nodes.add(new PermutedKeyState(-6905647801085210726L));
      nodes.add(new PermutedKeyState(-6455726494448632414L));
      nodes.add(new PermutedKeyState(-4889960074317089327L));
      nodes.add(new PermutedKeyState(5654687334675506857L));
      nodes.add(new PermutedKeyState(6504791890884067953L));
      nodes.add(new PermutedKeyState(-5216804154980336560L));
      nodes.add(new PermutedKeyState(-8782196583586221263L));
      nodes.add(new PermutedKeyState(-8923403077323243784L));
      nodes.add(new PermutedKeyState(-1088046868117900784L));
      nodes.add(new PermutedKeyState(-3102586987695075597L));
      nodes.add(new PermutedKeyState(-1000316969182739630L));
      nodes.add(new PermutedKeyState(2992347950332610274L));
      nodes.add(new PermutedKeyState(-1988252962563971128L));
      nodes.add(new PermutedKeyState(-3805441051701347775L));
      nodes.add(new PermutedKeyState(-9044891709429869512L));
      nodes.add(new PermutedKeyState(4354381329738528251L));
      nodes.add(new PermutedKeyState(3775918473772754347L));
      nodes.add(new PermutedKeyState(-6132477884056419214L));
      nodes.add(new PermutedKeyState(6491195378924269266L));
      nodes.add(new PermutedKeyState(-3337982226853927679L));
      nodes.add(new PermutedKeyState(-2028442814081100790L));
      nodes.add(new PermutedKeyState(2907323713306150024L));
      nodes.add(new PermutedKeyState(-6776735989680353223L));
      nodes.add(new PermutedKeyState(6425058995360429466L));
      nodes.add(new PermutedKeyState(-4278674927193171750L));
      nodes.add(new PermutedKeyState(6689680875110401344L));
      nodes.add(new PermutedKeyState(-4703158179868443079L));
      nodes.add(new PermutedKeyState(1265164779591578185L));
      nodes.add(new PermutedKeyState(-8853701814915512024L));
      nodes.add(new PermutedKeyState(947469282999835107L));
      nodes.add(new PermutedKeyState(-8464732266737403920L));
      nodes.add(new PermutedKeyState(-2014569980395443134L));
      nodes.add(new PermutedKeyState(8403569838657137553L));
      nodes.add(new PermutedKeyState(-1004789264362349045L));
      nodes.add(new PermutedKeyState(935202358394067099L));
      nodes.add(new PermutedKeyState(6368326709509109371L));
      nodes.add(new PermutedKeyState(8583374330648337425L));
      nodes.add(new PermutedKeyState(-5195785939888390432L));
      nodes.add(new PermutedKeyState(6991037698582586075L));
      nodes.add(new PermutedKeyState(-9002832452143873968L));
      nodes.add(new PermutedKeyState(-2098055602799375984L));
      nodes.add(new PermutedKeyState(151564727011550136L));
      nodes.add(new PermutedKeyState(-2835783661387287352L));
      nodes.add(new PermutedKeyState(2776428011950674035L));
      nodes.add(new PermutedKeyState(-8544655669422172975L));
      nodes.add(new PermutedKeyState(186774137977395488L));
      nodes.add(new PermutedKeyState(4578701770314557057L));
      nodes.add(new PermutedKeyState(-7718653038539669360L));
      nodes.add(new PermutedKeyState(14928097816505962L));
      nodes.add(new PermutedKeyState(-1368369836192070863L));
      nodes.add(new PermutedKeyState(-4189060666785824775L));
      nodes.add(new PermutedKeyState(-8175396648729519069L));
      nodes.add(new PermutedKeyState(2052952189369279403L));
      nodes.add(new PermutedKeyState(-4708361031325410926L));
      nodes.add(new PermutedKeyState(-3459039415571348832L));
      nodes.add(new PermutedKeyState(-1955111436022853711L));
      nodes.add(new PermutedKeyState(8235712001635466354L));
      nodes.add(new PermutedKeyState(-2287484887149704248L));
      nodes.add(new PermutedKeyState(5238645454860299866L));
      nodes.add(new PermutedKeyState(-4329857640794194655L));
      nodes.add(new PermutedKeyState(-6454170117211659967L));
      nodes.add(new PermutedKeyState(-1122419376876709261L));
      nodes.add(new PermutedKeyState(8393951035707690274L));
      nodes.add(new PermutedKeyState(-1224449778311474207L));
      nodes.add(new PermutedKeyState(-6121205530630499005L));
      nodes.add(new PermutedKeyState(7888601001613503241L));
      nodes.add(new PermutedKeyState(-2961915879446305013L));
      nodes.add(new PermutedKeyState(7803376475011487473L));
      nodes.add(new PermutedKeyState(4811628040260729385L));
      nodes.add(new PermutedKeyState(3192562002840610715L));
      nodes.add(new PermutedKeyState(-8288338601053947117L));
      nodes.add(new PermutedKeyState(2072253390689042531L));
      nodes.add(new PermutedKeyState(9054646927867828442L));
      nodes.add(new PermutedKeyState(-8452401252542810951L));
      nodes.add(new PermutedKeyState(7462263909076439226L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(2513953210715568185L));
      nodes.add(new PermutedKeyState(5895816608638654171L));
      nodes.add(new PermutedKeyState(-3494840929824451031L));
      nodes.add(new PermutedKeyState(6167623889113498171L));
      nodes.add(new PermutedKeyState(7133383069287303715L));
      nodes.add(new PermutedKeyState(-2718776969014155942L));
      nodes.add(new PermutedKeyState(-4894715834761930262L));
      nodes.add(new PermutedKeyState(710173060055163234L));
      nodes.add(new PermutedKeyState(-1083621285991703887L));
      nodes.add(new PermutedKeyState(-766337839132245861L));
      nodes.add(new PermutedKeyState(6627109290006309147L));
      nodes.add(new PermutedKeyState(4395615647285820112L));
      nodes.add(new PermutedKeyState(-7970691105940843221L));
      nodes.add(new PermutedKeyState(2280395631756108882L));
      nodes.add(new PermutedKeyState(-2141680699174073141L));
      nodes.add(new PermutedKeyState(-7118430652872050680L));
      nodes.add(new PermutedKeyState(4928121837053470665L));
      nodes.add(new PermutedKeyState(-7954679183620238174L));
      nodes.add(new PermutedKeyState(6165781791162045216L));
      nodes.add(new PermutedKeyState(-1755051631960794831L));
      nodes.add(new PermutedKeyState(8406552550961884648L));
      nodes.add(new PermutedKeyState(-2133580509475702023L));
      nodes.add(new PermutedKeyState(7666933737305200664L));
      nodes.add(new PermutedKeyState(8233161732980827139L));
      nodes.add(new PermutedKeyState(-4500298576395544566L));
      nodes.add(new PermutedKeyState(7223553736915633314L));
      nodes.add(new PermutedKeyState(4008974495738058049L));
      nodes.add(new PermutedKeyState(-584706727114596096L));
      nodes.add(new PermutedKeyState(5232751528597565947L));
      nodes.add(new PermutedKeyState(7379363441764256010L));
      nodes.add(new PermutedKeyState(5562144649981986106L));
      nodes.add(new PermutedKeyState(6228191206836931850L));
      nodes.add(new PermutedKeyState(6888643214151826331L));
      nodes.add(new PermutedKeyState(8522350031245301227L));
      nodes.add(new PermutedKeyState(-2063825091443378654L));
      nodes.add(new PermutedKeyState(2186730933737432018L));
      nodes.add(new PermutedKeyState(7279256427894418808L));
      nodes.add(new PermutedKeyState(6703920522727616291L));
      nodes.add(new PermutedKeyState(2053652406016501408L));
      nodes.add(new PermutedKeyState(7883062839498415659L));
      nodes.add(new PermutedKeyState(8036289450838516121L));
      nodes.add(new PermutedKeyState(7113825616878293003L));
      nodes.add(new PermutedKeyState(-4694368491612276093L));
      nodes.add(new PermutedKeyState(6933511813218879562L));
      nodes.add(new PermutedKeyState(-6839707026869721632L));
      nodes.add(new PermutedKeyState(6515637125183675915L));
      nodes.add(new PermutedKeyState(-1292489499409834535L));
      nodes.add(new PermutedKeyState(-6942500120770332304L));
      nodes.add(new PermutedKeyState(-2221749697360483328L));
      nodes.add(new PermutedKeyState(-5889371586493013960L));
      nodes.add(new PermutedKeyState(6521164644128726657L));
      nodes.add(new PermutedKeyState(-4167656068940451381L));
      nodes.add(new PermutedKeyState(-6190245360296973048L));
      nodes.add(new PermutedKeyState(3070828661322850152L));
      nodes.add(new PermutedKeyState(-2287694860262019230L));
      nodes.add(new PermutedKeyState(1138647410709065889L));
      nodes.add(new PermutedKeyState(-3916365713497529669L));
      nodes.add(new PermutedKeyState(-1554947030578914951L));
      nodes.add(new PermutedKeyState(-7689792034138991454L));
      nodes.add(new PermutedKeyState(-1949688213229129335L));
      nodes.add(new PermutedKeyState(-3946025038832682094L));
      nodes.add(new PermutedKeyState(3930125337545931202L));
      nodes.add(new PermutedKeyState(35045078642864657L));
      nodes.add(new PermutedKeyState(4499071224524790161L));
      nodes.add(new PermutedKeyState(4181291399767053042L));
      nodes.add(new PermutedKeyState(3639507103156019512L));
      nodes.add(new PermutedKeyState(-2184527071434045496L));
      nodes.add(new PermutedKeyState(187519248902515083L));
      nodes.add(new PermutedKeyState(7500926418278118658L));
      nodes.add(new PermutedKeyState(-6567598661926695647L));
      nodes.add(new PermutedKeyState(-3269424958525675480L));
      nodes.add(new PermutedKeyState(-9180729310314028191L));
      nodes.add(new PermutedKeyState(-5236172040388565733L));
      nodes.add(new PermutedKeyState(-3963510428848345653L));
      nodes.add(new PermutedKeyState(-8065080270690871551L));
      nodes.add(new PermutedKeyState(-6137922646103527021L));
      nodes.add(new PermutedKeyState(8418632761582561400L));
      nodes.add(new PermutedKeyState(-5028872805205687206L));
      nodes.add(new PermutedKeyState(-6143387575386605741L));
      nodes.add(new PermutedKeyState(-1280653337906865374L));
      nodes.add(new PermutedKeyState(-583072329930109024L));
      nodes.add(new PermutedKeyState(-5813344889873387576L));
      nodes.add(new PermutedKeyState(7864255686282215946L));
      nodes.add(new PermutedKeyState(4282107915552820561L));
      nodes.add(new PermutedKeyState(1445349338166509504L));
      nodes.add(new PermutedKeyState(-4232447720422949199L));
      nodes.add(new PermutedKeyState(3161041100704197795L));
      nodes.add(new PermutedKeyState(5078817858161741961L));
      nodes.add(new PermutedKeyState(1797228523089122835L));
      nodes.add(new PermutedKeyState(6422681428721903809L));
      nodes.add(new PermutedKeyState(-5075095673031136438L));
      nodes.add(new PermutedKeyState(2583255596830944178L));
      nodes.add(new PermutedKeyState(-8475482921802122093L));
      nodes.add(new PermutedKeyState(6844891723005502137L));
      nodes.add(new PermutedKeyState(-9067069087280022741L));
      nodes.add(new PermutedKeyState(4934149528011585243L));
      nodes.add(new PermutedKeyState(2275781631004947664L));
      nodes.add(new PermutedKeyState(-1982264839721731575L));
      nodes.add(new PermutedKeyState(-2964264945852198822L));
      nodes.add(new PermutedKeyState(-9200604659190179253L));
      nodes.add(new PermutedKeyState(-6386620916818368503L));
      nodes.add(new PermutedKeyState(826344563721178152L));
      nodes.add(new PermutedKeyState(-7192317293177614551L));
      nodes.add(new PermutedKeyState(-7503031824792024727L));
      nodes.add(new PermutedKeyState(5547093444116848155L));
      nodes.add(new PermutedKeyState(3024209930285130952L));
      nodes.add(new PermutedKeyState(8236716080477220579L));
      nodes.add(new PermutedKeyState(-3648498123230891064L));
      nodes.add(new PermutedKeyState(-3321804584494165432L));
      nodes.add(new PermutedKeyState(-4446835402076095688L));
      nodes.add(new PermutedKeyState(1983681333347461730L));
      nodes.add(new PermutedKeyState(1453374882879979760L));
      nodes.add(new PermutedKeyState(-7937082066775700887L));
      nodes.add(new PermutedKeyState(3240142539013800155L));
      nodes.add(new PermutedKeyState(-6648798393681558565L));
      nodes.add(new PermutedKeyState(7538253239148415608L));
      nodes.add(new PermutedKeyState(-957648389569877055L));
      nodes.add(new PermutedKeyState(7447482889933511001L));
      nodes.add(new PermutedKeyState(4548297509063195746L));
      nodes.add(new PermutedKeyState(-7445668017365550837L));
      nodes.add(new PermutedKeyState(3421185922204160681L));
      nodes.add(new PermutedKeyState(-6135439475465246120L));
      nodes.add(new PermutedKeyState(3962396544681842721L));
      nodes.add(new PermutedKeyState(6876769443890531707L));
      nodes.add(new PermutedKeyState(-4945497125432338958L));
      nodes.add(new PermutedKeyState(75453277051714499L));
      nodes.add(new PermutedKeyState(6218197067516354011L));
      nodes.add(new PermutedKeyState(4172943158940346504L));
      nodes.add(new PermutedKeyState(4275067098209677976L));
      nodes.add(new PermutedKeyState(517628445689692034L));
      nodes.add(new PermutedKeyState(-3652176968561387520L));
      nodes.add(new PermutedKeyState(433005722462381347L));
      nodes.add(new PermutedKeyState(8192344974536468554L));
      nodes.add(new PermutedKeyState(-8323811150533460184L));
      nodes.add(new PermutedKeyState(-7624359008225776461L));
      nodes.add(new PermutedKeyState(5067717713340509803L));
      nodes.add(new PermutedKeyState(-8054581257136753622L));
      nodes.add(new PermutedKeyState(-4138351615076660806L));
      nodes.add(new PermutedKeyState(4062619973075429698L));
      nodes.add(new PermutedKeyState(1958411438069397339L));
      nodes.add(new PermutedKeyState(-3111475646774360072L));
      nodes.add(new PermutedKeyState(-4452115136659106558L));
      nodes.add(new PermutedKeyState(-8456315273911631829L));
      nodes.add(new PermutedKeyState(1173098971305640882L));
      nodes.add(new PermutedKeyState(-7858992168685987998L));
      nodes.add(new PermutedKeyState(1611793992101924099L));
      nodes.add(new PermutedKeyState(2092143062648530369L));
      nodes.add(new PermutedKeyState(-5084856910284783493L));
      nodes.add(new PermutedKeyState(-1210891472999004966L));
      nodes.add(new PermutedKeyState(-9151303120199761544L));
      nodes.add(new PermutedKeyState(3603094894797823330L));
      nodes.add(new PermutedKeyState(-7396521591694522750L));
      nodes.add(new PermutedKeyState(-4988699181504109526L));
      nodes.add(new PermutedKeyState(-9156429444051323469L));
      nodes.add(new PermutedKeyState(-7203457386949586919L));
      nodes.add(new PermutedKeyState(-4135394374835341336L));
      nodes.add(new PermutedKeyState(-8146098841764221566L));
      nodes.add(new PermutedKeyState(88895702447954570L));
      nodes.add(new PermutedKeyState(1720668291571143802L));
      nodes.add(new PermutedKeyState(-217438907475732461L));
      nodes.add(new PermutedKeyState(5115374882564212242L));
      nodes.add(new PermutedKeyState(-5317949913064152838L));
      nodes.add(new PermutedKeyState(-7527382618298387357L));
      nodes.add(new PermutedKeyState(1496945767209511697L));
      nodes.add(new PermutedKeyState(5273341902455335626L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(-4763375358236849184L));
      nodes.add(new PermutedKeyState(3426669950167920419L));
      nodes.add(new PermutedKeyState(-8350961919420022021L));
      nodes.add(new PermutedKeyState(3049536273270718280L));
      nodes.add(new PermutedKeyState(-2454672924370910230L));
      nodes.add(new PermutedKeyState(-8944984664737308501L));
      nodes.add(new PermutedKeyState(5378439879701140067L));
      nodes.add(new PermutedKeyState(5776756345294420776L));
      nodes.add(new PermutedKeyState(1478264482105175179L));
      nodes.add(new PermutedKeyState(6526891766026859977L));
      nodes.add(new PermutedKeyState(2200039857682378176L));
      nodes.add(new PermutedKeyState(2785333284970944032L));
      nodes.add(new PermutedKeyState(1572768641221370961L));
      nodes.add(new PermutedKeyState(-9022486350179013352L));
      nodes.add(new PermutedKeyState(6664288003298952040L));
      nodes.add(new PermutedKeyState(1439625568773512840L));
      nodes.add(new PermutedKeyState(-5766695209163977423L));
      nodes.add(new PermutedKeyState(540062236057137569L));
      nodes.add(new PermutedKeyState(-162846014257698535L));
      nodes.add(new PermutedKeyState(-8568311635796640984L));
      nodes.add(new PermutedKeyState(3477915680425161616L));
      nodes.add(new PermutedKeyState(-4778757248989180456L));
      nodes.add(new PermutedKeyState(-2475223637137340526L));
      nodes.add(new PermutedKeyState(855955740494738850L));
      nodes.add(new PermutedKeyState(-3142976245295310775L));
      nodes.add(new PermutedKeyState(5800364982943066706L));
      nodes.add(new PermutedKeyState(8223724289771686946L));
      nodes.add(new PermutedKeyState(-8908540868921913733L));
      nodes.add(new PermutedKeyState(4311812942907537617L));
      nodes.add(new PermutedKeyState(4222481411532392617L));
      nodes.add(new PermutedKeyState(-5360929348552513600L));
      nodes.add(new PermutedKeyState(4437136987884546698L));
      nodes.add(new PermutedKeyState(149475894027411146L));
      nodes.add(new PermutedKeyState(1476816514765962811L));
      nodes.add(new PermutedKeyState(3910892248465957187L));
      nodes.add(new PermutedKeyState(-3930263810018458302L));
      nodes.add(new PermutedKeyState(8356373028278980122L));
      nodes.add(new PermutedKeyState(-5521727205696625790L));
      nodes.add(new PermutedKeyState(-2588493059384240781L));
      nodes.add(new PermutedKeyState(8410480281123232520L));
      nodes.add(new PermutedKeyState(409492072153408033L));
      nodes.add(new PermutedKeyState(-963207622427924277L));
      nodes.add(new PermutedKeyState(-6465784998037039269L));
      nodes.add(new PermutedKeyState(513487570804794753L));
      nodes.add(new PermutedKeyState(5254287893845066698L));
      nodes.add(new PermutedKeyState(7972462070666178713L));
      nodes.add(new PermutedKeyState(7482589497588191040L));
      nodes.add(new PermutedKeyState(944376029801995339L));
      nodes.add(new PermutedKeyState(-8822267382755872158L));
      nodes.add(new PermutedKeyState(1707544067305455643L));
      nodes.add(new PermutedKeyState(-7467597389995383095L));
      nodes.add(new PermutedKeyState(-3829219640086450021L));
      nodes.add(new PermutedKeyState(4557810829600378714L));
      nodes.add(new PermutedKeyState(-4974955768708974853L));
      nodes.add(new PermutedKeyState(-5089518725012577205L));
      nodes.add(new PermutedKeyState(-2508085558119450688L));
      nodes.add(new PermutedKeyState(6466540503765247219L));
      nodes.add(new PermutedKeyState(2428377423468233809L));
      nodes.add(new PermutedKeyState(-8533994344268998967L));
      nodes.add(new PermutedKeyState(8830028102177518195L));
      nodes.add(new PermutedKeyState(-1214984811321032200L));
      nodes.add(new PermutedKeyState(6451964690879593289L));
      nodes.add(new PermutedKeyState(2616444105170892443L));
      nodes.add(new PermutedKeyState(4762210580998922801L));
      nodes.add(new PermutedKeyState(279808035490902419L));
      nodes.add(new PermutedKeyState(1601187953453069721L));
      nodes.add(new PermutedKeyState(-5090004649227142975L));
      nodes.add(new PermutedKeyState(1693336769169944635L));
      nodes.add(new PermutedKeyState(173727895057727186L));
      nodes.add(new PermutedKeyState(2874943290372582611L));
      nodes.add(new PermutedKeyState(9017138334899860474L));
      nodes.add(new PermutedKeyState(3018021425041705872L));
      nodes.add(new PermutedKeyState(-5975012158620958478L));
      nodes.add(new PermutedKeyState(-3364110041797543317L));
      nodes.add(new PermutedKeyState(-6157999941776173104L));
      nodes.add(new PermutedKeyState(6141985566233078643L));
      nodes.add(new PermutedKeyState(-4240869265932682624L));
      nodes.add(new PermutedKeyState(-925495698185740623L));
      nodes.add(new PermutedKeyState(5182202728768791745L));
      nodes.add(new PermutedKeyState(4348762905805132851L));
      nodes.add(new PermutedKeyState(-7652950495615237997L));
      nodes.add(new PermutedKeyState(7797149582148391723L));
      nodes.add(new PermutedKeyState(6921976842835846827L));
      nodes.add(new PermutedKeyState(-6222903605186302824L));
      nodes.add(new PermutedKeyState(-6567598661925647071L));
      nodes.add(new PermutedKeyState(-6105887079334016206L));
      nodes.add(new PermutedKeyState(1509199843202994136L));
      nodes.add(new PermutedKeyState(-4370497867256544349L));
      nodes.add(new PermutedKeyState(-6765223805966987030L));
      nodes.add(new PermutedKeyState(2942971424763702771L));
      nodes.add(new PermutedKeyState(-5086226129392449199L));
      nodes.add(new PermutedKeyState(3497159522057605570L));
      nodes.add(new PermutedKeyState(-7473293750916533104L));
      nodes.add(new PermutedKeyState(409773535856747057L));
      nodes.add(new PermutedKeyState(-7044213902065184359L));
      nodes.add(new PermutedKeyState(1954918649634349121L));
      nodes.add(new PermutedKeyState(-7623052110212260487L));
      nodes.add(new PermutedKeyState(-5958949705763276439L));
      nodes.add(new PermutedKeyState(-1075769114920144141L));
      nodes.add(new PermutedKeyState(-2648062797891973742L));
      nodes.add(new PermutedKeyState(-7808781890197604582L));
      nodes.add(new PermutedKeyState(-4561284770823994942L));
      nodes.add(new PermutedKeyState(5753699286426729008L));
      nodes.add(new PermutedKeyState(-4093960438154622653L));
      nodes.add(new PermutedKeyState(-4442919543973218432L));
      nodes.add(new PermutedKeyState(4953565793548688017L));
      nodes.add(new PermutedKeyState(8662369977687459819L));
      nodes.add(new PermutedKeyState(-1189729676922540584L));
      nodes.add(new PermutedKeyState(7047266508547338408L));
      nodes.add(new PermutedKeyState(7508926345946636489L));
      nodes.add(new PermutedKeyState(4133443364110355011L));
      nodes.add(new PermutedKeyState(-6678111142391740776L));
      nodes.add(new PermutedKeyState(646509196560006952L));
      nodes.add(new PermutedKeyState(1514585851738061673L));
      nodes.add(new PermutedKeyState(8882410608641405161L));
      nodes.add(new PermutedKeyState(-132735780076897886L));
      nodes.add(new PermutedKeyState(4406793552904231017L));
      nodes.add(new PermutedKeyState(257141224793891456L));
      nodes.add(new PermutedKeyState(-1097948195603377429L));
      nodes.add(new PermutedKeyState(6729064973506623874L));
      nodes.add(new PermutedKeyState(3263542139795660673L));
      nodes.add(new PermutedKeyState(-2048317715094474038L));
      nodes.add(new PermutedKeyState(8904544720524494995L));
      nodes.add(new PermutedKeyState(4838341392325990857L));
      nodes.add(new PermutedKeyState(5630304198776476528L));
      nodes.add(new PermutedKeyState(-6704544212896740656L));
      nodes.add(new PermutedKeyState(-1576257811656132525L));
      nodes.add(new PermutedKeyState(8447823384744146170L));
      nodes.add(new PermutedKeyState(-8424664760748678109L));
      nodes.add(new PermutedKeyState(5655830576524568088L));
      nodes.add(new PermutedKeyState(1411708972360271571L));
      nodes.add(new PermutedKeyState(-8168323794275717735L));
      nodes.add(new PermutedKeyState(7354441264038553777L));
      nodes.add(new PermutedKeyState(8616899859705531489L));
      nodes.add(new PermutedKeyState(4516026273774721232L));
      nodes.add(new PermutedKeyState(257740798167965419L));
      nodes.add(new PermutedKeyState(-9186698219432873072L));
      nodes.add(new PermutedKeyState(-3357468114058397445L));
      nodes.add(new PermutedKeyState(7512861834563947056L));
      nodes.add(new PermutedKeyState(6307405148395706523L));
      nodes.add(new PermutedKeyState(-7660021693381521918L));
      nodes.add(new PermutedKeyState(-8011147242027786551L));
      nodes.add(new PermutedKeyState(5984222748173344024L));
      nodes.add(new PermutedKeyState(-2526578142494303807L));
      nodes.add(new PermutedKeyState(-7155869747492046173L));
      nodes.add(new PermutedKeyState(6907666690095367081L));
      nodes.add(new PermutedKeyState(322318176228208123L));
      nodes.add(new PermutedKeyState(540509255753073331L));
      nodes.add(new PermutedKeyState(-3435927472193020512L));
      nodes.add(new PermutedKeyState(2103326307796275184L));
      nodes.add(new PermutedKeyState(-5965056618637520630L));
      nodes.add(new PermutedKeyState(-9194092176779713080L));
      nodes.add(new PermutedKeyState(-7322161953876055885L));
      nodes.add(new PermutedKeyState(-2209945386506134253L));
      nodes.add(new PermutedKeyState(-1645609918064278989L));
      nodes.add(new PermutedKeyState(-6079470262351236166L));
      nodes.add(new PermutedKeyState(-4478450206866511023L));
      nodes.add(new PermutedKeyState(-6345791545091785519L));
      nodes.add(new PermutedKeyState(2131405711029906584L));
      nodes.add(new PermutedKeyState(7224200913078213907L));
      nodes.add(new PermutedKeyState(-6915454142644412776L));
      nodes.add(new PermutedKeyState(3592133234454109313L));
      nodes.add(new PermutedKeyState(-5312500770757614557L));
      nodes.add(new PermutedKeyState(8139386415050544579L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(5211015668944147842L));
      nodes.add(new PermutedKeyState(6595770789712823760L));
      nodes.add(new PermutedKeyState(-7373159690020030552L));
      nodes.add(new PermutedKeyState(4383422857293673043L));
      nodes.add(new PermutedKeyState(5023113057276463704L));
      nodes.add(new PermutedKeyState(-5005012015884618374L));
      nodes.add(new PermutedKeyState(4473109798601334874L));
      nodes.add(new PermutedKeyState(-7209244988210179958L));
      nodes.add(new PermutedKeyState(-6451319273758394502L));
      nodes.add(new PermutedKeyState(4341388231734820288L));
      nodes.add(new PermutedKeyState(-1902312813516105325L));
      nodes.add(new PermutedKeyState(5552546897291588656L));
      nodes.add(new PermutedKeyState(3789751422909754329L));
      nodes.add(new PermutedKeyState(-5702525541967952557L));
      nodes.add(new PermutedKeyState(5333108583882526449L));
      nodes.add(new PermutedKeyState(4253542278612013267L));
      nodes.add(new PermutedKeyState(8656524448725082624L));
      nodes.add(new PermutedKeyState(-4563030601911257079L));
      nodes.add(new PermutedKeyState(6800659641385300049L));
      nodes.add(new PermutedKeyState(-32739236400776798L));
      nodes.add(new PermutedKeyState(1925639477890241657L));
      nodes.add(new PermutedKeyState(4821028792768144931L));
      nodes.add(new PermutedKeyState(-6431443377062936405L));
      nodes.add(new PermutedKeyState(-5907162170502474887L));
      nodes.add(new PermutedKeyState(-1841205339992728655L));
      nodes.add(new PermutedKeyState(1684883161618558714L));
      nodes.add(new PermutedKeyState(-7432827728878114078L));
      nodes.add(new PermutedKeyState(-5096592604265353960L));
      nodes.add(new PermutedKeyState(-7808153008323462575L));
      nodes.add(new PermutedKeyState(-3942188856368318576L));
      nodes.add(new PermutedKeyState(-6098693935239302886L));
      nodes.add(new PermutedKeyState(6543764933262653715L));
      nodes.add(new PermutedKeyState(-3557461428067712879L));
      nodes.add(new PermutedKeyState(-3865526114913746053L));
      nodes.add(new PermutedKeyState(1926326591645473866L));
      nodes.add(new PermutedKeyState(-2407776049798339398L));
      nodes.add(new PermutedKeyState(-2714811513947354431L));
      nodes.add(new PermutedKeyState(2992089835162309337L));
      nodes.add(new PermutedKeyState(-2662762245953938616L));
      nodes.add(new PermutedKeyState(5293295048311793154L));
      nodes.add(new PermutedKeyState(-8708329366124893664L));
      nodes.add(new PermutedKeyState(-6697531616863496296L));
      nodes.add(new PermutedKeyState(-8521427365501735229L));
      nodes.add(new PermutedKeyState(-2912352236793561318L));
      nodes.add(new PermutedKeyState(-6933360165580420325L));
      nodes.add(new PermutedKeyState(-7887136010844984093L));
      nodes.add(new PermutedKeyState(-1058418177157519381L));
      nodes.add(new PermutedKeyState(8496399981060693073L));
      nodes.add(new PermutedKeyState(-6280892389807847440L));
      nodes.add(new PermutedKeyState(-1081681011806187280L));
      nodes.add(new PermutedKeyState(-710611809257177319L));
      nodes.add(new PermutedKeyState(8983665390134735744L));
      nodes.add(new PermutedKeyState(4516591185905837417L));
      nodes.add(new PermutedKeyState(-3992142697801260567L));
      nodes.add(new PermutedKeyState(3904535705721110651L));
      nodes.add(new PermutedKeyState(8502071428827936346L));
      nodes.add(new PermutedKeyState(-6242690811790151638L));
      nodes.add(new PermutedKeyState(-7071928645190449118L));
      nodes.add(new PermutedKeyState(-5625199398991380440L));
      nodes.add(new PermutedKeyState(8214312193031378674L));
      nodes.add(new PermutedKeyState(4085720546691528689L));
      nodes.add(new PermutedKeyState(5094001665540061328L));
      nodes.add(new PermutedKeyState(-1219900270745868480L));
      nodes.add(new PermutedKeyState(1654827421397538233L));
      nodes.add(new PermutedKeyState(-6759248644304149686L));
      nodes.add(new PermutedKeyState(-7960802785955344661L));
      nodes.add(new PermutedKeyState(-5971503793857944280L));
      nodes.add(new PermutedKeyState(-5008564736326355135L));
      nodes.add(new PermutedKeyState(-3941861504332060527L));
      nodes.add(new PermutedKeyState(8667889586086124355L));
      nodes.add(new PermutedKeyState(-3137725488149081608L));
      nodes.add(new PermutedKeyState(-2173376682443878398L));
      nodes.add(new PermutedKeyState(-1552163758463106749L));
      nodes.add(new PermutedKeyState(-5105775217354927719L));
      nodes.add(new PermutedKeyState(-6723017322590712390L));
      nodes.add(new PermutedKeyState(2366846844565305545L));
      nodes.add(new PermutedKeyState(-3484121762885648885L));
      nodes.add(new PermutedKeyState(-3858374703384799277L));
      nodes.add(new PermutedKeyState(-6589522153013952286L));
      nodes.add(new PermutedKeyState(241062291264773547L));
      nodes.add(new PermutedKeyState(1161387963892605938L));
      nodes.add(new PermutedKeyState(7161768987123939160L));
      nodes.add(new PermutedKeyState(8275811049873199458L));
      nodes.add(new PermutedKeyState(-5525719907470180117L));
      nodes.add(new PermutedKeyState(6022696929196303194L));
      nodes.add(new PermutedKeyState(-1326356367081307344L));
      nodes.add(new PermutedKeyState(4572228770423448616L));
      nodes.add(new PermutedKeyState(6463006880224559472L));
      nodes.add(new PermutedKeyState(-4497678694884122615L));
      nodes.add(new PermutedKeyState(-228572315836876855L));
      nodes.add(new PermutedKeyState(-3070130032278373357L));
      nodes.add(new PermutedKeyState(-1479857167749905877L));
      nodes.add(new PermutedKeyState(-5420158897061360373L));
      nodes.add(new PermutedKeyState(-5375048548274279981L));
      nodes.add(new PermutedKeyState(2058649370084716232L));
      nodes.add(new PermutedKeyState(-4751715545914155248L));
      nodes.add(new PermutedKeyState(8612699846881732506L));
      nodes.add(new PermutedKeyState(4117389431038606402L));
      nodes.add(new PermutedKeyState(3994638665143829089L));
      nodes.add(new PermutedKeyState(6424365104611178641L));
      nodes.add(new PermutedKeyState(9198859290577570984L));
      nodes.add(new PermutedKeyState(5218737053581072369L));
      nodes.add(new PermutedKeyState(-4001665318110792808L));
      nodes.add(new PermutedKeyState(8338324762268936185L));
      nodes.add(new PermutedKeyState(-650000372435726935L));
      nodes.add(new PermutedKeyState(5283197511263303585L));
      nodes.add(new PermutedKeyState(6904597797456336483L));
      nodes.add(new PermutedKeyState(3340001715657912632L));
      nodes.add(new PermutedKeyState(7814012298180065944L));
      nodes.add(new PermutedKeyState(1990738355841518074L));
      nodes.add(new PermutedKeyState(2907605189893473432L));
      nodes.add(new PermutedKeyState(6027258743606637259L));
      nodes.add(new PermutedKeyState(-5568926667758170103L));
      nodes.add(new PermutedKeyState(2901799786811653689L));
      nodes.add(new PermutedKeyState(6644436731901152145L));
      nodes.add(new PermutedKeyState(-6757707080425992639L));
      nodes.add(new PermutedKeyState(7455107281014256969L));
      nodes.add(new PermutedKeyState(2511551328703037385L));
      nodes.add(new PermutedKeyState(-158077037058364584L));
      nodes.add(new PermutedKeyState(4018237981015188104L));
      nodes.add(new PermutedKeyState(-9003713105277290823L));
      nodes.add(new PermutedKeyState(-2201374170736655245L));
      nodes.add(new PermutedKeyState(2977792683024933176L));
      nodes.add(new PermutedKeyState(-2888736431630481741L));
      nodes.add(new PermutedKeyState(-3776522561162594687L));
      nodes.add(new PermutedKeyState(3998478114128844179L));
      nodes.add(new PermutedKeyState(-8688042878695866744L));
      nodes.add(new PermutedKeyState(-2725451501584023864L));
      nodes.add(new PermutedKeyState(480602922665921369L));
      nodes.add(new PermutedKeyState(-4839772651669539952L));
      nodes.add(new PermutedKeyState(-7458168683957252310L));
      nodes.add(new PermutedKeyState(-3152174393247198631L));
      nodes.add(new PermutedKeyState(-5473585853539853103L));
      nodes.add(new PermutedKeyState(3663004930840226810L));
      nodes.add(new PermutedKeyState(-8958307542653718422L));
      nodes.add(new PermutedKeyState(-2999449096442416759L));
      nodes.add(new PermutedKeyState(8414607138174118721L));
      nodes.add(new PermutedKeyState(4584912012756437976L));
      nodes.add(new PermutedKeyState(1025999723640882032L));
      nodes.add(new PermutedKeyState(4813856045198417123L));
      nodes.add(new PermutedKeyState(-8062490486569169599L));
      nodes.add(new PermutedKeyState(-3392515172025687072L));
      nodes.add(new PermutedKeyState(-8505777979280462077L));
      nodes.add(new PermutedKeyState(8562078900563893594L));
      nodes.add(new PermutedKeyState(5641683002160385921L));
      nodes.add(new PermutedKeyState(-5990696425977744375L));
      nodes.add(new PermutedKeyState(-7843723261029984744L));
      nodes.add(new PermutedKeyState(-180146567212567583L));
      nodes.add(new PermutedKeyState(-6462097688980533287L));
      nodes.add(new PermutedKeyState(-6689757021717969085L));
      nodes.add(new PermutedKeyState(-541261206071972840L));
      nodes.add(new PermutedKeyState(-604137259105006239L));
      nodes.add(new PermutedKeyState(-1337702567709423296L));
      nodes.add(new PermutedKeyState(-2508793936388819014L));
      nodes.add(new PermutedKeyState(8038325554310496459L));
      nodes.add(new PermutedKeyState(-6815049360229165656L));
      nodes.add(new PermutedKeyState(660791397327939465L));
      nodes.add(new PermutedKeyState(8453806364507443704L));
      nodes.add(new PermutedKeyState(-8336531497890242527L));
      nodes.add(new PermutedKeyState(-6672177753685847758L));
      nodes.add(new PermutedKeyState(-2933903319870951815L));
      nodes.add(new PermutedKeyState(-2494927883993277327L));
      nodes.add(new PermutedKeyState(-7994770704992375029L));
      nodes.add(new PermutedKeyState(8918328928998217321L));
      nodes.add(new PermutedKeyState(4855326157504806194L));
      nodes.add(new PermutedKeyState(-6276966963069740704L));
      nodes.add(new PermutedKeyState(8899795411111746498L));
      nodes.add(new PermutedKeyState(2785698718605823435L));
      nodes.add(new PermutedKeyState(5687281373475415410L));
      nodes.add(new PermutedKeyState(3926757653103328241L));
      nodes.add(new PermutedKeyState(6640104327813664611L));
      nodes.add(new PermutedKeyState(-4971203889199038583L));
      nodes.add(new PermutedKeyState(7406533337695629251L));
      nodes.add(new PermutedKeyState(-828789014773574064L));
      nodes.add(new PermutedKeyState(2514576848063888907L));
      nodes.add(new PermutedKeyState(6592645511894359001L));
      nodes.add(new PermutedKeyState(-6855161991222165886L));
      nodes.add(new PermutedKeyState(3895666897902781850L));
      nodes.add(new PermutedKeyState(3070547184198786936L));
      nodes.add(new PermutedKeyState(-4189943174484363288L));
      nodes.add(new PermutedKeyState(-786854056720470885L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(-6797849486551713936L));
      nodes.add(new PermutedKeyState(-3889023061320221262L));
      nodes.add(new PermutedKeyState(851152508981171386L));
      nodes.add(new PermutedKeyState(-9007702387273104816L));
      nodes.add(new PermutedKeyState(8048070477723185698L));
      nodes.add(new PermutedKeyState(-2375733000026883288L));
      nodes.add(new PermutedKeyState(-3829220741745561461L));
      nodes.add(new PermutedKeyState(-5800168576096067072L));
      nodes.add(new PermutedKeyState(1571801254504741385L));
      nodes.add(new PermutedKeyState(6553014616311984944L));
      nodes.add(new PermutedKeyState(5202685594594303786L));
      nodes.add(new PermutedKeyState(-3287045084086465024L));
      nodes.add(new PermutedKeyState(2228880009795274488L));
      nodes.add(new PermutedKeyState(4686337498137224978L));
      nodes.add(new PermutedKeyState(8711420668240212922L));
      nodes.add(new PermutedKeyState(9210102271364012722L));
      nodes.add(new PermutedKeyState(7006977809243509218L));
      nodes.add(new PermutedKeyState(545254787164521547L));
      nodes.add(new PermutedKeyState(-1349661535078574765L));
      nodes.add(new PermutedKeyState(1448550356885055009L));
      nodes.add(new PermutedKeyState(-1221173582350563053L));
      nodes.add(new PermutedKeyState(-3894913926533963847L));
      nodes.add(new PermutedKeyState(-1333185512122237895L));
      nodes.add(new PermutedKeyState(-2938386127563419352L));
      nodes.add(new PermutedKeyState(-4099310289649259213L));
      nodes.add(new PermutedKeyState(-3100562088955668175L));
      nodes.add(new PermutedKeyState(-2340989307872509376L));
      nodes.add(new PermutedKeyState(-8281805137584849535L));
      nodes.add(new PermutedKeyState(-6677771331083615838L));
      nodes.add(new PermutedKeyState(-5008798571638743776L));
      nodes.add(new PermutedKeyState(-1342338142331261712L));
      nodes.add(new PermutedKeyState(-4143360177143992040L));
      nodes.add(new PermutedKeyState(7266103110070248250L));
      nodes.add(new PermutedKeyState(2850501188245443203L));
      nodes.add(new PermutedKeyState(-1948892503417479718L));
      nodes.add(new PermutedKeyState(6020529396400489835L));
      nodes.add(new PermutedKeyState(6521587673231813529L));
      nodes.add(new PermutedKeyState(9221100428623945648L));
      nodes.add(new PermutedKeyState(-5825652611785183048L));
      nodes.add(new PermutedKeyState(-5838976641667898990L));
      nodes.add(new PermutedKeyState(1449487373584817161L));
      nodes.add(new PermutedKeyState(5639416785897020945L));
      nodes.add(new PermutedKeyState(8449017047102696393L));
      nodes.add(new PermutedKeyState(-9159917023671978157L));
      nodes.add(new PermutedKeyState(6478428042770590083L));
      nodes.add(new PermutedKeyState(-854458757741881775L));
      nodes.add(new PermutedKeyState(3222181764974187803L));
      nodes.add(new PermutedKeyState(-8087874272372102630L));
      nodes.add(new PermutedKeyState(-6089981810585231464L));
      nodes.add(new PermutedKeyState(-2551938280215804864L));
      nodes.add(new PermutedKeyState(-2565910961522834920L));
      nodes.add(new PermutedKeyState(-60513643646004055L));
      nodes.add(new PermutedKeyState(1901350804076788722L));
      nodes.add(new PermutedKeyState(-9183560878067099968L));
      nodes.add(new PermutedKeyState(8295345288361009787L));
      nodes.add(new PermutedKeyState(-1174428316329232608L));
      nodes.add(new PermutedKeyState(-2001888540257107909L));
      nodes.add(new PermutedKeyState(-1401647981353930373L));
      nodes.add(new PermutedKeyState(-8560288490642699742L));
      nodes.add(new PermutedKeyState(2006549180754946881L));
      nodes.add(new PermutedKeyState(-5502420875529099573L));
      nodes.add(new PermutedKeyState(-5513666208698133191L));
      nodes.add(new PermutedKeyState(-8424946235725388749L));
      nodes.add(new PermutedKeyState(702276465983039843L));
      nodes.add(new PermutedKeyState(-2961189219932538615L));
      nodes.add(new PermutedKeyState(-29244659033753493L));
      nodes.add(new PermutedKeyState(485352652506492688L));
      nodes.add(new PermutedKeyState(2969706164522190152L));
      nodes.add(new PermutedKeyState(4148348952395370889L));
      nodes.add(new PermutedKeyState(9005460866404182819L));
      nodes.add(new PermutedKeyState(-8023112718919965672L));
      nodes.add(new PermutedKeyState(8685936740872040417L));
      nodes.add(new PermutedKeyState(-4050900219687491574L));
      nodes.add(new PermutedKeyState(-6325088385804078398L));
      nodes.add(new PermutedKeyState(-7970246525177419999L));
      nodes.add(new PermutedKeyState(2577652741796672930L));
      nodes.add(new PermutedKeyState(-4229977758839087958L));
      nodes.add(new PermutedKeyState(-580330961252496175L));
      nodes.add(new PermutedKeyState(5462014393664224177L));
      nodes.add(new PermutedKeyState(-8271026769023167671L));
      nodes.add(new PermutedKeyState(6517709539998643835L));
      nodes.add(new PermutedKeyState(-9064560040063021333L));
      nodes.add(new PermutedKeyState(6355181378548234507L));
      nodes.add(new PermutedKeyState(7959809842280415619L));
      nodes.add(new PermutedKeyState(-3384137241878389992L));
      nodes.add(new PermutedKeyState(6507827604681082048L));
      nodes.add(new PermutedKeyState(-5275986127126802807L));
      nodes.add(new PermutedKeyState(-3742551548493997023L));
      nodes.add(new PermutedKeyState(-6770156387527061117L));
      nodes.add(new PermutedKeyState(2517539136120334537L));
      nodes.add(new PermutedKeyState(-5191169410687932189L));
      nodes.add(new PermutedKeyState(-7038177839489087959L));
      nodes.add(new PermutedKeyState(1848917144205520403L));
      nodes.add(new PermutedKeyState(-4962951615517299663L));
      nodes.add(new PermutedKeyState(-111818427348516293L));
      nodes.add(new PermutedKeyState(6458087267268395931L));
      nodes.add(new PermutedKeyState(-8142125432102334567L));
      nodes.add(new PermutedKeyState(-8871488174220895565L));
      nodes.add(new PermutedKeyState(-9132073316724282559L));
      nodes.add(new PermutedKeyState(-8923401978347307288L));
      nodes.add(new PermutedKeyState(6271853762144997723L));
      nodes.add(new PermutedKeyState(6892147353926004536L));
      nodes.add(new PermutedKeyState(-8275349007444780583L));
      nodes.add(new PermutedKeyState(-5808944681374652784L));
      nodes.add(new PermutedKeyState(9128014169992198656L));
      nodes.add(new PermutedKeyState(-1938256607118492518L));
      nodes.add(new PermutedKeyState(-454175641620150566L));
      nodes.add(new PermutedKeyState(-214885865416372160L));
      nodes.add(new PermutedKeyState(8616823214188036840L));
      nodes.add(new PermutedKeyState(7741105423797649418L));
      nodes.add(new PermutedKeyState(-5781762400875715350L));
      nodes.add(new PermutedKeyState(2324295273894018834L));
      nodes.add(new PermutedKeyState(-7592801166016420264L));
      nodes.add(new PermutedKeyState(3154381868561084115L));
      nodes.add(new PermutedKeyState(7616281551155741233L));
      nodes.add(new PermutedKeyState(1937592499163280714L));
      nodes.add(new PermutedKeyState(-4064203995495928662L));
      nodes.add(new PermutedKeyState(-8456192370177512504L));
      nodes.add(new PermutedKeyState(-5928991242052954679L));
      nodes.add(new PermutedKeyState(166370329295839923L));
      nodes.add(new PermutedKeyState(6520474473779764603L));
      nodes.add(new PermutedKeyState(8100533541357697793L));
      nodes.add(new PermutedKeyState(-6964164040531495269L));
      nodes.add(new PermutedKeyState(-6473283795469212119L));
      nodes.add(new PermutedKeyState(-2089026532828424832L));
      nodes.add(new PermutedKeyState(-3118533660318109790L));
      nodes.add(new PermutedKeyState(7915662293542074827L));
      nodes.add(new PermutedKeyState(-8948876899627891231L));
      nodes.add(new PermutedKeyState(-4419466849850674854L));
      nodes.add(new PermutedKeyState(402377705388085760L));
      nodes.add(new PermutedKeyState(8787362742373749905L));
      nodes.add(new PermutedKeyState(-6280760781391074789L));
      nodes.add(new PermutedKeyState(4493647007250045290L));
      nodes.add(new PermutedKeyState(3464520601773182882L));
      nodes.add(new PermutedKeyState(9221198594291394891L));
      nodes.add(new PermutedKeyState(340609114138613626L));
      nodes.add(new PermutedKeyState(-5486283234681396983L));
      nodes.add(new PermutedKeyState(-8402937046447955167L));
      nodes.add(new PermutedKeyState(9138165731145795938L));
      nodes.add(new PermutedKeyState(-214603291466084288L));
      nodes.add(new PermutedKeyState(-3101851345965545664L));
      nodes.add(new PermutedKeyState(7737067311511889139L));
      nodes.add(new PermutedKeyState(-533155563304775869L));
      nodes.add(new PermutedKeyState(9076694981221743307L));
      nodes.add(new PermutedKeyState(1069955187156329729L));
      nodes.add(new PermutedKeyState(4145409380390976353L));
      nodes.add(new PermutedKeyState(-8620645402470693334L));
      nodes.add(new PermutedKeyState(-8594063523608983575L));
      nodes.add(new PermutedKeyState(-4612497948535911552L));
      nodes.add(new PermutedKeyState(8617810634758658307L));
      nodes.add(new PermutedKeyState(-7586812494851089293L));
      nodes.add(new PermutedKeyState(1064534946278036610L));
      nodes.add(new PermutedKeyState(-2621351633541946749L));
      nodes.add(new PermutedKeyState(7940765296960698785L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(-8397713077954045454L));
      nodes.add(new PermutedKeyState(-5102072197849431263L));
      nodes.add(new PermutedKeyState(4694956879727274145L));
      nodes.add(new PermutedKeyState(407148938668310225L));
      nodes.add(new PermutedKeyState(3002137190377934698L));
      nodes.add(new PermutedKeyState(2209162624572881130L));
      nodes.add(new PermutedKeyState(-2843255588936993535L));
      nodes.add(new PermutedKeyState(601482151501461067L));
      nodes.add(new PermutedKeyState(1429283220819084353L));
      nodes.add(new PermutedKeyState(-1881171998138441085L));
      nodes.add(new PermutedKeyState(766272660090456770L));
      nodes.add(new PermutedKeyState(-6412779790025215342L));
      nodes.add(new PermutedKeyState(1527282956606510529L));
      nodes.add(new PermutedKeyState(-3480246514217315942L));
      nodes.add(new PermutedKeyState(1173609636843447602L));
      nodes.add(new PermutedKeyState(5762473500921136296L));
      nodes.add(new PermutedKeyState(-1187360173286569336L));
      nodes.add(new PermutedKeyState(7626320648766527264L));
      nodes.add(new PermutedKeyState(-2626152097308529693L));
      nodes.add(new PermutedKeyState(-4747720599233074167L));
      nodes.add(new PermutedKeyState(-5157707714977010006L));
      nodes.add(new PermutedKeyState(-129828519929258976L));
      nodes.add(new PermutedKeyState(-6511820195096350911L));
      nodes.add(new PermutedKeyState(-2664248259122124325L));
      nodes.add(new PermutedKeyState(-6604166911784832727L));
      nodes.add(new PermutedKeyState(-4399895889662314119L));
      nodes.add(new PermutedKeyState(6840177787867008154L));
      nodes.add(new PermutedKeyState(-258832299370069261L));
      nodes.add(new PermutedKeyState(-3894631362246041687L));
      nodes.add(new PermutedKeyState(697439876193378498L));
      nodes.add(new PermutedKeyState(8449811575310355346L));
      nodes.add(new PermutedKeyState(6288523997870026329L));
      nodes.add(new PermutedKeyState(-628098040222737102L));
      nodes.add(new PermutedKeyState(-4089288992540125293L));
      nodes.add(new PermutedKeyState(-7446802555937166199L));
      nodes.add(new PermutedKeyState(-303649080885507151L));
      nodes.add(new PermutedKeyState(-3225403116294898144L));
      nodes.add(new PermutedKeyState(-4419185375410835110L));
      nodes.add(new PermutedKeyState(-3989548555444706213L));
      nodes.add(new PermutedKeyState(-5448302292690573607L));
      nodes.add(new PermutedKeyState(-4544688076337073992L));
      nodes.add(new PermutedKeyState(3762984214320203747L));
      nodes.add(new PermutedKeyState(4804236224571355072L));
      nodes.add(new PermutedKeyState(4393113443678166650L));
      nodes.add(new PermutedKeyState(5095232041897754512L));
      nodes.add(new PermutedKeyState(6414474256740087858L));
      nodes.add(new PermutedKeyState(8758079478315849707L));
      nodes.add(new PermutedKeyState(8823404713558316579L));
      nodes.add(new PermutedKeyState(-5073150545668521245L));
      nodes.add(new PermutedKeyState(4991577474230321960L));
      nodes.add(new PermutedKeyState(340735285164786184L));
      nodes.add(new PermutedKeyState(4882974155004093403L));
      nodes.add(new PermutedKeyState(262327297367039179L));
      nodes.add(new PermutedKeyState(6878799690771321875L));
      nodes.add(new PermutedKeyState(-3746899058164594591L));
      nodes.add(new PermutedKeyState(6371887639000284961L));
      nodes.add(new PermutedKeyState(-5702568021783087991L));
      nodes.add(new PermutedKeyState(-6678744591006795021L));
      nodes.add(new PermutedKeyState(7902379591469149602L));
      nodes.add(new PermutedKeyState(1686589395442681162L));
      nodes.add(new PermutedKeyState(2537546526247142642L));
      nodes.add(new PermutedKeyState(6171641959816357770L));
      nodes.add(new PermutedKeyState(-8009341978622614542L));
      nodes.add(new PermutedKeyState(8739380650477026859L));
      nodes.add(new PermutedKeyState(-1006947787485042495L));
      nodes.add(new PermutedKeyState(6077948865084723056L));
      nodes.add(new PermutedKeyState(-8139478985430895711L));
      nodes.add(new PermutedKeyState(-4526814064957654656L));
      nodes.add(new PermutedKeyState(-8655247029039262430L));
      nodes.add(new PermutedKeyState(6718996166489620515L));
      nodes.add(new PermutedKeyState(2538092093262570897L));
      nodes.add(new PermutedKeyState(-133199214203136999L));
      nodes.add(new PermutedKeyState(905531394751680155L));
      nodes.add(new PermutedKeyState(3634747122136735843L));
      nodes.add(new PermutedKeyState(3698126276665454609L));
      nodes.add(new PermutedKeyState(3529564769966488065L));
      nodes.add(new PermutedKeyState(-736862128193085493L));
      nodes.add(new PermutedKeyState(5768150400648835377L));
      nodes.add(new PermutedKeyState(6824906562599494912L));
      nodes.add(new PermutedKeyState(5192969615443163976L));
      nodes.add(new PermutedKeyState(-4527343834711678223L));
      nodes.add(new PermutedKeyState(-1855741045649061054L));
      nodes.add(new PermutedKeyState(-9089759129626743592L));
      nodes.add(new PermutedKeyState(-7460448421259653535L));
      nodes.add(new PermutedKeyState(-2828214491553162599L));
      nodes.add(new PermutedKeyState(-2674228270434062439L));
      nodes.add(new PermutedKeyState(8301296459515805192L));
      nodes.add(new PermutedKeyState(-3321916368962361613L));
      nodes.add(new PermutedKeyState(-6507717325705655726L));
      nodes.add(new PermutedKeyState(-1970039231522163486L));
      nodes.add(new PermutedKeyState(-5610893038585905917L));
      nodes.add(new PermutedKeyState(-4674530888368210616L));
      nodes.add(new PermutedKeyState(-6989141577876795190L));
      nodes.add(new PermutedKeyState(7509183177120321090L));
      nodes.add(new PermutedKeyState(-4337912787589089397L));
      nodes.add(new PermutedKeyState(-358329828481130911L));
      nodes.add(new PermutedKeyState(1260270761212606049L));
      nodes.add(new PermutedKeyState(-8109049878061644845L));
      nodes.add(new PermutedKeyState(4864772296505735315L));
      nodes.add(new PermutedKeyState(-6315441098287070895L));
      nodes.add(new PermutedKeyState(-6791492241695989742L));
      nodes.add(new PermutedKeyState(8129015291256621987L));
      nodes.add(new PermutedKeyState(3012593188867524859L));
      nodes.add(new PermutedKeyState(1462723289729005714L));
      nodes.add(new PermutedKeyState(1476816503491673643L));
      nodes.add(new PermutedKeyState(-6338289168795530749L));
      nodes.add(new PermutedKeyState(990904538474728298L));
      nodes.add(new PermutedKeyState(-6345790451484689199L));
      nodes.add(new PermutedKeyState(2876481378749157170L));
      nodes.add(new PermutedKeyState(3993658305051778635L));
      nodes.add(new PermutedKeyState(-795031000832681453L));
      nodes.add(new PermutedKeyState(-7862255467217564848L));
      nodes.add(new PermutedKeyState(-147653968038553856L));
      nodes.add(new PermutedKeyState(-7055552906499764087L));
      nodes.add(new PermutedKeyState(3713510652675018082L));
      nodes.add(new PermutedKeyState(6656670399044388987L));
      nodes.add(new PermutedKeyState(-6728764628701648151L));
      nodes.add(new PermutedKeyState(-2104752662074401104L));
      nodes.add(new PermutedKeyState(1136879378955036178L));
      nodes.add(new PermutedKeyState(6855668307032171547L));
      nodes.add(new PermutedKeyState(3956649753941505896L));
      nodes.add(new PermutedKeyState(7129985681003227817L));
      nodes.add(new PermutedKeyState(-5280722181308422789L));
      nodes.add(new PermutedKeyState(2479154694942920473L));
      nodes.add(new PermutedKeyState(-836858323977701510L));
      nodes.add(new PermutedKeyState(6463628450659569817L));
      nodes.add(new PermutedKeyState(6061028667265681112L));
      nodes.add(new PermutedKeyState(-5378234071807401134L));
      nodes.add(new PermutedKeyState(-3227841725988009526L));
      nodes.add(new PermutedKeyState(530238264745221064L));
      nodes.add(new PermutedKeyState(7171749052278833963L));
      nodes.add(new PermutedKeyState(-8322744778337769598L));
      nodes.add(new PermutedKeyState(-2775925843515708207L));
      nodes.add(new PermutedKeyState(5164679558228168889L));
      nodes.add(new PermutedKeyState(7850053514824121569L));
      nodes.add(new PermutedKeyState(-5245156330081474848L));
      nodes.add(new PermutedKeyState(9193000647213059602L));
      nodes.add(new PermutedKeyState(-7496626981245540413L));
      nodes.add(new PermutedKeyState(3441426548814369114L));
      nodes.add(new PermutedKeyState(7296450814836609050L));
      nodes.add(new PermutedKeyState(-2430818169428356558L));
      nodes.add(new PermutedKeyState(-2663794902346779296L));
      nodes.add(new PermutedKeyState(1414807066145820658L));
      nodes.add(new PermutedKeyState(-5204350020078030797L));
      nodes.add(new PermutedKeyState(-6510029412302043415L));
      nodes.add(new PermutedKeyState(6669535147091551257L));
      nodes.add(new PermutedKeyState(3096983411923469865L));
      nodes.add(new PermutedKeyState(5471283117643268874L));
      nodes.add(new PermutedKeyState(-5289669928034151576L));
      nodes.add(new PermutedKeyState(-5141726771966428149L));
      nodes.add(new PermutedKeyState(8915436040088858233L));
      nodes.add(new PermutedKeyState(5446717053614400139L));
      nodes.add(new PermutedKeyState(4983010139274050632L));
      nodes.add(new PermutedKeyState(6463007968998769008L));
      nodes.add(new PermutedKeyState(-1495067507290854840L));
      nodes.add(new PermutedKeyState(-5895436749072444197L));
      activePermutation = activePermutation.clone();
      nodes.add(new PermutedKeyState(-8293734735241949951L));
      nodes.add(new PermutedKeyState(343743483014188272L));
      nodes.add(new PermutedKeyState(-9144657303213279143L));
      nodes.add(new PermutedKeyState(-8708328268759700960L));
      nodes.add(new PermutedKeyState(-5358464412166067597L));
      nodes.add(new PermutedKeyState(-2509405676902915230L));
      nodes.add(new PermutedKeyState(-1186872129643555245L));
      nodes.add(new PermutedKeyState(-9144938778189989799L));
      nodes.add(new PermutedKeyState(4376372566325283240L));
      nodes.add(new PermutedKeyState(-296330598782733880L));
      nodes.add(new PermutedKeyState(7707525432056071274L));
      nodes.add(new PermutedKeyState(2286590044859102419L));
      nodes.add(new PermutedKeyState(-2942260773007556623L));
      nodes.add(new PermutedKeyState(5926197936680083777L));
      nodes.add(new PermutedKeyState(8652285336070647825L));
      nodes.add(new PermutedKeyState(-8091537690300436200L));
      nodes.add(new PermutedKeyState(-4147428083290691207L));
      nodes.add(new PermutedKeyState(-2083694647559355839L));
      nodes.add(new PermutedKeyState(29548190801318467L));
      nodes.add(new PermutedKeyState(753660386939393048L));
      nodes.add(new PermutedKeyState(4020420989242608138L));
      nodes.add(new PermutedKeyState(4683909762118704936L));
      nodes.add(new PermutedKeyState(-4123497511909321462L));
      nodes.add(new PermutedKeyState(-2822547763357581821L));
      nodes.add(new PermutedKeyState(7224200914688826643L));
      nodes.add(new PermutedKeyState(1370268016322840904L));
      nodes.add(new PermutedKeyState(-3199698236786320222L));
      nodes.add(new PermutedKeyState(2391155333134451785L));
      nodes.add(new PermutedKeyState(5617894154963488017L));
      nodes.add(new PermutedKeyState(-3882666664539426463L));
      nodes.add(new PermutedKeyState(-6187423933440092231L));
      nodes.add(new PermutedKeyState(2058650469595164376L));
      nodes.add(new PermutedKeyState(6596171487873221914L));
      nodes.add(new PermutedKeyState(-3963786456023624479L));
      nodes.add(new PermutedKeyState(3612737868509496882L));
      nodes.add(new PermutedKeyState(-368903283181742294L));
      nodes.add(new PermutedKeyState(-7931763301907965517L));
      nodes.add(new PermutedKeyState(-572122052899754151L));
      nodes.add(new PermutedKeyState(-1685966994759963487L));
      nodes.add(new PermutedKeyState(6353454439941439969L));
      nodes.add(new PermutedKeyState(5690210414786124899L));
      nodes.add(new PermutedKeyState(6846513462151213802L));
      nodes.add(new PermutedKeyState(5546519286383073603L));
      nodes.add(new PermutedKeyState(-934124392500675552L));
      nodes.add(new PermutedKeyState(5675764840398506954L));
      nodes.add(new PermutedKeyState(3359890685264771746L));
      nodes.add(new PermutedKeyState(7116985379354176273L));
      nodes.add(new PermutedKeyState(-8326691039810700021L));
      nodes.add(new PermutedKeyState(-295795600519378045L));
      nodes.add(new PermutedKeyState(-2349835656543432070L));
      nodes.add(new PermutedKeyState(-6995215742684012856L));
      nodes.add(new PermutedKeyState(-4582659697455371621L));
      nodes.add(new PermutedKeyState(5672622653400012563L));
      nodes.add(new PermutedKeyState(2607470055142714098L));
      nodes.add(new PermutedKeyState(-5107630517520440367L));
      activePermutation = new int[]{
         -38,
         -47,
         -16,
         -53,
         -45,
         -24,
         -26,
         -43,
         -14,
         -42,
         -45,
         -47,
         -31,
         -44,
         -6,
         -26,
         -1,
         1,
         16,
         -25,
         6,
         -10,
         14,
         -12,
         -13,
         -37,
         -13,
         -9,
         -5,
         24,
         -16,
         10,
         26,
         5,
         -29,
         12,
         9,
         13,
         38,
         13,
         -2,
         26,
         2,
         31,
         25,
         -16,
         16,
         -6,
         47,
         45,
         43,
         42,
         -8,
         6,
         -5,
         45,
         53,
         44,
         47,
         5,
         8,
         16,
         37,
         29
      };
   }
}
