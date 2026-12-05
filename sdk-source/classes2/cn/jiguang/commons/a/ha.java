package cn.jiguang.commons.a;

import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ha {
    private static final ThreadLocal<WeakReference<MessageDigest>> a = new hb();
    private static final ThreadLocal<WeakReference<MessageDigest>> b = new hc();
    private static final ThreadLocal<WeakReference<MessageDigest>> c = new hd();

    public static String a(String str) {
        byte[] bArrC = c(str);
        return bArrC != null ? a(bArrC, false, (char) 0) : "";
    }

    public static String b(byte[] bArr) {
        MessageDigest messageDigestB;
        byte[] bArrDigest = (bArr == null || (messageDigestB = b(d.f107g)) == null) ? null : messageDigestB.digest(bArr);
        return bArrDigest != null ? a(bArrDigest, false, (char) 0) : "";
    }

    private static byte[] c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return c(str.getBytes("UTF-8"));
        } catch (Throwable th) {
            di.d("DigestUtils", "md5 encoding error: " + th.getMessage());
            return null;
        }
    }

    public static String a(byte[] bArr) {
        byte[] bArrC = c(bArr);
        return bArrC != null ? a(bArrC, false, (char) 0) : "";
    }

    private static MessageDigest b(String str) {
        MessageDigest messageDigest;
        ThreadLocal<WeakReference<MessageDigest>> threadLocal;
        WeakReference<MessageDigest> weakReference;
        try {
            String str2 = d.f;
            if (str2.equals(str)) {
                threadLocal = a;
                WeakReference<MessageDigest> weakReference2 = threadLocal.get();
                messageDigest = weakReference2 != null ? weakReference2.get() : null;
                if (messageDigest == null) {
                    messageDigest = MessageDigest.getInstance(str2);
                    weakReference = new WeakReference<>(messageDigest);
                    threadLocal.set(weakReference);
                }
            } else {
                String str3 = d.f107g;
                if (str3.equals(str)) {
                    ThreadLocal<WeakReference<MessageDigest>> threadLocal2 = b;
                    WeakReference<MessageDigest> weakReference3 = threadLocal2.get();
                    messageDigest = weakReference3 != null ? weakReference3.get() : null;
                    if (messageDigest == null) {
                        MessageDigest messageDigest2 = MessageDigest.getInstance(str3);
                        threadLocal2.set(new WeakReference<>(messageDigest2));
                        messageDigest = messageDigest2;
                    }
                } else {
                    String str4 = d.f108h;
                    if (str4.equals(str)) {
                        threadLocal = c;
                        WeakReference<MessageDigest> weakReference4 = threadLocal.get();
                        messageDigest = weakReference4 != null ? weakReference4.get() : null;
                        if (messageDigest == null) {
                            messageDigest = MessageDigest.getInstance(str4);
                            weakReference = new WeakReference<>(messageDigest);
                            threadLocal.set(weakReference);
                        }
                    } else {
                        messageDigest = null;
                    }
                }
            }
            if (messageDigest != null) {
                messageDigest.reset();
            }
            return messageDigest;
        } catch (Throwable th) {
            di.d("DigestUtils", "failed to get digest: " + th.getMessage());
            return null;
        }
    }

    private static byte[] c(byte[] bArr) {
        MessageDigest messageDigestB;
        if (bArr == null || (messageDigestB = b(d.f)) == null) {
            return null;
        }
        return messageDigestB.digest(bArr);
    }

    private static String a(byte[] bArr, boolean z, char c2) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            int i2 = b2 & 255;
            if (i2 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }
}
