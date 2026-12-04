package com.mathsolvenow.panda.app.ad.helper;

import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.helper.MultiInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.BaseAdManager;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiInterstitialAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J#\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0016¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper;", "Lcom/mathsolvenow/panda/app/ad/helper/BaseAdHelper;", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "<init>", "()V", "", "", "adUnitIds", "Lcom/mathsolvenow/panda/app/ad/AdLocal;", "adLocal", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "", "initAdManagers", "(Ljava/util/List;Lcom/mathsolvenow/panda/app/ad/AdLocal;Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "Lkotlin/Function1;", "", "onComplete", "loadAdsSequentially", "(Lkotlin/jvm/functions/Function1;)V", "performRetry", "getReadyAdManager", "()Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "destroy", TtmlNode.TAG_P, "", "f", "Ljava/util/List;", "adManagers", "", "g", "I", "currentManagerIndex", "h", "Z", "isSequentialLoading", "getAdManager", "adManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiInterstitialAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiInterstitialAdHelper.kt\ncom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1869#2,2:131\n1869#2,2:133\n1869#2,2:136\n1#3:135\n*S KotlinDebug\n*F\n+ 1 MultiInterstitialAdHelper.kt\ncom/mathsolvenow/panda/app/ad/helper/MultiInterstitialAdHelper\n*L\n36#1:131,2\n108#1:133,2\n124#1:136,2\n*E\n"})
public final class MultiInterstitialAdHelper extends BaseAdHelper<InterstitialAdManager> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<InterstitialAdManager> adManagers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public volatile int currentManagerIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isSequentialLoading;

    /* JADX INFO: compiled from: MultiInterstitialAdHelper.kt */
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
            try {
                iArr[AdStatus.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MultiInterstitialAdHelper() {
        super(AdType.INTERSTITIAL);
        this.adManagers = new ArrayList();
    }

    public static /* synthetic */ void initAdManagers$default(MultiInterstitialAdHelper multiInterstitialAdHelper, List list, AdLocal adLocal, AdPosition adPosition, int i, Object obj) {
        if ((i & 2) != 0) {
            adLocal = AdLocal.Solve;
        }
        if ((i & 4) != 0) {
            adPosition = AdPosition.Ocr;
        }
        multiInterstitialAdHelper.initAdManagers(list, adLocal, adPosition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAdsSequentially$default(MultiInterstitialAdHelper multiInterstitialAdHelper, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: w0.n
                public final Object invoke(Object obj2) {
                    return MultiInterstitialAdHelper.o(((Boolean) obj2).booleanValue());
                }
            };
        }
        multiInterstitialAdHelper.loadAdsSequentially(function1);
    }

    public static final Unit o(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit q(MultiInterstitialAdHelper multiInterstitialAdHelper, Function1 function1, InterstitialAdManager interstitialAdManager, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        int i = WhenMappings.$EnumSwitchMapping$0[adStatus.ordinal()];
        if (i == 1) {
            multiInterstitialAdHelper.isSequentialLoading = false;
            function1.invoke(Boolean.TRUE);
            LogUtils.INSTANCE.debugInfo(multiInterstitialAdHelper.getTAG(), "串行广告请求加载成功，开启重置定时器，currentManagerIndex:" + multiInterstitialAdHelper.currentManagerIndex + ",adUid:" + interstitialAdManager.getAdUnitId());
            multiInterstitialAdHelper.startRetryTimer();
        } else if (i == 2) {
            LogUtils.INSTANCE.debugInfo(multiInterstitialAdHelper.getTAG(), "串行广告请求加载失败，进入下一个广告加载，currentManagerIndex:" + multiInterstitialAdHelper.currentManagerIndex + ",adUid:" + interstitialAdManager.getAdUnitId());
            multiInterstitialAdHelper.currentManagerIndex = multiInterstitialAdHelper.currentManagerIndex + 1;
            multiInterstitialAdHelper.p(function1);
        } else if (i != 3) {
            multiInterstitialAdHelper.isSequentialLoading = false;
            function1.invoke(Boolean.FALSE);
        } else {
            LogUtils.INSTANCE.debugInfo(multiInterstitialAdHelper.getTAG(), "串行广告请求加载中，currentManagerIndex:" + multiInterstitialAdHelper.currentManagerIndex + ",adUid:" + interstitialAdManager.getAdUnitId());
            multiInterstitialAdHelper.isSequentialLoading = false;
            if (interstitialAdManager.isReadyToShowAd()) {
                function1.invoke(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.BaseAdHelper
    public void destroy() {
        super.destroy();
        for (InterstitialAdManager interstitialAdManager : this.adManagers) {
            interstitialAdManager.resetAdState();
            interstitialAdManager.destroy();
        }
        this.adManagers.clear();
    }

    @Nullable
    public final InterstitialAdManager getReadyAdManager() {
        Object next;
        Iterator<T> it = this.adManagers.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((InterstitialAdManager) next).isReadyToShowAd()) {
                return (InterstitialAdManager) next;
            }
        }
        next = null;
        return (InterstitialAdManager) next;
    }

    public final void initAdManagers(@NotNull List<String> adUnitIds, @NotNull AdLocal adLocal, @NotNull AdPosition adPosition) {
        Intrinsics.checkNotNullParameter(adUnitIds, "adUnitIds");
        Intrinsics.checkNotNullParameter(adLocal, "adLocal");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        if (this.adManagers.isEmpty()) {
            Iterator<T> it = adUnitIds.iterator();
            while (it.hasNext()) {
                this.adManagers.add(new InterstitialAdManager(KtxKt.getAppContext(), (String) it.next(), adLocal, adPosition));
            }
        }
    }

    public final void loadAdsSequentially(@NotNull Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (this.adManagers.isEmpty()) {
            onComplete.invoke(Boolean.FALSE);
            return;
        }
        this.isSequentialLoading = true;
        this.currentManagerIndex = 0;
        p(onComplete);
    }

    public final void p(final Function1<? super Boolean, Unit> onComplete) {
        if (this.currentManagerIndex < this.adManagers.size()) {
            final InterstitialAdManager interstitialAdManager = this.adManagers.get(this.currentManagerIndex);
            BaseAdManager.loadAd$default(interstitialAdManager, null, new Function1() { // from class: w0.m
                public final Object invoke(Object obj) {
                    return MultiInterstitialAdHelper.q(this.a, onComplete, interstitialAdManager, (AdStatus) obj);
                }
            }, 1, null);
        } else {
            LogUtils.INSTANCE.debugInfo(getTAG(), "串行广告全部加载完毕，没有成功");
            this.isSequentialLoading = false;
            onComplete.invoke(Boolean.FALSE);
        }
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.BaseAdHelper, com.mathsolvenow.panda.app.ad.helper.IAdRetryManager
    public void performRetry() {
        LogUtils.INSTANCE.debugInfo(getTAG(), "复写重试逻辑，需要串行加载广告,currentManagerIndex:" + this.currentManagerIndex);
        Iterator<T> it = this.adManagers.iterator();
        while (it.hasNext()) {
            ((InterstitialAdManager) it.next()).resetAdState();
        }
        loadAdsSequentially$default(this, null, 1, null);
    }

    @Override // com.mathsolvenow.panda.app.ad.helper.BaseAdHelper
    @NotNull
    public InterstitialAdManager getAdManager() {
        InterstitialAdManager interstitialAdManager = (InterstitialAdManager) CollectionsKt.getOrNull(this.adManagers, this.currentManagerIndex);
        return interstitialAdManager == null ? (InterstitialAdManager) CollectionsKt.first(this.adManagers) : interstitialAdManager;
    }
}
