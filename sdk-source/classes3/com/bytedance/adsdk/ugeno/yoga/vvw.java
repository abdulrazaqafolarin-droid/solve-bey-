package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            wki();
        } finally {
            super.finalize();
        }
    }

    public void wki() {
        long j = this.kq;
        if (j != 0) {
            this.kq = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
