package com.mathsolvenow.panda.app.ad;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialSplashAdHelper;
import com.mathsolvenow.panda.app.ad.helper.MultiInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.DevicePerformanceDetector;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.preference.Preferences;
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

/* JADX INFO: compiled from: AppOpenPaulHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0014\u00100\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AppOpenPaulHelper;", "", "<init>", "()V", "", "initAdRequest", "loadAds", "", "isReadyToShowAd", "()Z", "", "getReadyAdId", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "c", "", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "managers", "g", "(Ljava/util/List;)Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "adUnitId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "TAG", "Ljava/lang/String;", "a", "Z", "isInitialized", "Landroid/os/Handler;", "Landroid/os/Handler;", "delayedHandler", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "experimentHelper", "delayedHelper", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "postDelayRunnable", "f", "I", "paulTestType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppOpenPaulHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppOpenPaulHelper.kt\ncom/mathsolvenow/panda/app/ad/AppOpenPaulHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n2423#2,14:218\n*S KotlinDebug\n*F\n+ 1 AppOpenPaulHelper.kt\ncom/mathsolvenow/panda/app/ad/AppOpenPaulHelper\n*L\n165#1:218,14\n*E\n"})
public final class AppOpenPaulHelper {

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
    public static final AppOpenPaulHelper INSTANCE = new AppOpenPaulHelper();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Runnable postDelayRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.ad.l
        @Override // java.lang.Runnable
        public final void run() {
            AppOpenPaulHelper.f();
        }
    };

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final int paulTestType = Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_OPEN_AD_PAUL_TEST, 0);

    public static final void f() {
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null) {
            MultiInterstitialAdHelper.loadAdsSequentially$default(multiInterstitialAdHelper, null, 1, null);
        }
    }

    public final int b(String adUnitId) {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_J1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_L1())) {
            return 1;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_K1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_G1())) {
            return 2;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_L3()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_J3())) {
            return 3;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_K2()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_G2())) {
            return 4;
        }
        return (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_L5()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_HSInt_J5())) ? 5 : 999;
    }

    public final void c() {
        if (paulTestType == 0) {
            e();
        } else {
            d();
        }
    }

    public final void d() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        List<String> listListOf = CollectionsKt.listOf(new String[]{adUnitIds.getSA_HSInt_J1(), adUnitIds.getSA_HSInt_J3(), adUnitIds.getSA_HSInt_J5()});
        MultiInterstitialAdHelper multiInterstitialAdHelper = new MultiInterstitialAdHelper();
        experimentHelper = multiInterstitialAdHelper;
        multiInterstitialAdHelper.initAdManagers(listListOf, AdLocal.AppOpen, AdPosition.HotStart);
        delayedHandler = new Handler(Looper.getMainLooper());
        List<String> listListOf2 = CollectionsKt.listOf(new String[]{adUnitIds.getSA_HSInt_K1(), adUnitIds.getSA_HSInt_K2()});
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = new MultiInterstitialAdHelper();
        delayedHelper = multiInterstitialAdHelper2;
        multiInterstitialAdHelper2.initAdManagers(listListOf2, AdLocal.AppOpen, AdPosition.HotStart);
    }

    public final void e() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        List<String> listListOf = CollectionsKt.listOf(new String[]{adUnitIds.getSA_HSInt_L1(), adUnitIds.getSA_HSInt_L3(), adUnitIds.getSA_HSInt_L5()});
        MultiInterstitialAdHelper multiInterstitialAdHelper = new MultiInterstitialAdHelper();
        experimentHelper = multiInterstitialAdHelper;
        multiInterstitialAdHelper.initAdManagers(listListOf, AdLocal.AppOpen, AdPosition.HotStart);
        delayedHandler = new Handler(Looper.getMainLooper());
        List<String> listListOf2 = CollectionsKt.listOf(new String[]{adUnitIds.getSA_HSInt_G1(), adUnitIds.getSA_HSInt_G2()});
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = new MultiInterstitialAdHelper();
        delayedHelper = multiInterstitialAdHelper2;
        multiInterstitialAdHelper2.initAdManagers(listListOf2, AdLocal.AppOpen, AdPosition.HotStart);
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
            InterstitialSplashAdHelper interstitialSplashAdHelper = InterstitialSplashAdHelper.INSTANCE;
            return interstitialSplashAdHelper.isReadyToShowAd() ? interstitialSplashAdHelper.getAd().getAdUnitId() : "";
        }
        LogUtils.INSTANCE.debugInfo("广告服务", "当前为实验组2，对比AB两组后胜出的manager: " + interstitialAdManagerG);
        return interstitialAdManagerG.getAdUnitId();
    }

    public final void initAdRequest() {
        if (isInitialized) {
            return;
        }
        if (!DevicePerformanceDetector.INSTANCE.isLowEndDevice() || FirebaseConfigManager.INSTANCE.getBoolean("isCloseLowPaul")) {
            c();
        }
        isInitialized = true;
    }

    public final boolean isReadyToShowAd() {
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null && multiInterstitialAdHelper.isReadyToShowAd()) {
            return true;
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = experimentHelper;
        return (multiInterstitialAdHelper2 != null && multiInterstitialAdHelper2.isReadyToShowAd()) || InterstitialSplashAdHelper.INSTANCE.isReadyToShowAd();
    }

    public final void loadAds() {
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
                handler2.postDelayed(postDelayRunnable, 5000L);
            }
        }
        BaseAdHelper.loadAdOfReload$default(InterstitialSplashAdHelper.INSTANCE, null, 1, null);
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        InterstitialAdManager readyAdManager;
        InterstitialAdManager readyAdManager2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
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
        InterstitialSplashAdHelper interstitialSplashAdHelper = InterstitialSplashAdHelper.INSTANCE;
        if (!interstitialSplashAdHelper.isReadyToShowAd()) {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前实验广告没有加载完成，兜底广告也没有加载成功，不能展示");
        } else {
            LogUtils.INSTANCE.debugInfo("广告服务", "当前实验广告没有加载完成，兜底广告加载成功，可以展示兜底广告");
            interstitialSplashAdHelper.showAd(activity, callbacks);
        }
    }
}
