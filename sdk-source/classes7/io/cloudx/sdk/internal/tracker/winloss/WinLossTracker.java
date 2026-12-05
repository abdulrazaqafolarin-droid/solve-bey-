package io.cloudx.sdk.internal.tracker.winloss;

import android.content.Context;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCodeKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.store.CXPendingEventStore;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: WinLossTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u000f\u001a\u00020\u0010J2\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "winLossFieldResolver", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossFieldResolver;", "pendingEventStore", "Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "", "winLossTrackerApi", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTrackerApi;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lio/cloudx/sdk/internal/tracker/winloss/WinLossFieldResolver;Lio/cloudx/sdk/internal/store/CXPendingEventStore;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTrackerApi;)V", "logger", "Lio/cloudx/sdk/CloudXLogger;", "sendPendingEvents", "", "sendEvent", "auctionId", "bid", "Lio/cloudx/sdk/internal/bid/Bid;", "event", "Lio/cloudx/sdk/internal/tracker/winloss/BidLifecycleEvent;", "lossReason", "Lio/cloudx/sdk/internal/tracker/winloss/LossReason;", MRAIDPresenter.ERROR, "Lio/cloudx/sdk/CloudXError;", "trackWinLoss", "payloadJson", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWinLossTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinLossTracker.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTracker\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,106:1\n46#2,4:107\n*S KotlinDebug\n*F\n+ 1 WinLossTracker.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTracker\n*L\n74#1:107,4\n*E\n"})
public final class WinLossTracker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final CloudXLogger logger;

    @NotNull
    private final CXPendingEventStore<String> pendingEventStore;

    @NotNull
    private final CoroutineScope scope;

    @NotNull
    private final WinLossFieldResolver winLossFieldResolver;

    @NotNull
    private final WinLossTrackerApi winLossTrackerApi;

    /* JADX INFO: compiled from: WinLossTracker.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker$Companion;", "", "<init>", "()V", "create", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "context", "Landroid/content/Context;", "appKey", "", "endpointUrl", "payloadMap", "", "trackingFieldResolver", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "pendingEventStore", "Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WinLossTracker create(@NotNull Context context, @NotNull String appKey, @NotNull String endpointUrl, @NotNull Map<String, String> payloadMap, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull CXPendingEventStore<String> pendingEventStore) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
            Intrinsics.checkNotNullParameter(payloadMap, "payloadMap");
            Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
            Intrinsics.checkNotNullParameter(pendingEventStore, "pendingEventStore");
            return new WinLossTracker(ThreadUtils.INSTANCE.createIOScope("WinLossTracker"), new WinLossFieldResolver(payloadMap, trackingFieldResolver), pendingEventStore, new WinLossTrackerApi(context, appKey, endpointUrl, null, 8, null));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.winloss.WinLossTracker$sendEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: WinLossTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.winloss.WinLossTracker$sendEvent$1", f = "WinLossTracker.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $auctionId;
        final /* synthetic */ Bid $bid;
        final /* synthetic */ CloudXError $error;
        final /* synthetic */ BidLifecycleEvent $event;
        final /* synthetic */ LossReason $lossReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Bid bid, LossReason lossReason, BidLifecycleEvent bidLifecycleEvent, CloudXError cloudXError, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$auctionId = str;
            this.$bid = bid;
            this.$lossReason = lossReason;
            this.$event = bidLifecycleEvent;
            this.$error = cloudXError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WinLossTracker.this.new AnonymousClass1(this.$auctionId, this.$bid, this.$lossReason, this.$event, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = new JSONObject(WinLossTracker.this.winLossFieldResolver.buildWinLossPayload(this.$auctionId, this.$bid, this.$lossReason, this.$event, this.$error)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                WinLossTracker winLossTracker = WinLossTracker.this;
                this.label = 1;
                if (winLossTracker.trackWinLoss(string, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.winloss.WinLossTracker$sendPendingEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: WinLossTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.winloss.WinLossTracker$sendPendingEvents$1", f = "WinLossTracker.kt", i = {}, l = {25, 29}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWinLossTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinLossTracker.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTracker$sendPendingEvents$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1869#2,2:107\n*S KotlinDebug\n*F\n+ 1 WinLossTracker.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTracker$sendPendingEvents$1\n*L\n28#1:107,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WinLossTracker.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0077  */
        /* JADX WARN: Code duplicated, block: B:26:0x0089 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:18:0x0071->B:28:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WinLossTracker winLossTracker;
            Iterator it;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.L$1;
                    winLossTracker = (WinLossTracker) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    str = (String) it.next();
                    this.L$0 = winLossTracker;
                    this.L$1 = it;
                    this.label = 2;
                    if (winLossTracker.trackWinLoss(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CXPendingEventStore cXPendingEventStore = WinLossTracker.this.pendingEventStore;
            this.label = 1;
            obj = cXPendingEventStore.readAllAndClear(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            CloudXLogger.DefaultImpls.d$default(WinLossTracker.this.logger, "Processing " + list.size() + " pending win/loss events", null, 2, null);
            winLossTracker = WinLossTracker.this;
            it = list.iterator();
            while (it.hasNext()) {
                str = (String) it.next();
                this.L$0 = winLossTracker;
                this.L$1 = it;
                this.label = 2;
                if (winLossTracker.trackWinLoss(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.winloss.WinLossTracker$trackWinLoss$1, reason: invalid class name */
    /* JADX INFO: compiled from: WinLossTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.winloss.WinLossTracker", f = "WinLossTracker.kt", i = {0, 1}, l = {73, 78}, m = "trackWinLoss", n = {"payloadJson", "this_$iv"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return WinLossTracker.this.trackWinLoss(null, this);
        }
    }

    public WinLossTracker(@NotNull CoroutineScope scope, @NotNull WinLossFieldResolver winLossFieldResolver, @NotNull CXPendingEventStore<String> pendingEventStore, @NotNull WinLossTrackerApi winLossTrackerApi) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(winLossFieldResolver, "winLossFieldResolver");
        Intrinsics.checkNotNullParameter(pendingEventStore, "pendingEventStore");
        Intrinsics.checkNotNullParameter(winLossTrackerApi, "winLossTrackerApi");
        this.scope = scope;
        this.winLossFieldResolver = winLossFieldResolver;
        this.pendingEventStore = pendingEventStore;
        this.winLossTrackerApi = winLossTrackerApi;
        this.logger = CXLogger.INSTANCE.forComponent("WinLossTracker");
    }

    public static /* synthetic */ void sendEvent$default(WinLossTracker winLossTracker, String str, Bid bid, BidLifecycleEvent bidLifecycleEvent, LossReason lossReason, CloudXError cloudXError, int i, Object obj) {
        if ((i & 16) != 0) {
            cloudXError = null;
        }
        winLossTracker.sendEvent(str, bid, bidLifecycleEvent, lossReason, cloudXError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object trackWinLoss(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSend = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSend);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objSend);
        WinLossTrackerApi winLossTrackerApi = this.winLossTrackerApi;
        anonymousClass1.L$0 = str;
        anonymousClass1.label = 1;
        objSend = winLossTrackerApi.send(str, anonymousClass1);
        if (objSend == coroutine_suspended) {
            return coroutine_suspended;
        }
        CXResult cXResult = (CXResult) objSend;
        if (cXResult instanceof CXResult.Failure) {
            CloudXError error = ((CXResult.Failure) cXResult).getError();
            if (CloudXErrorCodeKt.isNonRetryableClientError(error.getCode())) {
                CloudXLogger.DefaultImpls.w$default(this.logger, "Discarding win/loss event due to client error: " + error.getMessage(), null, 2, null);
            } else {
                CXPendingEventStore<String> cXPendingEventStore = this.pendingEventStore;
                anonymousClass1.L$0 = cXResult;
                anonymousClass1.label = 2;
                if (cXPendingEventStore.append(str, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void sendEvent(@NotNull String auctionId, @NotNull Bid bid, @NotNull BidLifecycleEvent event, @NotNull LossReason lossReason, @Nullable CloudXError error) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(lossReason, "lossReason");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(auctionId, bid, lossReason, event, error, null), 3, (Object) null);
    }

    public final void sendPendingEvents() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
