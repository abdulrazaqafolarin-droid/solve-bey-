package com.mathsolvenow.panda.app.ad;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.cloudx.bid.OcrCXbidHelper;
import com.mathsolvenow.panda.app.ad.helper.AdRevenueHelper;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.helper.MultiInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrAdExperimentHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\t¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/OcrAdExperimentHelper;", "", "<init>", "()V", "", "initAdRequest", "loadAds", "", "isReadyToShowAd", "()Z", "", "getReadyAdId", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "managers", "g", "(Ljava/util/List;)Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "adUnitId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TAG", "Ljava/lang/String;", "a", "Z", "isInitialized", "Landroid/os/Handler;", "Landroid/os/Handler;", "delayedHandler", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "experimentHelper", "delayedHelper", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "postDelayRunnable", "isCXbidTestGroup", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrAdExperimentHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrAdExperimentHelper.kt\ncom/mathsolvenow/panda/app/ad/OcrAdExperimentHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,215:1\n2423#2,14:216\n*S KotlinDebug\n*F\n+ 1 OcrAdExperimentHelper.kt\ncom/mathsolvenow/panda/app/ad/OcrAdExperimentHelper\n*L\n164#1:216,14\n*E\n"})
public final class OcrAdExperimentHelper {

    @NotNull
    public static final String TAG = "广告服务";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static volatile boolean isInitialized;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static Handler delayedHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static MultiInterstitialAdHelper experimentHelper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static MultiInterstitialAdHelper delayedHelper;

