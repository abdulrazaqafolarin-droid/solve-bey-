package com.mathsolvenow.panda.ui.detail;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.ask.AskIntentData;
import com.mathsolvenow.panda.ui.ask.SolveAskActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {1220, 1224}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2152:1\n1#2:2153\n*E\n"})
public final class SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ int $attemptNo;
    final /* synthetic */ int $command;
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1$1", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ int $command;
        final /* synthetic */ String $questionId;
        final /* synthetic */ String $solveLanguage;
        int label;
        final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, int i, String str2, String str3, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = solveyStreamDetailActivityV2;
            this.$questionId = str;
            this.$attemptNo = i;
            this.$answerId = str2;
            this.$solveLanguage = str3;
            this.$command = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$questionId, this.$attemptNo, this.$answerId, this.$solveLanguage, this.$command, continuation);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object invokeSuspend(Object obj) {
            String solvelyTime;
            String questionText;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                return Unit.INSTANCE;
            }
            App.Companion companion = App.INSTANCE;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            AskIntentData askIntentData = new AskIntentData(0, this.$questionId, str, (solvedProblem2 == null || (solvelyTime = solvedProblem2.getSolvelyTime()) == null) ? "" : solvelyTime, this.$attemptNo, this.$answerId, null, false, null, null, null, this.$solveLanguage, Boxing.boxInt(this.$command), false, 10048, null);
            ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
            thirdPartyModelUsageTracker.recordFollowupUsage(this.$questionId, thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
            SolveAskActivity.INSTANCE.start(this.this$0, askIntentData);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1(String str, SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str2, int i, int i2, Continuation<? super SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1> continuation) {
        super(2, continuation);
        this.$answerId = str;
        this.this$0 = solveyStreamDetailActivityV2;
        this.$questionId = str2;
        this.$attemptNo = i;
        this.$command = i2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV2$jumpToSolveAskWithCommand$1(this.$answerId, this.this$0, this.$questionId, this.$attemptNo, this.$command, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String solveLanguage;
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
            String str = this.$answerId;
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity == null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                solveLanguage = App.INSTANCE.getAppResolveDetailViewModelV2().getSolveLanguage();
            } else {
                if (solveLanguage.length() <= 0) {
                    solveLanguage = null;
                }
                if (solveLanguage == null) {
                    solveLanguage = App.INSTANCE.getAppResolveDetailViewModelV2().getSolveLanguage();
                }
            }
            String str2 = solveLanguage;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$questionId, this.$attemptNo, this.$answerId, str2, this.$command, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("流式", "获取答案语言失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
