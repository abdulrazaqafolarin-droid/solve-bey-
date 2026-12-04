package com.mathsolvenow.panda.app;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.activity.n;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.p;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b2;
import androidx.core.view.c0;
import androidx.core.view.c2;
import androidx.core.view.z;
import com.adjust.sdk.Adjust;
import com.google.android.gms.ads.AdActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ActivityTracker;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActivityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u0016\u00100\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00101R\u0016\u00103\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00105R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010/¨\u00068"}, d2 = {"Lcom/mathsolvenow/panda/app/ActivityTracker;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityCreated", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "", "activityName", "", "isHaveActivity", "(Ljava/lang/String;)Z", "h", "(Landroid/app/Activity;)Z", "c", "Ljava/lang/ref/SoftReference;", "f", "(Landroid/app/Activity;)Ljava/lang/ref/SoftReference;", "i", "(Ljava/lang/String;)V", "j", "e", "g", "", "a", "I", "mCount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "mStartTime", "Ljava/lang/String;", "mUuid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isActivityChangingConfigurations", "Ljava/lang/ref/SoftReference;", "mForegroundActivity", "mPendingTerminate", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "mActivityStack", "isColdLaunch", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityTracker.kt\ncom/mathsolvenow/panda/app/ActivityTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,239:1\n1869#2,2:240\n*S KotlinDebug\n*F\n+ 1 ActivityTracker.kt\ncom/mathsolvenow/panda/app/ActivityTracker\n*L\n148#1:240,2\n*E\n"})
public final class ActivityTracker implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int mCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long mStartTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String mUuid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isActivityChangingConfigurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public SoftReference<Activity> mForegroundActivity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean mPendingTerminate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<SoftReference<Activity>> mActivityStack = new LinkedList<>();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isColdLaunch = true;

    public static final WindowInsetsCompat d(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, 0);
        return windowInsetsCompat;
    }

    public static final void k() {
        Runtime.getRuntime().exit(0);
    }

    public final void c(Activity activity) {
        View viewFindViewById;
        if (h(activity)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                n.a(attributes, 2);
                activity.getWindow().setAttributes(attributes);
            }
            if (i >= 35 && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: u0.b
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        return ActivityTracker.d(view, windowInsetsCompat);
                    }
                });
                ViewCompat.requestApplyInsets(viewFindViewById);
            }
        }
    }

    public final void e(String activityName) {
        if (CollectionsKt.mutableListOf(new String[]{"ImagePickerActivity", "AdActivity", "WelcomeActivity", "LoginActivity", "FacebookActivity", "EmailLoginActivity", "EmailLinkLoginActivity", "QrLoginActivity", "OnBoardingActivity", "VipBuyMoreAIActivity", "VipPurchasedActivity", "VipBuySuccessActivity", "NativeFullActivity"}).contains(activityName)) {
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("应用退到后台时，过滤不需要展示广告的actvity:" + activityName);
        }
    }

    public final SoftReference<Activity> f(Activity activity) {
        Iterator<SoftReference<Activity>> it = this.mActivityStack.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SoftReference<Activity> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            SoftReference<Activity> softReference = next;
            if (softReference.get() == activity) {
                return softReference;
            }
        }
        return null;
    }

    public final void g() {
        Activity activity;
        SoftReference<Activity> softReference = this.mForegroundActivity;
        if (softReference == null || (activity = softReference.get()) == null) {
            return;
        }
        AppOpenAdHotStartHandler.INSTANCE.handleHotStart(activity);
    }

    public final boolean h(Activity activity) {
        return Intrinsics.areEqual(activity.getClass(), AdActivity.class);
    }

    public final void i(String activityName) {
        try {
            AppStatusManager appStatusManager = AppStatusManager.INSTANCE;
            boolean z = appStatusManager.getAppStatus() == 0;
            if (z) {
                appStatusManager.setAppStatus(1);
            }
            LogUtils.INSTANCE.debugInfo("启动", "ActivityTracker app 进入前台,curActivity:" + activityName + ",是否被回收：isForceKilled");
            this.mStartTime = System.currentTimeMillis();
            this.mUuid = UUID.randomUUID().toString();
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.solve_app_foreground, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", Long.valueOf(System.currentTimeMillis())), TuplesKt.to("curActivity", activityName), TuplesKt.to("isForceKilled", Boolean.valueOf(z))}));
            if (this.isColdLaunch) {
                this.isColdLaunch = false;
                return;
            }
            firebaseLogger.logEvent(FirebaseEvent.app_start_hot);
            e(activityName);
            g();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean isHaveActivity(@NotNull String activityName) {
        boolean z;
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Iterator<T> it = this.mActivityStack.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Activity activity = (Activity) ((SoftReference) it.next()).get();
            if (activity != null) {
                z = true;
                if (StringsKt.contains$default(activity.getClass().getSimpleName(), activityName, false, 2, (Object) null)) {
                    break;
                }
            }
        }
        return z;
    }

    public final void j(String activityName) {
        try {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("启动", "ActivityTracker app 进入后台,curActivity:" + activityName);
            HashMap map = new HashMap();
            long jCurrentTimeMillis = 0;
            if (this.mStartTime > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
                map.put("appDuration", Long.valueOf(jCurrentTimeMillis));
            }
            String str = this.mUuid;
            if (str != null) {
                map.put("appDurationUuid", str);
            }
            map.put("curActivity", activityName);
            map.put("time", Long.valueOf(System.currentTimeMillis()));
            logUtils.debugInfo("启动", "app 退出后台，在线时长：" + jCurrentTimeMillis);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_app_background, map);
            if (this.mPendingTerminate) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: u0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityTracker.k();
                    }
                }, 400L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivityStack.offer(new SoftReference<>(activity));
        c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SoftReference<Activity> softReferenceF = f(activity);
        if (softReferenceF != null) {
            this.mActivityStack.remove(softReferenceF);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Adjust.onPause();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        WindowInsetsController windowInsetsControllerA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (h(activity)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                n.a(attributes, 2);
                activity.getWindow().setAttributes(attributes);
            }
            if (i >= 35 && (windowInsetsControllerA = p.a(activity.getWindow().getDecorView())) != null) {
                z.a(windowInsetsControllerA, b2.a());
                c0.a(windowInsetsControllerA, c2.a());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Adjust.onResume();
        App.INSTANCE.setMCurrentActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        App.INSTANCE.setMCurrentActivity(activity);
        int i = this.mCount;
        this.mCount = i + 1;
        if (i != 0 || this.isActivityChangingConfigurations) {
            return;
        }
        this.mForegroundActivity = new SoftReference<>(activity);
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        i(simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.isActivityChangingConfigurations = zIsChangingConfigurations;
        int i = this.mCount - 1;
        this.mCount = i;
        if (i != 0 || zIsChangingConfigurations) {
            return;
        }
        this.mForegroundActivity = null;
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        j(simpleName);
    }
}
