package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.ui.detail.WebViewEventV2;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2\n*L\n1#1,189:1\n148#2:190\n*E\n"})
public final class AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super WebViewEventV2>, SharedFlow<? extends WebViewEventV2>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector<? super WebViewEventV2>) obj, (SharedFlow<? extends WebViewEventV2>) obj2, (Continuation<? super Unit>) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            SharedFlow sharedFlow = (SharedFlow) this.L$1;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, sharedFlow, this) == coroutine_suspended) {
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

    public final Object invoke(FlowCollector<? super WebViewEventV2> flowCollector, SharedFlow<? extends WebViewEventV2> sharedFlow, Continuation<? super Unit> continuation) {
        AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1 appResolveDetailViewModelV2$special$$inlined$flatMapLatest$1 = new AppResolveDetailViewModelV2$special$$inlined$flatMapLatest$1(continuation);
        appResolveDetailViewModelV2$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        appResolveDetailViewModelV2$special$$inlined$flatMapLatest$1.L$1 = sharedFlow;
        return appResolveDetailViewModelV2$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }
}
