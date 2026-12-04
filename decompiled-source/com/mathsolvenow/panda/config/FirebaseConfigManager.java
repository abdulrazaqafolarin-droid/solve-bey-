package com.mathsolvenow.panda.config;

import com.blankj.utilcode.util.GsonUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.RemoteConfigKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestConfig;
import com.mathsolvenow.panda.app.util.abtest.RemoteTestItem;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FirebaseConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00042\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J1\u0010\u001a\u001a\u00020\u00042\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003R\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010)¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/config/FirebaseConfigManager;", "", "<init>", "()V", "", "initialize", "", "key", "", "getBoolean", "(Ljava/lang/String;)Z", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "", "getLong", "(Ljava/lang/String;)J", "", "getDouble", "(Ljava/lang/String;)D", "Lkotlin/Function1;", "listener", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_K, "Lcom/google/android/gms/tasks/Task;", "task", "j", "(Lcom/google/android/gms/tasks/Task;Lkotlin/jvm/functions/Function1;)V", "h", "ANDROID_AB_TEST", "Ljava/lang/String;", "a", "J", "fetchInterval", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "g", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "remoteConfig", "c", "Z", "isInitialized", "isConfigUpdateListenerRegistered", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseConfigManager.kt\ncom/mathsolvenow/panda/config/FirebaseConfigManager\n*L\n1#1,191:1\n182#1,6:192\n182#1,6:198\n182#1,6:204\n182#1,6:210\n*S KotlinDebug\n*F\n+ 1 FirebaseConfigManager.kt\ncom/mathsolvenow/panda/config/FirebaseConfigManager\n*L\n166#1:192,6\n170#1:198,6\n174#1:204,6\n178#1:210,6\n*E\n"})
public final class FirebaseConfigManager {

    @NotNull
    public static final String ANDROID_AB_TEST = "androidABTest";

    @NotNull
    public static final FirebaseConfigManager INSTANCE = new FirebaseConfigManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static long fetchInterval;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy remoteConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile boolean isInitialized;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile boolean isConfigUpdateListenerRegistered;

    static {
        fetchInterval = AppConstantInfo.INSTANCE.isDebug() ? 1800L : 43200L;
        remoteConfig = LazyKt.lazy(new Function0() { // from class: b1.b
            public final Object invoke() {
                return FirebaseConfigManager.l();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(FirebaseConfigManager firebaseConfigManager, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        firebaseConfigManager.d(function1);
    }

    public static final void f(long j, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "Firebase远程配置时间: " + (System.currentTimeMillis() - j));
        INSTANCE.j(task, function1);
    }

    public static final Unit i(FirebaseRemoteConfigSettings.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$remoteConfigSettings");
        builder.setMinimumFetchIntervalInSeconds(fetchInterval);
        return Unit.INSTANCE;
    }

    public static final FirebaseRemoteConfig l() {
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfig, "getInstance(...)");
        return firebaseRemoteConfig;
    }

    public final void d(final Function1<? super Boolean, Unit> listener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        g().fetchAndActivate().addOnCompleteListener(new OnCompleteListener() { // from class: b1.c
            public final void onComplete(Task task) {
                FirebaseConfigManager.f(jCurrentTimeMillis, listener, task);
            }
        });
    }

    public final FirebaseRemoteConfig g() {
        return (FirebaseRemoteConfig) remoteConfig.getValue();
    }

    public final boolean getBoolean(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return INSTANCE.g().getBoolean(key);
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "获取配置值失败: " + e.getMessage());
            return false;
        }
    }

    public final double getDouble(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return INSTANCE.g().getDouble(key);
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "获取配置值失败: " + e.getMessage());
            return -1.0d;
        }
    }

    public final long getLong(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return INSTANCE.g().getLong(key);
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "获取配置值失败: " + e.getMessage());
            return -1L;
        }
    }

    @NotNull
    public final String getString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String string = INSTANCE.g().getString(key);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "获取配置值失败: " + e.getMessage());
            return "";
        }
    }

    public final void h() {
        try {
            String string = getString(ANDROID_AB_TEST);
            RemoteTestConfig remoteTestConfig = (RemoteTestConfig) GsonUtils.fromJson(string, RemoteTestConfig.class);
            LogUtils logUtils = LogUtils.INSTANCE;
            RemoteTestItem remoteTestItem = (RemoteTestItem) CollectionsKt.getOrNull(remoteTestConfig.getGlobal(), 0);
            logUtils.debugInfo("FirebaseConfigManager", "fetchAndActivate获取配置成功，" + (remoteTestItem != null ? remoteTestItem.getTestKey() : null) + ",json:" + string);
            RemoteABTestManager companion = RemoteABTestManager.INSTANCE.getInstance();
            Intrinsics.checkNotNull(remoteTestConfig);
            companion.onRemoteConfigReceived(remoteTestConfig);
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message != null && message.length() > 80) {
                message = message.substring(0, 80);
                Intrinsics.checkNotNullExpressionValue(message, "substring(...)");
            }
            FirebaseLogger.INSTANCE.logEvent("remote_abtest_error", MapsKt.mapOf(TuplesKt.to("error", "解析远程AB测试配置失败," + message)));
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "解析远程AB测试配置失败: " + e.getMessage());
        }
    }

    public final void initialize() {
        if (isInitialized) {
            return;
        }
        try {
            g().setConfigSettingsAsync(RemoteConfigKt.remoteConfigSettings(new Function1() { // from class: b1.a
                public final Object invoke(Object obj) {
                    return FirebaseConfigManager.i((FirebaseRemoteConfigSettings.Builder) obj);
                }
            }));
            g().setDefaultsAsync(R.xml.remote_config_defaults);
            k();
            e(this, null, 1, null);
            isInitialized = true;
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "Firebase remote config配置初始化成功，测试日志，NewUserAdLTVTOP30_AE：" + getDouble("NewUserAdLTVTOP30_AE"));
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "Firebase远程配置初始化失败: " + e.getMessage());
        }
    }

    public final void j(Task<?> task, Function1<? super Boolean, Unit> listener) {
        boolean zIsSuccessful = task.isSuccessful();
        if (zIsSuccessful) {
            LogUtils.INSTANCE.debugInfo("FirebaseConfigManager", "远程配置获取并激活成功，测试日志：" + getString("NewUserAdLTVTOP30_AE") + ",adPreConfig:" + getBoolean("adPreConfig"));
            AdTopConfig.INSTANCE.refreshConfig();
            h();
        } else {
            Exception exception = task.getException();
            String message = exception != null ? exception.getMessage() : null;
            if (message != null && message.length() > 80) {
                message = message.substring(0, 80);
                Intrinsics.checkNotNullExpressionValue(message, "substring(...)");
            }
            FirebaseLogger.INSTANCE.logEvent("remote_abtest_error", MapsKt.mapOf(TuplesKt.to("error", "远程配置获取失败," + message)));
            LogUtils logUtils = LogUtils.INSTANCE;
            Exception exception2 = task.getException();
            logUtils.debugInfo("FirebaseConfigManager", "远程配置获取失败, " + (exception2 != null ? exception2.getMessage() : null));
        }
        if (listener != null) {
            listener.invoke(Boolean.valueOf(zIsSuccessful));
        }
    }

    public final void k() {
        if (isConfigUpdateListenerRegistered) {
            return;
        }
        isConfigUpdateListenerRegistered = true;
        g().addOnConfigUpdateListener(new FirebaseConfigManager$registerConfigUpdateListener$1());
    }
}
