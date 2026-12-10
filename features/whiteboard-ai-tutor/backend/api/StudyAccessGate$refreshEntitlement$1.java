package com.mathsolvenow.panda.app.gate;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: StudyAccessGate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.gate.StudyAccessGate$refreshEntitlement$1", f = "StudyAccessGate.kt", i = {}, l = {168, 201}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudyAccessGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyAccessGate.kt\ncom/mathsolvenow/panda/app/gate/StudyAccessGate$refreshEntitlement$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,191:1\n71#2,2:192\n154#2,8:194\n74#2:202\n*S KotlinDebug\n*F\n+ 1 StudyAccessGate.kt\ncom/mathsolvenow/panda/app/gate/StudyAccessGate$refreshEntitlement$1\n*L\n172#1:192,2\n172#1:194,8\n172#1:202\n*E\n"})
public final class StudyAccessGate$refreshEntitlement$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StudyAccessGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyAccessGate$refreshEntitlement$1(StudyAccessGate studyAccessGate, Continuation<? super StudyAccessGate$refreshEntitlement$1> continuation) {
        super(2, continuation);
        this.this$0 = studyAccessGate;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyAccessGate$refreshEntitlement$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws LifecycleDestroyedException, NoWhenBranchMatchedException {
        Function0<Unit> function0;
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
        StudyAccessGate$refreshEntitlement$1$completed$1 studyAccessGate$refreshEntitlement$1$completed$1 = new StudyAccessGate$refreshEntitlement$1$completed$1(this.this$0, null);
        this.label = 1;
        obj = TimeoutKt.withTimeoutOrNull(8000L, studyAccessGate$refreshEntitlement$1$completed$1, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        Boolean bool = (Boolean) obj;
        final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Lifecycle lifecycle = this.this$0.lifecycleOwner.getLifecycle();
        final StudyAccessGate studyAccessGate = this.this$0;
        Lifecycle.State state = Lifecycle.State.STARTED;
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
        if (zIsDispatchNeeded) {
            function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.app.gate.StudyAccessGate$refreshEntitlement$1$invokeSuspend$$inlined$withStarted$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Unit invoke() throws NoWhenBranchMatchedException {
                    studyAccessGate.m(new StudyAccessFlow.Event.EntitlementRefreshed(zBooleanValue));
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
            if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                studyAccessGate.m(new StudyAccessFlow.Event.EntitlementRefreshed(zBooleanValue));
                Unit unit = Unit.INSTANCE;
            } else {
                function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.app.gate.StudyAccessGate$refreshEntitlement$1$invokeSuspend$$inlined$withStarted$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Unit invoke() throws NoWhenBranchMatchedException {
                        studyAccessGate.m(new StudyAccessFlow.Event.EntitlementRefreshed(zBooleanValue));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 2;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
