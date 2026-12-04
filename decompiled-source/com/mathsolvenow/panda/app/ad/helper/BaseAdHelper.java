package com.mathsolvenow.panda.app.ad.helper;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdRetryConfigManager;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.BaseAdManager;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010 R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0004X\u0084D¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\f¨\u0006="}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/BaseAdHelper;", "Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "T", "Lcom/mathsolvenow/panda/app/ad/helper/IAdRetryManager;", "Lcom/mathsolvenow/panda/app/ad/AdType;", "adType", "<init>", "(Lcom/mathsolvenow/panda/app/ad/AdType;)V", "", "isReadyToShowAd", "()Z", "getAd", "()Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "Landroid/content/Context;", "context", "", "initAd", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "onAdLoaded", "loadAdOfReload", "(Lkotlin/jvm/functions/Function1;)V", "loadAd", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "shouldEnableRetry", "startRetryTimer", "()V", "stopRetryTimer", "resetRetryTimer", "performRetry", "isRetryTimerRunning", "destroy", "a", "Lcom/mathsolvenow/panda/app/ad/AdType;", "getAdType", "()Lcom/mathsolvenow/panda/app/ad/AdType;", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "retryHandler", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "retryRunnable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isRetryEnabled", "", "e", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "getAdManager", "adManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseAdHelper<T extends BaseAdManager<?>> implements IAdRetryManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Handler retryHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Runnable retryRunnable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isRetryEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    public BaseAdHelper(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.adType = adType;
        this.TAG = "广告服务";
    }

    public static final Unit g(BaseAdHelper baseAdHelper, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils.INSTANCE.debugInfo(baseAdHelper.TAG, baseAdHelper.adType.getTypeName() + "初始化结果：" + adStatus);
        return Unit.INSTANCE;
    }

    public static final Unit h(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "it");
        return Unit.INSTANCE;
    }

    public static final Unit i(Function1 function1, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        function1.invoke(adStatus);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void initAd$default(BaseAdHelper baseAdHelper, Context context, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initAd");
        }
        if ((i & 1) != 0) {
            context = null;
        }
        baseAdHelper.initAd(context);
    }

    public static final Unit j(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "it");
        return Unit.INSTANCE;
    }

    public static final Unit k(BaseAdHelper baseAdHelper, Function1 function1, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(baseAdHelper.TAG, "加载广告完成，type:" + baseAdHelper.adType.getTypeName() + " ,load结果：" + adStatus);
        if (adStatus == AdStatus.SUCCESS) {
            logUtils.debugInfo(baseAdHelper.TAG, "加载广告成功，开启重置定时器");
            baseAdHelper.startRetryTimer();
        } else if (adStatus == AdStatus.LOADING) {
            logUtils.debugInfo(baseAdHelper.TAG, "当前已经有加载的广告了");
        }
        function1.invoke(adStatus);
        return Unit.INSTANCE;
    }

    public static final Unit l(BaseAdHelper baseAdHelper, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils.INSTANCE.debugInfo(baseAdHelper.TAG, baseAdHelper.adType.getTypeName() + " 重试结果：" + adStatus);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAd$default(BaseAdHelper baseAdHelper, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
        }
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: w0.e
                public final Object invoke(Object obj2) {
                    return BaseAdHelper.h((AdStatus) obj2);
                }
            };
        }
        baseAdHelper.loadAd(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAdOfReload$default(BaseAdHelper baseAdHelper, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAdOfReload");
        }
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: w0.c
                public final Object invoke(Object obj2) {
                    return BaseAdHelper.j((AdStatus) obj2);
                }
            };
        }
        baseAdHelper.loadAdOfReload(function1);
    }

    public void destroy() {
        stopRetryTimer();
    }

    @NotNull
    public final T getAd() {
        return (T) getAdManager();
    }

    @NotNull
    public abstract T getAdManager();

    @NotNull
    public final AdType getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void initAd(@Nullable Context context) {
        loadAdOfReload(new Function1() { // from class: w0.d
            public final Object invoke(Object obj) {
                return BaseAdHelper.g(this.a, (AdStatus) obj);
            }
        });
    }

    public final boolean isReadyToShowAd() {
        return getAdManager().isReadyToShowAd();
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public boolean isRetryTimerRunning() {
        return this.isRetryEnabled && this.retryHandler != null;
    }

    public final void loadAd(@NotNull final Function1<? super AdStatus, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        BaseAdManager.loadAd$default(getAdManager(), null, new Function1() { // from class: w0.a
            public final Object invoke(Object obj) {
                return BaseAdHelper.i(onAdLoaded, (AdStatus) obj);
            }
        }, 1, null);
    }

    public final void loadAdOfReload(@NotNull final Function1<? super AdStatus, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        BaseAdManager.loadAd$default(getAdManager(), null, new Function1() { // from class: w0.f
            public final Object invoke(Object obj) {
                return BaseAdHelper.k(this.a, onAdLoaded, (AdStatus) obj);
            }
        }, 1, null);
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public void performRetry() {
        LogUtils.INSTANCE.debugInfo(this.TAG, this.adType.getTypeName() + " 执行过期重试");
        getAdManager().resetAdState();
        loadAdOfReload(new Function1() { // from class: w0.b
            public final Object invoke(Object obj) {
                return BaseAdHelper.l(this.a, (AdStatus) obj);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public void resetRetryTimer() {
        if (shouldEnableRetry()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, this.adType.getTypeName() + " 重置重试定时器");
            stopRetryTimer();
            startRetryTimer();
        }
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public boolean shouldEnableRetry() {
        return true;
    }

    public void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        getAdManager().showAd(activity, callbacks);
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public void startRetryTimer() {
        if (FirebaseConfigManager.INSTANCE.getBoolean("isCloseRetryAd")) {
            return;
        }
        stopRetryTimer();
        long retryInterval = AdRetryConfigManager.INSTANCE.getRetryInterval(this.adType);
        this.isRetryEnabled = true;
        this.retryHandler = new Handler(Looper.getMainLooper());
        this.retryRunnable = new Runnable(this) { // from class: com.mathsolvenow.panda.app.ad.helper.BaseAdHelper.startRetryTimer.1
            public final /* synthetic */ BaseAdHelper<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.isRetryEnabled) {
                    LogUtils.INSTANCE.debugInfo(this.a.getTAG(), this.a.getAdType().getTypeName() + " 执行过期重试");
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Timeout, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.a.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.a.getAdManager().getAdPosition().getValue())}));
                    this.a.performRetry();
                }
            }
        };
        LogUtils.INSTANCE.debugInfo(this.TAG, this.adType.getTypeName() + " 启动重试定时器，间隔：" + ((retryInterval / ((long) 1000)) / 60.0f) + "分钟");
        Handler handler = this.retryHandler;
        if (handler != null) {
            Runnable runnable = this.retryRunnable;
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, retryInterval);
        }
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public void stopRetryTimer() {
        Handler handler;
        this.isRetryEnabled = false;
        Runnable runnable = this.retryRunnable;
        if (runnable != null && (handler = this.retryHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.retryHandler = null;
        this.retryRunnable = null;
        LogUtils.INSTANCE.debugInfo(this.TAG, this.adType.getTypeName() + " 停止重试定时器");
    }
}
