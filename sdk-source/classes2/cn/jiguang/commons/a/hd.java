package cn.jiguang.commons.a;

import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class hd extends ThreadLocal<WeakReference<MessageDigest>> {
    private static WeakReference<MessageDigest> a() {
        try {
            return new WeakReference<>(MessageDigest.getInstance(d.f108h));
        } catch (Throwable th) {
            di.d("DigestUtils", "failed to init sha256 digest: " + th.getMessage());
            return new WeakReference<>(null);
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ WeakReference<MessageDigest> initialValue() {
        return a();
    }
}
