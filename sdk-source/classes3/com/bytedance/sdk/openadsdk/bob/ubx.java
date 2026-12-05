package com.bytedance.sdk.openadsdk.bob;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx extends View {
    private final int kq;

    public ubx(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), this.kq);
    }

    public ubx(Context context, int i) {
        super(context);
        setBackgroundColor(i);
        this.kq = bss.oq(getContext(), 0.66f);
    }
}
