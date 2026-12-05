package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: compiled from: Logic.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\u001aD\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001aD\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\t\u0010\b\u001aD\u0010\n\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "b", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "c", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logic.kt\nkotlinx/coroutines/flow/FlowKt__LogicKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n124#2,17:109\n124#2,17:126\n*S KotlinDebug\n*F\n+ 1 Logic.kt\nkotlinx/coroutines/flow/FlowKt__LogicKt\n*L\n36#1:109,17\n73#1:126,17\n*E\n"})
final /* synthetic */ class FlowKt__LogicKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object a(@NotNull Flow<? extends T> flow, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Boolean> continuation) {
        FlowKt__LogicKt$all$1 flowKt__LogicKt$all$1;
        Ref.BooleanRef booleanRef;
        AbortFlowException e;
        FlowKt__LogicKt$all$$inlined$collectWhile$1 flowKt__LogicKt$all$$inlined$collectWhile$1;
        if (continuation instanceof FlowKt__LogicKt$all$1) {
            flowKt__LogicKt$all$1 = (FlowKt__LogicKt$all$1) continuation;
            int i = flowKt__LogicKt$all$1.label;
            if ((i & Queues.CAPACITY_UNSURE) != 0) {
                flowKt__LogicKt$all$1.label = i - Queues.CAPACITY_UNSURE;
            } else {
                flowKt__LogicKt$all$1 = new FlowKt__LogicKt$all$1(continuation);
            }
        } else {
            flowKt__LogicKt$all$1 = new FlowKt__LogicKt$all$1(continuation);
        }
        Object obj = flowKt__LogicKt$all$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__LogicKt$all$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            FlowKt__LogicKt$all$$inlined$collectWhile$1 flowKt__LogicKt$all$$inlined$collectWhile$2 = new FlowKt__LogicKt$all$$inlined$collectWhile$1(function2, booleanRef2);
            try {
                flowKt__LogicKt$all$1.L$0 = booleanRef2;
                flowKt__LogicKt$all$1.L$1 = flowKt__LogicKt$all$$inlined$collectWhile$2;
                flowKt__LogicKt$all$1.label = 1;
                if (flow.collect(flowKt__LogicKt$all$$inlined$collectWhile$2, flowKt__LogicKt$all$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } catch (AbortFlowException e3) {
                booleanRef = booleanRef2;
                e = e3;
                flowKt__LogicKt$all$$inlined$collectWhile$1 = flowKt__LogicKt$all$$inlined$collectWhile$2;
                FlowExceptions_commonKt.checkOwnership(e, flowKt__LogicKt$all$$inlined$collectWhile$1);
                JobKt.ensureActive(flowKt__LogicKt$all$1.getContext());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LogicKt$all$$inlined$collectWhile$1 = (FlowKt__LogicKt$all$$inlined$collectWhile$1) flowKt__LogicKt$all$1.L$1;
            booleanRef = (Ref.BooleanRef) flowKt__LogicKt$all$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (AbortFlowException e4) {
                e = e4;
                FlowExceptions_commonKt.checkOwnership(e, flowKt__LogicKt$all$$inlined$collectWhile$1);
                JobKt.ensureActive(flowKt__LogicKt$all$1.getContext());
            }
        }
        return Boxing.boxBoolean(!booleanRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object b(@NotNull Flow<? extends T> flow, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Boolean> continuation) {
        FlowKt__LogicKt$any$1 flowKt__LogicKt$any$1;
        Ref.BooleanRef booleanRef;
        AbortFlowException e;
        FlowKt__LogicKt$any$$inlined$collectWhile$1 flowKt__LogicKt$any$$inlined$collectWhile$1;
        if (continuation instanceof FlowKt__LogicKt$any$1) {
            flowKt__LogicKt$any$1 = (FlowKt__LogicKt$any$1) continuation;
            int i = flowKt__LogicKt$any$1.label;
            if ((i & Queues.CAPACITY_UNSURE) != 0) {
                flowKt__LogicKt$any$1.label = i - Queues.CAPACITY_UNSURE;
            } else {
                flowKt__LogicKt$any$1 = new FlowKt__LogicKt$any$1(continuation);
            }
        } else {
            flowKt__LogicKt$any$1 = new FlowKt__LogicKt$any$1(continuation);
        }
        Object obj = flowKt__LogicKt$any$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__LogicKt$any$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            FlowKt__LogicKt$any$$inlined$collectWhile$1 flowKt__LogicKt$any$$inlined$collectWhile$2 = new FlowKt__LogicKt$any$$inlined$collectWhile$1(function2, booleanRef2);
            try {
                flowKt__LogicKt$any$1.L$0 = booleanRef2;
                flowKt__LogicKt$any$1.L$1 = flowKt__LogicKt$any$$inlined$collectWhile$2;
                flowKt__LogicKt$any$1.label = 1;
                if (flow.collect(flowKt__LogicKt$any$$inlined$collectWhile$2, flowKt__LogicKt$any$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } catch (AbortFlowException e3) {
                booleanRef = booleanRef2;
                e = e3;
                flowKt__LogicKt$any$$inlined$collectWhile$1 = flowKt__LogicKt$any$$inlined$collectWhile$2;
                FlowExceptions_commonKt.checkOwnership(e, flowKt__LogicKt$any$$inlined$collectWhile$1);
                JobKt.ensureActive(flowKt__LogicKt$any$1.getContext());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LogicKt$any$$inlined$collectWhile$1 = (FlowKt__LogicKt$any$$inlined$collectWhile$1) flowKt__LogicKt$any$1.L$1;
            booleanRef = (Ref.BooleanRef) flowKt__LogicKt$any$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (AbortFlowException e4) {
                e = e4;
                FlowExceptions_commonKt.checkOwnership(e, flowKt__LogicKt$any$$inlined$collectWhile$1);
                JobKt.ensureActive(flowKt__LogicKt$any$1.getContext());
            }
        }
        return Boxing.boxBoolean(booleanRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object c(@NotNull Flow<? extends T> flow, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Boolean> continuation) {
        FlowKt__LogicKt$none$1 flowKt__LogicKt$none$1;
        if (continuation instanceof FlowKt__LogicKt$none$1) {
            flowKt__LogicKt$none$1 = (FlowKt__LogicKt$none$1) continuation;
            int i = flowKt__LogicKt$none$1.label;
            if ((i & Queues.CAPACITY_UNSURE) != 0) {
                flowKt__LogicKt$none$1.label = i - Queues.CAPACITY_UNSURE;
            } else {
                flowKt__LogicKt$none$1 = new FlowKt__LogicKt$none$1(continuation);
            }
        } else {
            flowKt__LogicKt$none$1 = new FlowKt__LogicKt$none$1(continuation);
        }
        Object objAny = flowKt__LogicKt$none$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__LogicKt$none$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAny);
            flowKt__LogicKt$none$1.label = 1;
            objAny = FlowKt.any(flow, function2, flowKt__LogicKt$none$1);
            if (objAny == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAny);
        }
        return Boxing.boxBoolean(!((Boolean) objAny).booleanValue());
    }
}
