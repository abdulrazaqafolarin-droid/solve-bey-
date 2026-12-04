package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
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
import org.json.JSONObject;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {1757, 1758, 1760}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
public final class AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ V9SolvingData $solvingData;
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnswerAttemptEntity $attempt;
        final /* synthetic */ CompatRenderMedia $media;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ V9SolvingData $solvingData;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9SolvingData v9SolvingData, SolvedProblem solvedProblem, CompatRenderMedia compatRenderMedia, AnswerAttemptEntity answerAttemptEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$solvingData = v9SolvingData;
            this.$problem = solvedProblem;
            this.$media = compatRenderMedia;
            this.$attempt = answerAttemptEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$solvingData, this.$problem, this.$media, this.$attempt, continuation);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            JSONObject jSONObjectP0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            this.this$0.M0().ensureCompatPageLoaded();
            if (this.$solvingData != null) {
                jSONObjectP0 = this.this$0.D0().fromSolvingData(this.$solvingData, this.this$0.C0(this.$problem), this.$media);
            } else {
                AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
                AnswerAttemptEntity answerAttemptEntity = this.$attempt;
                String streamContent = answerAttemptEntity != null ? answerAttemptEntity.getStreamContent() : null;
                if (streamContent == null) {
                    streamContent = "";
                }
                String str = streamContent;
                AnswerAttemptEntity answerAttemptEntity2 = this.$attempt;
                int questionType = answerAttemptEntity2 != null ? answerAttemptEntity2.getQuestionType() : 0;
                SolvedProblem solvedProblem = this.$problem;
                jSONObjectP0 = answerAttemptFragmentV9.p0(str, questionType, solvedProblem, this.this$0.C0(solvedProblem), this.$media);
            }
            if (jSONObjectP0 != null) {
                this.this$0.G0().renderCompatStreamSolveContent(jSONObjectP0);
            }
            this.this$0.M0().notifyStreamDone();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, V9SolvingData v9SolvingData, Continuation<? super AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$solvingData = v9SolvingData;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$renderFinalCompatMediaAndNotifyDone$1(this.this$0, this.$solvingData, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x008e A[RETURN] */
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
                SolvedProblem solvedProblem2 = solvedProblem;
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
                if (answerAttemptEntity != null) {
                    displayModules = answerAttemptEntity.getDisplayModules();
                } else {
                    displayModules = null;
                }
                CompatRenderMedia compatRenderMediaO0 = answerAttemptFragmentV9.o0(solvedProblem2, displayModules);
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, this.$solvingData, solvedProblem2, compatRenderMediaO0, answerAttemptEntity, null);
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
        AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
        String strA0 = this.this$0.A0();
        this.L$0 = solvedProblem;
        this.label = 2;
        obj = answerAttemptDao.getByAnswerId(strA0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        SolvedProblem solvedProblem3 = solvedProblem;
        answerAttemptEntity = (AnswerAttemptEntity) obj;
        AnswerAttemptFragmentV9 answerAttemptFragmentV10 = this.this$0;
        if (answerAttemptEntity != null) {
            displayModules = answerAttemptEntity.getDisplayModules();
        } else {
            displayModules = null;
        }
        CompatRenderMedia compatRenderMediaO1 = answerAttemptFragmentV10.o0(solvedProblem3, displayModules);
        main = Dispatchers.getMain();
        anonymousClass1 = new AnonymousClass1(this.this$0, this.$solvingData, solvedProblem3, compatRenderMediaO1, answerAttemptEntity, null);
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
