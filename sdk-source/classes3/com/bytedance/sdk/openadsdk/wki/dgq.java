package com.bytedance.sdk.openadsdk.wki;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq {
    private final AudioManager kq;
    private int oq = -1;
    private boolean bob = false;

    public dgq(Context context) {
        this.kq = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int kq() {
        return this.oq;
    }

    public void kq(boolean z2) {
        kq(z2, false);
    }

    public void kq(boolean z2, boolean z3) {
        if (this.kq == null) {
            return;
        }
        int i = 0;
        if (z2) {
            int iRjo = DeviceUtils.rjo();
            if (iRjo != 0) {
                this.oq = iRjo;
            } else if (!z3) {
                return;
            }
            kq(3, 0, 0);
            this.bob = true;
            return;
        }
        int iDgq = this.oq;
        if (iDgq == 0) {
            iDgq = DeviceUtils.dgq() / 15;
        } else {
            if (iDgq == -1) {
                if (!z3) {
                    return;
                } else {
                    iDgq = DeviceUtils.dgq() / 15;
                }
            }
            this.oq = -1;
            kq(3, iDgq, i);
            this.bob = true;
        }
        i = 1;
        this.oq = -1;
        kq(3, iDgq, i);
        this.bob = true;
    }

    private void kq(int i, int i2, int i3) {
        try {
            this.kq.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
