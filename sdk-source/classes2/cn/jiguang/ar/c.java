package cn.jiguang.ar;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static Bundle a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.isEmpty() ? new Bundle() : new Bundle(bundle);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("BundleUtils", "copy bundle failed, fallback to copy constructor: " + th);
            try {
                return new Bundle(bundle);
            } catch (Throwable th2) {
                cn.jiguang.r.f.i("BundleUtils", "copy bundle fallback failed: " + th2);
                return new Bundle();
            }
        }
    }

    public static Bundle b(Bundle bundle) {
        Bundle bundleA = a(bundle);
        return bundleA == null ? new Bundle() : bundleA;
    }
}
