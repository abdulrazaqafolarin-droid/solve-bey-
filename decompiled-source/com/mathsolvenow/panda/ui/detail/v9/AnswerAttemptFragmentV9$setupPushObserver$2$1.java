package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderV9Binding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$setupPushObserver$2$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {1986, 1990}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$setupPushObserver$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$setupPushObserver$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$setupPushObserver$2$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnswerAttemptEntity $attempt;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, AnswerAttemptEntity answerAttemptEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$attempt = answerAttemptEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$attempt, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isActive()) {
                ((LayoutAnswerAttemptPlaceholderV9Binding) this.this$0.getMDatabind()).animationLayout.setVisibility(8);
                this.this$0.P1(this.$attempt);
                this.this$0.syncAnnotationEntry();
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "推送后从历史记录读取成功: answerId=" + this.this$0.A0());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$setupPushObserver$2$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$setupPushObserver$2$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$setupPushObserver$2$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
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
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String strA0 = this.this$0.A0();
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(strA0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity == null || answerAttemptEntity.getStatus() != SolvedProblemStatus.SUCCESS.getValue()) {
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "推送后答案状态仍不是成功: answerId=" + this.this$0.A0() + ", status=" + (answerAttemptEntity != null ? Boxing.boxInt(answerAttemptEntity.getStatus()) : null));
            } else {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, answerAttemptEntity, null);
                this.label = 2;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "推送后读取历史记录失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
