package cn.jpush.android.ad;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static WeakReference<Activity> a;

    public static Activity a() {
        WeakReference<Activity> weakReference = a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void b(Activity activity) {
        if (activity == null) {
            return;
        }
        a = new WeakReference<>(activity);
    }

    public static void c(Activity activity) {
        WeakReference<Activity> weakReference;
        if (activity == null || (weakReference = a) == null || weakReference.get() != activity) {
            return;
        }
        a.clear();
    }

    public static void a(Activity activity) {
    }

    public static void d(Activity activity) {
    }

    public static void e(Activity activity) {
    }
}
