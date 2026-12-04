package com.mathsolvenow.panda.ui.main;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.MainActivity$examPrepGate$2$1", f = "MainActivity.kt", i = {}, l = {874}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/mathsolvenow/panda/ui/main/MainActivity$examPrepGate$2$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,864:1\n84#2,2:865\n154#2,8:867\n87#2:875\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/mathsolvenow/panda/ui/main/MainActivity$examPrepGate$2$1\n*L\n96#1:865,2\n96#1:867,8\n96#1:875\n*E\n"})
public final class MainActivity$examPrepGate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $tab;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$examPrepGate$2$1(MainActivity mainActivity, Integer num, String str, Continuation<? super MainActivity$examPrepGate$2$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$tab = num;
        this.$uid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$examPrepGate$2$1(this.this$0, this.$tab, this.$uid, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Activity, com.mathsolvenow.panda.ui.main.MainActivity] */
    public final Object invokeSuspend(Object obj) throws LifecycleDestroyedException {
        Function0<Unit> function0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.this$0.getLifecycle();
            final Integer num = this.$tab;
            final ?? r2 = this.this$0;
            final String str = this.$uid;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
            if (zIsDispatchNeeded) {
                function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.main.MainActivity$examPrepGate$2$1$invokeSuspend$$inlined$withResumed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public final Unit invoke() {
                        String str2;
                        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
                        String userId = userInfo != null ? userInfo.getUserId() : null;
                        Integer num2 = num;
                        int i2 = r2.tabIndex;
                        if (num2 != null && num2.intValue() == i2 && !r2.isFinishing() && ((str2 = str) == null || Intrinsics.areEqual(str2, userId))) {
                            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                            if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, userId)) {
                                MainActivity.openExamPrepPage$default(r2, null, 1, null);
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
                    IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
                    String userId = userInfo != null ? userInfo.getUserId() : null;
                    int i2 = r2.tabIndex;
                    if (num != null && num.intValue() == i2 && !r2.isFinishing() && (str == null || Intrinsics.areEqual(str, userId))) {
                        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                        if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, userId)) {
                            MainActivity.openExamPrepPage$default(r2, null, 1, null);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.main.MainActivity$examPrepGate$2$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final Unit invoke() {
                            String str2;
                            IUserInfoProvider userInfo2 = UserManager.INSTANCE.getUserInfo();
                            String userId2 = userInfo2 != null ? userInfo2.getUserId() : null;
                            Integer num2 = num;
                            int i3 = r2.tabIndex;
                            if (num2 != null && num2.intValue() == i3 && !r2.isFinishing() && ((str2 = str) == null || Intrinsics.areEqual(str2, userId2))) {
                                FirebaseUser currentUser2 = FirebaseAuth.getInstance().getCurrentUser();
                                if (Intrinsics.areEqual(currentUser2 != null ? currentUser2.getUid() : null, userId2)) {
                                    MainActivity.openExamPrepPage$default(r2, null, 1, null);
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
