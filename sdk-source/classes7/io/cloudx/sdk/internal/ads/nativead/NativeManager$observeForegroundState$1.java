package io.cloudx.sdk.internal.ads.nativead;

import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: NativeManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$observeForegroundState$1", f = "NativeManager.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
public final class NativeManager$observeForegroundState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NativeAdapterDelegate $delegate;
    int label;
    final /* synthetic */ NativeManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeManager$observeForegroundState$1(NativeManager nativeManager, NativeAdapterDelegate nativeAdapterDelegate, Continuation<? super NativeManager$observeForegroundState$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeManager;
        this.$delegate = nativeAdapterDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeManager$observeForegroundState$1(this.this$0, this.$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.this$0.appLifecycleEvents;
            final NativeManager nativeManager = this.this$0;
            final NativeAdapterDelegate nativeAdapterDelegate = this.$delegate;
            FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.nativead.NativeManager$observeForegroundState$1.1

                /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.NativeManager$observeForegroundState$1$1$WhenMappings */
                /* JADX INFO: compiled from: NativeManager.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        try {
                            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Lifecycle.Event event, Continuation<? super Unit> continuation) {
                    if (nativeManager.currentDelegate != nativeAdapterDelegate) {
                        return Unit.INSTANCE;
                    }
                    int i2 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                    if (i2 == 1) {
                        nativeManager.e();
                    } else if (i2 == 2 && nativeManager.expirationJob == null && nativeManager.expirationDeadlineElapsed > 0) {
                        nativeManager.j(nativeAdapterDelegate);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((NativeManager$observeForegroundState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
