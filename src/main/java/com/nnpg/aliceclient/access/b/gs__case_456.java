package com.nnpg.aliceclient.access.b;

public interface gs {
   int a = 1;
   int b = 2;
   int c = 4;
   int d = 8;
   int e = 16;
   int f = 32;
   int g = 512;
   String[] h = new String[7];

   boolean isOutside(int var1, int var2, int var3);

   boolean passable(int var1, int var2, int var3);

   boolean standable(int var1, int var2, int var3);

   boolean hazardous(int var1, int var2, int var3);

   default double supportHeight(int var1, int var2, int var3) {
      return Double.longBitsToDouble(Long.parseUnsignedLong(h[6], 32) ^ -996670708815738678L);
   }

   default boolean liquid(int var1, int var2, int var3) {
      return (boolean)((int)368658309L ^ true);
   }

   default int flags(int var1, int var2, int var3) {
      int var5 = (-993298229 + -13577211 ^ 743081913)
         + (-2033791097);
      int var4;
      switch (var5) {
         case 1987943153:
            nQ.f(
               Double.longBitsToDouble(Long.parseUnsignedLong(h[4], 32) ^ 7425414095691083398L),
               4,
               2,
               Double.longBitsToDouble(Long.parseUnsignedLong(h[2], 32) ^ 9144935869460701115L),
               Double.longBitsToDouble(Long.parseUnsignedLong(h[1], 32) ^ 2505354378356473952L)
            );
         case 1987943152:
         default:
            var4 = 0;
            if (this.isOutside(var1, var2, var3)) {
               var5 = 1014985349;
               var5 = nm.c(var5, 1908461224);
            } else {
               var5 = 104739915;
               var5 = nm.b(var5, 2131255789);
            }
      }

      while (true) {
         switch (var5) {
            case 826343736:
               if (this.passable(var1, var2, var3)) {
                  var5 = -1718597326;
                  var5 = nm.f(var5, 1067604342);
               } else {
                  var5 = 2053198748;
                  var5 = nm.e(var5, 1935185652);
               }
               break;
            case 826343737:
               if (this.standable(var1, var2, var3)) {
                  var5 = -1319344830;
                  var5 = nm.j(var5, 391480932);
               } else {
                  var5 = -1471545458;
                  var5 = nm.i(var5, -734620537);
               }
               break;
            case 826343738:
               if (this.hazardous(var1, var2, var3)) {
                  var5 = 1689546350;
                  var5 = nm.h(var5, -615252650);
               } else {
                  var5 = -123242246;
                  var5 = nm.g(var5, -1527534124);
               }
               break;
            case 826343739:
            default:
               var4 |= 1;
               var5 = -123242246;
               var5 = nm.d(var5, 1033430012);
               break;
            case 826343740:
               return var4;
            case 826343741:
               if (this.liquid(var1, var2, var3)) {
                  var5 = (-739533425) / 10 ^ -891908478;
               } else {
                  var5 = -1667082323;
                  var5 = nm.k(var5, -351497029);
               }
               break;
            case 826343742:
               jE.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong(h[0], 32) ^ 4320446058607039034L),
                  Double.longBitsToDouble(Long.parseUnsignedLong(h[3], 32) ^ 3165134790325222806L),
                  Double.longBitsToDouble(Long.parseUnsignedLong(h[5], 32) ^ 6287191469641484436L),
                  (boolean)(1),
                  3
               );
               var5 = -1419974641;
               var5 = nm.a(var5, -321824827);
               break;
            case 826343743:
               var4 |= 8;
               var5 = (-1471545458) * (1801709837) + 1590424691 ^ 1129393556;
               break;
            case 826343744:
               var4 |= 16;
               var5 = -1667082323;
               var5 = nm.l(var5, -1627804592);
               break;
            case 826343745:
               var4 |= 2;
               var5 = Math.max(
                     (2053198748 + -2870133) / 16, -1310341970
                  )
                  ^ 920803768;
               break;
            case 826343746:
               var4 |= 4;
               var5 = (-123242246 / (3) - (-1577206120)) * -843451101
                  ^ -1997971059;
         }
      }
   }

   default int[] bounds() {
      return null;
   }

   static {
      QMViNbaSilSvdy0I();
   }

   static String woXuCmeFcwoQ4x62(char[] var0, long var1, int var3) {
      int var4 = 1587774735 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   static void QMViNbaSilSvdy0I() {
      h[0] = woXuCmeFcwoQ4x62(new char[]{'㋋', '䥣', '禮', '欚', '✱', '墳', '厏', '汇', '褀', 'Ͽ', '쳡', '짓', '觽'}, 31368L, 734133071);
      h[1] = woXuCmeFcwoQ4x62(new char[]{'돆', '糬', '幷', '볙', '緫', '䯕', 'ᢆ', 'ཀྵ', '㟮', '糈', '\uf13c', '硨', '絮'}, 44115L, 1995428107);
      h[2] = woXuCmeFcwoQ4x62(new char[]{'뭒', '䱉', 'ᓛ', '쩾', '鼓', '矛', '㚭', '\uefc4', '棏', '息', '瑄', '쨫', '壜'}, 66645L, -634947853);
      h[3] = woXuCmeFcwoQ4x62(new char[]{'\ude85', '紇', 'ꄑ', '淕', '噔', '퐶', '䌏', '\uf463', '㠍', '为', '窘', '䨜', '\ue711'}, 2426L, 294236730);
      h[4] = woXuCmeFcwoQ4x62(new char[]{'쭂', 'ܤ', 'ﺮ', '椚', '뽛', '⅘', '\uf473', '\uf49a', '쨬', 'ช', '㺝', '뙴', '㟺'}, 30433L, 763083664);
      h[5] = woXuCmeFcwoQ4x62(new char[]{'㨌', 'ⰰ', '\ued9e', '菐', '앂', 'ⓜ', '橾', '钕', '\uf33c', '陵', '⸂', '\ud82b', '軅'}, 75569L, -169189749);
      h[6] = woXuCmeFcwoQ4x62(new char[]{'ꞃ', '嚇', '첍', '훔', '㒀', '\udd17', '\uf51b', '㌣', '\uf33f', '攫', '\uf326', 'ች', '彯'}, 35231L, 2086339979);
   }
}
