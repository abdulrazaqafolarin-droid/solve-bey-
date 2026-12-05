package cn.jiguang.commons.a;

import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class eb {
    public static final String a = hf.a(new byte[]{96, 89, 98, 99, 101, 89, 76, 106, 38, 96, 116, 66, 83, 112, 103, 120, Utf8.REPLACEMENT_BYTE, 67, 84, 120, 122, 98, 81, 112});
    public static final String b = hf.a(new byte[]{81, 112, 74, 108, 124, 127, 125, 67, 14, 111, 109, 100, 98, 89, 79, 119, 38, 115, 127, 84, 96, 89});

    private static int a(byte[] bArr, byte[] bArr2, int i2) {
        if (bArr != null && bArr2 != null) {
            try {
                if (bArr2.length == 0) {
                    return i2;
                }
                if (i2 < 0 || bArr.length < bArr2.length) {
                    return -1;
                }
                while (i2 <= bArr.length - bArr2.length) {
                    for (int i3 = 0; i3 < bArr2.length; i3++) {
                        if (bArr[i2 + i3] != bArr2[i3]) {
                            i2++;
                        }
                    }
                    return i2;
                }
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public static String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return a(bArr, a.getBytes("UTF-8"), b.getBytes("UTF-8"));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int iA;
        int length;
        int length2;
        try {
            int iA2 = a(bArr, bArr2, 0);
            if (iA2 == -1 || (iA = a(bArr, bArr3, bArr2.length + iA2)) == -1 || (length2 = iA - (length = iA2 + bArr2.length)) < 0) {
                return null;
            }
            if (length2 == 0) {
                return "";
            }
            if (length + length2 > bArr.length) {
                return null;
            }
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr, length, bArr4, 0, length2);
            String str = new String(bArr4, "UTF-8");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str.trim();
        } catch (Throwable unused) {
            return null;
        }
    }
}
