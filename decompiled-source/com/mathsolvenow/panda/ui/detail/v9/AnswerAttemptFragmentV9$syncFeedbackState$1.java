package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncFeedbackState$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2876, 2878}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$syncFeedbackState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncFeedbackState$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$syncFeedbackState$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $feedback;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$feedback = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$feedback, continuation);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            TeXViewV4 teXViewV4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isActive() && (teXViewV4 = this.this$0.texViewV4) != null) {
                teXViewV4.createHelpfulSolution(this.$feedback);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$syncFeedbackState$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$syncFeedbackState$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$syncFeedbackState$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String feedback;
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
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String strA0 = this.this$0.A0();
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(strA0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity == null || (feedback = answerAttemptEntity.getFeedback()) == null) {
                feedback = "";
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, feedback, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "syncFeedbackState 失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