    @NotNull
    public static final OcrAdExperimentHelper INSTANCE = new OcrAdExperimentHelper();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Runnable postDelayRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.ad.u
        @Override // java.lang.Runnable
        public final void run() {
            OcrAdExperimentHelper.f();
        }
    };

    public static final void f() {
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null) {
            MultiInterstitialAdHelper.loadAdsSequentially$default(multiInterstitialAdHelper, null, 1, null);
        }
    }

    public final int b(String adUnitId) {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_A1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_C1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_E1())) {
            return 1;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_B1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_D1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_F1())) {
            return 2;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_A3()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_C2()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_E2())) {
            return 3;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_B2()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_D2()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_F2())) {
            return 4;
        }
        return (Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_A5()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_C3()) || Intrinsics.areEqual(adUnitId, adUnitIds.getOCR_E3())) ? 5 : 999;
    }

    public final void c() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        List listListOf = CollectionsKt.listOf(new String[]{adUnitIds.getOCR_A1(), adUnitIds.getOCR_A3(), adUnitIds.getOCR_A5()});
        MultiInterstitialAdHelper multiInterstitialAdHelper = new MultiInterstitialAdHelper();
        experimentHelper = multiInterstitialAdHelper;
        MultiInterstitialAdHelper.initAdManagers$default(multiInterstitialAdHelper, listListOf, null, null, 6, null);
        delayedHandler = new Handler(Looper.getMainLooper());
        List listListOf2 = CollectionsKt.listOf(new String[]{adUnitIds.getOCR_B1(), adUnitIds.getOCR_B2()});
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = new MultiInterstitialAdHelper();
        delayedHelper = multiInterstitialAdHelper2;
        MultiInterstitialAdHelper.initAdManagers$default(multiInterstitialAdHelper2, listListOf2, null, null, 6, null);
    }

    public final void d() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        List listListOf = CollectionsKt.listOf(new String[]{adUnitIds.getOCR_E1(), adUnitIds.getOCR_E2(), adUnitIds.getOCR_E3()});
        MultiInterstitialAdHelper multiInterstitialAdHelper = new MultiInterstitialAdHelper();
        experimentHelper = multiInterstitialAdHelper;
        MultiInterstitialAdHelper.initAdManagers$default(multiInterstitialAdHelper, listListOf, null, null, 6, null);
        delayedHandler = new Handler(Looper.getMainLooper());
        List listListOf2 = CollectionsKt.listOf(new String[]{adUnitIds.getOCR_F1(), adUnitIds.getOCR_F2()});
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = new MultiInterstitialAdHelper();
        delayedHelper = multiInterstitialAdHelper2;
        MultiInterstitialAdHelper.initAdManagers$default(multiInterstitialAdHelper2, listListOf2, null, null, 6, null);
    }

    public final boolean e() {
        return ABTest.INSTANCE.isCloudXExperiment();
    }

    public final InterstitialAdManager g(List<InterstitialAdManager> managers) {
        Object obj;
        Iterator<T> it = managers.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iB = INSTANCE.b(((InterstitialAdManager) next).getAdUnitId());
                do {
                    Object next2 = it.next();
                    int iB2 = INSTANCE.b(((InterstitialAdManager) next2).getAdUnitId());
                    if (iB > iB2) {
                        next = next2;
                        iB = iB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (InterstitialAdManager) obj;
    }

    @NotNull
    public final String getReadyAdId() {
        InterstitialAdManager readyAdManager;
        InterstitialAdManager readyAdManager2;
        if (e()) {
            return OcrCXbidHelper.INSTANCE.getReadyAdId();
        }
        ArrayList arrayList = new ArrayList();
        MultiInterstitialAdHelper multiInterstitialAdHelper = experimentHelper;
        if (multiInterstitialAdHelper != null && (readyAdManager2 = multiInterstitialAdHelper.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前为实验组2，当前实验广告加载完成，可以展示，manager: " + readyAdManager2);
            arrayList.add(readyAdManager2);
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = delayedHelper;
        if (multiInterstitialAdHelper2 != null && (readyAdManager = multiInterstitialAdHelper2.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前为实验组2，当前延时广告加载完成，可以展示，manager: " + readyAdManager);
            arrayList.add(readyAdManager);
        }
        InterstitialAdManager interstitialAdManagerG = g(arrayList);
        if (interstitialAdManagerG == null) {
            InterstitialAdHelper interstitialAdHelper = InterstitialAdHelper.INSTANCE;
            return interstitialAdHelper.isReadyToShowAd() ? interstitialAdHelper.getAd().getAdUnitId() : "";
        }
        LogUtils.INSTANCE.debugInfo("广告服务", "当前为实验组2，对比AB两组后胜出的manager: " + interstitialAdManagerG);
        return interstitialAdManagerG.getAdUnitId();
    }

    public final void initAdRequest() {
        if (isInitialized) {
            return;
        }
        if (e()) {
            LogUtils.INSTANCE.debugInfo("广告服务", "命中 CXbid 实验组：使用 OcrCXbidHelper 接管 OCR 比价");
            isInitialized = true;
            return;
        }
        if (AdRevenueHelper.INSTANCE.isUserWithinFirstThreeDays(5)) {
            LogUtils.INSTANCE.debugInfo("广告服务", "命中实验组且安装未超过5天,使用新用户id");
            d();
        } else {
            LogUtils.INSTANCE.debugInfo("广告服务", "未命中实验组或安装超过5天,使用旧用户id");
            c();
        }
        isInitialized = true;
    }

    public final boolean isReadyToShowAd() {
        if (e()) {
            return OcrCXbidHelper.INSTANCE.isReadyToShowAd();
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null && multiInterstitialAdHelper.isReadyToShowAd()) {
            return true;
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = experimentHelper;
        return (multiInterstitialAdHelper2 != null && multiInterstitialAdHelper2.isReadyToShowAd()) || InterstitialAdHelper.INSTANCE.isReadyToShowAd();
    }

    public final void loadAds() {
        if (e()) {
            OcrCXbidHelper.INSTANCE.loadAds();
            return;
        }
        if (FirebaseConfigManager.INSTANCE.getBoolean("isClosePaulConfig")) {
            BaseAdHelper.loadAdOfReload$default(InterstitialAdHelper.INSTANCE, null, 1, null);
            return;
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper = experimentHelper;
        if (multiInterstitialAdHelper != null) {
            MultiInterstitialAdHelper.loadAdsSequentially$default(multiInterstitialAdHelper, null, 1, null);
        }
        if (delayedHelper != null) {
            if (delayedHandler == null) {
                delayedHandler = new Handler(Looper.getMainLooper());
            }
            Handler handler = delayedHandler;
            if (handler != null) {
                handler.removeCallbacks(postDelayRunnable);
            }
            Handler handler2 = delayedHandler;
            if (handler2 != null) {
                handler2.postDelayed(postDelayRunnable, 3000L);
            }
        }
        BaseAdHelper.loadAdOfReload$default(InterstitialAdHelper.INSTANCE, null, 1, null);
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        InterstitialAdManager readyAdManager;
        InterstitialAdManager readyAdManager2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (e()) {
            OcrCXbidHelper.INSTANCE.showAd(activity, callbacks);
            return;
        }
        ArrayList arrayList = new ArrayList();
        MultiInterstitialAdHelper multiInterstitialAdHelper = experimentHelper;
        if (multiInterstitialAdHelper != null && (readyAdManager2 = multiInterstitialAdHelper.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前实验广告加载完成，可以展示，manager: " + readyAdManager2);
            arrayList.add(readyAdManager2);
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = delayedHelper;
        if (multiInterstitialAdHelper2 != null && (readyAdManager = multiInterstitialAdHelper2.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前延时广告加载完成，可以展示，manager: " + readyAdManager);
            arrayList.add(readyAdManager);
        }
        InterstitialAdManager interstitialAdManagerG = g(arrayList);
        if (interstitialAdManagerG != null) {
            interstitialAdManagerG.showAd(activity, callbacks);
            return;
        }
        InterstitialAdHelper interstitialAdHelper = InterstitialAdHelper.INSTANCE;
        if (!interstitialAdHelper.isReadyToShowAd()) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前实验广告没有加载完成，兜底广告也没有加载成功，不能展示");
        } else {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前实验广告没有加载完成，兜底广告加载成功，可以展示兜底广告");
            interstitialAdHelper.showAd(activity, callbacks);
        }
    }
}
