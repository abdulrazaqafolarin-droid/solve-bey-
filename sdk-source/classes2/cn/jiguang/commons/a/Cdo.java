package cn.jiguang.commons.a;

import java.lang.ref.WeakReference;
import java.security.SecureRandom;

/* JADX INFO: renamed from: cn.jiguang.commons.a.do, reason: invalid class name */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class Cdo extends ThreadLocal<WeakReference<SecureRandom>> {
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ WeakReference<SecureRandom> initialValue() {
        return new WeakReference<>(new SecureRandom());
    }
}
