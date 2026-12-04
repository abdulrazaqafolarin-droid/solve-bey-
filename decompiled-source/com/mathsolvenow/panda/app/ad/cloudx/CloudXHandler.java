package com.mathsolvenow.panda.app.ad.cloudx;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXHandler;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import io.cloudx.sdk.CloudX;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXInitializationConfiguration;
import io.cloudx.sdk.CloudXInitializationListener;
import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.CloudXSdkConfiguration;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ+\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010%R\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R$\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXHandler;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onCompleteCallBack", "initCloudX", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "forceInit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Z)V", "l", "(Landroid/content/Context;)Z", "h", "", "errorCode", "", "errorMessage", "f", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;)V", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Integer;Ljava/lang/String;)Z", "e", "", "a", "[J", "NETWORK_RECHECK_DELAYS_MS", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "INIT_RETRY_DELAYS_MS", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "retryHandler", "I", "networkRecheckIndex", "initRetryIndex", "Z", "isNetworkRecheckScheduled", "g", "isInitRetryScheduled", "value", "isInit", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXHandler {

    @NotNull
    public static final CloudXHandler INSTANCE = new CloudXHandler();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final long[] NETWORK_RECHECK_DELAYS_MS = {2000, 5000};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final long[] INIT_RETRY_DELAYS_MS = {5000, MBInterstitialActivity.WEB_LOAD_TIME, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Handler retryHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile int networkRecheckIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static volatile int initRetryIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static volatile boolean isNetworkRecheckScheduled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static volatile boolean isInitRetryScheduled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static volatile boolean isInit;

    public static final void g(Context context) {
        isInitRetryScheduled = false;
        INSTANCE.d(context, null, false);
    }

    public static final void i(Context context, Function0 function0) {
        INSTANCE.d(context, function0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initCloudX$default(CloudXHandler cloudXHandler, Context context, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        cloudXHandler.initCloudX(context, function0);
    }

    public static final void j(Context context, Function0 function0) {
        isNetworkRecheckScheduled = false;
        INSTANCE.d(context, function0, false);
    }

    public final void d(final Context context, final Function0<Unit> onCompleteCallBack, boolean forceInit) {
        if (isInit) {
            if (onCompleteCallBack != null) {
                onCompleteCallBack.invoke();
                return;
            }
            return;
        }
        if (!forceInit && l(context)) {
            h(context, onCompleteCallBack);
            return;
        }
        isInit = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "开始初始化 CloudX");
        try {
            CloudX.initialize(context, CloudXInitializationConfiguration.Companion.builder(BuildConfig.CLOUDX_APP_KEY).build(), new CloudXInitializationListener() { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXHandler$initCloudXInternal$1
                public void onInitializationFailed(CloudXError cloudXError) {
                    Intrinsics.checkNotNullParameter(cloudXError, "cloudXError");
                    Log.e("广告服务-CloudX", "CloudX 初始化失败: " + cloudXError.getMessage());
                    FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                    Pair pair = TuplesKt.to("error_code", String.valueOf(cloudXError.getCode().getCode()));
                    String message = cloudXError.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    firebaseLogger.logEvent("CloudX_Init_Fail", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error_message", message)}));
                    CloudXHandler.isInit = false;
                    CloudXHandler.INSTANCE.f(context, Integer.valueOf(cloudXError.getCode().getCode()), cloudXError.getMessage());
                }

                public void onInitialized(CloudXSdkConfiguration configuration) {
                    Intrinsics.checkNotNullParameter(configuration, "configuration");
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Log.d("广告服务-CloudX", "CloudX 初始化成功，耗时:" + jCurrentTimeMillis2 + "ms");
                    CloudXHandler.INSTANCE.e();
                    Function0<Unit> function0 = onCompleteCallBack;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    FirebaseLogger.INSTANCE.logEvent("CloudX_Init_Success", MapsKt.mapOf(TuplesKt.to("time", Long.valueOf(jCurrentTimeMillis2))));
                }
            });
            if (AppConstantInfo.INSTANCE.isDebug()) {
                CloudX.setMinLogLevel(CloudXLogLevel.DEBUG);
            } else {
                CloudX.setMinLogLevel(CloudXLogLevel.NONE);
            }
        } catch (Throwable th) {
            isInit = false;
            LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "CloudX 初始化异常: " + th.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            firebaseLogger.logEvent("CloudX_Init_Error", MapsKt.mapOf(TuplesKt.to("error", message)));
            f(context, null, th.getMessage());
        }
    }

    public final void e() {
        networkRecheckIndex = 0;
        initRetryIndex = 0;
        isNetworkRecheckScheduled = false;
        isInitRetryScheduled = false;
    }

    public final void f(final Context context, Integer errorCode, String errorMessage) {
        String string;
        String string2;
        if (k(errorCode, errorMessage)) {
            synchronized (this) {
                try {
                    if (!isInit && !isInitRetryScheduled) {
                        int i = initRetryIndex;
                        long[] jArr = INIT_RETRY_DELAYS_MS;
                        if (i >= jArr.length) {
                            LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "CloudX 初始化重试次数已用完，停止本轮自动重试");
                            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                            if (errorCode == null || (string2 = errorCode.toString()) == null) {
                                string2 = "";
                            }
                            Pair pair = TuplesKt.to("error_code", string2);
                            if (errorMessage == null) {
                                errorMessage = "";
                            }
                            firebaseLogger.logEvent("CloudX_Init_Retry_Give_Up", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error_message", errorMessage)}));
                            return;
                        }
                        int i2 = initRetryIndex;
                        initRetryIndex = i2 + 1;
                        long j = jArr[i2];
                        isInitRetryScheduled = true;
                        LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "CloudX 初始化失败，" + j + "ms 后重试，code:" + errorCode + " msg:" + errorMessage);
                        FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                        Pair pair2 = TuplesKt.to("delay_ms", Long.valueOf(j));
                        Pair pair3 = TuplesKt.to("retry_index", Integer.valueOf(initRetryIndex));
                        if (errorCode == null || (string = errorCode.toString()) == null) {
                            string = "";
                        }
                        Pair pair4 = TuplesKt.to("error_code", string);
                        if (errorMessage == null) {
                            errorMessage = "";
                        }
                        firebaseLogger2.logEvent("CloudX_Init_Retry_Scheduled", MapsKt.mapOf(new Pair[]{pair2, pair3, pair4, TuplesKt.to("error_message", errorMessage)}));
                        retryHandler.postDelayed(new Runnable() { // from class: v0.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                CloudXHandler.g(context);
                            }
                        }, j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void h(final Context context, final Function0<Unit> onCompleteCallBack) {
        synchronized (this) {
            if (!isInit && !isNetworkRecheckScheduled) {
                int i = networkRecheckIndex;
                long[] jArr = NETWORK_RECHECK_DELAYS_MS;
                if (i >= jArr.length) {
                    networkRecheckIndex = 0;
                    LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "网络 validated 状态多次未就绪，保底尝试初始化 CloudX");
                    FirebaseLogger.INSTANCE.logEvent("CloudX_Init_Network_Force_Attempt", MapsKt.emptyMap());
                    retryHandler.post(new Runnable() { // from class: v0.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            CloudXHandler.i(context, onCompleteCallBack);
                        }
                    });
                    return;
                }
                int i2 = networkRecheckIndex;
                networkRecheckIndex = i2 + 1;
                long j = jArr[i2];
                isNetworkRecheckScheduled = true;
                LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "网络未 validated，" + j + "ms 后重查 CloudX 初始化条件");
                FirebaseLogger.INSTANCE.logEvent("CloudX_Init_Network_Recheck", MapsKt.mapOf(new Pair[]{TuplesKt.to("delay_ms", Long.valueOf(j)), TuplesKt.to("retry_index", Integer.valueOf(networkRecheckIndex))}));
                retryHandler.postDelayed(new Runnable() { // from class: v0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        CloudXHandler.j(context, onCompleteCallBack);
                    }
                }, j);
            }
        }
    }

    public final void initCloudX(@NotNull Context context, @Nullable Function0<Unit> onCompleteCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        d(applicationContext, onCompleteCallBack, false);
    }

    public final boolean isInit() {
        return isInit;
    }

    public final boolean k(Integer errorCode, String errorMessage) {
        if (errorCode != null && errorCode.intValue() == 100) {
            return true;
        }
        if (errorCode != null && errorCode.intValue() == 101) {
            return true;
        }
        if (errorMessage == null) {
            errorMessage = "";
        }
        String lowerCase = errorMessage.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default(lowerCase, "resolve host", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "timeout", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "failed to connect", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "connection reset", false, 2, (Object) null);
    }

    public final boolean l(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return true;
            }
            return true ^ networkCapabilities.hasCapability(16);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "检查网络 validated 状态异常: " + e.getMessage());
            return true;
        }
    }
}
