package io.cloudx.sdk.internal.ads;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import io.cloudx.sdk.internal.util.CXResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: AdLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "T", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.AdLoader$loadWinner$2", f = "AdLoader.kt", i = {0, 0, 0, 0, 0, 0}, l = {114}, m = "invokeSuspend", n = {"$this$coroutineScope", "rankedBids", "lastError", "rankedBid", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "mark$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$4", "I$1", "J$0"})
@SourceDebugExtension({"SMAP\nAdLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdLoader.kt\nio/cloudx/sdk/internal/ads/AdLoader$loadWinner$2\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,315:1\n95#2:316\n135#2,3:317\n35#3,4:320\n46#3,4:324\n*S KotlinDebug\n*F\n+ 1 AdLoader.kt\nio/cloudx/sdk/internal/ads/AdLoader$loadWinner$2\n*L\n114#1:316\n114#1:317,3\n122#1:320,4\n128#1:324,4\n*E\n"})
public final class AdLoader$loadWinner$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends T>>, Object> {
    final /* synthetic */ AuctionResponse<T> $auctionResponse;
    int I$0;
    int I$1;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AdLoader<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLoader$loadWinner$2(AuctionResponse<T> auctionResponse, AdLoader<T> adLoader, Continuation<? super AdLoader$loadWinner$2> continuation) {
        super(2, continuation);
        this.$auctionResponse = auctionResponse;
        this.this$0 = adLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdLoader$loadWinner$2 adLoader$loadWinner$2 = new AdLoader$loadWinner$2(this.$auctionResponse, this.this$0, continuation);
        adLoader$loadWinner$2.L$0 = obj;
        return adLoader$loadWinner$2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0147  */
    /* JADX WARN: Code duplicated, block: B:28:0x014b  */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, io.cloudx.sdk.CloudXError] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bd -> B:22:0x00c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.ads.AdLoader$loadWinner$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends T>> continuation) {
        return ((AdLoader$loadWinner$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
