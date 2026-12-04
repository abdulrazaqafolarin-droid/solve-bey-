package com.mathsolvenow.panda.app.ad.helper;

import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.helper.SingleInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SingleInterstitialAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u001b\u0010\u0017\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/BaseAdHelper;", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "", "adUnitId", "Lcom/mathsolvenow/panda/app/ad/AdLocal;", "adLocal", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "loadUnitId", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdLocal;Lcom/mathsolvenow/panda/app/ad/AdPosition;Ljava/lang/String;)V", "f", "Ljava/lang/String;", "g", "Lcom/mathsolvenow/panda/app/ad/AdLocal;", "h", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "i", "j", "Lkotlin/Lazy;", "getAdManager", "()Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "adManager", "getUnitId", "()Ljava/lang/String;", "unitId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleInterstitialAdHelper extends BaseAdHelper<InterstitialAdManager> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AdLocal adLocal;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AdPosition adPosition;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String loadUnitId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy adManager;

    public /* synthetic */ SingleInterstitialAdHelper(String str, AdLocal adLocal, AdPosition adPosition, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? AdLocal.Solve : adLocal, (i & 4) != 0 ? AdPosition.Ocr : adPosition, (i & 8) != 0 ? str : str2);
    }

    public static final InterstitialAdManager n(SingleInterstitialAdHelper singleInterstitialAdHelper) {
        return new InterstitialAdManager(KtxKt.getAppContext(), singleInterstitialAdHelper.loadUnitId, singleInterstitialAdHelper.adLocal, singleInterstitialAdHelper.adPosition);
    }

    @NotNull
    /* JADX INFO: renamed from: getUnitId, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.BaseAdHelper
    @NotNull
    public InterstitialAdManager getAdManager() {
        return (InterstitialAdManager) this.adManager.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInterstitialAdHelper(@NotNull String str, @NotNull AdLocal adLocal, @NotNull AdPosition adPosition, @NotNull String str2) {
        super(AdType.INTERSTITIAL);
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adLocal, "adLocal");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(str2, "loadUnitId");
        this.adUnitId = str;
        this.adLocal = adLocal;
        this.adPosition = adPosition;
        this.loadUnitId = str2;
        this.adManager = LazyKt.lazy(new Function0() { // from class: w0.r
            public final Object invoke() {
                return SingleInterstitialAdHelper.n(this.a);
            }
        });
    }
}
