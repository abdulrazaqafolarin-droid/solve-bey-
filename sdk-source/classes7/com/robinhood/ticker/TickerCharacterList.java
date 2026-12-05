package com.robinhood.ticker;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TickerCharacterList {
    public final int a;
    public final char[] b;
    public final Map<Character, Integer> c;

    /* JADX INFO: renamed from: com.robinhood.ticker.TickerCharacterList$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TickerView.ScrollingDirection.values().length];
            a = iArr;
            try {
                iArr[TickerView.ScrollingDirection.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TickerView.ScrollingDirection.UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TickerView.ScrollingDirection.ANY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class CharacterIndices {
        public final int a;
        public final int b;

        public CharacterIndices(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public TickerCharacterList(String str) {
        int i = 0;
        if (str.contains(Character.toString((char) 0))) {
            throw new IllegalArgumentException("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        this.a = length;
        this.c = new HashMap(length);
        for (int i2 = 0; i2 < length; i2++) {
            this.c.put(Character.valueOf(charArray[i2]), Integer.valueOf(i2));
        }
        char[] cArr = new char[(length * 2) + 1];
        this.b = cArr;
        cArr[0] = 0;
        while (i < length) {
            char[] cArr2 = this.b;
            int i3 = i + 1;
            cArr2[i3] = charArray[i];
            cArr2[length + 1 + i] = charArray[i];
            i = i3;
        }
    }

    public CharacterIndices a(char c, char c3, TickerView.ScrollingDirection scrollingDirection) {
        int iC = c(c);
        int iC2 = c(c3);
        if (iC < 0 || iC2 < 0) {
            return null;
        }
        int i = AnonymousClass1.a[scrollingDirection.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && c != 0 && c3 != 0) {
                    if (iC2 < iC) {
                        int i2 = iC - iC2;
                        int i3 = this.a;
                        if ((i3 - iC) + iC2 < i2) {
                            iC2 += i3;
                        }
                    } else if (iC < iC2) {
                        int i4 = iC2 - iC;
                        int i5 = this.a;
                        if ((i5 - iC2) + iC < i4) {
                            iC += i5;
                        }
                    }
                }
            } else if (iC < iC2) {
                iC += this.a;
            }
        } else if (c3 == 0) {
            iC2 = this.b.length;
        } else if (iC2 < iC) {
            iC2 += this.a;
        }
        return new CharacterIndices(iC, iC2);
    }

    public char[] b() {
        return this.b;
    }

    public final int c(char c) {
        if (c == 0) {
            return 0;
        }
        if (this.c.containsKey(Character.valueOf(c))) {
            return this.c.get(Character.valueOf(c)).intValue() + 1;
        }
        return -1;
    }

    public Set<Character> d() {
        return this.c.keySet();
    }
}
