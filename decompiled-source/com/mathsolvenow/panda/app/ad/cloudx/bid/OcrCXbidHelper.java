package com.mathsolvenow.panda.app.ad.cloudx.bid;

import android.app.Activity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXHandler;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdManager;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.helper.SingleInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrCXbidHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003CDEB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0003J\u001f\u0010.\u001a\u00020\u00102\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper;", "", "<init>", "()V", "", "loadAds", "preheatCloudX", "invalidateAdmobHelperCache", "", "isReadyToShowAd", "()Z", "", "getReadyAdId", "()Ljava/lang/String;", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "externalCallbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "", "actualValueUsd", "source", "updateFloorFromPaidEvent", "(DLjava/lang/String;)V", "adUnitId", "Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "m", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "", "index", "bidSessionId", "n", "(ILjava/lang/String;)V", "isShowPhase", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", CampaignEx.JSON_KEY_AD_Q, "(Z)Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "singleImpressionUsd", "fallbackEcpm", "z", "(Ljava/lang/Double;D)D", "u", "y", "winner", "external", "A", "(Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "admobHelperCache", "Ljava/util/concurrent/CopyOnWriteArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/CopyOnWriteArrayList;", "activeAdmobHelpers", "c", "Ljava/lang/Double;", "currentFloor", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$BidResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$BidResult;", "lastBidResult", "Lcom/mathsolvenow/panda/app/ad/helper/InterstitialAdHelper;", "l", "()Lcom/mathsolvenow/panda/app/ad/helper/InterstitialAdHelper;", "fallbackHelper", "BidResult", "Winner", "AdmobBucketResolver", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrCXbidHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrCXbidHelper.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,552:1\n1869#2,2:553\n295#2,2:558\n1999#2,14:561\n774#2:575\n865#2,2:576\n1563#2:578\n1634#2,3:579\n1563#2:582\n1634#2,3:583\n295#2,2:586\n72#3,2:555\n1#4:557\n1#4:560\n*S KotlinDebug\n*F\n+ 1 OcrCXbidHelper.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper\n*L\n85#1:553,2\n177#1:558,2\n305#1:561,14\n318#1:575\n318#1:576,2\n321#1:578\n321#1:579,3\n323#1:582\n323#1:583,3\n418#1:586,2\n115#1:555,2\n115#1:557\n*E\n"})
public final class OcrCXbidHelper {

    @NotNull
    public static final OcrCXbidHelper INSTANCE = new OcrCXbidHelper();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, SingleInterstitialAdHelper> admobHelperCache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CopyOnWriteArrayList<SingleInterstitialAdHelper> activeAdmobHelpers = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile Double currentFloor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static volatile BidResult lastBidResult;

    /* JADX INFO: compiled from: OcrCXbidHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R'\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$AdmobBucketResolver;", "", "<init>", "()V", "", "adUnitId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Map;", "cache", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdmobBucketResolver {

        @NotNull
        public static final AdmobBucketResolver a = new AdmobBucketResolver();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Lazy cache = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.m
            public final Object invoke() {
                return OcrCXbidHelper.AdmobBucketResolver.c();
            }
        });

        public static final Map c() {
            AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
            return MapsKt.mapOf(new Pair[]{TuplesKt.to(adUnitIds.getOCR_A1(), "A1"), TuplesKt.to(adUnitIds.getOCR_B1(), "B1"), TuplesKt.to(adUnitIds.getOCR_A3(), "A3"), TuplesKt.to(adUnitIds.getOCR_B2(), "B2"), TuplesKt.to(adUnitIds.getOCR_A5(), "A5")});
        }

        @NotNull
        public final String b(@NotNull String adUnitId) {
            Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
            String str = d().get(adUnitId);
            return str == null ? "unknown" : str;
        }

        public final Map<String, String> d() {
            return (Map) cache.getValue();
        }
    }

    /* JADX INFO: compiled from: OcrCXbidHelper.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$BidResult;", "", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "winner", "", "losers", "", "winnerValueSource", "loserValueSources", "<init>", "(Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/String;", "component4", "copy", "(Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$BidResult;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "getWinner", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getLosers", "c", "Ljava/lang/String;", "getWinnerValueSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLoserValueSources", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BidResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Winner winner;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Winner> losers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String winnerValueSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> loserValueSources;

        /* JADX WARN: Multi-variable type inference failed */
        public BidResult(@NotNull Winner winner, @NotNull List<? extends Winner> list, @NotNull String str, @NotNull List<String> list2) {
            Intrinsics.checkNotNullParameter(winner, "winner");
            Intrinsics.checkNotNullParameter(list, "losers");
            Intrinsics.checkNotNullParameter(str, "winnerValueSource");
            Intrinsics.checkNotNullParameter(list2, "loserValueSources");
            this.winner = winner;
            this.losers = list;
            this.winnerValueSource = str;
            this.loserValueSources = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BidResult copy$default(BidResult bidResult, Winner winner, List list, String str, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                winner = bidResult.winner;
            }
            if ((i & 2) != 0) {
                list = bidResult.losers;
            }
            if ((i & 4) != 0) {
                str = bidResult.winnerValueSource;
            }
            if ((i & 8) != 0) {
                list2 = bidResult.loserValueSources;
            }
            return bidResult.copy(winner, list, str, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Winner getWinner() {
            return this.winner;
        }

        @NotNull
        public final List<Winner> component2() {
            return this.losers;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWinnerValueSource() {
            return this.winnerValueSource;
        }

        @NotNull
        public final List<String> component4() {
            return this.loserValueSources;
        }

        @NotNull
        public final BidResult copy(@NotNull Winner winner, @NotNull List<? extends Winner> losers, @NotNull String winnerValueSource, @NotNull List<String> loserValueSources) {
            Intrinsics.checkNotNullParameter(winner, "winner");
            Intrinsics.checkNotNullParameter(losers, "losers");
            Intrinsics.checkNotNullParameter(winnerValueSource, "winnerValueSource");
            Intrinsics.checkNotNullParameter(loserValueSources, "loserValueSources");
            return new BidResult(winner, losers, winnerValueSource, loserValueSources);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BidResult)) {
                return false;
            }
            BidResult bidResult = (BidResult) other;
            return Intrinsics.areEqual(this.winner, bidResult.winner) && Intrinsics.areEqual(this.losers, bidResult.losers) && Intrinsics.areEqual(this.winnerValueSource, bidResult.winnerValueSource) && Intrinsics.areEqual(this.loserValueSources, bidResult.loserValueSources);
        }

        @NotNull
        public final List<String> getLoserValueSources() {
            return this.loserValueSources;
        }

        @NotNull
        public final List<Winner> getLosers() {
            return this.losers;
        }

        @NotNull
        public final Winner getWinner() {
            return this.winner;
        }

        @NotNull
        public final String getWinnerValueSource() {
            return this.winnerValueSource;
        }

        public int hashCode() {
            return (((((this.winner.hashCode() * 31) + this.losers.hashCode()) * 31) + this.winnerValueSource.hashCode()) * 31) + this.loserValueSources.hashCode();
        }

        @NotNull
        public String toString() {
            return "BidResult(winner=" + this.winner + ", losers=" + this.losers + ", winnerValueSource=" + this.winnerValueSource + ", loserValueSources=" + this.loserValueSources + ")";
        }
    }

