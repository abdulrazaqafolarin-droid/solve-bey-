package com.bytedance.sdk.component.adexpress.dynamic.fou;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq {
    public float kq;
    public float oq;

    public dgq(float f, float f2) {
        this.kq = f;
        this.oq = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            dgq dgqVar = (dgq) obj;
            if (Float.compare(dgqVar.kq, this.kq) == 0 && Float.compare(dgqVar.oq, this.oq) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.kq), Float.valueOf(this.oq)});
    }
}
