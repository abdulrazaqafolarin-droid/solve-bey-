package com.mathsolvenow.panda.ui.examprep;

import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.panda.ui.main.home.RecentLearning;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExamPrepPlanBinding.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1", f = "ExamPrepPlanBinding.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
public final class ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NewHomeViewModel $home;
    final /* synthetic */ Function1<Boolean, Unit> $onBusy;
    final /* synthetic */ Function0<Unit> $onDeleted;
    final /* synthetic */ RecentLearning $record;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1(NewHomeViewModel newHomeViewModel, RecentLearning recentLearning, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Continuation<? super ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1> continuation) {
        super(2, continuation);
        this.$home = newHomeViewModel;
        this.$record = recentLearning;
        this.$onDeleted = function0;
        this.$onBusy = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1(this.$home, this.$record, this.$onDeleted, this.$onBusy, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NewHomeViewModel newHomeViewModel = this.$home;
                        RecentLearning recentLearning = this.$record;
                        this.label = 1;
                        obj = newHomeViewModel.deleteRecord(recentLearning, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        this.$onDeleted.invoke();
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                ToastUtils.showShort(R.string.please_try_again_later);
            }
            this.$onBusy.invoke(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.$onBusy.invoke(Boxing.boxBoolean(false));
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
