package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cn.jiguang.aq.b;
import cn.jiguang.aq.d;
import cn.jiguang.ar.c;
import cn.jiguang.r.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class JCoreInternalHelper {
    private static final String TAG = "JCoreInternalHelper";
    private static JCoreHelperAction jCoreHelperAction;
    private AtomicReference<JCoreHelperAction> localJCoreHelperAction;
    private long startId;

    public static final class a {
        private static final JCoreInternalHelper a = new JCoreInternalHelper();
    }

    private JCoreInternalHelper() {
        this.localJCoreHelperAction = new AtomicReference<>();
        this.startId = 0L;
    }

    private Bundle addStartId(Context context, int i2, Bundle bundle) {
        if (i2 != 2) {
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Throwable unused) {
                }
            }
            bundle.putLong("jg_time_start_id", getStartId());
        }
        return bundle;
    }

    public static JCoreInternalHelper getInstance() {
        return a.a;
    }

    public Object commonMethod(final Context context, final String str, final Object obj) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onCommonMethod(context, str, obj);
        }
        d.a("NORMAL_TASK", new b("JCoreInternalHelper#commonMethod") { // from class: cn.jiguang.internal.JCoreInternalHelper.3
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    JCoreInternalHelper.this.initLoad(context);
                    JCoreInternalHelper.jCoreHelperAction.onCommonMethod(context, str, obj);
                } catch (Throwable th) {
                    f.i(JCoreInternalHelper.TAG, "commonMethod e:" + th);
                }
            }
        });
        return null;
    }

    public Bundle directHandle(final Context context, final String str, final String str2, final Bundle bundle) {
        d.a("DYNAMIC_LOAD_TASK", new b("JCoreInternalHelper#directHandle") { // from class: cn.jiguang.internal.JCoreInternalHelper.2
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    if (JCoreInternalHelper.jCoreHelperAction != null) {
                        JCoreInternalHelper.jCoreHelperAction.directHandle(context, str, str2, bundle);
                    } else {
                        JCoreInternalHelper.this.initLoad(context);
                        JCoreInternalHelper.jCoreHelperAction.directHandle(context, str, str2, bundle);
                    }
                } catch (Throwable th) {
                    f.i(JCoreInternalHelper.TAG, "directHandle e:" + th);
                }
            }
        });
        return new Bundle();
    }

    public long getStartId() {
        if (this.startId == 0) {
            this.startId = SystemClock.elapsedRealtime();
        }
        return this.startId;
    }

    public synchronized void initLoad(Context context) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return;
        }
        if (context == null) {
            return;
        }
        if (jCoreHelperAction2 == null) {
            f.c(TAG, "load action by local");
            jCoreHelperAction = new cn.jiguang.c.b();
        }
    }

    public Object onEvent(final Context context, final String str, final int i2, boolean z, final String str2, Bundle bundle, final Object... objArr) {
        Bundle bundleAddStartId = addStartId(context, i2, bundle);
        if (z) {
            final Bundle bundleB = c.b(bundleAddStartId);
            d.a("DYNAMIC_LOAD_TASK", new b("JCoreInternalHelper#onEvent") { // from class: cn.jiguang.internal.JCoreInternalHelper.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        JCoreInternalHelper.this.initLoad(context);
                        JCoreInternalHelper.jCoreHelperAction.onEvent(context, str, i2, str2, bundleB, objArr);
                    } catch (Throwable th) {
                        f.i(JCoreInternalHelper.TAG, "onEvent e:" + th);
                    }
                }
            }, !cn.jiguang.c.b.a.contains(Integer.valueOf(i2)));
            return null;
        }
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onEvent(context, str, i2, str2, bundleAddStartId, objArr);
        }
        JCoreHelperAction bVar = this.localJCoreHelperAction.get();
        if (bVar == null) {
            bVar = new cn.jiguang.c.b();
            this.localJCoreHelperAction.set(bVar);
        }
        return bVar.onEvent(context, str, i2, str2, bundleAddStartId, objArr);
    }

    public void setStartId(Context context) {
        if (this.startId == 0) {
            this.startId = SystemClock.elapsedRealtime();
        }
    }
}
