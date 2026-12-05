package cn.jpush.android.s;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static int a = 0;
    private static WeakReference<Activity> b = null;
    private static String c = "";
    private static AtomicLong e = new AtomicLong(System.currentTimeMillis());
    private String d;

    public static long a() {
        return e.get();
    }

    private static Activity b(Context context) {
        try {
            if (b != null) {
                Logger.d("InAppLifeListener", "mActivity is null, try to user weakActivity: " + b);
                Activity activity = b.get();
                if (activity != null && !activity.isFinishing()) {
                    Logger.dd("InAppLifeListener", "use weak activity, " + b.get().getLocalClassName());
                    return activity;
                }
            }
            Activity activityK = cn.jpush.android.ad.b.k(context);
            if (activityK == null || activityK.isFinishing()) {
                return null;
            }
            Logger.dd("InAppLifeListener", "use current stack activity, " + activityK.getLocalClassName());
            b = new WeakReference<>(activityK);
            return null;
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", "getActivityInternal error, " + th.getMessage());
            return null;
        }
    }

    public void c(Activity activity) {
        a(activity);
    }

    public void d(Activity activity) {
        WeakReference<Activity> weakReference;
        if (activity == null || ((weakReference = b) != null && weakReference.get() == null)) {
            Logger.w("InAppLifeListener", "onActivityPaused activity is null");
            return;
        }
        try {
            WeakReference<Activity> weakReference2 = b;
            if (weakReference2 == null || weakReference2.get() != activity) {
                return;
            }
            b = new WeakReference<>(null);
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", " onActivityDestroyed error, " + th.getMessage());
        }
    }

    public void e(Activity activity) {
        if (activity == null) {
            Logger.w("InAppLifeListener", "onActivityStopped activity is null");
            return;
        }
        try {
            String name = activity.getClass().getName();
            Logger.d("InAppLifeListener", "[onActivityStopped], curClzName: " + name + ", latestCurClzName: " + c + ", activityTaskCount: " + a);
            cn.jpush.android.o.a.a().a(activity.getApplicationContext(), name);
            int i2 = a;
            if (i2 > 0) {
                a = i2 - 1;
            }
            if (a == 0 && !c.equals(name)) {
                a++;
            }
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", "onActivityStopped error, " + th.getMessage());
        }
    }

    public void f(Activity activity) {
        Logger.d("InAppLifeListener", "[onActivityDestroyed]");
        if (activity == null) {
            Logger.w("InAppLifeListener", "onActivityDestroyed activity is null");
            return;
        }
        try {
            cn.jpush.android.o.a.a().a(activity.getApplicationContext(), activity.getClass().getCanonicalName());
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", "onActivityDestroyed error, " + th.getMessage());
        }
    }

    public static Activity a(Context context) {
        return b(context);
    }

    public void b(Activity activity) {
        cn.jpush.android.o.a aVarA;
        if (activity == null) {
            Logger.w("InAppLifeListener", "onActivityStarted activity is null");
            return;
        }
        try {
            String name = activity.getClass().getName();
            Logger.d("InAppLifeListener", "[onActivityStarted], gLatestActivityName: " + c + ", activityTaskCount: " + a + " currentActivity: " + name);
            a(activity);
            Context appContext = JPushConstants.getAppContext(activity);
            String packageName = appContext.getPackageName();
            Logger.d("InAppLifeListener", "mLastPkg=" + this.d + " currentPkg=" + packageName);
            if (a != 0) {
                if (!TextUtils.equals(name, c) && TextUtils.equals(packageName, this.d)) {
                    Logger.d("InAppLifeListener", "use enter new activity,show inapp message");
                    aVarA = cn.jpush.android.o.a.a();
                }
                c = name;
                this.d = packageName;
                a++;
            }
            Logger.d("InAppLifeListener", "is foreground, change foreground state");
            e.set(System.currentTimeMillis());
            aVarA = cn.jpush.android.o.a.a();
            aVarA.a(appContext, true, name);
            c = name;
            this.d = packageName;
            a++;
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", "onActivityStarted error, " + th.getMessage());
        }
    }

    public void a(Activity activity) {
        b = new WeakReference<>(activity);
    }
}
