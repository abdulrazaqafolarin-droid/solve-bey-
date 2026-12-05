package io.cloudx.adapter.mintegral;

import android.content.Context;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MintegralHandlerCache.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralHandlerCache;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "unitId", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "getOrCreateInterstitialHandler", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "Lcom/mbridge/msdk/out/MBBidRewardVideoHandler;", "getOrCreateRewardedHandler", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/mbridge/msdk/out/MBBidRewardVideoHandler;", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "interstitialHandlers", "b", "rewardedHandlers", "c", "Ljava/lang/Object;", "interstitialLock", "d", "rewardedLock", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MintegralHandlerCache {

    @NotNull
    public static final MintegralHandlerCache INSTANCE = new MintegralHandlerCache();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, MBBidNewInterstitialHandler> interstitialHandlers = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, MBBidRewardVideoHandler> rewardedHandlers = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Object interstitialLock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Object rewardedLock = new Object();

    @NotNull
    public final MBBidNewInterstitialHandler getOrCreateInterstitialHandler(@NotNull Context context, @NotNull String placementId, @NotNull String unitId) {
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        synchronized (interstitialLock) {
            ConcurrentHashMap<String, MBBidNewInterstitialHandler> concurrentHashMap = interstitialHandlers;
            mBBidNewInterstitialHandler = concurrentHashMap.get(unitId);
            if (mBBidNewInterstitialHandler == null) {
                mBBidNewInterstitialHandler = new MBBidNewInterstitialHandler(context.getApplicationContext(), placementId, unitId);
                concurrentHashMap.put(unitId, mBBidNewInterstitialHandler);
            }
        }
        return mBBidNewInterstitialHandler;
    }

    @NotNull
    public final MBBidRewardVideoHandler getOrCreateRewardedHandler(@NotNull Context context, @NotNull String placementId, @NotNull String unitId) {
        MBBidRewardVideoHandler mBBidRewardVideoHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        synchronized (rewardedLock) {
            ConcurrentHashMap<String, MBBidRewardVideoHandler> concurrentHashMap = rewardedHandlers;
            mBBidRewardVideoHandler = concurrentHashMap.get(unitId);
            if (mBBidRewardVideoHandler == null) {
                mBBidRewardVideoHandler = new MBBidRewardVideoHandler(context.getApplicationContext(), placementId, unitId);
                concurrentHashMap.put(unitId, mBBidRewardVideoHandler);
            }
        }
        return mBBidRewardVideoHandler;
    }
}
