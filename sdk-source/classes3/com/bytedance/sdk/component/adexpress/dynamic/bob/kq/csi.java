package com.bytedance.sdk.component.adexpress.dynamic.bob.kq;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi implements View.OnTouchListener {
    private boolean bob;
    private int csi;
    private com.bytedance.sdk.component.adexpress.dynamic.bob.syt fou;
    private float kq;
    private float oq;

    public csi(com.bytedance.sdk.component.adexpress.dynamic.bob.syt sytVar, int i) {
        this.fou = sytVar;
        this.csi = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.bob.syt sytVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.kq = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y2 = motionEvent.getY();
                this.oq = y2;
                if (Math.abs(y2 - this.kq) > 10.0f) {
                    this.bob = true;
                }
            }
        } else {
            if (!this.bob) {
                return false;
            }
            int iOq = com.bytedance.sdk.component.adexpress.fou.rjo.oq(com.bytedance.sdk.component.adexpress.fou.kq(), Math.abs(this.oq - this.kq));
            if (this.oq - this.kq < 0.0f && iOq > this.csi && (sytVar = this.fou) != null) {
                sytVar.kq();
                this.kq = 0.0f;
                this.oq = 0.0f;
                this.bob = false;
            }
        }
        return true;
    }
}
