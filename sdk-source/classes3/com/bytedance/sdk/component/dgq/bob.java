package com.bytedance.sdk.component.dgq;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class bob implements View.OnTouchListener {
    private ViewConfiguration kq;
    private int oq = -1;

    public abstract void kq(View.OnTouchListener onTouchListener);

    public boolean kq(float f, float f2, float f3, float f4, Context context) {
        if (this.kq == null) {
            this.kq = ViewConfiguration.get(context);
        }
        if (this.oq == -1) {
            this.oq = this.kq.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.oq) && Math.abs(f2 - f4) <= ((float) this.oq);
    }
}
