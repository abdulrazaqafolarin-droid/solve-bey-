package io.cloudx.sdk.internal.ads.nativead;

import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAdListener;
import io.cloudx.sdk.internal.CXAdKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: NativeManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$observeEvents$1", f = "NativeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class NativeManager$observeEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NativeAdapterDelegate $delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NativeManager this$0;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.NativeManager$observeEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NativeManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$observeEvents$1$1", f = "NativeManager.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NativeAdapterDelegate $delegate;
        int label;
        final /* synthetic */ NativeManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NativeAdapterDelegate nativeAdapterDelegate, NativeManager nativeManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delegate = nativeAdapterDelegate;
            this.this$0 = nativeManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delegate, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<NativeAdapterDelegateEvent> event = this.$delegate.getEvent();
                final NativeManager nativeManager = this.this$0;
                final NativeAdapterDelegate nativeAdapterDelegate = this.$delegate;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.nativead.NativeManager.observeEvents.1.1.1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(NativeAdapterDelegateEvent nativeAdapterDelegateEvent, Continuation<? super Unit> continuation) {
                        if (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Impression) {
                            CloudXLogger.DefaultImpls.i$default(nativeManager.logger, "Native ad impression", null, 2, null);
                            CloudXAdRevenueListener revenueListener = nativeManager.getRevenueListener();
                            if (revenueListener != null) {
                                revenueListener.onAdRevenuePaid(CXAdKt.toDto(nativeAdapterDelegate));
                            }
                        } else if (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Click) {
                            CloudXLogger.DefaultImpls.i$default(nativeManager.logger, "Native ad clicked", null, 2, null);
                            CloudXNativeAdListener nativeAdListener = nativeManager.getNativeAdListener();
                            if (nativeAdListener != null) {
                                nativeAdListener.onNativeAdClicked(CXAdKt.toDto(nativeAdapterDelegate));
                            }
                        } else if (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Closed) {
                            CloudXLogger.DefaultImpls.i$default(nativeManager.logger, "Native ad closed via AdChoices opt-out", null, 2, null);
                            CloudXNativeAdListener nativeAdListener2 = nativeManager.getNativeAdListener();
                            if (nativeAdListener2 != null) {
                                nativeAdListener2.onNativeAdClosed(CXAdKt.toDto(nativeAdapterDelegate));
                            }
                        } else if (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Expired) {
                            CloudXLogger.DefaultImpls.i$default(nativeManager.logger, "Native ad expired", null, 2, null);
                            CloudXNativeAdListener nativeAdListener3 = nativeManager.getNativeAdListener();
                            if (nativeAdListener3 != null) {
                                nativeAdListener3.onNativeAdExpired(CXAdKt.toDto(nativeAdapterDelegate));
                            }
                        } else if (nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.Error) {
                            CloudXLogger.DefaultImpls.w$default(nativeManager.logger, "Native ad error: " + ((NativeAdapterDelegateEvent.Error) nativeAdapterDelegateEvent).getError().getFormattedMessage(), null, 2, null);
                        } else if (!(nativeAdapterDelegateEvent instanceof NativeAdapterDelegateEvent.NativeAdLoaded)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (event.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.NativeManager$observeEvents$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: NativeManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$observeEvents$1$2", f = "NativeManager.kt", i = {}, l = {Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NativeAdapterDelegate $delegate;
        int label;
        final /* synthetic */ NativeManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NativeAdapterDelegate nativeAdapterDelegate, NativeManager nativeManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$delegate = nativeAdapterDelegate;
            this.this$0 = nativeManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$delegate, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CloudXError> lastErrorEvent = this.$delegate.getLastErrorEvent();
                NativeManager$observeEvents$1$2$error$1 nativeManager$observeEvents$1$2$error$1 = new NativeManager$observeEvents$1$2$error$1(null);
                this.label = 1;
                obj = FlowKt.first(lastErrorEvent, nativeManager$observeEvents$1$2$error$1, this);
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
            if (cloudXError != null && this.this$0.currentDelegate == this.$delegate) {
                CloudXLogger.DefaultImpls.e$default(this.this$0.logger, "Post-load adapter error: " + cloudXError.getFormattedMessage() + " — destroying native ad", null, 2, null);
                CloudXNativeAdListener nativeAdListener = this.this$0.getNativeAdListener();
                if (nativeAdListener != null) {
                    nativeAdListener.onNativeAdLoadFailed(this.this$0.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, cloudXError);
                }
                this.this$0.adLoader.clearAuctionDedup();
                this.this$0.b();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeManager$observeEvents$1(NativeAdapterDelegate nativeAdapterDelegate, NativeManager nativeManager, Continuation<? super NativeManager$observeEvents$1> continuation) {
        super(2, continuation);
        this.$delegate = nativeAdapterDelegate;
        this.this$0 = nativeManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NativeManager$observeEvents$1 nativeManager$observeEvents$1 = new NativeManager$observeEvents$1(this.$delegate, this.this$0, continuation);
        nativeManager$observeEvents$1.L$0 = obj;
        return nativeManager$observeEvents$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.$delegate, this.this$0, null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.$delegate, this.this$0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NativeManager$observeEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
