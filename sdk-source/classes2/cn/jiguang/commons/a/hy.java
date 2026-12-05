package cn.jiguang.commons.a;

import java.lang.ref.WeakReference;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class hy extends ThreadLocal<WeakReference<hz>> {
    private static WeakReference<hz> a() {
        try {
            return new WeakReference<>(new hz(Cipher.getInstance(d.f110j)));
        } catch (Throwable th) {
            di.d("SECURE", "failed to init thread local cipher: " + th.getMessage());
            return new WeakReference<>(null);
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ WeakReference<hz> initialValue() {
        return a();
    }
}
