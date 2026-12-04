package com.mathsolvenow.panda.viewmodel;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$updateProblemQuestionType$1", f = "AppResolveDetailViewModelV2.kt", i = {1}, l = {1477, 1480, 1485}, m = "invokeSuspend", n = {"s"}, s = {"L$0"})
public final class AppResolveDetailViewModelV2$updateProblemQuestionType$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $questionType;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$updateProblemQuestionType$1(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, int i, Continuation<? super AppResolveDetailViewModelV2$updateProblemQuestionType$1> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$questionType = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV2$updateProblemQuestionType$1(this.this$0, this.$questionType, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        SolvedProblem solvedProblem;
        int i;
        SolveyRepository repository;
        SolvedProblem solvedProblem2;
        AnswerAttemptRepository answerAttemptRepository;
        String answerId;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = this.I$0;
                appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i3 == 2) {
                i = this.I$0;
                solvedProblem2 = (SolvedProblem) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblem = solvedProblem2;
                LogUtils.INSTANCE.debugInfo("流式", "流式更新问题类型,questionType:" + i + ",all:" + new Gson().toJson(solvedProblem));
                if (!TextUtils.isEmpty(this.this$0.getAnswerId()) && (answerAttemptRepository = this.this$0.attemptRepository) != null) {
                    answerId = this.this$0.getAnswerId();
                    i2 = this.$questionType;
                    this.L$0 = null;
                    this.label = 3;
                    if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String questionId = this.this$0.getQuestionId();
        if (questionId != null) {
            AppResolveDetailViewModelV2 appResolveDetailViewModelV3 = this.this$0;
            int i4 = this.$questionType;
            SolveyRepository repository2 = appResolveDetailViewModelV3.getRepository();
            if (repository2 != null) {
                this.L$0 = appResolveDetailViewModelV3;
                this.I$0 = i4;
                this.label = 1;
                obj = repository2.getByQuestionId(questionId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV2 = appResolveDetailViewModelV3;
                i = i4;
            } else {
                appResolveDetailViewModelV2 = appResolveDetailViewModelV3;
                solvedProblem = null;
                i = i4;
            }
            if (solvedProblem != null) {
                solvedProblem.setQuestionType(Boxing.boxInt(i));
                repository = appResolveDetailViewModelV2.getRepository();
                if (repository != null) {
                    this.L$0 = solvedProblem;
                    this.I$0 = i;
                    this.label = 2;
                    if (repository.update(solvedProblem, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    solvedProblem2 = solvedProblem;
                    solvedProblem = solvedProblem2;
                }
                LogUtils.INSTANCE.debugInfo("流式", "流式更新问题类型,questionType:" + i + ",all:" + new Gson().toJson(solvedProblem));
                if (!TextUtils.isEmpty(this.this$0.getAnswerId())) {
                    answerId = this.this$0.getAnswerId();
                    i2 = this.$questionType;
                    this.L$0 = null;
                    this.label = 3;
                    if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (!TextUtils.isEmpty(this.this$0.getAnswerId())) {
                answerId = this.this$0.getAnswerId();
                i2 = this.$questionType;
                this.L$0 = null;
                this.label = 3;
                if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (!TextUtils.isEmpty(this.this$0.getAnswerId())) {
            answerId = this.this$0.getAnswerId();
            i2 = this.$questionType;
            this.L$0 = null;
            this.label = 3;
            if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
        solvedProblem = (SolvedProblem) obj;
        if (solvedProblem != null) {
            solvedProblem.setQuestionType(Boxing.boxInt(i));
            repository = appResolveDetailViewModelV2.getRepository();
            if (repository != null) {
                this.L$0 = solvedProblem;
                this.I$0 = i;
                this.label = 2;
                if (repository.update(solvedProblem, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem2 = solvedProblem;
                solvedProblem = solvedProblem2;
            }
            LogUtils.INSTANCE.debugInfo("流式", "流式更新问题类型,questionType:" + i + ",all:" + new Gson().toJson(solvedProblem));
            if (!TextUtils.isEmpty(this.this$0.getAnswerId())) {
                answerId = this.this$0.getAnswerId();
                i2 = this.$questionType;
                this.L$0 = null;
                this.label = 3;
                if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (!TextUtils.isEmpty(this.this$0.getAnswerId())) {
            answerId = this.this$0.getAnswerId();
            i2 = this.$questionType;
            this.L$0 = null;
            this.label = 3;
            if (answerAttemptRepository.updateQuestionTypeForAnswerId(answerId, i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
