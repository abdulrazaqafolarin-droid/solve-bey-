package cn.jiguang.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class hg {
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final Handler b = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap<String, hi> c = new ConcurrentHashMap<>(32);

    private hg() {
    }

    public static hg a() {
        return hh.a;
    }

    public static void b() {
        for (hi hiVar : c.values()) {
            if (hiVar != null) {
                hiVar.a();
                b.removeCallbacks(hiVar);
            }
        }
        c.clear();
    }

    public /* synthetic */ hg(byte b2) {
        this();
    }

    public static void a(String str, dr drVar, long j2) {
        if (str == null || j2 < 0) {
            return;
        }
        ConcurrentHashMap<String, hi> concurrentHashMap = c;
        hi hiVar = concurrentHashMap.get(str);
        if (hiVar != null) {
            hiVar.a();
            b.removeCallbacks(hiVar);
        }
        hi hiVar2 = new hi(drVar, str);
        concurrentHashMap.put(str, hiVar2);
        b.postDelayed(hiVar2, j2);
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && c.containsKey(str);
    }
}
