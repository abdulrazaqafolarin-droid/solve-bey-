package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TickerColumnManager {
    public final ArrayList<TickerColumn> a = new ArrayList<>();
    public final TickerDrawMetrics b;
    public TickerCharacterList[] c;
    public Set<Character> d;

    public TickerColumnManager(TickerDrawMetrics tickerDrawMetrics) {
        this.b = tickerDrawMetrics;
    }

    public void a(Canvas canvas, Paint paint) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            TickerColumn tickerColumn = this.a.get(i);
            tickerColumn.b(canvas, paint);
            canvas.translate(tickerColumn.e(), 0.0f);
        }
    }

    public TickerCharacterList[] b() {
        return this.c;
    }

    public char[] c() {
        int size = this.a.size();
        char[] cArr = new char[size];
        for (int i = 0; i < size; i++) {
            cArr[i] = this.a.get(i).d();
        }
        return cArr;
    }

    public float d() {
        int size = this.a.size();
        float fE = 0.0f;
        for (int i = 0; i < size; i++) {
            fE += this.a.get(i).e();
        }
        return fE;
    }

    public float e() {
        int size = this.a.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            f += this.a.get(i).f();
        }
        return f;
    }

    public void f() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).g();
        }
    }

    public void g(float f) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.get(i).h(f);
        }
    }

    public void h(String... strArr) {
        this.c = new TickerCharacterList[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this.c[i] = new TickerCharacterList(strArr[i]);
        }
        this.d = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            this.d.addAll(this.c[i2].d());
        }
        Iterator<TickerColumn> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().j(this.c);
        }
    }

    public void i(char[] cArr) {
        if (this.c == null) {
            throw new IllegalStateException("Need to call #setCharacterLists first.");
        }
        int i = 0;
        while (i < this.a.size()) {
            if (this.a.get(i).e() > 0.0f) {
                i++;
            } else {
                this.a.remove(i);
            }
        }
        int[] iArrComputeColumnActions = LevenshteinUtils.computeColumnActions(c(), cArr, this.d);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < iArrComputeColumnActions.length; i4++) {
            int i5 = iArrComputeColumnActions[i4];
            if (i5 == 0) {
                this.a.get(i2).k(cArr[i3]);
                i2++;
                i3++;
            } else if (i5 == 1) {
                this.a.add(i2, new TickerColumn(this.c, this.b));
                this.a.get(i2).k(cArr[i3]);
                i2++;
                i3++;
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException("Unknown action: " + iArrComputeColumnActions[i4]);
                }
                this.a.get(i2).k((char) 0);
                i2++;
            }
        }
    }
}
