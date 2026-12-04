package com.mathsolvenow.panda.ui.main.home;

import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NewHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeFragment$confirmRecentDelete$1$1", f = "NewHomeFragment.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
public final class NewHomeFragment$confirmRecentDelete$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecentLearning $record;
    int label;
    final /* synthetic */ NewHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHomeFragment$confirmRecentDelete$1$1(NewHomeFragment newHomeFragment, RecentLearning recentLearning, Continuation<? super NewHomeFragment$confirmRecentDelete$1$1> continuation) {
        super(2, continuation);
        this.this$0 = newHomeFragment;
        this.$record = recentLearning;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewHomeFragment$confirmRecentDelete$1$1(this.this$0, this.$record, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NewHomeViewModel newHomeViewModelN = this.this$0.N();
                        RecentLearning recentLearning = this.$record;
                        this.label = 1;
                        if (newHomeViewModelN.deleteRecord(recentLearning, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                ToastUtils.showShort(R.string.please_try_again_later);
            }
            this.this$0.deletingRecent = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.deletingRecent = false;
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
