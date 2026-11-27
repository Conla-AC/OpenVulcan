package org.apache.commons.lang.legacyenum;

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
   private static final long a = PermutedKeyState.createTransform(-2431279827031099262L, -2157182254652655174L, null).advanceAndExtract(256737915598573L);

   protected Enum$Entry() {
      
      this.map = new HashMap();
      this.unmodifiableMap = Collections.unmodifiableMap(this.map);
      this.list = new ArrayList(25);
      this.unmodifiableList = Collections.unmodifiableList(this.list);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
