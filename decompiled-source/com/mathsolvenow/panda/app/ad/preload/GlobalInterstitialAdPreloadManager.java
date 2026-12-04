package com.mathsolvenow.panda.app.ad.preload;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdPreloader;
import com.google.android.gms.ads.preload.PreloadCallbackV2;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.AdMobHandler;
import com.mathsolvenow.panda.app.ad.preload.GlobalInterstitialAdPreloadManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GlobalInterstitialAdPreloadManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\n0\b2$\b\u0002\u0010\r\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017JU\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\n0\b2\"\u0010\r\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R:\u0010+\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u001e\u0012\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\n0\b0)0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010%RB\u0010-\u001a0\u0012\u0004\u0012\u00020\u0004\u0012&\u0012$\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\f0)0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010%¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/app/ad/preload/GlobalInterstitialAdPreloadManager;", "", "<init>", "()V", "", "adUnitId", "", "bufferSize", "Lkotlin/Function2;", "", "", "onLoadSuccess", "Lkotlin/Function3;", "onLoadFail", "", "startPreload", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Z", "isAdAvailable", "(Ljava/lang/String;)Z", "Lcom/google/android/gms/ads/interstitial/InterstitialAd;", "pollAd", "(Ljava/lang/String;)Lcom/google/android/gms/ads/interstitial/InterstitialAd;", "getNumAdsAvailable", "(Ljava/lang/String;)I", "removeCallbacks", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "stopPreload", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "TAG", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "startedPreloadIds", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "firstLoadDurations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "loadStartTimes", "Ljava/util/concurrent/CopyOnWriteArrayList;", "e", "loadSuccessCallbacks", "f", "loadFailCallbacks", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlobalInterstitialAdPreloadManager {

    @NotNull
    public static final GlobalInterstitialAdPreloadManager INSTANCE = new GlobalInterstitialAdPreloadManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "广告服务-全局插页广告预加载";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> startedPreloadIds = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> firstLoadDurations = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> loadStartTimes = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<Function2<Long, String, Unit>>> loadSuccessCallbacks = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<Function3<Integer, String, Long, Unit>>> loadFailCallbacks = new ConcurrentHashMap<>();

    public static final Unit g(long j, String str) {
        return Unit.INSTANCE;
    }

    public static final Unit h(Integer num, String str, long j) {
        return Unit.INSTANCE;
    }

    public static final CopyOnWriteArrayList i(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return new CopyOnWriteArrayList();
    }

    public static final CopyOnWriteArrayList j(Function1 function1, Object obj) {
        return (CopyOnWriteArrayList) function1.invoke(obj);
    }

    public static final CopyOnWriteArrayList k(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return new CopyOnWriteArrayList();
    }

    public static final CopyOnWriteArrayList l(Function1 function1, Object obj) {
        return (CopyOnWriteArrayList) function1.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean startPreload$default(GlobalInterstitialAdPreloadManager globalInterstitialAdPreloadManager, String str, int i, Function2 function2, Function3 function3, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        if ((i2 & 4) != 0) {
            function2 = new Function2() { // from class: x0.g
                public final Object invoke(Object obj2, Object obj3) {
                    return GlobalInterstitialAdPreloadManager.g(((Long) obj2).longValue(), (String) obj3);
                }
            };
        }
        if ((i2 & 8) != 0) {
            function3 = new Function3() { // from class: x0.h
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return GlobalInterstitialAdPreloadManager.h((Integer) obj2, (String) obj3, ((Long) obj4).longValue());
                }
            };
        }
        return globalInterstitialAdPreloadManager.startPreload(str, i, function2, function3);
    }

    public final int getNumAdsAvailable(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (AdMobHandler.INSTANCE.isStartPreload(adUnitId)) {
            return InterstitialAdPreloader.getNumAdsAvailable(adUnitId);
        }
        return 0;
    }

    public final boolean isAdAvailable(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return InterstitialAdPreloader.isAdAvailable(adUnitId);
    }

    @Nullable
    public final InterstitialAd pollAd(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return InterstitialAdPreloader.pollAd(adUnitId);
    }

    public final void removeCallbacks(@NotNull String adUnitId, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function2<Long, String, Unit>>> concurrentHashMap = loadSuccessCallbacks;
        CopyOnWriteArrayList<Function2<Long, String, Unit>> copyOnWriteArrayList = concurrentHashMap.get(adUnitId);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(onLoadSuccess);
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function3<Integer, String, Long, Unit>>> concurrentHashMap2 = loadFailCallbacks;
        CopyOnWriteArrayList<Function3<Integer, String, Long, Unit>> copyOnWriteArrayList2 = concurrentHashMap2.get(adUnitId);
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.remove(onLoadFail);
        }
        CopyOnWriteArrayList<Function2<Long, String, Unit>> copyOnWriteArrayList3 = concurrentHashMap.get(adUnitId);
        if (copyOnWriteArrayList3 == null || !copyOnWriteArrayList3.isEmpty()) {
            return;
        }
        concurrentHashMap.remove(adUnitId);
        concurrentHashMap2.remove(adUnitId);
        LogUtils.INSTANCE.debugInfo(TAG, "清理adUnitId相关数据: " + adUnitId);
    }

    public final boolean startPreload(@NotNull final String adUnitId, int bufferSize, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
        if (!AdMobHandler.INSTANCE.isStartPreload(adUnitId)) {
            LogUtils.INSTANCE.debugInfo(TAG, "不满足预加载条件: " + adUnitId);
            return false;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function2<Long, String, Unit>>> concurrentHashMap = loadSuccessCallbacks;
        final Function1 function1 = new Function1() { // from class: x0.i
            public final Object invoke(Object obj) {
                return GlobalInterstitialAdPreloadManager.i((String) obj);
            }
        };
        concurrentHashMap.computeIfAbsent(adUnitId, new Function() { // from class: x0.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GlobalInterstitialAdPreloadManager.j(function1, obj);
            }
        }).add(onLoadSuccess);
        ConcurrentHashMap<String, CopyOnWriteArrayList<Function3<Integer, String, Long, Unit>>> concurrentHashMap2 = loadFailCallbacks;
        final Function1 function2 = new Function1() { // from class: x0.k
            public final Object invoke(Object obj) {
                return GlobalInterstitialAdPreloadManager.k((String) obj);
            }
        };
        concurrentHashMap2.computeIfAbsent(adUnitId, new Function() { // from class: x0.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GlobalInterstitialAdPreloadManager.l(function2, obj);
            }
        }).add(onLoadFail);
        Set<String> set = startedPreloadIds;
        if (set.contains(adUnitId)) {
            LogUtils.INSTANCE.debugInfo(TAG, "插页广告预加载已启动: " + adUnitId + ", 新增回调");
            return true;
        }
        PreloadConfiguration preloadConfigurationBuild = new PreloadConfiguration.Builder(adUnitId).setAdRequest(new AdRequest.Builder().build()).setBufferSize(bufferSize).build();
        Intrinsics.checkNotNullExpressionValue(preloadConfigurationBuild, "build(...)");
        loadStartTimes.put(adUnitId, Long.valueOf(System.currentTimeMillis()));
        boolean zStart = InterstitialAdPreloader.start(adUnitId, preloadConfigurationBuild, new PreloadCallbackV2() { // from class: com.mathsolvenow.panda.app.ad.preload.GlobalInterstitialAdPreloadManager$startPreload$callback$1
            public void onAdFailedToPreload(String preloadId, AdError error) {
                Intrinsics.checkNotNullParameter(preloadId, "preloadId");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onAdFailedToPreload(preloadId, error);
                try {
                    CopyOnWriteArrayList<Function3> copyOnWriteArrayList = (CopyOnWriteArrayList) GlobalInterstitialAdPreloadManager.loadFailCallbacks.get(adUnitId);
                    if (copyOnWriteArrayList != null) {
                        for (Function3 function3 : copyOnWriteArrayList) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Long l = (Long) GlobalInterstitialAdPreloadManager.loadStartTimes.get(preloadId);
                            function3.invoke(Integer.valueOf(error.getCode()), error.getMessage(), Long.valueOf(jCurrentTimeMillis - (l != null ? l.longValue() : 0L)));
                        }
                    }
                    GlobalInterstitialAdPreloadManager.loadStartTimes.put(preloadId, Long.valueOf(System.currentTimeMillis()));
                    LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "插页广告预加载失败: " + preloadId + ", 错误: " + error.getMessage());
                } catch (Exception e) {
                    LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "回调执行异常: " + e.getMessage());
                }
            }

            public void onAdPreloaded(String preloadId, ResponseInfo info) {
                String mediationAdapterClassName;
                Intrinsics.checkNotNullParameter(preloadId, "preloadId");
                super.onAdPreloaded(preloadId, info);
                try {
                    if (!GlobalInterstitialAdPreloadManager.firstLoadDurations.containsKey(preloadId) && GlobalInterstitialAdPreloadManager.loadStartTimes.get(preloadId) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long l = (Long) GlobalInterstitialAdPreloadManager.loadStartTimes.get(preloadId);
                        long jLongValue = jCurrentTimeMillis - (l != null ? l.longValue() : 0L);
                        GlobalInterstitialAdPreloadManager.firstLoadDurations.put(preloadId, Long.valueOf(jLongValue));
                        LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "记录首次加载时长: " + preloadId + ", duration: " + jLongValue);
                    }
                    String strSubstringAfterLast$default = null;
                    if (info != null && (mediationAdapterClassName = info.getMediationAdapterClassName()) != null) {
                        strSubstringAfterLast$default = StringsKt.substringAfterLast$default(mediationAdapterClassName, ".", (String) null, 2, (Object) null);
                    }
                    Long l2 = (Long) GlobalInterstitialAdPreloadManager.firstLoadDurations.get(preloadId);
                    long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) GlobalInterstitialAdPreloadManager.loadSuccessCallbacks.get(adUnitId);
                    if (copyOnWriteArrayList != null) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((Function2) it.next()).invoke(Long.valueOf(jLongValue2), strSubstringAfterLast$default);
                        }
                    }
                } catch (Exception e) {
                    LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "回调执行异常: " + e.getMessage());
                }
                LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "插页广告预加载成功: " + preloadId + ", 可用数量: " + InterstitialAdPreloader.getNumAdsAvailable(preloadId));
            }

            public void onAdsExhausted(String preloadId) {
                Intrinsics.checkNotNullParameter(preloadId, "preloadId");
                GlobalInterstitialAdPreloadManager.loadStartTimes.put(preloadId, Long.valueOf(System.currentTimeMillis()));
                LogUtils.INSTANCE.debugInfo(GlobalInterstitialAdPreloadManager.TAG, "预加载广告耗尽，重新开始计时: " + preloadId);
            }
        });
        if (zStart) {
            set.add(adUnitId);
            LogUtils.INSTANCE.debugInfo(TAG, "启动插页广告预加载: " + adUnitId + ", bufferSize: " + bufferSize);
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "启动插页广告预加载失败: " + adUnitId);
        }
        return zStart;
    }

    public final void stopPreload(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Set<String> set = startedPreloadIds;
        if (set.contains(adUnitId)) {
            InterstitialAdPreloader.destroy(adUnitId);
            set.remove(adUnitId);
            LogUtils.INSTANCE.debugInfo(TAG, "停止插页广告预加载: " + adUnitId);
        }
    }
}
