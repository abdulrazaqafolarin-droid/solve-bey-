package com.mathsolvenow.panda.ui.appweb;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.WithLifecycleStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$handleTutorVoice$2$completePermission$1", f = "AppWebFragment.kt", i = {}, l = {1312}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$handleTutorVoice$2$completePermission$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,1302:1\n84#2,2:1303\n154#2,8:1305\n87#2:1313\n*S KotlinDebug\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$handleTutorVoice$2$completePermission$1\n*L\n965#1:1303,2\n965#1:1305,8\n965#1:1313\n*E\n"})
public final class AppWebFragment$handleTutorVoice$2$completePermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $allowed;
    final /* synthetic */ Function1<Boolean, Unit> $done;
    final /* synthetic */ LifecycleOwner $owner;
    final /* synthetic */ AppWebBridge.Message.TutorVoice $pending;
    final /* synthetic */ Function0<Boolean> $valid;
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppWebFragment$handleTutorVoice$2$completePermission$1(LifecycleOwner lifecycleOwner, AppWebFragment appWebFragment, AppWebBridge.Message.TutorVoice tutorVoice, Function0<Boolean> function0, Function1<? super Boolean, Unit> function1, boolean z, Continuation<? super AppWebFragment$handleTutorVoice$2$completePermission$1> continuation) {
        super(2, continuation);
        this.$owner = lifecycleOwner;
        this.this$0 = appWebFragment;
        this.$pending = tutorVoice;
        this.$valid = function0;
        this.$done = function1;
        this.$allowed = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$handleTutorVoice$2$completePermission$1(this.$owner, this.this$0, this.$pending, this.$valid, this.$done, this.$allowed, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws LifecycleDestroyedException {
        Function0<Unit> function0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$owner.getLifecycle();
            final AppWebFragment appWebFragment = this.this$0;
            final AppWebBridge.Message.TutorVoice tutorVoice = this.$pending;
            final Function0<Boolean> function1 = this.$valid;
            final Function1<Boolean, Unit> function2 = this.$done;
            final boolean z = this.$allowed;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
            if (zIsDispatchNeeded) {
                function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$handleTutorVoice$2$completePermission$1$invokeSuspend$$inlined$withResumed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final Unit invoke() {
                        if (appWebFragment.tutorVoicePermission == tutorVoice) {
                            appWebFragment.tutorVoicePermission = null;
                            if (((Boolean) function1.invoke()).booleanValue()) {
                                function2.invoke(Boolean.valueOf(z));
                            } else {
                                appWebFragment.c0().interrupt();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    if (appWebFragment.tutorVoicePermission == tutorVoice) {
                        appWebFragment.tutorVoicePermission = null;
                        if (((Boolean) function1.invoke()).booleanValue()) {
                            function2.invoke(Boxing.boxBoolean(z));
                        } else {
                            appWebFragment.c0().interrupt();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$handleTutorVoice$2$completePermission$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final Unit invoke() {
                            if (appWebFragment.tutorVoicePermission == tutorVoice) {
                                appWebFragment.tutorVoicePermission = null;
                                if (((Boolean) function1.invoke()).booleanValue()) {
                                    function2.invoke(Boolean.valueOf(z));
                                } else {
                                    appWebFragment.c0().interrupt();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
