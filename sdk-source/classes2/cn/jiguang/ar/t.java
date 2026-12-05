package cn.jiguang.ar;

import java.security.SecureRandom;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class t {
    private static final SecureRandom a = new SecureRandom();

    public static int a(int i2) {
        if (i2 > 0) {
            return a.nextInt(i2);
        }
        throw new IllegalArgumentException("bound must be positive");
    }

    public static byte[] b(int i2) {
        byte[] bArr = new byte[i2];
        a.nextBytes(bArr);
        return bArr;
    }
}
