package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class BarcodeMetadata {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public BarcodeMetadata(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i4;
        this.c = i2;
        this.d = i3;
        this.e = i2 + i3;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.c;
    }
}
