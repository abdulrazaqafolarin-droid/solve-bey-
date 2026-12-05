package com.google.zxing.aztec.encoder;

import com.google.common.primitives.UnsignedBytes;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.CharacterSetECI;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class HighLevelEncoder {
    public static final String[] c = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    public static final int[][] d = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};
    public static final int[][] e;
    public static final int[][] f;
    public final byte[] a;
    public final Charset b;

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        e = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            e[0][i] = i - 63;
        }
        e[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            e[1][i2] = i2 - 95;
        }
        e[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            e[2][i3] = i3 - 46;
        }
        int[] iArr2 = e[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            e[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            int i6 = iArr4[i5];
            if (i6 > 0) {
                e[4][i6] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public HighLevelEncoder(byte[] bArr) {
        this.a = bArr;
        this.b = null;
    }

    public static Collection<State> a(Iterable<State> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State state : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.addFirst(state);
                    break;
                }
                State state2 = (State) it.next();
                if (state2.h(state)) {
                    break;
                }
                if (state.h(state2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    public static void c(State state, int i, int i2, Collection<State> collection) {
        State stateD = state.d(i);
        collection.add(stateD.i(4, i2));
        if (state.g() != 4) {
            collection.add(stateD.j(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(stateD.i(2, 16 - i2).i(2, 1));
        }
        if (state.e() > 0) {
            collection.add(state.a(i).a(i + 1));
        }
    }

    public static Collection<State> e(Iterable<State> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        Iterator<State> it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next(), i, i2, linkedList);
        }
        return a(linkedList);
    }

    public final void b(State state, int i, Collection<State> collection) {
        char c2 = (char) (this.a[i] & UnsignedBytes.MAX_VALUE);
        boolean z = e[state.g()][c2] > 0;
        State stateD = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = e[i2][c2];
            if (i3 > 0) {
                if (stateD == null) {
                    stateD = state.d(i);
                }
                if (!z || i2 == state.g() || i2 == 2) {
                    collection.add(stateD.i(i2, i3));
                }
                if (!z && f[state.g()][i2] >= 0) {
                    collection.add(stateD.j(i2, i3));
                }
            }
        }
        if (state.e() > 0 || e[state.g()][c2] == 0) {
            collection.add(state.a(i));
        }
    }

    public final Collection<State> d(Iterable<State> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        Iterator<State> it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next(), i, linkedList);
        }
        return a(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    public BitArray encode() {
        int i;
        State stateB = State.f;
        Charset charset = this.b;
        if (charset != null) {
            CharacterSetECI characterSetECI = CharacterSetECI.getCharacterSetECI(charset);
            if (characterSetECI == null) {
                throw new IllegalArgumentException("No ECI code for character set " + this.b);
            }
            stateB = stateB.b(characterSetECI.getValue());
        }
        Collection<State> collectionSingletonList = Collections.singletonList(stateB);
        int i2 = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i2 >= bArr.length) {
                return ((State) Collections.min(collectionSingletonList, new Comparator<State>() { // from class: com.google.zxing.aztec.encoder.HighLevelEncoder.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(State state, State state2) {
                        return state.f() - state2.f();
                    }
                })).k(this.a);
            }
            int i3 = i2 + 1;
            byte b = i3 < bArr.length ? bArr[i3] : (byte) 0;
            byte b2 = bArr[i2];
            if (b2 != 13) {
                if (b2 != 44) {
                    if (b2 != 46) {
                        if (b2 == 58 && b == 32) {
                            i = 5;
                        } else {
                            i = 0;
                        }
                    } else if (b == 32) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                } else if (b == 32) {
                    i = 4;
                } else {
                    i = 0;
                }
            } else if (b == 10) {
                i = 2;
            } else {
                i = 0;
            }
            if (i > 0) {
                collectionSingletonList = e(collectionSingletonList, i2, i);
                i2 = i3;
            } else {
                collectionSingletonList = d(collectionSingletonList, i2);
            }
            i2++;
        }
    }

    public HighLevelEncoder(byte[] bArr, Charset charset) {
        this.a = bArr;
        this.b = charset;
    }
}
