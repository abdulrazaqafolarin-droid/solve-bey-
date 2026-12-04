package com.mathsolvenow.panda.ui.detail.v9;

import androidx.fragment.app.FragmentActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {819, 822, 826}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1#2:3508\n*E\n"})
public final class AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $act;
    final /* synthetic */ String $contentText;
    final /* synthetic */ String $titleContent;
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $act;
        final /* synthetic */ String $contentText;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ String $solveLanguage;
        final /* synthetic */ String $titleContent;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, SolvedProblem solvedProblem, String str, String str2, String str3, FragmentActivity fragmentActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$problem = solvedProblem;
            this.$titleContent = str;
            this.$contentText = str2;
            this.$solveLanguage = str3;
            this.$act = fragmentActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$problem, this.$titleContent, this.$contentText, this.$solveLanguage, this.$act, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String solvelyTime;
            String questionText;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            String strH0 = this.this$0.H0();
            SolvedProblem solvedProblem = this.$problem;
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = this.$problem;
            String str2 = (solvedProblem2 == null || (solvelyTime = solvedProblem2.getSolvelyTime()) == null) ? "" : solvelyTime;
            String strA0 = this.this$0.A0();
            int iB0 = this.this$0.B0();
            String str3 = this.$titleContent;
            AskIntentData askIntentData = new AskIntentData(0, strH0, str, str2, iB0, strA0, "", true, str3 == null ? "" : str3, this.$contentText, null, this.$solveLanguage, null, false, 13312, null);
            ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
            thirdPartyModelUsageTracker.recordFollowupUsage(this.this$0.H0(), thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Step_Clicked, this.this$0.I0());
            SolveAskActivity.INSTANCE.start(this.$act, askIntentData);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, String str2, FragmentActivity fragmentActivity, Continuation<? super AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$titleContent = str;
        this.$contentText = str2;
        this.$act = fragmentActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1(this.this$0, this.$titleContent, this.$contentText, this.$act, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:27:0x006e, B:29:0x0073, B:31:0x0079, B:43:0x0099, B:38:0x0086, B:40:0x008e, B:42:0x0094, B:16:0x002a, B:24:0x0050, B:19:0x0031, B:21:0x0039), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0086 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:27:0x006e, B:29:0x0073, B:31:0x0079, B:43:0x0099, B:38:0x0086, B:40:0x008e, B:42:0x0094, B:16:0x002a, B:24:0x0050, B:19:0x0031, B:21:0x0039), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008e A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:27:0x006e, B:29:0x0073, B:31:0x0079, B:43:0x0099, B:38:0x0086, B:40:0x008e, B:42:0x0094, B:16:0x002a, B:24:0x0050, B:19:0x0031, B:21:0x0039), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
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
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.isActive()) {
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
                    solvedProblem2 = solvedProblem;
                    answerAttemptEntity = (AnswerAttemptEntity) obj;
                    if (answerAttemptEntity != null) {
                        AppResolveDetailViewModelV3 solveVMV3 = App.INSTANCE.getSolveVMV3();
                        if (solvedProblem2 != null) {
                            language = solvedProblem2.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = solveVMV3.getSolveLanguage(language);
                    } else {
                        AppResolveDetailViewModelV3 solveVMV4 = App.INSTANCE.getSolveVMV3();
                        if (solvedProblem2 != null) {
                            language = solvedProblem2.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = solveVMV4.getSolveLanguage(language);
                    }
                    String str = solveLanguage;
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(this.this$0, solvedProblem2, this.$titleContent, this.$contentText, str, this.$act, null);
                    this.L$0 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                solvedProblem = (SolvedProblem) obj;
                AnswerAttemptDao answerAttemptDao2 = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String strA1 = this.this$0.A0();
                this.L$0 = solvedProblem;
                this.label = 2;
                obj = answerAttemptDao2.getByAnswerId(strA1, this);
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
                String str2 = solveLanguage;
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, solvedProblem2, this.$titleContent, this.$contentText, str2, this.$act, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 2) {
                solvedProblem = (SolvedProblem) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblem2 = solvedProblem;
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                if (answerAttemptEntity != null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                    AppResolveDetailViewModelV3 solveVMV7 = App.INSTANCE.getSolveVMV3();
                    if (solvedProblem2 != null) {
                        language = solvedProblem2.getLanguage();
                    } else {
                        language = null;
                    }
                    solveLanguage = solveVMV7.getSolveLanguage(language);
                } else {
                    if (solveLanguage.length() <= 0) {
                        solveLanguage = null;
                    }
                    if (solveLanguage == null) {
                        AppResolveDetailViewModelV3 solveVMV8 = App.INSTANCE.getSolveVMV3();
                        if (solvedProblem2 != null) {
                            language = solvedProblem2.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = solveVMV8.getSolveLanguage(language);
                    }
                }
                String str3 = solveLanguage;
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, solvedProblem2, this.$titleContent, this.$contentText, str3, this.$act, null);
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
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "Step追问失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
