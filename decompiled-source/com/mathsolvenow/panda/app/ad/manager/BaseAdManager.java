package com.mathsolvenow.panda.app.ad.manager;

import android.app.Activity;
import android.content.Context;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdMobHandler;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.ad.preload.GlobalAppOpenAdPreloadManager;
import com.mathsolvenow.panda.app.ad.preload.GlobalInterstitialAdPreloadManager;
import com.mathsolvenow.panda.app.ad.preload.GlobalRewardedAdPreloadManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u000b*\u0002\u0087\u0001\b&\u0018\u0000 \u0090\u0001*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0090\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010\"JK\u0010'\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052*\u0010&\u001a&\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00160$H&¢\u0006\u0004\b'\u0010(Jc\u0010.\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u001c\b\u0002\u0010+\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00160)2$\b\u0002\u0010-\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00160,H&¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0005¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u0002022\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b4\u00105J-\u00107\u001a\u00020\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001606¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\u00162\u0006\u00103\u001a\u0002022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b;\u0010\u001bJ\u001d\u0010>\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0016H$¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\u0016H\u0016¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u00020\u0016H\u0004¢\u0006\u0004\bD\u0010AR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010JR$\u0010\u0019\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Z\u001a\u0004\b[\u0010\u0010\"\u0004\b\\\u0010\u001bR\"\u0010^\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010]\u001a\u0004\b^\u0010\"\"\u0004\b_\u0010`R\"\u0010a\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010]\u001a\u0004\ba\u0010\"\"\u0004\bb\u0010`R\"\u0010c\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010]\u001a\u0004\bc\u0010\"\"\u0004\bd\u0010`R\"\u0010k\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010]R$\u0010u\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010z\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010J\u001a\u0004\bw\u00101\"\u0004\bx\u0010yR$\u0010~\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b{\u0010J\u001a\u0004\b|\u00101\"\u0004\b}\u0010yRg\u0010\u0086\u0001\u001a@\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00160)\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00160,\u0018\u00010\u007f8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0088\u0001R\u001d\u0010\u008c\u0001\u001a\u00020\u00118\u0004X\u0084D¢\u0006\u000e\n\u0005\b\u001e\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010\u0013R\u0015\u0010\u008e\u0001\u001a\u0004\u0018\u00010n8F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010rR\u0013\u0010\u008f\u0001\u001a\u00020 8F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\"¨\u0006\u0091\u0001"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "T", "", "Landroid/content/Context;", "context", "", "adUnitId", "Lcom/mathsolvenow/panda/app/ad/AdType;", "adType", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "firebaseEvents", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdType;Lcom/mathsolvenow/panda/app/ad/AdPosition;Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;)V", "h", "()Ljava/lang/Object;", "", "g", "()I", "errorCode", "errorMsg", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Integer;Ljava/lang/String;)V", "ad", "s", "(Ljava/lang/Object;)V", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", CampaignEx.JSON_KEY_AD_R, "(Ljava/lang/Object;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "", "j", "()Z", "i", "Lkotlin/Function4;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "onAdLoaded", "loadAdInternal", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/Function2;", "", "onLoadSuccess", "Lkotlin/Function3;", "onLoadFail", "loadPreAd", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "getAdapterClassName", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "showAdInternal", "(Landroid/app/Activity;Ljava/lang/Object;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "Lkotlin/Function1;", "loadAd", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "setOnPaidEventListener", "Lcom/google/android/gms/ads/FullScreenContentCallback;", "callback", "setFullScreenContentCallback", "(Ljava/lang/Object;Lcom/google/android/gms/ads/FullScreenContentCallback;)V", "resetAdState", "()V", "clearPreviousCallbacks", "destroy", "recordNonSplashInterstitialAdShown", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getAdUnitId", "c", "Lcom/mathsolvenow/panda/app/ad/AdType;", "getAdType", "()Lcom/mathsolvenow/panda/app/ad/AdType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "getAdPosition", "()Lcom/mathsolvenow/panda/app/ad/AdPosition;", "e", "Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "getFirebaseEvents", "()Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "f", "TAG", "Ljava/lang/Object;", "getAd", "setAd", "Z", "isLoadingAd", "setLoadingAd", "(Z)V", "isShowingAd", "setShowingAd", "isAdLoadedAndReadyToShow", "setAdLoadedAndReadyToShow", CampaignEx.JSON_KEY_AD_K, "J", "getLoadTime", "()J", "setLoadTime", "(J)V", "loadTime", "l", "isPreload", "", "m", "Ljava/lang/Double;", "getLoadAdValue", "()Ljava/lang/Double;", "setLoadAdValue", "(Ljava/lang/Double;)V", "loadAdValue", "n", "getLoadAdValueCurrency", "setLoadAdValueCurrency", "(Ljava/lang/String;)V", "loadAdValueCurrency", "o", "getLoadAdValuePrecision", "setLoadAdValuePrecision", "loadAdValuePrecision", "Lkotlin/Pair;", TtmlNode.TAG_P, "Lkotlin/Pair;", "getCurrentPreloadCallbacks", "()Lkotlin/Pair;", "setCurrentPreloadCallbacks", "(Lkotlin/Pair;)V", "currentPreloadCallbacks", "com/mathsolvenow/panda/app/ad/manager/BaseAdManager$appStatusChangedListener$1", "Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager$appStatusChangedListener$1;", "appStatusChangedListener", "I", "getBufferSize", "bufferSize", "getCurrentLoadAdValue", "currentLoadAdValue", "isReadyToShowAd", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseAdManager<T> {
    public static long s;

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
    public T ad;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isLoadingAd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isShowingAd;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isAdLoadedAndReadyToShow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long loadTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean isPreload;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Double loadAdValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String loadAdValueCurrency;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String loadAdValuePrecision;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Pair<? extends Function2<? super Long, ? super String, Unit>, ? extends Function3<? super Integer, ? super String, ? super Long, Unit>> currentPreloadCallbacks;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final BaseAdManager$appStatusChangedListener$1 appStatusChangedListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int bufferSize;

    /* JADX INFO: compiled from: BaseAdManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdType.values().length];
            try {
                iArr[AdType.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdType.APP_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdType.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdStatus.values().length];
            try {
                iArr2[AdStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AdStatus.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.mathsolvenow.panda.app.ad.manager.BaseAdManager$appStatusChangedListener$1] */
    public BaseAdManager(@NotNull Context context, @NotNull String str, @NotNull AdType adType, @NotNull AdPosition adPosition, @NotNull AdFirebaseEvents adFirebaseEvents) {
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
        this.TAG = "广告服务";
        this.isPreload = AdMobHandler.INSTANCE.isStartPreload(str);
        this.appStatusChangedListener = new Utils.OnAppStatusChangedListener(this) { // from class: com.mathsolvenow.panda.app.ad.manager.BaseAdManager$appStatusChangedListener$1
            public final /* synthetic */ BaseAdManager<T> a;

            {
                this.a = this;
            }

            public void onBackground(Activity activity) {
                if (this.a.getIsShowingAd()) {
                    AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("当前正在展示广告");
                }
            }

            public void onForeground(Activity activity) {
            }
        };
        this.bufferSize = 1;
    }

    public static final Unit k(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "it");
        return Unit.INSTANCE;
    }

    public static final Unit l(BaseAdManager baseAdManager, Function1 function1, long j, String str) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String loadSuccess = baseAdManager.firebaseEvents.getLoadSuccess();
        Pair pair = TuplesKt.to("time", Long.valueOf(j));
        if (str == null) {
            str = "";
        }
        Pair pair2 = TuplesKt.to(FirebaseEvent.PARAMS_Adapter_Name, str);
        Pair pair3 = TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, baseAdManager.adUnitId);
        Pair pair4 = TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, baseAdManager.adType.getTypeName());
        Pair pair5 = TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, baseAdManager.adPosition.getValue());
        Pair pair6 = TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.TRUE);
        Object obj = baseAdManager.loadAdValue;
        if (obj == null) {
            obj = "";
        }
        Pair pair7 = TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value, obj);
        String str2 = baseAdManager.loadAdValueCurrency;
        if (str2 == null) {
            str2 = "";
        }
        Pair pair8 = TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value_Currency, str2);
        String str3 = baseAdManager.loadAdValuePrecision;
        firebaseLogger.logEvent(loadSuccess, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value_Precision, str3 != null ? str3 : "")}));
        LogUtils.INSTANCE.debugInfo(baseAdManager.TAG, "使用全局预加载广告,预加载成功: " + baseAdManager.adUnitId + ", 剩余: " + baseAdManager.g());
        baseAdManager.isAdLoadedAndReadyToShow = true;
        function1.invoke(AdStatus.SUCCESS);
        baseAdManager.clearPreviousCallbacks();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAd$default(BaseAdManager baseAdManager, Context context, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
        }
        if ((i & 1) != 0) {
            context = baseAdManager.context;
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.app.ad.manager.d1
                public final Object invoke(Object obj2) {
                    return BaseAdManager.k((AdStatus) obj2);
                }
            };
        }
        baseAdManager.loadAd(context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPreAd$default(BaseAdManager baseAdManager, Context context, String str, Function2 function2, Function3 function3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadPreAd");
        }
        if ((i & 4) != 0) {
            function2 = new Function2() { // from class: com.mathsolvenow.panda.app.ad.manager.b1
                public final Object invoke(Object obj2, Object obj3) {
                    return BaseAdManager.o(((Long) obj2).longValue(), (String) obj3);
                }
            };
        }
        if ((i & 8) != 0) {
            function3 = new Function3() { // from class: com.mathsolvenow.panda.app.ad.manager.c1
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return BaseAdManager.p((Integer) obj2, (String) obj3, ((Long) obj4).longValue());
                }
            };
        }
        baseAdManager.loadPreAd(context, str, function2, function3);
    }

    public static final Unit m(BaseAdManager baseAdManager, Function1 function1, Integer num, String str, long j) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String loadFail = baseAdManager.firebaseEvents.getLoadFail();
        Pair pair = TuplesKt.to("time", Long.valueOf(j));
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        Pair pair2 = TuplesKt.to("error_code", obj);
        if (str == null) {
            str = "";
        }
        firebaseLogger.logEvent(loadFail, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("error_message", str), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, baseAdManager.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, baseAdManager.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, baseAdManager.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.TRUE)}));
        LogUtils.INSTANCE.debugInfo(baseAdManager.TAG, "使用全局预加载广告,预加载失败: " + baseAdManager.adUnitId + ", 剩余: " + baseAdManager.g());
        function1.invoke(AdStatus.FAIL);
        baseAdManager.clearPreviousCallbacks();
        return Unit.INSTANCE;
    }

    public static final Unit n(BaseAdManager baseAdManager, Function1 function1, AdStatus adStatus, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        baseAdManager.isLoadingAd = false;
        baseAdManager.isAdLoadedAndReadyToShow = adStatus == AdStatus.SUCCESS;
        long jCurrentTimeMillis = System.currentTimeMillis() - baseAdManager.loadTime;
        int i = WhenMappings.$EnumSwitchMapping$1[adStatus.ordinal()];
        if (i == 1) {
            LogUtils.INSTANCE.debugInfo(baseAdManager.TAG, baseAdManager.adType.getTypeName() + "传统加载成功 id:" + baseAdManager.adUnitId);
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String loadSuccess = baseAdManager.firebaseEvents.getLoadSuccess();
            Pair pair = TuplesKt.to("time", Long.valueOf(jCurrentTimeMillis));
            Pair pair2 = TuplesKt.to(FirebaseEvent.PARAMS_Adapter_Name, str2 == null ? "" : str2);
            Pair pair3 = TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, baseAdManager.adUnitId);
            Pair pair4 = TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, baseAdManager.adType.getTypeName());
            Pair pair5 = TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, baseAdManager.adPosition.getValue());
            Pair pair6 = TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(baseAdManager.isPreload));
            Object obj = baseAdManager.loadAdValue;
            if (obj == null) {
                obj = "";
            }
            Pair pair7 = TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value, obj);
            String str3 = baseAdManager.loadAdValueCurrency;
            if (str3 == null) {
                str3 = "";
            }
            Pair pair8 = TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value_Currency, str3);
            String str4 = baseAdManager.loadAdValuePrecision;
            firebaseLogger.logEvent(loadSuccess, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(FirebaseEvent.PARAMS_Load_Ad_Value_Precision, str4 != null ? str4 : "")}));
        } else if (i == 2) {
            LogUtils.INSTANCE.debugInfo(baseAdManager.TAG, baseAdManager.adType.getTypeName() + "传统加载失败");
            baseAdManager.q(num, str);
            baseAdManager.ad = null;
        }
        function1.invoke(adStatus);
        return Unit.INSTANCE;
    }

    public static final Unit o(long j, String str) {
        return Unit.INSTANCE;
    }

    public static final Unit p(Integer num, String str, long j) {
        return Unit.INSTANCE;
    }

    public abstract void clearPreviousCallbacks();

    public void destroy() {
        clearPreviousCallbacks();
    }

    public final int g() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.adType.ordinal()];
        if (i == 1) {
            return GlobalInterstitialAdPreloadManager.INSTANCE.getNumAdsAvailable(this.adUnitId);
        }
        if (i == 2) {
            return GlobalAppOpenAdPreloadManager.INSTANCE.getNumAdsAvailable(this.adUnitId);
        }
        if (i != 3) {
            return 0;
        }
        return GlobalRewardedAdPreloadManager.INSTANCE.getNumAdsAvailable(this.adUnitId);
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
    public final String getAdapterClassName() {
        String strSubstringAfterLast$default;
        T t = this.ad;
        if (t instanceof AppOpenAd) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.google.android.gms.ads.appopen.AppOpenAd");
            String mediationAdapterClassName = ((AppOpenAd) t).getResponseInfo().getMediationAdapterClassName();
            strSubstringAfterLast$default = mediationAdapterClassName != null ? StringsKt.substringAfterLast$default(mediationAdapterClassName, ".", (String) null, 2, (Object) null) : null;
            return strSubstringAfterLast$default == null ? "" : strSubstringAfterLast$default;
        }
        if (t instanceof InterstitialAd) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.google.android.gms.ads.interstitial.InterstitialAd");
            String mediationAdapterClassName2 = ((InterstitialAd) t).getResponseInfo().getMediationAdapterClassName();
            strSubstringAfterLast$default = mediationAdapterClassName2 != null ? StringsKt.substringAfterLast$default(mediationAdapterClassName2, ".", (String) null, 2, (Object) null) : null;
            return strSubstringAfterLast$default == null ? "" : strSubstringAfterLast$default;
        }
        if (!(t instanceof RewardedAd)) {
            return "";
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.google.android.gms.ads.rewarded.RewardedAd");
        String mediationAdapterClassName3 = ((RewardedAd) t).getResponseInfo().getMediationAdapterClassName();
        strSubstringAfterLast$default = mediationAdapterClassName3 != null ? StringsKt.substringAfterLast$default(mediationAdapterClassName3, ".", (String) null, 2, (Object) null) : null;
        return strSubstringAfterLast$default == null ? "" : strSubstringAfterLast$default;
    }

    public final int getBufferSize() {
        return this.bufferSize;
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
    public final Pair<Function2<Long, String, Unit>, Function3<Integer, String, Long, Unit>> getCurrentPreloadCallbacks() {
        return this.currentPreloadCallbacks;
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

    @Nullable
    public final String getLoadAdValuePrecision() {
        return this.loadAdValuePrecision;
    }

    public final long getLoadTime() {
        return this.loadTime;
    }

    public final T h() {
        RewardedAd rewardedAdPollAd;
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[this.adType.ordinal()];
            if (i == 1) {
                rewardedAdPollAd = GlobalInterstitialAdPreloadManager.INSTANCE.pollAd(this.adUnitId);
                if (rewardedAdPollAd == null) {
                    return null;
                }
            } else if (i == 2) {
                rewardedAdPollAd = GlobalAppOpenAdPreloadManager.INSTANCE.pollAd(this.adUnitId);
                if (rewardedAdPollAd == null) {
                    return null;
                }
            } else {
                if (i != 3) {
                    return null;
                }
                rewardedAdPollAd = GlobalRewardedAdPreloadManager.INSTANCE.pollAd(this.adUnitId);
                if (rewardedAdPollAd == null) {
                    return null;
                }
            }
            return (T) rewardedAdPollAd;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean i() {
        return j() && System.currentTimeMillis() - s < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    }

    /* JADX INFO: renamed from: isAdLoadedAndReadyToShow, reason: from getter */
    public final boolean getIsAdLoadedAndReadyToShow() {
        return this.isAdLoadedAndReadyToShow;
    }

    /* JADX INFO: renamed from: isLoadingAd, reason: from getter */
    public final boolean getIsLoadingAd() {
        return this.isLoadingAd;
    }

    public final boolean isReadyToShowAd() {
        boolean zIsAdAvailable;
        if (AdMobHandler.INSTANCE.isStartPreload(this.adUnitId)) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.adType.ordinal()];
            if (i == 1) {
                zIsAdAvailable = GlobalInterstitialAdPreloadManager.INSTANCE.isAdAvailable(this.adUnitId);
            } else if (i != 2) {
                zIsAdAvailable = i != 3 ? false : GlobalRewardedAdPreloadManager.INSTANCE.isAdAvailable(this.adUnitId);
            } else {
                zIsAdAvailable = GlobalAppOpenAdPreloadManager.INSTANCE.isAdAvailable(this.adUnitId);
            }
            if (zIsAdAvailable) {
                return true;
            }
        }
        return this.isAdLoadedAndReadyToShow;
    }

    /* JADX INFO: renamed from: isShowingAd, reason: from getter */
    public final boolean getIsShowingAd() {
        return this.isShowingAd;
    }

    public final boolean j() {
        AdPosition adPosition;
        AdType adType = this.adType;
        return !(adType != AdType.INTERSTITIAL || (adPosition = this.adPosition) == AdPosition.HotStart || adPosition == AdPosition.SolveBack || adPosition == AdPosition.ColdStart) || (adType == AdType.NATIVE_AD && this.adPosition == AdPosition.History);
    }

    public final void loadAd(@NotNull Context context, @NotNull final Function1<? super AdStatus, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        try {
            if (this.ad == null && !this.isLoadingAd) {
                clearPreviousCallbacks();
                this.loadTime = System.currentTimeMillis();
                String requestSent = this.firebaseEvents.getRequestSent();
                if (requestSent != null) {
                    FirebaseLogger.INSTANCE.logEvent(requestSent, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.isPreload))}));
                }
                if (!this.isPreload) {
                    this.isLoadingAd = true;
                    LogUtils.INSTANCE.debugInfo(this.TAG, this.adType.getTypeName() + " 开始传统加载");
                    loadAdInternal(context, this.adUnitId, new Function4() { // from class: com.mathsolvenow.panda.app.ad.manager.g1
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return BaseAdManager.n(this.a, onAdLoaded, (AdStatus) obj, (Integer) obj2, (String) obj3, (String) obj4);
                        }
                    });
                    return;
                }
                if (g() > 0) {
                    this.isAdLoadedAndReadyToShow = true;
                    LogUtils.INSTANCE.debugInfo(this.TAG, "使用全局预加载广告，已有加载完成的广告，直接返回: " + this.adUnitId + ", 剩余: " + g());
                    onAdLoaded.invoke(AdStatus.SUCCESS);
                    return;
                }
                Function2<? super Long, ? super String, Unit> function2 = new Function2() { // from class: com.mathsolvenow.panda.app.ad.manager.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return BaseAdManager.l(this.a, onAdLoaded, ((Long) obj).longValue(), (String) obj2);
                    }
                };
                Function3<? super Integer, ? super String, ? super Long, Unit> function3 = new Function3() { // from class: com.mathsolvenow.panda.app.ad.manager.f1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return BaseAdManager.m(this.a, onAdLoaded, (Integer) obj, (String) obj2, ((Long) obj3).longValue());
                    }
                };
                this.currentPreloadCallbacks = new Pair<>(function2, function3);
                loadPreAd(context, this.adUnitId, function2, function3);
                FirebaseLogger.INSTANCE.logEvent("Ad_Preload_Fallback_To_Normal", MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.TRUE), TuplesKt.to("reason", "no_preloaded_ad_available")}));
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo(this.TAG, "预加载广告未完成: " + this.adUnitId);
                logUtils.debugInfo(this.TAG, "使用全局预加载广告，预加载广告未完成，等待预加载回调: " + this.adUnitId + ", 剩余: " + g());
                return;
            }
            onAdLoaded.invoke(AdStatus.LOADING);
        } catch (Exception e) {
            FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getLoadFail(), MapsKt.mapOf(new Pair[]{TuplesKt.to("error_code", "0"), TuplesKt.to("error_message", "加载错误：" + e.getMessage()), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.TRUE)}));
            e.printStackTrace();
        }
    }

    public abstract void loadAdInternal(@NotNull Context context, @NotNull String adUnitId, @NotNull Function4<? super AdStatus, ? super Integer, ? super String, ? super String, Unit> onAdLoaded);

    public abstract void loadPreAd(@NotNull Context context, @NotNull String adUnitId, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail);

    public final void q(Integer errorCode, String errorMsg) {
        if (errorMsg != null && errorMsg.length() > 150) {
            errorMsg = errorMsg.substring(0, 150);
            Intrinsics.checkNotNullExpressionValue(errorMsg, "substring(...)");
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String loadFail = this.firebaseEvents.getLoadFail();
        Object obj = errorCode;
        if (errorCode == null) {
            obj = "";
        }
        Pair pair = TuplesKt.to("error_code", obj);
        if (errorMsg == null) {
            errorMsg = "";
        }
        firebaseLogger.logEvent(loadFail, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error_message", errorMsg), TuplesKt.to("time", Long.valueOf(System.currentTimeMillis() - this.loadTime)), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.isPreload)), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue())}));
    }

    public final void r(T ad, final AdCallbacks callbacks) {
        setFullScreenContentCallback(ad, new FullScreenContentCallback(this) { // from class: com.mathsolvenow.panda.app.ad.manager.BaseAdManager$setupFullScreenContentCallback$callback$1
            public final /* synthetic */ BaseAdManager<T> a;

            {
                this.a = this;
            }

            public void onAdClicked() {
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + "点击");
                FirebaseLogger.INSTANCE.logEvent(this.a.getFirebaseEvents().getClicked(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.a.getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.a.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.a.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.a.isPreload))}));
                callbacks.getOnAdClick().invoke(this.a.getAdUnitId());
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("广告被点击了");
            }

            public void onAdDismissedFullScreenContent() {
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + "关闭");
                this.a.resetAdState();
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                firebaseLogger.logEvent(this.a.getFirebaseEvents().getClosed());
                String requestToCloseTime = this.a.getFirebaseEvents().getRequestToCloseTime();
                if (requestToCloseTime != null) {
                    BaseAdManager<T> baseAdManager = this.a;
                    firebaseLogger.logEvent(requestToCloseTime, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", Long.valueOf(System.currentTimeMillis() - baseAdManager.getLoadTime())), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, baseAdManager.getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, baseAdManager.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, baseAdManager.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(baseAdManager.isPreload))}));
                }
                callbacks.getOnAdClosed().invoke(this.a.getAdUnitId());
                AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
                AppUtils.unregisterAppStatusChangedListener(this.a.appStatusChangedListener);
            }

            public void onAdFailedToShowFullScreenContent(AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + "展示失败：" + adError.getMessage());
                this.a.resetAdState();
                FirebaseLogger.INSTANCE.logEvent(this.a.getFirebaseEvents().getShowFail(), MapsKt.mapOf(new Pair[]{TuplesKt.to("error_code", Integer.valueOf(adError.getCode())), TuplesKt.to(FirebaseEvent.PARAMS_Error_Msg, adError.getMessage()), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.a.getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.a.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.a.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.a.isPreload))}));
                Function2<String, String, Unit> onAdFailedToShow = callbacks.getOnAdFailedToShow();
                String message = adError.getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                onAdFailedToShow.invoke(message, this.a.getAdUnitId());
            }

            public void onAdShowedFullScreenContent() {
                LogUtils.INSTANCE.debugInfo(this.a.TAG, this.a.getAdType().getTypeName() + "展示成功");
                this.a.setAdLoadedAndReadyToShow(false);
                FirebaseLogger.INSTANCE.logEvent(this.a.getFirebaseEvents().getShowSuccess(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.a.getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.a.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.a.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.a.isPreload))}));
                callbacks.getOnAdShowSuccess().invoke(this.a.getAdUnitId());
                AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("广告展示出来了");
                AppUtils.registerAppStatusChangedListener(this.a.appStatusChangedListener);
                this.a.recordNonSplashInterstitialAdShown();
            }
        });
    }

    public final void recordNonSplashInterstitialAdShown() {
        if (j()) {
            s = System.currentTimeMillis();
            LogUtils.INSTANCE.debugInfo(this.TAG, "记录非开屏广告展示时间: " + s);
        }
    }

    public final void resetAdState() {
        this.ad = null;
        this.isShowingAd = false;
        this.isAdLoadedAndReadyToShow = false;
        this.loadAdValue = null;
        this.loadAdValueCurrency = null;
        this.loadAdValuePrecision = null;
    }

    public final void s(T ad) {
        setOnPaidEventListener(ad);
    }

    public final void setAd(@Nullable T t) {
        this.ad = t;
    }

    public final void setAdLoadedAndReadyToShow(boolean z) {
        this.isAdLoadedAndReadyToShow = z;
    }

    public final void setCurrentPreloadCallbacks(@Nullable Pair<? extends Function2<? super Long, ? super String, Unit>, ? extends Function3<? super Integer, ? super String, ? super Long, Unit>> pair) {
        this.currentPreloadCallbacks = pair;
    }

    public final void setFullScreenContentCallback(T ad, @NotNull final FullScreenContentCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FullScreenContentCallback fullScreenContentCallback = new FullScreenContentCallback() { // from class: com.mathsolvenow.panda.app.ad.manager.BaseAdManager$setFullScreenContentCallback$interCallback$1
            public void onAdClicked() {
                super.onAdClicked();
                callback.onAdClicked();
            }

            public void onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent();
                callback.onAdDismissedFullScreenContent();
            }

            public void onAdFailedToShowFullScreenContent(AdError p2) {
                Intrinsics.checkNotNullParameter(p2, "p0");
                super.onAdFailedToShowFullScreenContent(p2);
                callback.onAdFailedToShowFullScreenContent(p2);
            }

            public void onAdImpression() {
                super.onAdImpression();
                callback.onAdImpression();
            }

            public void onAdShowedFullScreenContent() {
                super.onAdShowedFullScreenContent();
                callback.onAdShowedFullScreenContent();
            }
        };
        if (ad instanceof AppOpenAd) {
            ((AppOpenAd) ad).setFullScreenContentCallback(fullScreenContentCallback);
        }
        if (ad instanceof InterstitialAd) {
            ((InterstitialAd) ad).setFullScreenContentCallback(fullScreenContentCallback);
        }
        if (ad instanceof RewardedAd) {
            ((RewardedAd) ad).setFullScreenContentCallback(fullScreenContentCallback);
        }
    }

    public final void setLoadAdValue(@Nullable Double d) {
        this.loadAdValue = d;
    }

    public final void setLoadAdValueCurrency(@Nullable String str) {
        this.loadAdValueCurrency = str;
    }

    public final void setLoadAdValuePrecision(@Nullable String str) {
        this.loadAdValuePrecision = str;
    }

    public final void setLoadTime(long j) {
        this.loadTime = j;
    }

    public final void setLoadingAd(boolean z) {
        this.isLoadingAd = z;
    }

    public abstract void setOnPaidEventListener(T ad);

    public final void setShowingAd(boolean z) {
        this.isShowingAd = z;
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (i()) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "广告在30秒冷却期内，拒绝展示");
            FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getShowReject(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.isPreload)), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue())}));
            callbacks.getOnAdFailedOfReject().invoke();
            return;
        }
        T tH = this.ad;
        if (tH == null && this.isPreload) {
            tH = h();
            LogUtils.INSTANCE.debugInfo(this.TAG, "当前是预加载广告，获取到ad: " + tH);
        }
        if (tH != null) {
            s(tH);
            r(tH, callbacks);
            this.isShowingAd = true;
            showAdInternal(activity, tH, callbacks);
            return;
        }
        String str = this.adType.getTypeName() + "未准备好";
        LogUtils.INSTANCE.debugInfo(this.TAG, str);
        FirebaseLogger.INSTANCE.logEvent(this.firebaseEvents.getShowFail(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_Error_Msg, str), TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, this.adUnitId), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, this.adType.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, this.adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.valueOf(this.isPreload))}));
        callbacks.getOnAdFailedToShow().invoke(str, this.adUnitId);
    }

    public abstract void showAdInternal(@NotNull Activity activity, T ad, @NotNull AdCallbacks callbacks);
}
