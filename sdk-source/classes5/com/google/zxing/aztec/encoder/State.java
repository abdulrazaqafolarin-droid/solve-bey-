package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class State {
    public static final State f = new State(Token.b, 0, 0, 0);
    public final int a;
    public final Token b;
    public final int c;
    public final int d;
    public final int e;

    public State(Token token, int i, int i2, int i3) {
        this.b = token;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = c(i2);
    }

    public static int c(int i) {
        if (i > 62) {
            return 21;
        }
        if (i > 31) {
            return 20;
        }
        return i > 0 ? 10 : 0;
    }

    public State a(int i) {
        int i2;
        Token tokenA = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int i5 = HighLevelEncoder.d[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            tokenA = tokenA.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        State state = new State(tokenA, i3, i8 + 1, i4 + i2);
        return state.c == 2078 ? state.d(i + 1) : state;
    }

    public State b(int i) {
        Token tokenA;
        Token token = j(4, 0).b;
        int length = 3;
        if (i < 0) {
            tokenA = token.a(0, 3);
        } else {
            if (i > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i).getBytes(StandardCharsets.ISO_8859_1);
            Token tokenA2 = token.a(bytes.length, 3);
            for (byte b : bytes) {
                tokenA2 = tokenA2.a(b - 46, 4);
            }
            length = 3 + (bytes.length * 4);
            tokenA = tokenA2;
        }
        return new State(tokenA, this.a, 0, this.d + length);
    }

    public State d(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new State(this.b.b(i - i2, i2), this.a, 0, this.d);
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.a;
    }

    public boolean h(State state) {
        int i = this.d + (HighLevelEncoder.d[this.a][state.a] >> 16);
        int i2 = this.c;
        int i3 = state.c;
        if (i2 < i3) {
            i += state.e - this.e;
        } else if (i2 > i3 && i3 > 0) {
            i += 10;
        }
        return i <= state.d;
    }

    public State i(int i, int i2) {
        int i3 = this.d;
        Token tokenA = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = HighLevelEncoder.d[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            tokenA = tokenA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new State(tokenA.a(i2, i8), i, 0, i3 + i8);
    }

    public State j(int i, int i2) {
        Token token = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        return new State(token.a(HighLevelEncoder.f[i3][i], i4).a(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    public BitArray k(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (Token tokenD = d(bArr.length).b; tokenD != null; tokenD = tokenD.d()) {
            arrayList.add(tokenD);
        }
        BitArray bitArray = new BitArray();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Token) arrayList.get(size)).c(bitArray, bArr);
        }
        return bitArray;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.c[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
