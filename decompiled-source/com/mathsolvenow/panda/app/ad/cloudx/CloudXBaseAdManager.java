package com.mathsolvenow.panda.app.ad.cloudx;

import android.app.Activity;
import android.content.Context;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.Utils;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.AdFirebaseEvents;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXBaseAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\b\u000b*\u0001r\b&\u0018\u0000 {*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001{B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H$¢\u0006\u0004\b\u001c\u0010\u0017J[\u0010#\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000522\u0010!\u001a.\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00190\u001d2\u0006\u0010\"\u001a\u00020\u000fH$¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u0000H$¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010'\u001a\u00028\u0000H$¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\u00192\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00190,¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0019¢\u0006\u0004\b4\u0010\u001bJ\u000f\u00105\u001a\u00020\u0019H\u0016¢\u0006\u0004\b5\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\bG\u0010;R$\u0010'\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010+R\"\u0010O\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010N\u001a\u0004\bO\u0010\u0017\"\u0004\bP\u0010QR\"\u0010R\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010N\u001a\u0004\bR\u0010\u0017\"\u0004\bS\u0010QR\"\u0010U\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010\u0017\"\u0004\bV\u0010QR\"\u0010^\u001a\u00020W8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010e\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010j\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010;\u001a\u0004\bg\u0010=\"\u0004\bh\u0010iR$\u0010n\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010;\u001a\u0004\bl\u0010=\"\u0004\bm\u0010iR\u0018\u0010q\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0013\u0010w\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\bv\u0010bR\u0013\u0010y\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bx\u0010=R\u0011\u0010z\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\bz\u0010\u0017¨\u0006|"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXBaseAdManager;", "T", "", "Landroid/content/Context;", "context", "", "adUnitId", "Lcom/mathsolvenow/panda/app/ad/AdType;", "adType", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "firebaseEvents", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdType;Lcom/mathsolvenow/panda/app/ad/AdPosition;Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;)V", "Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXShowEventCallback;", "h", "()Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXShowEventCallback;", "", "c", "()Ljava/util/Map;", "", "e", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "i", "()V", "isAdReadyInternal", "Lkotlin/Function5;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "", "onLoadCallback", "onShowEventCallback", "createAndLoadInternal", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function5;Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXShowEventCallback;)V", "Landroid/app/Activity;", "activity", "ad", "showAdInternal", "(Landroid/app/Activity;Ljava/lang/Object;)V", "destroyAdInternal", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "onAdLoaded", "loadAd", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "resetAdState", "destroy", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/app/ad/AdType;", "getAdType", "()Lcom/mathsolvenow/panda/app/ad/AdType;", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "getAdPosition", "()Lcom/mathsolvenow/panda/app/ad/AdPosition;", "Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "getFirebaseEvents", "()Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "f", "TAG", "g", "Ljava/lang/Object;", "getAd", "()Ljava/lang/Object;", "setAd", "Z", "isLoadingAd", "setLoadingAd", "(Z)V", "isShowingAd", "setShowingAd", "j", "isAdLoadedAndReadyToShow", "setAdLoadedAndReadyToShow", "", CampaignEx.JSON_KEY_AD_K, "J", "getLoadTime", "()J", "setLoadTime", "(J)V", "loadTime", "l", "Ljava/lang/Double;", "getLoadAdValue", "()Ljava/lang/Double;", "setLoadAdValue", "(Ljava/lang/Double;)V", "loadAdValue", "m", "getLoadAdValueCurrency", "setLoadAdValueCurrency", "(Ljava/lang/String;)V", "loadAdValueCurrency", "n", "getWinningNetworkName", "setWinningNetworkName", "winningNetworkName", "o", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "currentExternalCallbacks", "com/mathsolvenow/panda/app/ad/cloudx/CloudXBaseAdManager$appStatusChangedListener$1", TtmlNode.TAG_P, "Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXBaseAdManager$appStatusChangedListener$1;", "appStatusChangedListener", "getCurrentLoadAdValue", "currentLoadAdValue", "getCurrentNetworkName", "currentNetworkName", "isReadyToShowAd", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CloudXBaseAdManager<T> {
    public static volatile long q;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AdPosition adPosition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AdFirebaseEvents firebaseEvents;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public volatile T ad;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile boolean isLoadingAd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile boolean isShowingAd;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile boolean isAdLoadedAndReadyToShow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long loadTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Double loadAdValue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String loadAdValueCurrency;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String winningNetworkName;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public volatile AdCallbacks currentExternalCallbacks;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CloudXBaseAdManager$appStatusChangedListener$1 appStatusChangedListener;

    /* JADX INFO: compiled from: CloudXBaseAdManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdStatus.values().length];
            try {
                iArr[AdStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdStatus.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager$appStatusChangedListener$1] */
    public CloudXBaseAdManager(@NotNull Context context, @NotNull String str, @NotNull AdType adType, @NotNull AdPosition adPosition, @NotNull AdFirebaseEvents adFirebaseEvents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(adFirebaseEvents, "firebaseEvents");
        this.context = context;
        this.adUnitId = str;
        this.adType = adType;
        this.adPosition = adPosition;
        this.firebaseEvents = adFirebaseEvents;
        this.TAG = "广告服务-CloudX";
        this.appStatusChangedListener = new Utils.OnAppStatusChangedListener(this) { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager$appStatusChangedListener$1
            public final /* synthetic */ CloudXBaseAdManager<T> a;

            {
                this.a = this;
            }

            public void onBackground(Activity activity) {
                if (this.a.getIsShowingAd()) {
                    AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("当前正在展示广告(CloudX)");
                }
            }

            public void onForeground(Activity activity) {
            }
        };
    }

    public static final Unit f(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "it");
        return Unit.INSTANCE;
    }

    public static final Unit g(CloudXBaseAdManager cloudXBaseAdManager, Function1 function1, AdStatus adStatus, Integer num, String str, String str2, Double d) {
        Object obj;
        Intrinsics.checkNotNullParameter(adStatus, "status");
        cloudXBaseAdManager.isLoadingAd = false;
        AdStatus adStatus2 = AdStatus.SUCCESS;
        cloudXBaseAdManager.isAdLoadedAndReadyToShow = adStatus == adStatus2;
        cloudXBaseAdManager.winningNetworkName = str2;
        if (adStatus == adStatus2 && d != null && d.doubleValue() > 0.0d) {
            cloudXBaseAdManager.loadAdValue = d;
            cloudXBaseAdManager.loadAdValueCurrency = "USD";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - cloudXBaseAdManager.loadTime;
        int i = WhenMappings.$EnumSwitchMapping$0[adStatus.ordinal()];
        if (i == 1) {
            LogUtils.INSTANCE.debugInfo(cloudXBaseAdManager.TAG, cloudXBaseAdManager.adType.getTypeName() + " CloudX 加载成功 id:" + cloudXBaseAdManager.adUnitId + " network:" + str2 + " revenue:" + d);
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String loadSuccess = cloudXBaseAdManager.firebaseEvents.getLoadSuccess();
            Map<String, Object> mapC = cloudXBaseAdManager.c();
            Pair pair = TuplesKt.to("time", Long.valueOf(jCurrentTimeMillis));
            if (str2 == null) {
                str2 = "";
            }
            Pair pair2 = TuplesKt.to(FirebaseEvent.PARAMS_Adapter_Name, str2);
            Pair pair3 = TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE);
            Object obj2 = cloudXBaseAdManager.loadAdValue;
            if (obj2 == null) {
                obj2 = "";
            }
            Pair pair4 = TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value, obj2);
            String str3 = cloudXBaseAdManager.loadAdValueCurrency;
            firebaseLogger.logEvent(loadSuccess, MapsKt.plus(mapC, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value_Currency, str3 != null ? str3 : "")})));
        } else if (i == 2) {
            LogUtils.INSTANCE.debugInfo(cloudXBaseAdManager.TAG, cloudXBaseAdManager.adType.getTypeName() + " CloudX 加载失败 id:" + cloudXBaseAdManager.adUnitId + " code:" + num + " msg:" + str);
            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
            String loadFail = cloudXBaseAdManager.firebaseEvents.getLoadFail();
            Map<String, Object> mapC2 = cloudXBaseAdManager.c();
            Pair pair5 = TuplesKt.to("time", Long.valueOf(jCurrentTimeMillis));
            if (num == null) {
                obj = num;
                obj = "";
            }
            obj = num;
            Pair pair6 = TuplesKt.to("error_code", obj);
            if (str == null) {
                str = "";
            }
            firebaseLogger2.logEvent(loadFail, MapsKt.plus(mapC2, MapsKt.mapOf(new Pair[]{pair5, pair6, TuplesKt.to("error_message", str), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)})));
            cloudXBaseAdManager.ad = null;
        }
        function1.invoke(adStatus);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAd$default(CloudXBaseAdManager cloudXBaseAdManager, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
        }
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: v0.c
                public final Object invoke(Object obj2) {
                    return CloudXBaseAdManager.f((AdStatus) obj2);
                }
            };
        }
        cloudXBaseAdManager.loadAd(function1);
    }

    public final Map<String, Object> c() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to("platform", "CloudX")});
    }

    public abstract void createAndLoadInternal(@NotNull Context context, @NotNull String adUnitId, @NotNull Function5<? super AdStatus, ? super Integer, ? super String, ? super String, ? super Double, Unit> onLoadCallback, @NotNull CloudXShowEventCallback onShowEventCallback);

    public final boolean d() {
        return e() && System.currentTimeMillis() - q < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    }

    public void destroy() {
        resetAdState();
    }

    public abstract void destroyAdInternal(T ad);

    public final boolean e() {
        AdPosition adPosition;
        return (this.adType != AdType.INTERSTITIAL || (adPosition = this.adPosition) == AdPosition.HotStart || adPosition == AdPosition.SolveBack || adPosition == AdPosition.ColdStart) ? false : true;
    }

    @Nullable
    public final T getAd() {
        return this.ad;
    }

    @NotNull
    public final AdPosition getAdPosition() {
        return this.adPosition;
    }

    @NotNull
    public final AdType getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: getCurrentLoadAdValue, reason: from getter */
    public final Double getLoadAdValue() {
        return this.loadAdValue;
    }

    @Nullable
    /* JADX INFO: renamed from: getCurrentNetworkName, reason: from getter */
    public final String getWinningNetworkName() {
        return this.winningNetworkName;
    }

    @NotNull
    public final AdFirebaseEvents getFirebaseEvents() {
        return this.firebaseEvents;
    }

    @Nullable
    public final Double getLoadAdValue() {
        return this.loadAdValue;
    }

    @Nullable
    public final String getLoadAdValueCurrency() {
        return this.loadAdValueCurrency;
    }

    public final long getLoadTime() {
        return this.loadTime;
    }

    @Nullable
    public final String getWinningNetworkName() {
        return this.winningNetworkName;
    }

    public final CloudXShowEventCallback h() {
        return new CloudXShowEventCallback(this) { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager$makeShowEventCallback$1
            public final /* synthetic */ CloudXBaseAdManager<T> a;

            {
                this.a = this;
            }

            @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXShowEventCallback
            public void onAdClicked() {
                Function1<String, Unit> onAdClick;
                FirebaseLogger.INSTANCE.logEvent(this.a.getFirebaseEvents().getClicked(), MapsKt.plus(this.a.c(), MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE))));
                AdCallbacks adCallbacks = this.a.currentExternalCallbacks;
                if (adCallbacks != null && (onAdClick = adCallbacks.getOnAdClick()) != null) {
                    onAdClick.invoke(this.a.getAdUnitId());
                }
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("CloudX 广告被点击了");
            }

            @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXShowEventCallback
            public void onAdHidden() {
                Function1<String, Unit> onAdClosed;
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + " CloudX 关闭");
                AdCallbacks adCallbacks = this.a.currentExternalCallbacks;
                this.a.resetAdState();
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                firebaseLogger.logEvent(this.a.getFirebaseEvents().getClosed());
                String requestToCloseTime = this.a.getFirebaseEvents().getRequestToCloseTime();
                if (requestToCloseTime != null) {
                    CloudXBaseAdManager<T> cloudXBaseAdManager = this.a;
                    firebaseLogger.logEvent(requestToCloseTime, MapsKt.plus(cloudXBaseAdManager.c(), MapsKt.mapOf(new Pair[]{TuplesKt.to("time", Long.valueOf(System.currentTimeMillis() - cloudXBaseAdManager.getLoadTime())), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)})));
                }
                if (adCallbacks != null && (onAdClosed = adCallbacks.getOnAdClosed()) != null) {
                    onAdClosed.invoke(this.a.getAdUnitId());
                }
                AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                AppUtils.unregisterAppStatusChangedListener(this.a.appStatusChangedListener);
            }

            @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXShowEventCallback
            public void onAdRevenuePaid(double revenueUsd, String networkName) {
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + " CloudX 收入：" + revenueUsd + " USD, network:" + networkName + ", loadAdValue:" + this.a.getLoadAdValue());
                AdjustLogger.INSTANCE.logCloudXRevenue(revenueUsd, "USD", networkName);
                FirebaseLogger.INSTANCE.logCloudXRevenue(revenueUsd, "USD", this.a.getAdType().getTypeName(), this.a.getAdUnitId(), this.a.getAdType().getTypeName(), this.a.getAdPosition().getValue(), networkName, this.a.getLoadAdValue(), this.a.getLoadAdValueCurrency());
            }

            @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXShowEventCallback
            public void onAdShowFailed(Integer errorCode, String errorMessage) {
                Function2<String, String, Unit> onAdFailedToShow;
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + " CloudX 展示失败：" + errorMessage);
                AdCallbacks adCallbacks = this.a.currentExternalCallbacks;
                this.a.resetAdState();
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                String showFail = this.a.getFirebaseEvents().getShowFail();
                Map mapC = this.a.c();
                Object obj = errorCode;
                if (errorCode == null) {
                    obj = "";
                }
                firebaseLogger.logEvent(showFail, MapsKt.plus(mapC, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_code", obj), TuplesKt.to(FirebaseEvent.PARAMS_Error_Msg, errorMessage == null ? "" : errorMessage), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)})));
                if (adCallbacks == null || (onAdFailedToShow = adCallbacks.getOnAdFailedToShow()) == null) {
                    return;
                }
                CloudXBaseAdManager<T> cloudXBaseAdManager = this.a;
                if (errorMessage == null) {
                    errorMessage = "";
                }
                onAdFailedToShow.invoke(errorMessage, cloudXBaseAdManager.getAdUnitId());
            }

            @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXShowEventCallback
            public void onAdShown() {
                Function1<String, Unit> onAdShowSuccess;
                this.a.setAdLoadedAndReadyToShow(false);
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                String showSuccess = this.a.getFirebaseEvents().getShowSuccess();
                Map mapC = this.a.c();
                Pair pair = TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE);
                String winningNetworkName = this.a.getWinningNetworkName();
                if (winningNetworkName == null) {
                    winningNetworkName = "";
                }
                firebaseLogger.logEvent(showSuccess, MapsKt.plus(mapC, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(FirebaseEvent.PARAMS_Adapter_Name, winningNetworkName)})));
                AdCallbacks adCallbacks = this.a.currentExternalCallbacks;
                if (adCallbacks != null && (onAdShowSuccess = adCallbacks.getOnAdShowSuccess()) != null) {
                    onAdShowSuccess.invoke(this.a.getAdUnitId());
                }
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("CloudX 广告展示出来了");
                AppUtils.registerAppStatusChangedListener(this.a.appStatusChangedListener);
                this.a.i();
            }
        };
    }

    public final void i() {
        if (e()) {
            q = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: isAdLoadedAndReadyToShow, reason: from getter */
    public final boolean getIsAdLoadedAndReadyToShow() {
        return this.isAdLoadedAndReadyToShow;
    }

    public abstract boolean isAdReadyInternal();

    /* JADX INFO: renamed from: isLoadingAd, reason: from getter */
    public final boolean getIsLoadingAd() {
        return this.isLoadingAd;
    }

    public final boolean isReadyToShowAd() {
        return this.isAdLoadedAndReadyToShow && isAdReadyInternal();
    }

    /* JADX INFO: renamed from: isShowingAd, reason: from getter */
    public final boolean getIsShowingAd() {
        return this.isShowingAd;
    }

    public final void loadAd(@NotNull final Function1<? super AdStatus, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        try {
            if (this.ad == null && !this.isLoadingAd) {
                if (CloudXHandler.INSTANCE.isInit()) {
                    this.loadTime = System.currentTimeMillis();
                    this.isLoadingAd = true;
                    String requestSent = this.firebaseEvents.getRequestSent();
                    if (requestSent != null) {
                        FirebaseLogger.INSTANCE.logEvent(requestSent, MapsKt.plus(c(), MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE))));
                    }
                    createAndLoadInternal(this.context, this.adUnitId, new Function5() { // from class: v0.b
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                            return CloudXBaseAdManager.g(this.a, onAdLoaded, (AdStatus) obj, (Integer) obj2, (String) obj3, (String) obj4, (Double) obj5);
                        }
                    }, h());
                    return;
                }
                LogUtils.INSTANCE.debugInfo(this.TAG, "CloudX 未初始化，跳过 load: " + this.adUnitId);
                onAdLoaded.invoke(AdStatus.FAIL);
                return;
            }
            onAdLoaded.invoke(AdStatus.LOADING);
        } catch (Exception e) {
            this.isLoadingAd = false;
            this.isAdLoadedAndReadyToShow = false;
            this.ad = null;
            FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getLoadFail(), MapsKt.plus(c(), MapsKt.mapOf(new Pair[]{TuplesKt.to("error_code", "0"), TuplesKt.to("error_message", "加载错误：" + e.getMessage()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)})));
            e.printStackTrace();
            onAdLoaded.invoke(AdStatus.FAIL);
        }
    }

    public final void resetAdState() {
        T t = this.ad;
        if (t != null) {
            try {
                destroyAdInternal(t);
            } catch (Throwable unused) {
            }
        }
        this.ad = null;
        this.isShowingAd = false;
        this.isAdLoadedAndReadyToShow = false;
        this.loadAdValue = null;
        this.loadAdValueCurrency = null;
        this.winningNetworkName = null;
        this.currentExternalCallbacks = null;
    }

    public final void setAd(@Nullable T t) {
        this.ad = t;
    }

    public final void setAdLoadedAndReadyToShow(boolean z) {
        this.isAdLoadedAndReadyToShow = z;
    }

    public final void setLoadAdValue(@Nullable Double d) {
        this.loadAdValue = d;
    }

    public final void setLoadAdValueCurrency(@Nullable String str) {
        this.loadAdValueCurrency = str;
    }

    public final void setLoadTime(long j) {
        this.loadTime = j;
    }

    public final void setLoadingAd(boolean z) {
        this.isLoadingAd = z;
    }

    public final void setShowingAd(boolean z) {
        this.isShowingAd = z;
    }

    public final void setWinningNetworkName(@Nullable String str) {
        this.winningNetworkName = str;
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (d()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "CloudX 广告在30秒冷却期内，拒绝展示");
            FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getShowReject(), MapsKt.plus(c(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue())})));
            callbacks.getOnAdFailedOfReject().invoke();
            return;
        }
        T t = this.ad;
        if (t != null && isAdReadyInternal()) {
            this.currentExternalCallbacks = callbacks;
            this.isShowingAd = true;
            showAdInternal(activity, t);
            return;
        }
        String str = this.adType.getTypeName() + " CloudX 未准备好";
        LogUtils.INSTANCE.debugInfo(this.TAG, str);
        FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getShowFail(), MapsKt.plus(c(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_Error_Msg, str), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)})));
        callbacks.getOnAdFailedToShow().invoke(str, this.adUnitId);
    }

    public abstract void showAdInternal(@NotNull Activity activity, T ad);
}
