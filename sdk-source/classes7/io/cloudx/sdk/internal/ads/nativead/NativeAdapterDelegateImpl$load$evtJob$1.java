package io.cloudx.sdk.internal.ads.nativead;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: NativeAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeAdapterDelegateImpl$load$evtJob$1", f = "NativeAdapterDelegate.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
public final class NativeAdapterDelegateImpl$load$evtJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NativeAdapterDelegateEvent>, Object> {
    int label;
    final /* synthetic */ NativeAdapterDelegateImpl this$0;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.NativeAdapterDelegateImpl$load$evtJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeAdapterDelegateImpl$load$evtJob$1$1", f = "NativeAdapterDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<NativeAdapterDelegateEvent, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NativeAdapterDelegateEvent nativeAdapterDelegateEvent, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(nativeAdapterDelegateEvent, continuation)).invokeSuspend(Unit.INSTANCE);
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
            NativeAdapterDelegateEvent nativeAdapterDelegateEvent = (NativeAdapterDelegateEvent) this.L$0;
            return Boxing.boxBoolean((nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.NativeAdLoaded) || (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Error));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdapterDelegateImpl$load$evtJob$1(NativeAdapterDelegateImpl nativeAdapterDelegateImpl, Continuation<? super NativeAdapterDelegateImpl$load$evtJob$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeAdapterDelegateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeAdapterDelegateImpl$load$evtJob$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<NativeAdapterDelegateEvent> event = this.this$0.getEvent();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            obj = FlowKt.first(event, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NativeAdapterDelegateEvent> continuation) {
        return ((NativeAdapterDelegateImpl$load$evtJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
