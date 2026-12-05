package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TickerColumn {
    public TickerCharacterList[] a;
    public final TickerDrawMetrics b;
    public char c = 0;
    public char d = 0;
    public char[] e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public int q;

    public TickerColumn(TickerCharacterList[] tickerCharacterListArr, TickerDrawMetrics tickerDrawMetrics) {
        this.a = tickerCharacterListArr;
        this.b = tickerDrawMetrics;
    }

    public final void a() {
        float fC = this.b.c(this.d);
        float f = this.l;
        float f2 = this.m;
        if (f != f2 || f2 == fC) {
            return;
        }
        this.m = fC;
        this.l = fC;
        this.n = fC;
    }

    public void b(Canvas canvas, Paint paint) {
        if (c(canvas, paint, this.e, this.h, this.i)) {
            int i = this.h;
            if (i >= 0) {
                this.c = this.e[i];
            }
            this.o = this.i;
        }
        c(canvas, paint, this.e, this.h + 1, this.i - this.j);
        c(canvas, paint, this.e, this.h - 1, this.i + this.j);
    }

    public final boolean c(Canvas canvas, Paint paint, char[] cArr, int i, float f) {
        if (i < 0 || i >= cArr.length) {
            return false;
        }
        canvas.drawText(cArr, i, 1, 0.0f, f, paint);
        return true;
    }

    public char d() {
        return this.c;
    }

    public float e() {
        a();
        return this.l;
    }

    public float f() {
        a();
        return this.n;
    }

    public void g() {
        a();
        this.n = this.l;
    }

    public void h(float f) {
        if (f == 1.0f) {
            this.c = this.d;
            this.o = 0.0f;
            this.p = 0.0f;
        }
        float fB = this.b.b();
        float fAbs = ((Math.abs(this.g - this.f) * fB) * f) / fB;
        int i = (int) fAbs;
        float f2 = this.p * (1.0f - f);
        int i2 = this.q;
        this.i = ((fAbs - i) * fB * i2) + f2;
        this.h = this.f + (i * i2);
        this.j = fB;
        float f3 = this.k;
        this.l = f3 + ((this.m - f3) * f);
    }

    public final void i() {
        this.e = null;
        int i = 0;
        while (true) {
            TickerCharacterList[] tickerCharacterListArr = this.a;
            if (i >= tickerCharacterListArr.length) {
                break;
            }
            TickerCharacterList.CharacterIndices characterIndicesA = tickerCharacterListArr[i].a(this.c, this.d, this.b.d());
            if (characterIndicesA != null) {
                this.e = this.a[i].b();
                this.f = characterIndicesA.a;
                this.g = characterIndicesA.b;
            }
            i++;
        }
        if (this.e == null) {
            char c = this.c;
            char c3 = this.d;
            if (c == c3) {
                this.e = new char[]{c};
                this.g = 0;
                this.f = 0;
            } else {
                this.e = new char[]{c, c3};
                this.f = 0;
                this.g = 1;
            }
        }
    }

    public void j(TickerCharacterList[] tickerCharacterListArr) {
        this.a = tickerCharacterListArr;
    }

    public void k(char c) {
        this.d = c;
        this.k = this.l;
        float fC = this.b.c(c);
        this.m = fC;
        this.n = Math.max(this.k, fC);
        i();
        this.q = this.g >= this.f ? 1 : -1;
        this.p = this.o;
        this.o = 0.0f;
    }
}
