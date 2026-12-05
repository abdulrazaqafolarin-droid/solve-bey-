package com.bytedance.adsdk.oq.bob;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    private final String bob;
    public final float kq;
    public final float oq;

    public rhi(String str, float f, float f2) {
        this.bob = str;
        this.oq = f2;
        this.kq = f;
    }

    public boolean kq(String str) {
        if (this.bob.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.bob.endsWith("\r")) {
            String str2 = this.bob;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
