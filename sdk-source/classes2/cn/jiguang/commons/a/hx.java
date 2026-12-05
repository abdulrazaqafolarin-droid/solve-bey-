package cn.jiguang.commons.a;

import android.text.TextUtils;
import android.util.Base64;
import java.lang.ref.WeakReference;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class hx {
    private static final ThreadLocal<WeakReference<hz>> a = new hy();

    public static String a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return a(str.getBytes("UTF-8"), str2, str2);
            } catch (Throwable th) {
                di.d("SECURE", "failed to aes encrypt: " + th.getMessage());
            }
        }
        return "";
    }

    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return new String(a(str, str2, str2), "UTF-8");
            } catch (Throwable th) {
                di.d("SECURE", "failed to aes decrypt: " + th.getMessage());
            }
        }
        return "";
    }

    public static String a(byte[] bArr, String str, String str2) {
        if (bArr == null || str == null || str2 == null) {
            return null;
        }
        return Base64.encodeToString(a(bArr, str, str2, true), 2);
    }

    public static byte[] a(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        return a(Base64.decode(str, 2), str2, str3, false);
    }

    public static byte[] a(byte[] bArr, String str, String str2, boolean z) {
        byte[] bArr2;
        if (str == null || str2 == null || bArr == null) {
            return null;
        }
        ThreadLocal<WeakReference<hz>> threadLocal = a;
        WeakReference<hz> weakReference = threadLocal.get();
        hz hzVar = weakReference != null ? weakReference.get() : null;
        if (hzVar == null || hzVar.a == null) {
            hz hzVar2 = new hz(Cipher.getInstance(d.f110j));
            threadLocal.set(new WeakReference<>(hzVar2));
            hzVar = hzVar2;
        }
        try {
            if (!TextUtils.equals(hzVar.b, str) || !TextUtils.equals(hzVar.c, str2) || !Objects.equals(hzVar.d, Boolean.valueOf(z))) {
                if (TextUtils.isEmpty(str)) {
                    bArr2 = new byte[0];
                } else {
                    int length = str.length() / 2;
                    byte[] bytes = str.substring(0, length).getBytes("UTF-8");
                    byte[] bytes2 = str.substring(length).getBytes("UTF-8");
                    byte[] bArr3 = new byte[bytes.length + bytes2.length];
                    System.arraycopy(bytes, 0, bArr3, 0, bytes.length);
                    System.arraycopy(bytes2, 0, bArr3, bytes.length, bytes2.length);
                    bArr2 = bArr3;
                }
                hzVar.a.init(z ? 1 : 2, new SecretKeySpec(bArr2, d.f109i), new IvParameterSpec(str2.getBytes("UTF-8")));
                hzVar.b = str;
                hzVar.c = str2;
                hzVar.d = Boolean.valueOf(z);
            }
            return hzVar.a.doFinal(bArr);
        } catch (Throwable th) {
            a.remove();
            throw th;
        }
    }
}
