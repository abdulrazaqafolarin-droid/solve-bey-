package io.cloudx.sdk.internal.tracker;

import io.cloudx.sdk.CloudXErrorCodeKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.store.CXPendingEventStore;
import io.cloudx.sdk.internal.tracker.bulk.EventAM;
import io.cloudx.sdk.internal.tracker.bulk.EventTrackerBulkApi;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003J\u001e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003J\u001e\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&J\u001c\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030(2\u0006\u0010)\u001a\u00020\u0003H\u0002J,\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010,J\u001c\u0010-\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100/H\u0082@¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lio/cloudx/sdk/internal/tracker/EventTracker;", "", "accountId", "", "trackingFieldResolver", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "payloadBuilder", "Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "eventTrackerApi", "Lio/cloudx/sdk/internal/tracker/EventTrackerApi;", "eventTrackerBulkApi", "Lio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "pendingEventStore", "Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/tracker/PayloadBuilder;Lio/cloudx/sdk/internal/tracker/EventTrackerApi;Lio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi;Lkotlinx/coroutines/CoroutineScope;Lio/cloudx/sdk/internal/store/CXPendingEventStore;)V", "logger", "Lio/cloudx/sdk/CloudXLogger;", "retryPendingEvents", "", "trackSdkInit", "trackBidRequest", "auctionId", "trackImpression", "bidId", "trackClick", "clickCount", "", "trackError", "errorMessage", "errorDetails", "trackEventAsync", "encryptedPayload", "campaignId", "eventType", "Lio/cloudx/sdk/internal/tracker/EventType;", "encryptPayload", "Lkotlin/Pair;", "payload", "persistAndSendEvent", "Lio/cloudx/sdk/internal/util/CXResult;", "(Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/EventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBulkEvents", "events", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTracker.kt\nio/cloudx/sdk/internal/tracker/EventTracker\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n46#2,4:175\n46#2,2:179\n49#2:183\n1869#3,2:181\n*S KotlinDebug\n*F\n+ 1 EventTracker.kt\nio/cloudx/sdk/internal/tracker/EventTracker\n*L\n155#1:175,4\n167#1:179,2\n167#1:183\n169#1:181,2\n*E\n"})
public final class EventTracker {

    @NotNull
    private final String accountId;

    @NotNull
    private final EventTrackerApi eventTrackerApi;

    @NotNull
    private final EventTrackerBulkApi eventTrackerBulkApi;

    @NotNull
    private final CloudXLogger logger;

    @NotNull
    private final PayloadBuilder payloadBuilder;

    @NotNull
    private final CXPendingEventStore<EventAM> pendingEventStore;

    @NotNull
    private final CoroutineScope scope;

