package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
abstract class Token {
    public static final Token b = new SimpleToken(null, 0, 0);
    public final Token a;

    public Token(Token token) {
        this.a = token;
    }

    public final Token a(int i, int i2) {
        return new SimpleToken(this, i, i2);
    }

    public final Token b(int i, int i2) {
        return new BinaryShiftToken(this, i, i2);
    }

    public abstract void c(BitArray bitArray, byte[] bArr);

    public final Token d() {
        return this.a;
    }
}
