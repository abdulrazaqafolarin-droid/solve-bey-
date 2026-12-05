package com.robinhood.ticker;

import android.graphics.Paint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TickerDrawMetrics {
    public final Paint a;
    public float c;
    public float d;
    public final Map<Character, Float> b = new HashMap(256);
    public TickerView.ScrollingDirection e = TickerView.ScrollingDirection.ANY;

    public TickerDrawMetrics(Paint paint) {
        this.a = paint;
        e();
    }

    public float a() {
        return this.d;
    }

    public float b() {
        return this.c;
    }

    public float c(char c) {
        if (c == 0) {
            return 0.0f;
        }
        Float f = this.b.get(Character.valueOf(c));
        if (f != null) {
            return f.floatValue();
        }
        float fMeasureText = this.a.measureText(Character.toString(c));
        this.b.put(Character.valueOf(c), Float.valueOf(fMeasureText));
        return fMeasureText;
    }

    public TickerView.ScrollingDirection d() {
        return this.e;
    }

    public void e() {
        this.b.clear();
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        float f = fontMetrics.bottom;
        float f2 = fontMetrics.top;
        this.c = f - f2;
        this.d = -f2;
    }

    public void f(TickerView.ScrollingDirection scrollingDirection) {
        this.e = scrollingDirection;
    }
}
