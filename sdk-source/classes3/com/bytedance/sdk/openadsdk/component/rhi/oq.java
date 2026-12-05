package com.bytedance.sdk.openadsdk.component.rhi;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements Handler.Callback {
    private kq bob;
    private long nn;
    private final com.bytedance.sdk.openadsdk.component.syt.kq oq;
    private boolean rjo;
    private long ubx;
    private boolean vvw;
    private Handler kq = new Handler(Looper.myLooper(), this);
    private int fou = 0;
    private int csi = 5;
    private int rhi = 0;
    private final int syt = 1000;
    private int dgq = 1000;

    public oq(com.bytedance.sdk.openadsdk.component.syt.kq kqVar) {
        this.oq = kqVar;
    }

    public void bob() {
        if (this.kq != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.fou;
            this.kq.sendMessage(messageObtain);
        }
    }

    public void csi() {
        this.kq.removeCallbacksAndMessages(null);
        this.kq = null;
    }

    public void fou() {
        Handler handler = this.kq;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.kq != null) {
            int i = message.arg1;
            kq(i);
            if (i > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i - 1;
                this.kq.sendMessageDelayed(messageObtain, this.dgq);
            }
        }
        return true;
    }

    public void kq(int i) {
        this.fou = i;
        int i2 = this.csi - i;
        this.oq.oq(((long) i2) * 1000);
        boolean z2 = true;
        if (i <= 0) {
            kq kqVar = this.bob;
            if (kqVar != null && !this.rjo) {
                kqVar.oq();
                this.rjo = true;
            }
            i = 0;
        }
        kq kqVar2 = this.bob;
        if (kqVar2 != null) {
            int iMax = Math.max(this.rhi - i2, 0);
            if (i != 0 && i2 < this.rhi) {
                z2 = false;
            }
            kqVar2.kq(iMax, z2);
        }
    }

    public void oq(int i) {
        this.rhi = Math.min(i, this.csi);
    }

    public void oq() {
        Handler handler = this.kq;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.csi, 0));
        }
    }

    public void kq(float f) {
        int i = (int) f;
        this.csi = i;
        if (i <= 0) {
            this.csi = 5;
        }
    }

    public void kq(kq kqVar) {
        this.bob = kqVar;
    }

    public int kq() {
        return this.rhi;
    }

    public void kq(int i, float f, boolean z2) {
        com.bytedance.sdk.openadsdk.component.syt.kq kqVar;
        if ((i == 1 || i == 2) && this.vvw != z2) {
            this.vvw = z2;
            if (i == 1 && (kqVar = this.oq) != null) {
                kqVar.kq(z2);
            }
            if (z2) {
                try {
                    this.dgq = (int) (1000.0f / f);
                    this.ubx = System.currentTimeMillis();
                    return;
                } catch (Throwable unused) {
                }
            } else {
                long jCurrentTimeMillis = this.nn + (System.currentTimeMillis() - this.ubx);
                this.nn = jCurrentTimeMillis;
                com.bytedance.sdk.openadsdk.component.syt.kq kqVar2 = this.oq;
                if (kqVar2 != null) {
                    kqVar2.kq(jCurrentTimeMillis);
                }
            }
            this.dgq = 1000;
        }
    }
}
