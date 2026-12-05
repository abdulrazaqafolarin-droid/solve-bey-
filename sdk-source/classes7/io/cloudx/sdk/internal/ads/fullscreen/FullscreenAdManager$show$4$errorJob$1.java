package io.cloudx.sdk.internal.ads.fullscreen;

import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXFullscreenAdListener;
import io.cloudx.sdk.internal.CXAdKt;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: FullscreenAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$errorJob$1", f = "FullscreenAdManager.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
public final class FullscreenAdManager$show$4$errorJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FullscreenAdAdapterDelegate<DelegateEvent> $ad;
    final /* synthetic */ CompletableDeferred<Unit> $done;
    int label;
    final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$errorJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/cloudx/sdk/CloudXError;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$errorJob$1$1", f = "FullscreenAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CloudXError, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CloudXError cloudXError, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(cloudXError, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((CloudXError) this.L$0) != null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenAdManager$show$4$errorJob$1(FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, CompletableDeferred<Unit> completableDeferred, Continuation<? super FullscreenAdManager$show$4$errorJob$1> continuation) {
        super(2, continuation);
        this.$ad = fullscreenAdAdapterDelegate;
        this.this$0 = fullscreenAdManager;
        this.$done = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullscreenAdManager$show$4$errorJob$1(this.$ad, this.this$0, this.$done, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<CloudXError> lastErrorEvent = this.$ad.getLastErrorEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            obj = FlowKt.first(lastErrorEvent, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CloudXError cloudXError = (CloudXError) obj;
        if (cloudXError != null) {
            FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager = this.this$0;
            CXAdapterDelegate cXAdapterDelegate = this.$ad;
            CompletableDeferred<Unit> completableDeferred = this.$done;
            fullscreenAdManager.a();
            fullscreenAdManager.d(cloudXError);
            CloudXFullscreenAdListener listener = fullscreenAdManager.getListener();
            if (listener != null) {
                listener.onAdDisplayFailed(CXAdKt.toDto(cXAdapterDelegate), cloudXError);
            }
            completableDeferred.complete(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullscreenAdManager$show$4$errorJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
