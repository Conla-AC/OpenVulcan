package org.apache.commons.lang.enums;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.frep.vulcan.spigot.PermutedKeyState;

class Enum$Entry {
   final Map map;
   final Map unmodifiableMap;
   final List list;
   final List unmodifiableList;
   private static final long a = PermutedKeyState.createTransform(9073114218580466054L, 4983314674976537866L, null).advanceAndExtract(275207343084262L);

   protected Enum$Entry() {
      super();
      Enum.getEnumControlState();

      this.map = new HashMap();
      this.unmodifiableMap = Collections.unmodifiableMap(this.map);
      this.list = new ArrayList(25);
      this.unmodifiableList = Collections.unmodifiableList(this.list);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