    @NotNull
    private final TrackingFieldResolver trackingFieldResolver;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.EventTracker$persistAndSendEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.EventTracker", f = "EventTracker.kt", i = {0, 0, 1}, l = {150, 160}, m = "persistAndSendEvent", n = {"eventType", "eventAM", "this_$iv"}, s = {"L$0", "L$1", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return EventTracker.this.persistAndSendEvent(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.EventTracker$retryPendingEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.EventTracker$retryPendingEvents$1", f = "EventTracker.kt", i = {}, l = {35, 38}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EventTracker.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CXPendingEventStore cXPendingEventStore = EventTracker.this.pendingEventStore;
            this.label = 1;
            obj = cXPendingEventStore.readAllAndClear(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            CloudXLogger.DefaultImpls.d$default(EventTracker.this.logger, "Sending " + list.size() + " queued events from previous session", null, 2, null);
            EventTracker eventTracker = EventTracker.this;
            this.label = 2;
            if (eventTracker.sendBulkEvents(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.EventTracker$sendBulkEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.EventTracker", f = "EventTracker.kt", i = {0, 1}, l = {166, 169}, m = "sendBulkEvents", n = {"events", "this_$iv"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return EventTracker.this.sendBulkEvents(null, this);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.EventTracker$trackEventAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.EventTracker$trackEventAsync$1", f = "EventTracker.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $campaignId;
        final /* synthetic */ String $encryptedPayload;
        final /* synthetic */ EventType $eventType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, EventType eventType, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$encryptedPayload = str;
            this.$campaignId = str2;
            this.$eventType = eventType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EventTracker.this.new AnonymousClass1(this.$encryptedPayload, this.$campaignId, this.$eventType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EventTracker eventTracker = EventTracker.this;
                String str = this.$encryptedPayload;
                String str2 = this.$campaignId;
                EventType eventType = this.$eventType;
                this.label = 1;
                if (eventTracker.persistAndSendEvent(str, str2, eventType, this) == coroutine_suspended) {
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

    public EventTracker(@NotNull String accountId, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull PayloadBuilder payloadBuilder, @NotNull EventTrackerApi eventTrackerApi, @NotNull EventTrackerBulkApi eventTrackerBulkApi, @NotNull CoroutineScope scope, @NotNull CXPendingEventStore<EventAM> pendingEventStore) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
        Intrinsics.checkNotNullParameter(payloadBuilder, "payloadBuilder");
        Intrinsics.checkNotNullParameter(eventTrackerApi, "eventTrackerApi");
        Intrinsics.checkNotNullParameter(eventTrackerBulkApi, "eventTrackerBulkApi");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(pendingEventStore, "pendingEventStore");
        this.accountId = accountId;
        this.trackingFieldResolver = trackingFieldResolver;
        this.payloadBuilder = payloadBuilder;
        this.eventTrackerApi = eventTrackerApi;
        this.eventTrackerBulkApi = eventTrackerBulkApi;
        this.scope = scope;
        this.pendingEventStore = pendingEventStore;
        this.logger = CXLogger.INSTANCE.forComponent("EventTracker");
    }

    private final Pair<String, String> encryptPayload(String payload) {
        XorEncryption xorEncryption = XorEncryption.INSTANCE;
        byte[] bArrGenerateXorSecret = xorEncryption.generateXorSecret(this.accountId);
        return TuplesKt.to(xorEncryption.encrypt(payload, bArrGenerateXorSecret), xorEncryption.generateCampaignIdBase64(this.accountId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object persistAndSendEvent(String str, String str2, EventType eventType, Continuation<? super CXResult<Unit>> continuation) {
        AnonymousClass1 anonymousClass1;
        EventAM eventAM;
        CXResult cXResult;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                eventAM = (EventAM) anonymousClass1.L$1;
                eventType = (EventType) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cXResult = (CXResult) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return cXResult;
        }
        ResultKt.throwOnFailure(obj);
        EventAM eventAM2 = new EventAM(str, str2, eventType.getCode(), eventType.getPathSegment());
        EventTrackerApi eventTrackerApi = this.eventTrackerApi;
        String pathSegment = eventType.getPathSegment();
        String code = eventType.getCode();
        anonymousClass1.L$0 = eventType;
        anonymousClass1.L$1 = eventAM2;
        anonymousClass1.label = 1;
        Object objSend = eventTrackerApi.send(pathSegment, str, str2, code, anonymousClass1);
        if (objSend == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = objSend;
        eventAM = eventAM2;
        CXResult cXResult2 = (CXResult) obj;
        if (!(cXResult2 instanceof CXResult.Failure)) {
            return cXResult2;
        }
        if (CloudXErrorCodeKt.isNonRetryableClientError(((CXResult.Failure) cXResult2).getError().getCode())) {
            CloudXLogger.DefaultImpls.w$default(this.logger, eventType + " delivery failed with client error, discarding", null, 2, null);
            return cXResult2;
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, eventType + " delivery failed, will retry next session", null, 2, null);
        CXPendingEventStore<EventAM> cXPendingEventStore = this.pendingEventStore;
        anonymousClass1.L$0 = cXResult2;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (cXPendingEventStore.append(eventAM, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        cXResult = cXResult2;
        return cXResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x0072->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendBulkEvents(List<EventAM> list, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Iterator it;
        CXResult cXResult;
        EventAM eventAM;
        CXPendingEventStore<EventAM> cXPendingEventStore;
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
                list = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) anonymousClass1.L$1;
                cXResult = (CXResult) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend);
            }
            while (it.hasNext()) {
                eventAM = (EventAM) it.next();
                cXPendingEventStore = this.pendingEventStore;
                anonymousClass1.L$0 = cXResult;
                anonymousClass1.L$1 = it;
                anonymousClass1.label = 2;
                if (cXPendingEventStore.append(eventAM, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objSend);
        EventTrackerBulkApi eventTrackerBulkApi = this.eventTrackerBulkApi;
        anonymousClass1.L$0 = list;
        anonymousClass1.label = 1;
        objSend = eventTrackerBulkApi.send(list, anonymousClass1);
        if (objSend == coroutine_suspended) {
            return coroutine_suspended;
        }
        CXResult cXResult2 = (CXResult) objSend;
        if ((cXResult2 instanceof CXResult.Failure) && !CloudXErrorCodeKt.isNonRetryableClientError(((CXResult.Failure) cXResult2).getError().getCode())) {
            it = list.iterator();
            cXResult = cXResult2;
            while (it.hasNext()) {
                eventAM = (EventAM) it.next();
                cXPendingEventStore = this.pendingEventStore;
                anonymousClass1.L$0 = cXResult;
                anonymousClass1.L$1 = it;
                anonymousClass1.label = 2;
                if (cXPendingEventStore.append(eventAM, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void retryPendingEvents() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void trackBidRequest(@NotNull String auctionId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Pair<String, String> pairEncryptPayload = encryptPayload(TrackingFieldResolver.buildPayload$default(this.trackingFieldResolver, auctionId, null, 2, null));
        trackEventAsync(pairEncryptPayload.component1(), pairEncryptPayload.component2(), EventType.BID_REQUEST);
    }

    public final void trackClick(@NotNull String auctionId, @NotNull String bidId, int clickCount) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(bidId, "bidId");
        Pair<String, String> pairEncryptPayload = encryptPayload(StringsKt.replace$default(this.trackingFieldResolver.buildPayload(auctionId, bidId), auctionId, auctionId + '-' + clickCount, false, 4, (Object) null));
        trackEventAsync(pairEncryptPayload.component1(), pairEncryptPayload.component2(), EventType.CLICK);
    }

    public final void trackError(@NotNull String errorMessage, @NotNull String errorDetails) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorDetails, "errorDetails");
        Pair<String, String> pairEncryptPayload = encryptPayload(this.payloadBuilder.buildErrorPayload(UtilsKt.randomUUID(), errorMessage, errorDetails));
        trackEventAsync(pairEncryptPayload.component1(), pairEncryptPayload.component2(), EventType.SDK_ERROR);
    }

    public final void trackEventAsync(@NotNull String encryptedPayload, @NotNull String campaignId, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(encryptedPayload, "encryptedPayload");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(encryptedPayload, campaignId, eventType, null), 3, (Object) null);
    }

    public final void trackImpression(@NotNull String auctionId, @NotNull String bidId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(bidId, "bidId");
        Pair<String, String> pairEncryptPayload = encryptPayload(this.trackingFieldResolver.buildPayload(auctionId, bidId));
        trackEventAsync(pairEncryptPayload.component1(), pairEncryptPayload.component2(), EventType.IMPRESSION);
    }

    public final void trackSdkInit() {
        Pair<String, String> pairEncryptPayload = encryptPayload(this.payloadBuilder.buildSdkInitPayload(UtilsKt.randomUUID()));
        trackEventAsync(pairEncryptPayload.component1(), pairEncryptPayload.component2(), EventType.SDK_INIT);
    }

    public /* synthetic */ EventTracker(String str, TrackingFieldResolver trackingFieldResolver, PayloadBuilder payloadBuilder, EventTrackerApi eventTrackerApi, EventTrackerBulkApi eventTrackerBulkApi, CoroutineScope coroutineScope, CXPendingEventStore cXPendingEventStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, trackingFieldResolver, payloadBuilder, eventTrackerApi, eventTrackerBulkApi, (i & 32) != 0 ? ThreadUtils.INSTANCE.createIOScope("EventTracker") : coroutineScope, cXPendingEventStore);
    }
}
