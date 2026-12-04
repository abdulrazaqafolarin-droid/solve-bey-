package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {2906, 2911, 2913}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
public final class AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $displayModules;
        final /* synthetic */ SolvedProblem $problem;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolvedProblem solvedProblem, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$problem = solvedProblem;
            this.$displayModules = list;
        }

        public static final Unit c(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z) {
            answerAttemptFragmentV9.isQuestionVideoCoverPrefetching = false;
            if (!answerAttemptFragmentV9.isActive()) {
                return Unit.INSTANCE;
            }
            if (z) {
                answerAttemptFragmentV9.Y1();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$problem, this.$displayModules, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            if (StringsKt.isBlank(this.$problem.getHtmlVideoCoverUrl()) && !Intrinsics.areEqual(this.$problem.getHtmlVideoStatus(), "notSupported") && !this.this$0.isQuestionVideoCoverPrefetching && !this.$displayModules.contains(QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY)) {
                this.this$0.isQuestionVideoCoverPrefetching = true;
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
                String strH0 = this.this$0.H0();
                final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
                answerAttemptV9ViewModel.requestQuestionVideoCoverGeneration(strH0, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.i1
                    public final Object invoke(Object obj2) {
                        return AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1.AnonymousClass1.c(answerAttemptFragmentV9, ((Boolean) obj2).booleanValue());
                    }
                });
            }
            if (Intrinsics.areEqual(this.$problem.getHtmlImageStatus(), QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED) && !Intrinsics.areEqual(this.$problem.getHtmlVideoStatus(), "success") && (this.$displayModules.isEmpty() || this.$displayModules.contains(QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY))) {
                AnswerAttemptV9ViewModel.requestQuestionVisualsGeneration$default((AnswerAttemptV9ViewModel) this.this$0.getMViewModel(), this.this$0.H0(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$scheduleQuestionMediaPrefetch$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        SolvedProblem solvedProblem;
        AnswerAttemptEntity answerAttemptEntity;
        String displayModules;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                solvedProblem = (SolvedProblem) this.L$0;
                ResultKt.throwOnFailure(obj);
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                QuestionStatusFieldMapper questionStatusFieldMapper = QuestionStatusFieldMapper.INSTANCE;
                if (answerAttemptEntity != null) {
                    displayModules = answerAttemptEntity.getDisplayModules();
                } else {
                    displayModules = null;
                }
                List<String> displayModules2 = questionStatusFieldMapper.parseDisplayModules(displayModules);
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, solvedProblem, displayModules2, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
        String strH0 = this.this$0.H0();
        this.label = 1;
        obj = answerAttemptV9ViewModel.getProblem(strH0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        solvedProblem = (SolvedProblem) obj;
        if (solvedProblem == null) {
            return Unit.INSTANCE;
        }
        if (this.this$0.k2(solvedProblem)) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "legacy_v4 compat 历史题跳过二期媒体预热: questionId=" + this.this$0.H0());
            return Unit.INSTANCE;
        }
        AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
        String strA0 = this.this$0.A0();
        this.L$0 = solvedProblem;
        this.label = 2;
        obj = answerAttemptDao.getByAnswerId(strA0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        answerAttemptEntity = (AnswerAttemptEntity) obj;
        QuestionStatusFieldMapper questionStatusFieldMapper2 = QuestionStatusFieldMapper.INSTANCE;
        if (answerAttemptEntity != null) {
            displayModules = answerAttemptEntity.getDisplayModules();
        } else {
            displayModules = null;
        }
        List<String> displayModules3 = questionStatusFieldMapper2.parseDisplayModules(displayModules);
        main = Dispatchers.getMain();
        anonymousClass1 = new AnonymousClass1(this.this$0, solvedProblem, displayModules3, null);
        this.L$0 = null;
        this.label = 3;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
