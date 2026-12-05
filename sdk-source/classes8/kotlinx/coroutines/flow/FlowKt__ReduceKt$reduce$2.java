package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import reactor.util.concurrent.Queues;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class FlowKt__ReduceKt$reduce$2<T> implements FlowCollector {
    public final /* synthetic */ Ref.ObjectRef<Object> a;
    public final /* synthetic */ Function3<S, T, Continuation<? super S>, Object> b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$reduce$2(Ref.ObjectRef<Object> objectRef, Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3) {
        this.a = objectRef;
        this.b = function3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(T t, Continuation<? super Unit> continuation) {
        FlowKt__ReduceKt$reduce$2$emit$1 flowKt__ReduceKt$reduce$2$emit$1;
        Ref.ObjectRef<Object> objectRef;
        Ref.ObjectRef<Object> objectRef2;
        if (continuation instanceof FlowKt__ReduceKt$reduce$2$emit$1) {
            flowKt__ReduceKt$reduce$2$emit$1 = (FlowKt__ReduceKt$reduce$2$emit$1) continuation;
            int i = flowKt__ReduceKt$reduce$2$emit$1.label;
            if ((i & Queues.CAPACITY_UNSURE) != 0) {
                flowKt__ReduceKt$reduce$2$emit$1.label = i - Queues.CAPACITY_UNSURE;
            } else {
                flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, continuation);
        }
        Object obj = flowKt__ReduceKt$reduce$2$emit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__ReduceKt$reduce$2$emit$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            objectRef = this.a;
            Object obj2 = objectRef.element;
            if (obj2 != NullSurrogateKt.NULL) {
                Function3<S, T, Continuation<? super S>, Object> function3 = this.b;
                flowKt__ReduceKt$reduce$2$emit$1.L$0 = objectRef;
                flowKt__ReduceKt$reduce$2$emit$1.label = 1;
                Object objInvoke = function3.invoke(obj2, t, flowKt__ReduceKt$reduce$2$emit$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = (Ref.ObjectRef) flowKt__ReduceKt$reduce$2$emit$1.L$0;
        ResultKt.throwOnFailure(obj);
        Object obj3 = obj;
        objectRef = objectRef2;
        t = (T) obj3;
        objectRef.element = t;
        return Unit.INSTANCE;
    }
}
