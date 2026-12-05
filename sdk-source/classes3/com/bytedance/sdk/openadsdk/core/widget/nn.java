package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends rjo {
    private long kq;
    private long oq;

    public nn(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public void bob() {
        setVisibility(8);
        if (this.kq != 0) {
            this.oq = SystemClock.elapsedRealtime();
        }
    }

    public boolean fou() {
        return this.kq > 0 && this.oq > 0;
    }

    public long getDisplayDuration() {
        if (this.kq == 0) {
            return 0L;
        }
        if (this.oq == 0) {
            this.oq = SystemClock.elapsedRealtime();
        }
        return this.oq - this.kq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.rjo
    public boolean kq() {
        return false;
    }

    public void oq(uml umlVar, int i) {
        if (isShown()) {
            return;
        }
        oq();
        setVisibility(0);
        this.kq = SystemClock.elapsedRealtime();
        kq(umlVar, i);
    }
}
