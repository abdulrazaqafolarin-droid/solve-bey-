package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx {
    private static final byte[] kq = kq("VP8X");

    private static byte[] kq(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static boolean kq(byte[] bArr, int i) {
        try {
            boolean zKq = kq(bArr, i + 12, kq);
            int i2 = i + 20;
            if (bArr.length <= i2) {
                return false;
            }
            boolean z2 = (bArr[i2] & 2) == 2;
            if (zKq && z2) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean kq(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
