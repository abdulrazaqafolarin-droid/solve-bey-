package io.cloudx.sdk.internal.ads.fullscreen;

import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXFullscreenAdListener;
import io.cloudx.sdk.internal.CXAdKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: FullscreenAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$eventJob$1", f = "FullscreenAdManager.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
public final class FullscreenAdManager$show$4$eventJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FullscreenAdAdapterDelegate<DelegateEvent> $ad;
    final /* synthetic */ CompletableDeferred<Unit> $done;
    int label;
    final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenAdManager$show$4$eventJob$1(FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, CompletableDeferred<Unit> completableDeferred, Continuation<? super FullscreenAdManager$show$4$eventJob$1> continuation) {
        super(2, continuation);
        this.$ad = fullscreenAdAdapterDelegate;
        this.this$0 = fullscreenAdManager;
        this.$done = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullscreenAdManager$show$4$eventJob$1(this.$ad, this.this$0, this.$done, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow event = this.$ad.getEvent();
            final FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.$ad;
            final FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager = this.this$0;
            final CompletableDeferred<Unit> completableDeferred = this.$done;
            FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$eventJob$1.1

                /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4$eventJob$1$1$WhenMappings */
                /* JADX INFO: compiled from: FullscreenAdManager.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[FullscreenAdEvent.values().length];
                        try {
                            iArr[FullscreenAdEvent.Show.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[FullscreenAdEvent.Click.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[FullscreenAdEvent.Hide.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[FullscreenAdEvent.Impression.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                public final Object emit(DelegateEvent delegateevent, Continuation<? super Unit> continuation) {
                    CloudXAd dto = CXAdKt.toDto(fullscreenAdAdapterDelegate);
                    FullscreenAdEvent fullscreenAdEvent = (FullscreenAdEvent) fullscreenAdManager.tryHandleCurrentEvent.invoke(delegateevent, dto);
                    int i2 = fullscreenAdEvent == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fullscreenAdEvent.ordinal()];
                    if (i2 != -1) {
                        if (i2 == 1) {
                            FullscreenAdManager.e(fullscreenAdManager, null, 1, null);
                            CloudXFullscreenAdListener listener = fullscreenAdManager.getListener();
                            if (listener != null) {
                                listener.onAdDisplayed(dto);
                            }
                        } else if (i2 == 2) {
                            CloudXFullscreenAdListener listener2 = fullscreenAdManager.getListener();
                            if (listener2 != null) {
                                listener2.onAdClicked(dto);
                            }
                        } else if (i2 == 3) {
                            fullscreenAdManager.a();
                            CloudXFullscreenAdListener listener3 = fullscreenAdManager.getListener();
                            if (listener3 != null) {
                                listener3.onAdHidden(dto);
                            }
                            Boxing.boxBoolean(completableDeferred.complete(Unit.INSTANCE));
                        } else {
                            if (i2 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            CloudXAdRevenueListener revenueListener = fullscreenAdManager.getRevenueListener();
                            if (revenueListener != null) {
                                revenueListener.onAdRevenuePaid(dto);
                            }
                        }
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
        return ((FullscreenAdManager$show$4$eventJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
