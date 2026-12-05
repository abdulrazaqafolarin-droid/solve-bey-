package com.google.zxing.oned.rss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class Pair extends DataCharacter {
    public final FinderPattern c;
    public int d;

    public Pair(int i, int i2, FinderPattern finderPattern) {
        super(i, i2);
        this.c = finderPattern;
    }

    public int a() {
        return this.d;
    }

    public FinderPattern b() {
        return this.c;
    }

    public void c() {
        this.d++;
    }
}
