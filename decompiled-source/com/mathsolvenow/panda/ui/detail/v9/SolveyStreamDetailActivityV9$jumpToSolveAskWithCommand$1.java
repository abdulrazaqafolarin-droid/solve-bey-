package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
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

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1", f = "SolveyStreamDetailActivityV9.kt", i = {1}, l = {1166, 1170, 1174}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3284:1\n1#2:3285\n*E\n"})
public final class SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ int $attemptNo;
    final /* synthetic */ int $command;
    final /* synthetic */ String $questionId;
    Object L$0;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ int $command;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ String $questionId;
        final /* synthetic */ String $solveLanguage;
        int label;
        final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SolvedProblem solvedProblem, String str, int i, String str2, String str3, int i2, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$problem = solvedProblem;
            this.$questionId = str;
            this.$attemptNo = i;
            this.$answerId = str2;
            this.$solveLanguage = str3;
            this.$command = i2;
            this.this$0 = solveyStreamDetailActivityV9;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$problem, this.$questionId, this.$attemptNo, this.$answerId, this.$solveLanguage, this.$command, this.this$0, continuation);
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
            SolvedProblem solvedProblem = this.$problem;
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = this.$problem;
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
    public SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1(String str, String str2, int i, int i2, SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1> continuation) {
        super(2, continuation);
        this.$questionId = str;
        this.$answerId = str2;
        this.$attemptNo = i;
        this.$command = i2;
        this.this$0 = solveyStreamDetailActivityV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$jumpToSolveAskWithCommand$1(this.$questionId, this.$answerId, this.$attemptNo, this.$command, this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007d A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:25:0x0065, B:27:0x006a, B:29:0x0070, B:41:0x0090, B:36:0x007d, B:38:0x0085, B:40:0x008b, B:16:0x002a, B:22:0x004b, B:19:0x0031), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0085 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:25:0x0065, B:27:0x006a, B:29:0x0070, B:41:0x0090, B:36:0x007d, B:38:0x0085, B:40:0x008b, B:16:0x002a, B:22:0x004b, B:19:0x0031), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        SolvedProblem solvedProblem;
        SolvedProblem solvedProblem2;
        AnswerAttemptEntity answerAttemptEntity;
        String language;
        String solveLanguage;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    solvedProblem = (SolvedProblem) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    solvedProblem2 = solvedProblem;
                    answerAttemptEntity = (AnswerAttemptEntity) obj;
                    if (answerAttemptEntity != null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                        AppResolveDetailViewModelV3 solveVMV3 = App.INSTANCE.getSolveVMV3();
                        if (solvedProblem2 != null) {
                            language = solvedProblem2.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = solveVMV3.getSolveLanguage(language);
                    } else {
                        if (solveLanguage.length() <= 0) {
                            solveLanguage = null;
                        }
                        if (solveLanguage == null) {
                            AppResolveDetailViewModelV3 solveVMV4 = App.INSTANCE.getSolveVMV3();
                            if (solvedProblem2 != null) {
                                language = solvedProblem2.getLanguage();
                            } else {
                                language = null;
                            }
                            solveLanguage = solveVMV4.getSolveLanguage(language);
                        }
                    }
                    String str = solveLanguage;
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(solvedProblem2, this.$questionId, this.$attemptNo, this.$answerId, str, this.$command, this.this$0, null);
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
            SolveyRepository solveyRepository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
            String str2 = this.$questionId;
            this.label = 1;
            obj = solveyRepository.getByQuestionId(str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = (SolvedProblem) obj;
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String str3 = this.$answerId;
            this.L$0 = solvedProblem;
            this.label = 2;
            obj = answerAttemptDao.getByAnswerId(str3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem2 = solvedProblem;
            answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null) {
                AppResolveDetailViewModelV3 solveVMV5 = App.INSTANCE.getSolveVMV3();
                if (solvedProblem2 != null) {
                    language = solvedProblem2.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = solveVMV5.getSolveLanguage(language);
            } else {
                AppResolveDetailViewModelV3 solveVMV6 = App.INSTANCE.getSolveVMV3();
                if (solvedProblem2 != null) {
                    language = solvedProblem2.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = solveVMV6.getSolveLanguage(language);
            }
            String str4 = solveLanguage;
            main = Dispatchers.getMain();
            anonymousClass1 = new AnonymousClass1(solvedProblem2, this.$questionId, this.$attemptNo, this.$answerId, str4, this.$command, this.this$0, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "获取问题信息失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
