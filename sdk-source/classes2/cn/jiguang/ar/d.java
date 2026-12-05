package cn.jiguang.ar;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static final AtomicReference<Context> a = new AtomicReference<>();

    public static Context a() {
        return a(null);
    }

    public static Context a(Context context) {
        AtomicReference<Context> atomicReference = a;
        Context applicationContext = atomicReference.get();
        if (applicationContext == null) {
            if (context != null) {
                applicationContext = context.getApplicationContext();
            }
            atomicReference.set(applicationContext);
        }
        return applicationContext;
    }
}
