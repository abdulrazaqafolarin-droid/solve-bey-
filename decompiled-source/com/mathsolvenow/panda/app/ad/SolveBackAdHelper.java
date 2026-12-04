package com.mathsolvenow.panda.app.ad;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialSolveBackAdHelper;
import com.mathsolvenow.panda.app.ad.helper.MultiInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveBackAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tR\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/SolveBackAdHelper;", "", "<init>", "()V", "", "initAdRequest", "loadAds", "", "isReadyToShowAd", "()Z", "", "getReadyAdId", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "recordAdShown", "", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "managers", "f", "(Ljava/util/List;)Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "adUnitId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TAG", "Ljava/lang/String;", "a", "Z", "isInitialized", "Landroid/os/Handler;", "Landroid/os/Handler;", "delayedHandler", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "experimentHelper", "delayedHelper", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "postDelayRunnable", "", "J", "lastSolveBackShowTime", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveBackAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveBackAdHelper.kt\ncom/mathsolvenow/panda/app/ad/SolveBackAdHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n2423#2,14:221\n*S KotlinDebug\n*F\n+ 1 SolveBackAdHelper.kt\ncom/mathsolvenow/panda/app/ad/SolveBackAdHelper\n*L\n167#1:221,14\n*E\n"})
public final class SolveBackAdHelper {

    @NotNull
    public static final String TAG = "广告服务 解题页返回";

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

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static long lastSolveBackShowTime;

    @NotNull
    public static final SolveBackAdHelper INSTANCE = new SolveBackAdHelper();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Runnable postDelayRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.ad.v
        @Override // java.lang.Runnable
        public final void run() {
            SolveBackAdHelper.e();
        }
    };

    public static final void e() {
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null) {
            MultiInterstitialAdHelper.loadAdsSequentially$default(multiInterstitialAdHelper, null, 1, null);
        }
    }

    public final int b(String adUnitId) {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_A1()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_C1())) {
            return 1;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_B1())) {
            return 2;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_A3()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_C3())) {
            return 3;
        }
        if (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_B2())) {
            return 4;
        }
        return (Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_A5()) || Intrinsics.areEqual(adUnitId, adUnitIds.getSA_AnswerInt_C5())) ? 5 : 999;
    }

    public final void c() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        List<String> listListOf = CollectionsKt.listOf(new String[]{adUnitIds.getSA_AnswerInt_C1(), adUnitIds.getSA_AnswerInt_C3(), adUnitIds.getSA_AnswerInt_C5()});
        MultiInterstitialAdHelper multiInterstitialAdHelper = new MultiInterstitialAdHelper();
        experimentHelper = multiInterstitialAdHelper;
        multiInterstitialAdHelper.initAdManagers(listListOf, AdLocal.Solve, AdPosition.SolveBack);
        delayedHandler = new Handler(Looper.getMainLooper());
        List<String> listListOf2 = CollectionsKt.listOf(new String[]{adUnitIds.getSA_AnswerInt_B1(), adUnitIds.getSA_AnswerInt_B2()});
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = new MultiInterstitialAdHelper();
        delayedHelper = multiInterstitialAdHelper2;
        multiInterstitialAdHelper2.initAdManagers(listListOf2, AdLocal.Solve, AdPosition.SolveBack);
    }

    public final boolean d() {
        return System.currentTimeMillis() - lastSolveBackShowTime < 120000;
    }

    public final InterstitialAdManager f(List<InterstitialAdManager> managers) {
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
            LogUtils.INSTANCE.debugInfo(TAG, "当前为实验组2，当前实验广告加载完成，可以展示，manager: " + readyAdManager2);
            arrayList.add(readyAdManager2);
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = delayedHelper;
        if (multiInterstitialAdHelper2 != null && (readyAdManager = multiInterstitialAdHelper2.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo(TAG, "当前为实验组2，当前延时广告加载完成，可以展示，manager: " + readyAdManager);
            arrayList.add(readyAdManager);
        }
        InterstitialAdManager interstitialAdManagerF = f(arrayList);
        if (interstitialAdManagerF == null) {
            InterstitialSolveBackAdHelper interstitialSolveBackAdHelper = InterstitialSolveBackAdHelper.INSTANCE;
            return interstitialSolveBackAdHelper.isReadyToShowAd() ? interstitialSolveBackAdHelper.getAd().getAdUnitId() : "";
        }
        LogUtils.INSTANCE.debugInfo(TAG, "当前为实验组2，对比AB两组后胜出的manager: " + interstitialAdManagerF);
        return interstitialAdManagerF.getAdUnitId();
    }

    public final void initAdRequest() {
        if (isInitialized) {
            return;
        }
        c();
        isInitialized = true;
    }

    public final boolean isReadyToShowAd() {
        MultiInterstitialAdHelper multiInterstitialAdHelper = delayedHelper;
        if (multiInterstitialAdHelper != null && multiInterstitialAdHelper.isReadyToShowAd()) {
            return true;
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = experimentHelper;
        return (multiInterstitialAdHelper2 != null && multiInterstitialAdHelper2.isReadyToShowAd()) || InterstitialSolveBackAdHelper.INSTANCE.isReadyToShowAd();
    }

    public final void loadAds() {
        if (FirebaseConfigManager.INSTANCE.getBoolean("isClosePaulConfig")) {
            BaseAdHelper.loadAdOfReload$default(InterstitialSolveBackAdHelper.INSTANCE, null, 1, null);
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
        BaseAdHelper.loadAdOfReload$default(InterstitialSolveBackAdHelper.INSTANCE, null, 1, null);
    }

    public final void recordAdShown() {
        lastSolveBackShowTime = System.currentTimeMillis();
        LogUtils.INSTANCE.debugInfo(TAG, "记录广告展示时间: " + lastSolveBackShowTime);
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        InterstitialAdManager readyAdManager;
        InterstitialAdManager readyAdManager2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (d()) {
            LogUtils.INSTANCE.debugInfo(TAG, "广告在冷却期内，拒绝展示");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.ads_int_show_reject, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.SolveBack.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue())}));
            callbacks.getOnAdFailedOfReject().invoke();
            return;
        }
        ArrayList arrayList = new ArrayList();
        MultiInterstitialAdHelper multiInterstitialAdHelper = experimentHelper;
        if (multiInterstitialAdHelper != null && (readyAdManager2 = multiInterstitialAdHelper.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo(TAG, "当前实验广告加载完成，可以展示，manager: " + readyAdManager2);
            arrayList.add(readyAdManager2);
        }
        MultiInterstitialAdHelper multiInterstitialAdHelper2 = delayedHelper;
        if (multiInterstitialAdHelper2 != null && (readyAdManager = multiInterstitialAdHelper2.getReadyAdManager()) != null) {
            LogUtils.INSTANCE.debugInfo(TAG, "当前延时广告加载完成，可以展示，manager: " + readyAdManager);
            arrayList.add(readyAdManager);
        }
        InterstitialAdManager interstitialAdManagerF = f(arrayList);
        if (interstitialAdManagerF != null) {
            interstitialAdManagerF.showAd(activity, callbacks);
            return;
        }
        InterstitialSolveBackAdHelper interstitialSolveBackAdHelper = InterstitialSolveBackAdHelper.INSTANCE;
        if (!interstitialSolveBackAdHelper.isReadyToShowAd()) {
            LogUtils.INSTANCE.debugInfo(TAG, "当前实验广告没有加载完成，兜底广告也没有加载成功，不能展示");
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "当前实验广告没有加载完成，兜底广告加载成功，可以展示兜底广告");
            interstitialSolveBackAdHelper.showAd(activity, callbacks);
        }
    }
}
