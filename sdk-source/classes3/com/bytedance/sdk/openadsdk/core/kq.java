package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class kq {
    private static final String kq = bob();
    private static final String oq = sns.fou().csi();

    private static String bob() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i = 23; i >= 0; i--) {
            cArr2[23 - i] = (char) (cArr[i] ^ 255);
        }
        return new String(cArr2);
    }

    public static String kq() {
        return new String(Base64.decode(kq, 0)).substring(2);
    }

    public static String oq() {
        return new String(Base64.decode(oq, 0)).substring(2);
    }
}