    /* JADX INFO: compiled from: OcrCXbidHelper.kt */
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

    /* JADX INFO: compiled from: OcrCXbidHelper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\r\u0010\bR\u0011\u0010\u0010\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\b\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "", "", "value", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "a", "D", "getValue", "()D", "getPlatform", "platform", "getBucket", "bucket", "Admob", "Fallback", "CloudX", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$Admob;", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$CloudX;", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$Fallback;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Winner {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final double value;

        /* JADX INFO: compiled from: OcrCXbidHelper.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$Admob;", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "helper", "", "value", "<init>", "(Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;D)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "getHelper", "()Lcom/mathsolvenow/panda/app/ad/helper/SingleInterstitialAdHelper;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Admob extends Winner {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final SingleInterstitialAdHelper helper;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Admob(@NotNull SingleInterstitialAdHelper singleInterstitialAdHelper, double d) {
                super(d, null);
                Intrinsics.checkNotNullParameter(singleInterstitialAdHelper, "helper");
                this.helper = singleInterstitialAdHelper;
            }

            @NotNull
            public final SingleInterstitialAdHelper getHelper() {
                return this.helper;
            }
        }

        /* JADX INFO: compiled from: OcrCXbidHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$CloudX;", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "value", "", "<init>", "(D)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CloudX extends Winner {
            public CloudX(double d) {
                super(d, null);
            }
        }

        /* JADX INFO: compiled from: OcrCXbidHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner$Fallback;", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrCXbidHelper$Winner;", "value", "", "<init>", "(D)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fallback extends Winner {
            public Fallback(double d) {
                super(d, null);
            }
        }

        public /* synthetic */ Winner(double d, DefaultConstructorMarker defaultConstructorMarker) {
            this(d);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String getBucket() throws NoWhenBranchMatchedException {
            if (this instanceof Admob) {
                return AdmobBucketResolver.a.b(((Admob) this).getHelper().getAdUnitId());
            }
            if (this instanceof Fallback) {
                return "Fallback";
            }
            if (this instanceof CloudX) {
                return "CloudX";
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String getPlatform() throws NoWhenBranchMatchedException {
            if (this instanceof Admob) {
                return "Admob";
            }
            if (this instanceof Fallback) {
                return "Fallback";
            }
            if (this instanceof CloudX) {
                return "CloudX";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final double getValue() {
            return this.value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public String toString() throws NoWhenBranchMatchedException {
            return getPlatform() + "(bucket=" + getBucket() + ",value=" + this.value + ")";
        }

        public Winner(double d) {
            this.value = d;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit B(AdCallbacks adCallbacks, Winner winner, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "adUid");
        adCallbacks.getOnAdShowSuccess().invoke(str);
        BidSession.Snapshot snapshot = BidSession.INSTANCE.get();
        String bidSessionId = snapshot != null ? snapshot.getBidSessionId() : null;
        if (bidSessionId == null) {
            bidSessionId = "";
        }
        if (winner instanceof Winner.Admob) {
            Winner.Admob admob = (Winner.Admob) winner;
            double dZ = INSTANCE.z(admob.getHelper().getAd().getLoadAdValue(), OcrFloorPriceConfig.INSTANCE.estimateAdmobEcpm(admob.getHelper().getAdUnitId()));
            SessionFloorStore.INSTANCE.updateFloor(dZ, "show_admob_load");
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] AdMob show 成功，粗 floor(eCPM)=" + dZ + " id=" + admob.getHelper().getAdUnitId());
        } else if (winner instanceof Winner.Fallback) {
            OcrCXbidHelper ocrCXbidHelper = INSTANCE;
            InterstitialAdManager ad = ocrCXbidHelper.l().getAd();
            double dZ2 = ocrCXbidHelper.z(ad.getLoadAdValue(), 1.0d);
            SessionFloorStore.INSTANCE.updateFloor(dZ2, "show_fallback_load");
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] Fallback show 成功，粗 floor(eCPM)=" + dZ2 + " id=" + ad.getAdUnitId());
        } else {
            if (!(winner instanceof Winner.CloudX)) {
                throw new NoWhenBranchMatchedException();
            }
            CloudXInterstitialAdManager ad2 = CloudXInterstitialAdHelper.INSTANCE.getAd();
            double dZ3 = INSTANCE.z(ad2.getLoadAdValue(), OcrFloorPriceConfig.INSTANCE.getCloudxFloor());
            SessionFloorStore.INSTANCE.updateFloor(dZ3, "show_cloudx_load");
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] CloudX show 成功，粗 floor(eCPM)=" + dZ3 + " network=" + ad2.getWinningNetworkName());
        }
        return Unit.INSTANCE;
    }

    public static final Unit C(AdCallbacks adCallbacks, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        adCallbacks.getOnAdClosed().invoke(str);
        lastBidResult = null;
        return Unit.INSTANCE;
    }

    public static final Unit D(AdCallbacks adCallbacks, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        adCallbacks.getOnAdFailedToShow().invoke(str, str2);
        lastBidResult = null;
        return Unit.INSTANCE;
    }

    public static final Unit E(AdCallbacks adCallbacks) {
        adCallbacks.getOnAdFailedOfReject().invoke();
        lastBidResult = null;
        return Unit.INSTANCE;
    }

    public static final Unit o(String str, SingleInterstitialAdHelper singleInterstitialAdHelper, int i, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        int i2 = WhenMappings.$EnumSwitchMapping$0[adStatus.ordinal()];
        if (i2 == 1) {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + str + "] AdMob " + singleInterstitialAdHelper.getAdUnitId() + " load 成功，停止后续串行");
        } else if (i2 == 2) {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + str + "] AdMob " + singleInterstitialAdHelper.getAdUnitId() + " load 失败，串行下一个");
            INSTANCE.n(i + 1, str);
        } else if (i2 != 3) {
            INSTANCE.n(i + 1, str);
        } else if (singleInterstitialAdHelper.isReadyToShowAd()) {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + str + "] AdMob " + singleInterstitialAdHelper.getAdUnitId() + " 已 ready（缓存复用），停止串行");
        } else {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + str + "] AdMob " + singleInterstitialAdHelper.getAdUnitId() + " 正在 load，停止串行等待回调");
        }
        return Unit.INSTANCE;
    }

    public static final Unit p(BidSession.Snapshot snapshot, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + snapshot.getBidSessionId() + "] CloudX load 结果：" + adStatus);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Winner r(OcrCXbidHelper ocrCXbidHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return ocrCXbidHelper.q(z);
    }

    public static final CharSequence s(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return ((Winner) pair.getFirst()).toString();
    }

    public static final Unit t(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "preheatCloudX 结果：" + adStatus);
        return Unit.INSTANCE;
    }

    public static final CharSequence v(Winner winner) {
        Intrinsics.checkNotNullParameter(winner, "it");
        return winner.getPlatform();
    }

    public static final CharSequence w(Winner winner) {
        Intrinsics.checkNotNullParameter(winner, "it");
        return winner.getBucket();
    }

    public static final CharSequence x(Winner winner) {
        Intrinsics.checkNotNullParameter(winner, "it");
        return String.valueOf(winner.getValue());
    }

    public final AdCallbacks A(final Winner winner, final AdCallbacks external) {
        return new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.j
            public final Object invoke(Object obj) {
                return OcrCXbidHelper.B(external, winner, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.k
            public final Object invoke(Object obj) {
                return OcrCXbidHelper.C(external, (String) obj);
            }
        }, external.getOnAdClick(), new Function2() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.l
            public final Object invoke(Object obj, Object obj2) {
                return OcrCXbidHelper.D(external, (String) obj, (String) obj2);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.c
            public final Object invoke() {
                return OcrCXbidHelper.E(external);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getReadyAdId() throws NoWhenBranchMatchedException {
        Winner winnerQ = q(false);
        if (winnerQ instanceof Winner.Admob) {
            return ((Winner.Admob) winnerQ).getHelper().getAdUnitId();
        }
        if (winnerQ instanceof Winner.Fallback) {
            return l().getAd().getAdUnitId();
        }
        if (winnerQ instanceof Winner.CloudX) {
            return CloudXInterstitialAdHelper.INSTANCE.getAd().getAdUnitId();
        }
        if (winnerQ == null) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void invalidateAdmobHelperCache() {
        admobHelperCache.clear();
        activeAdmobHelpers.clear();
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "invalidateAdmobHelperCache: helper 缓存已清空");
    }

    public final boolean isReadyToShowAd() {
        return q(false) != null;
    }

    public final InterstitialAdHelper l() {
        return InterstitialAdHelper.INSTANCE;
    }

    public final void loadAds() {
        Double floor = SessionFloorStore.INSTANCE.getFloor();
        currentFloor = floor;
        BidSession bidSession = BidSession.INSTANCE;
        OcrFloorPriceConfig ocrFloorPriceConfig = OcrFloorPriceConfig.INSTANCE;
        final BidSession.Snapshot snapshotStart = bidSession.start(floor, ocrFloorPriceConfig.getCurrentTier().name());
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("广告服务-CXbid", "[" + snapshotStart.getBidSessionId() + "] loadAds floor=" + floor + " tier=" + snapshotStart.getCountryTier());
        List<String> listSelectAdmobAdUnitIds = ocrFloorPriceConfig.selectAdmobAdUnitIds(floor);
        logUtils.debugInfo("广告服务-CXbid", "[" + snapshotStart.getBidSessionId() + "] AdMob 待请求 " + listSelectAdmobAdUnitIds.size() + " 个 id：" + listSelectAdmobAdUnitIds);
        activeAdmobHelpers.clear();
        Iterator<T> it = listSelectAdmobAdUnitIds.iterator();
        while (it.hasNext()) {
            activeAdmobHelpers.add(INSTANCE.m((String) it.next()));
        }
        n(0, snapshotStart.getBidSessionId());
        BaseAdHelper.loadAdOfReload$default(l(), null, 1, null);
        if (CloudXHandler.INSTANCE.isInit()) {
            CloudXInterstitialAdHelper.INSTANCE.loadAd(new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.e
                public final Object invoke(Object obj) {
                    return OcrCXbidHelper.p(snapshotStart, (AdStatus) obj);
                }
            });
        }
    }

    public final SingleInterstitialAdHelper m(String adUnitId) {
        String strEffectiveLoadAdUnitId = CXbidDebugOverride.INSTANCE.effectiveLoadAdUnitId(adUnitId);
        String str = adUnitId + "|" + strEffectiveLoadAdUnitId;
        ConcurrentHashMap<String, SingleInterstitialAdHelper> concurrentHashMap = admobHelperCache;
        SingleInterstitialAdHelper singleInterstitialAdHelper = concurrentHashMap.get(str);
        if (singleInterstitialAdHelper == null) {
            SingleInterstitialAdHelper singleInterstitialAdHelper2 = new SingleInterstitialAdHelper(adUnitId, null, AdPosition.Ocr, strEffectiveLoadAdUnitId, 2, null);
            SingleInterstitialAdHelper singleInterstitialAdHelperPutIfAbsent = concurrentHashMap.putIfAbsent(str, singleInterstitialAdHelper2);
            singleInterstitialAdHelper = singleInterstitialAdHelperPutIfAbsent == null ? singleInterstitialAdHelper2 : singleInterstitialAdHelperPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(singleInterstitialAdHelper, "getOrPut(...)");
        return singleInterstitialAdHelper;
    }

    public final void n(final int index, final String bidSessionId) {
        CopyOnWriteArrayList<SingleInterstitialAdHelper> copyOnWriteArrayList = activeAdmobHelpers;
        if (index < copyOnWriteArrayList.size()) {
            final SingleInterstitialAdHelper singleInterstitialAdHelper = copyOnWriteArrayList.get(index);
            singleInterstitialAdHelper.loadAdOfReload(new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.i
                public final Object invoke(Object obj) {
                    return OcrCXbidHelper.o(bidSessionId, singleInterstitialAdHelper, index, (AdStatus) obj);
                }
            });
            return;
        }
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] AdMob 串行链结束");
    }

    public final void preheatCloudX() {
        if (CloudXHandler.INSTANCE.isInit()) {
            CloudXInterstitialAdHelper cloudXInterstitialAdHelper = CloudXInterstitialAdHelper.INSTANCE;
            if (cloudXInterstitialAdHelper.isReadyToShowAd()) {
                return;
            }
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "preheatCloudX: 触发 CloudX OCR 位预加载");
            cloudXInterstitialAdHelper.loadAd(new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.d
                public final Object invoke(Object obj) {
                    return OcrCXbidHelper.t((AdStatus) obj);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:106:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x0219  */
    /* JADX WARN: Code duplicated, block: B:109:0x0222  */
    /* JADX WARN: Code duplicated, block: B:112:0x0258  */
    /* JADX WARN: Code duplicated, block: B:114:0x0292  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02af  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:133:0x0317  */
    /* JADX WARN: Code duplicated, block: B:138:0x0323  */
    /* JADX WARN: Code duplicated, block: B:139:0x032a  */
    /* JADX WARN: Code duplicated, block: B:141:0x032d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0394  */
    /* JADX WARN: Code duplicated, block: B:153:0x03bc A[LOOP:2: B:151:0x03b6->B:153:0x03bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x03e5 A[LOOP:3: B:155:0x03df->B:157:0x03e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x0187  */
    /* JADX WARN: Code duplicated, block: B:80:0x0198  */
    /* JADX WARN: Code duplicated, block: B:83:0x019d  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c3  */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x032d, please report this as an issue */
    public final Winner q(boolean isShowPhase) {
        Object next;
        Double loadAdValue;
        Double d;
        String str;
        Double currentLoadAdValue;
        String str2;
        Double d2;
        Double d3;
        double dEstimateAdmobEcpm;
        double dZ;
        double dZ2;
        String str3;
        double d4;
        double d5;
        double dDoubleValue;
        Double admobEcpmOverride;
        String str4;
        String str5;
        String str6;
        double d6;
        double d7;
        Pair pair;
        Pair pair2;
        Pair pair3;
        List listListOfNotNull;
        Iterator it;
        Object next2;
        double value;
        Object next3;
        double value2;
        Pair pair4;
        Winner winner;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it2;
        ArrayList arrayList3;
        Iterator it3;
        String str7;
        Object obj;
        String str8;
        Object obj2;
        String currentNetworkName;
        Object obj3;
        String unitId;
        String unitId2;
        Double fallbackEcpmOverride;
        Double cloudxEcpmOverride;
        String unitId3;
        String unitId4;
        String unitId5;
        BidSession.Snapshot snapshot = BidSession.INSTANCE.get();
        String bidSessionId = snapshot != null ? snapshot.getBidSessionId() : null;
        if (bidSessionId == null) {
            bidSessionId = "";
        }
        Iterator<T> it4 = activeAdmobHelpers.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (!((SingleInterstitialAdHelper) next).isReadyToShowAd());
        SingleInterstitialAdHelper singleInterstitialAdHelper = (SingleInterstitialAdHelper) next;
        boolean zIsReadyToShowAd = l().isReadyToShowAd();
        CloudXInterstitialAdHelper cloudXInterstitialAdHelper = CloudXInterstitialAdHelper.INSTANCE;
        boolean zIsReadyToShowAd2 = cloudXInterstitialAdHelper.isReadyToShowAd();
        if (isShowPhase) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] ===== 比价开始 floor=" + currentFloor + " activeAdmob=" + activeAdmobHelpers.size() + " =====");
            if (singleInterstitialAdHelper == null || (unitId5 = singleInterstitialAdHelper.getAdUnitId()) == null) {
                unitId5 = MetaAppDataContract.NONE;
            }
            logUtils.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] 就绪状态 admob=" + unitId5 + " fallback=" + zIsReadyToShowAd + " cloudx=" + zIsReadyToShowAd2);
        }
        if (singleInterstitialAdHelper == null && !zIsReadyToShowAd && !zIsReadyToShowAd2) {
            if (isShowPhase) {
                LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] 三路均未就绪，返回 null");
            }
            return null;
        }
        String str9 = "floor_table_estimate";
        if (singleInterstitialAdHelper == null) {
            d = null;
            str = "n/a";
        } else {
            loadAdValue = singleInterstitialAdHelper.getAd().getLoadAdValue();
            if (loadAdValue != null) {
                str = "loadAdValue";
            } else {
                d = null;
                str = "floor_table_estimate";
            }
        }
        if (zIsReadyToShowAd2) {
            d = loadAdValue;
            currentLoadAdValue = cloudXInterstitialAdHelper.getAd().getLoadAdValue();
            if (currentLoadAdValue != null) {
                str2 = "cloudXAd.revenue";
            } else {
                str2 = "cloudx_floor_estimate";
                d2 = null;
            }
        } else {
            d = loadAdValue;
            d2 = null;
            str2 = "n/a";
        }
        if (zIsReadyToShowAd) {
            d2 = currentLoadAdValue;
            Double loadAdValue2 = l().getAd().getLoadAdValue();
            if (loadAdValue2 != null) {
                str9 = "loadAdValue";
                d3 = loadAdValue2;
            }
            if (singleInterstitialAdHelper != null || (unitId4 = singleInterstitialAdHelper.getAdUnitId()) == null) {
                dEstimateAdmobEcpm = 0.0d;
            } else {
                dEstimateAdmobEcpm = OcrFloorPriceConfig.INSTANCE.estimateAdmobEcpm(unitId4);
            }
            double dZ3 = z(d, dEstimateAdmobEcpm);
            dZ = z(d2, zIsReadyToShowAd2 ? OcrFloorPriceConfig.INSTANCE.getCloudxFloor() : 0.0d);
            dZ2 = z(d3, 1.0d);
            if (singleInterstitialAdHelper != null || (unitId3 = singleInterstitialAdHelper.getAdUnitId()) == null) {
                str3 = str9;
            } else {
                str3 = str9;
                Double admobEcpmOverride2 = CXbidDebugOverride.INSTANCE.getAdmobEcpmOverride(unitId3);
                if (admobEcpmOverride2 != null) {
                    dZ3 = admobEcpmOverride2.doubleValue();
                }
            }
            d4 = dZ3;
            if (zIsReadyToShowAd2 && (cloudxEcpmOverride = CXbidDebugOverride.INSTANCE.getCloudxEcpmOverride()) != null) {
                dZ = cloudxEcpmOverride.doubleValue();
            }
            d5 = dZ;
            if (zIsReadyToShowAd || (fallbackEcpmOverride = CXbidDebugOverride.INSTANCE.getFallbackEcpmOverride()) == null) {
                dDoubleValue = dZ2;
            } else {
                dDoubleValue = fallbackEcpmOverride.doubleValue();
            }
            if (singleInterstitialAdHelper != null || (unitId2 = singleInterstitialAdHelper.getAdUnitId()) == null) {
                admobEcpmOverride = null;
            } else {
                admobEcpmOverride = CXbidDebugOverride.INSTANCE.getAdmobEcpmOverride(unitId2);
            }
            if (admobEcpmOverride != null) {
                str = "debug_override";
            }
            if (zIsReadyToShowAd2 || CXbidDebugOverride.INSTANCE.getCloudxEcpmOverride() == null) {
                str4 = str2;
            } else {
                str4 = "debug_override";
            }
            str5 = (zIsReadyToShowAd || CXbidDebugOverride.INSTANCE.getFallbackEcpmOverride() == null) ? str3 : "debug_override";
            if (isShowPhase) {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                if (d == null) {
                    obj = d;
                    obj = "-";
                }
                if (singleInterstitialAdHelper != null || (unitId = singleInterstitialAdHelper.getAdUnitId()) == null) {
                    str8 = "-";
                } else {
                    str8 = unitId;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[");
                sb.append(bidSessionId);
                String str10 = str5;
                sb.append("] AdMob    rawLoad=");
                sb.append(obj);
                sb.append(" ecpm=");
                sb.append(d4);
                sb.append(" src=");
                sb.append(str);
                sb.append(" id=");
                sb.append(str8);
                logUtils2.debugInfo("广告服务-CXbid", sb.toString());
                obj2 = d2;
                if (d2 == null) {
                    obj2 = "-";
                }
                if (zIsReadyToShowAd2) {
                    currentNetworkName = cloudXInterstitialAdHelper.getAd().getWinningNetworkName();
                } else {
                    currentNetworkName = "-";
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[");
                sb2.append(bidSessionId);
                sb2.append("] CloudX   rawLoad=");
                sb2.append(obj2);
                sb2.append(" ecpm=");
                d6 = d5;
                sb2.append(d6);
                sb2.append(" src=");
                sb2.append(str4);
                sb2.append(" network=");
                sb2.append(currentNetworkName);
                logUtils2.debugInfo("广告服务-CXbid", sb2.toString());
                obj3 = d3;
                if (d3 == null) {
                    obj3 = "-";
                }
                String fallback_ad_unit_id = OcrFloorPriceConfig.INSTANCE.getFALLBACK_AD_UNIT_ID();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("[");
                sb3.append(bidSessionId);
                sb3.append("] Fallback rawLoad=");
                sb3.append(obj3);
                sb3.append(" ecpm=");
                d7 = dDoubleValue;
                sb3.append(d7);
                sb3.append(" src=");
                str6 = str10;
                sb3.append(str6);
                sb3.append(" id=");
                sb3.append(fallback_ad_unit_id);
                logUtils2.debugInfo("广告服务-CXbid", sb3.toString());
            } else {
                str6 = str5;
                zIsReadyToShowAd = zIsReadyToShowAd;
                singleInterstitialAdHelper = singleInterstitialAdHelper;
                d6 = d5;
                d7 = dDoubleValue;
            }
            if (zIsReadyToShowAd2) {
                pair = new Pair(new Winner.CloudX(d6), str4);
            } else {
                pair = null;
            }
            if (singleInterstitialAdHelper != null) {
                pair2 = new Pair(new Winner.Admob(singleInterstitialAdHelper, d4), str7);
            } else {
                pair2 = null;
            }
            if (zIsReadyToShowAd) {
                str7 = str;
                pair3 = new Pair(new Winner.Fallback(d7), str6);
            } else {
                str7 = str;
                pair3 = null;
            }
            listListOfNotNull = CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3});
            it = listListOfNotNull.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    value = ((Winner) ((Pair) next2).getFirst()).getValue();
                    do {
                        next3 = it.next();
                        value2 = ((Winner) ((Pair) next3).getFirst()).getValue();
                        if (Double.compare(value, value2) < 0) {
                            next2 = next3;
                            value = value2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next2 = null;
            }
            pair4 = (Pair) next2;
            if (pair4 != null) {
                winner = (Winner) pair4.getFirst();
            } else {
                winner = null;
            }
            if (isShowPhase) {
                LogUtils logUtils3 = LogUtils.INSTANCE;
                logUtils3.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] 候选(eCPM)=" + CollectionsKt.joinToString$default(listListOfNotNull, " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.b
                    public final Object invoke(Object obj4) {
                        return OcrCXbidHelper.s((Pair) obj4);
                    }
                }, 30, (Object) null));
                logUtils3.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] ===== 比价结束 胜出：" + winner + " =====");
            }
            if (isShowPhase && pair4 != null) {
                arrayList = new ArrayList();
                for (Object obj4 : listListOfNotNull) {
                    if (((Pair) obj4) != pair4) {
                        arrayList.add(obj4);
                    }
                }
                Winner winner2 = (Winner) pair4.getFirst();
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((Winner) ((Pair) it2.next()).getFirst());
                }
                String str11 = (String) pair4.getSecond();
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add((String) ((Pair) it3.next()).getSecond());
                }
                lastBidResult = new BidResult(winner2, arrayList2, str11, arrayList3);
            }
            return winner;
        }
        d2 = currentLoadAdValue;
        str9 = "n/a";
        d3 = null;
        if (singleInterstitialAdHelper != null) {
            dEstimateAdmobEcpm = 0.0d;
        } else {
            dEstimateAdmobEcpm = 0.0d;
        }
        double dZ4 = z(d, dEstimateAdmobEcpm);
        dZ = z(d2, zIsReadyToShowAd2 ? OcrFloorPriceConfig.INSTANCE.getCloudxFloor() : 0.0d);
        dZ2 = z(d3, 1.0d);
        if (singleInterstitialAdHelper != null) {
            str3 = str9;
        } else {
            str3 = str9;
        }
        d4 = dZ4;
        if (zIsReadyToShowAd2) {
            dZ = cloudxEcpmOverride.doubleValue();
        }
        d5 = dZ;
        if (zIsReadyToShowAd) {
            dDoubleValue = dZ2;
        } else {
            dDoubleValue = dZ2;
        }
        if (singleInterstitialAdHelper != null) {
            admobEcpmOverride = null;
        } else {
            admobEcpmOverride = null;
        }
        if (admobEcpmOverride != null) {
            str = "debug_override";
        }
        if (zIsReadyToShowAd2) {
            str4 = str2;
        } else {
            str4 = str2;
        }
        if (zIsReadyToShowAd) {
        }
        if (isShowPhase) {
            LogUtils logUtils4 = LogUtils.INSTANCE;
            if (d == null) {
                obj = d;
                obj = "-";
            }
            if (singleInterstitialAdHelper != null) {
                str8 = "-";
            } else {
                str8 = "-";
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("[");
            sb4.append(bidSessionId);
            String str12 = str5;
            sb4.append("] AdMob    rawLoad=");
            sb4.append(obj);
            sb4.append(" ecpm=");
            sb4.append(d4);
            sb4.append(" src=");
            sb4.append(str);
            sb4.append(" id=");
            sb4.append(str8);
            logUtils4.debugInfo("广告服务-CXbid", sb4.toString());
            obj2 = d2;
            if (d2 == null) {
                obj2 = "-";
            }
            if (zIsReadyToShowAd2) {
                currentNetworkName = cloudXInterstitialAdHelper.getAd().getWinningNetworkName();
            } else {
                currentNetworkName = "-";
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append("[");
            sb5.append(bidSessionId);
            sb5.append("] CloudX   rawLoad=");
            sb5.append(obj2);
            sb5.append(" ecpm=");
            d6 = d5;
            sb5.append(d6);
            sb5.append(" src=");
            sb5.append(str4);
            sb5.append(" network=");
            sb5.append(currentNetworkName);
            logUtils4.debugInfo("广告服务-CXbid", sb5.toString());
            obj3 = d3;
            if (d3 == null) {
                obj3 = "-";
            }
            String fallback_ad_unit_id2 = OcrFloorPriceConfig.INSTANCE.getFALLBACK_AD_UNIT_ID();
            StringBuilder sb6 = new StringBuilder();
            sb6.append("[");
            sb6.append(bidSessionId);
            sb6.append("] Fallback rawLoad=");
            sb6.append(obj3);
            sb6.append(" ecpm=");
            d7 = dDoubleValue;
            sb6.append(d7);
            sb6.append(" src=");
            str6 = str12;
            sb6.append(str6);
            sb6.append(" id=");
            sb6.append(fallback_ad_unit_id2);
            logUtils4.debugInfo("广告服务-CXbid", sb6.toString());
        } else {
            str6 = str5;
            zIsReadyToShowAd = zIsReadyToShowAd;
            singleInterstitialAdHelper = singleInterstitialAdHelper;
            d6 = d5;
            d7 = dDoubleValue;
        }
        if (zIsReadyToShowAd2) {
            pair = new Pair(new Winner.CloudX(d6), str4);
        } else {
            pair = null;
        }
        if (singleInterstitialAdHelper != null) {
            pair2 = new Pair(new Winner.Admob(singleInterstitialAdHelper, d4), str7);
        } else {
            pair2 = null;
        }
        if (zIsReadyToShowAd) {
            str7 = str;
            pair3 = new Pair(new Winner.Fallback(d7), str6);
        } else {
            str7 = str;
            pair3 = null;
        }
        listListOfNotNull = CollectionsKt.listOfNotNull(new Pair[]{pair, pair2, pair3});
        it = listListOfNotNull.iterator();
        if (it.hasNext()) {
            next2 = null;
        } else {
            next2 = it.next();
            if (it.hasNext()) {
                value = ((Winner) ((Pair) next2).getFirst()).getValue();
                do {
                    next3 = it.next();
                    value2 = ((Winner) ((Pair) next3).getFirst()).getValue();
                    if (Double.compare(value, value2) < 0) {
                        next2 = next3;
                        value = value2;
                    }
                } while (it.hasNext());
            }
        }
        pair4 = (Pair) next2;
        if (pair4 != null) {
            winner = (Winner) pair4.getFirst();
        } else {
            winner = null;
        }
        if (isShowPhase) {
            LogUtils logUtils5 = LogUtils.INSTANCE;
            logUtils5.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] 候选(eCPM)=" + CollectionsKt.joinToString$default(listListOfNotNull, " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.b
                public final Object invoke(Object obj5) {
                    return OcrCXbidHelper.s((Pair) obj5);
                }
            }, 30, (Object) null));
            logUtils5.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] ===== 比价结束 胜出：" + winner + " =====");
        }
        if (isShowPhase) {
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (((Pair) obj4) != pair4) {
                    arrayList.add(obj4);
                }
            }
            Winner winner3 = (Winner) pair4.getFirst();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((Winner) ((Pair) it2.next()).getFirst());
            }
            String str13 = (String) pair4.getSecond();
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList3.add((String) ((Pair) it3.next()).getSecond());
            }
            lastBidResult = new BidResult(winner3, arrayList2, str13, arrayList3);
        }
        return winner;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks externalCallbacks) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(externalCallbacks, "externalCallbacks");
        Winner winnerR = r(this, false, 1, null);
        BidSession.Snapshot snapshot = BidSession.INSTANCE.get();
        String bidSessionId = snapshot != null ? snapshot.getBidSessionId() : null;
        if (bidSessionId == null) {
            bidSessionId = "";
        }
        if (winnerR == null) {
            SessionFloorStore.INSTANCE.reset();
            y();
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] pickWinner 为空，无法展示");
            externalCallbacks.getOnAdFailedToShow().invoke("CXbid no winner", "");
            return;
        }
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid", "[" + bidSessionId + "] 胜出：" + winnerR);
        u();
        AdCallbacks adCallbacksA = A(winnerR, externalCallbacks);
        if (winnerR instanceof Winner.Admob) {
            ((Winner.Admob) winnerR).getHelper().showAd(activity, adCallbacksA);
        } else if (winnerR instanceof Winner.Fallback) {
            l().showAd(activity, adCallbacksA);
        } else {
            if (!(winnerR instanceof Winner.CloudX)) {
                throw new NoWhenBranchMatchedException();
            }
            CloudXInterstitialAdHelper.INSTANCE.showAd(activity, adCallbacksA);
        }
    }

    public final void u() {
        BidResult bidResult = lastBidResult;
        if (bidResult == null) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent("ads_bid_decision", BidSession.INSTANCE.decoratedParams(TuplesKt.to("winner_platform", bidResult.getWinner().getPlatform()), TuplesKt.to("winner_bucket", bidResult.getWinner().getBucket()), TuplesKt.to("winner_value", Double.valueOf(bidResult.getWinner().getValue())), TuplesKt.to("winner_value_source", bidResult.getWinnerValueSource()), TuplesKt.to("loser_platforms", CollectionsKt.joinToString$default(bidResult.getLosers(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.f
            public final Object invoke(Object obj) {
                return OcrCXbidHelper.v((OcrCXbidHelper.Winner) obj);
            }
        }, 30, (Object) null)), TuplesKt.to("loser_buckets", CollectionsKt.joinToString$default(bidResult.getLosers(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.g
            public final Object invoke(Object obj) {
                return OcrCXbidHelper.w((OcrCXbidHelper.Winner) obj);
            }
        }, 30, (Object) null)), TuplesKt.to("loser_values", CollectionsKt.joinToString$default(bidResult.getLosers(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.h
            public final Object invoke(Object obj) {
                return OcrCXbidHelper.x((OcrCXbidHelper.Winner) obj);
            }
        }, 30, (Object) null)), TuplesKt.to("loser_value_sources", CollectionsKt.joinToString$default(bidResult.getLoserValueSources(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))));
    }

    public final void updateFloorFromPaidEvent(double actualValueUsd, @NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (actualValueUsd <= 0.0d) {
            return;
        }
        SessionFloorStore.INSTANCE.updateFloor(z(Double.valueOf(actualValueUsd), 0.0d), source);
    }

    public final void y() {
        Object next;
        String unitId;
        Iterator<T> it = activeAdmobHelpers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SingleInterstitialAdHelper) next).isReadyToShowAd());
        SingleInterstitialAdHelper singleInterstitialAdHelper = (SingleInterstitialAdHelper) next;
        Pair pair = TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.Ocr.getValue());
        Pair pair2 = TuplesKt.to("admob_ready", Boolean.valueOf(singleInterstitialAdHelper != null));
        if (singleInterstitialAdHelper == null || (unitId = singleInterstitialAdHelper.getAdUnitId()) == null) {
            unitId = "";
        }
        FirebaseLogger.INSTANCE.logEvent("ads_bid_no_winner", MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("admob_unit", unitId), TuplesKt.to("admob_active_count", Integer.valueOf(activeAdmobHelpers.size())), TuplesKt.to("cloudx_init", Boolean.valueOf(CloudXHandler.INSTANCE.isInit())), TuplesKt.to("cloudx_ready", Boolean.valueOf(CloudXInterstitialAdHelper.INSTANCE.isReadyToShowAd())), TuplesKt.to("fallback_ready", Boolean.valueOf(l().isReadyToShowAd()))}));
    }

    public final double z(Double singleImpressionUsd, double fallbackEcpm) {
        return singleImpressionUsd != null ? singleImpressionUsd.doubleValue() * 1000.0d : fallbackEcpm;
    }
}
