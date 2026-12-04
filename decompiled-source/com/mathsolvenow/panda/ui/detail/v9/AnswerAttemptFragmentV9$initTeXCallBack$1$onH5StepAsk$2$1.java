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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {1075, 1076, 1079}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1#2:3508\n*E\n"})
public final class AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $act;
    final /* synthetic */ String $stepContent;
    final /* synthetic */ String $stepTitle;
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $act;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ String $solveLanguage;
        final /* synthetic */ String $stepContent;
        final /* synthetic */ String $stepTitle;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, FragmentActivity fragmentActivity, SolvedProblem solvedProblem, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$act = fragmentActivity;
            this.$problem = solvedProblem;
            this.$stepTitle = str;
            this.$stepContent = str2;
            this.$solveLanguage = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$act, this.$problem, this.$stepTitle, this.$stepContent, this.$solveLanguage, continuation);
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
            ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
            thirdPartyModelUsageTracker.recordFollowupUsage(this.this$0.H0(), thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Step_Clicked, this.this$0.I0());
            SolveAskActivity.Companion companion = SolveAskActivity.INSTANCE;
            FragmentActivity fragmentActivity = this.$act;
            String strH0 = this.this$0.H0();
            SolvedProblem solvedProblem = this.$problem;
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = this.$problem;
            String str2 = (solvedProblem2 == null || (solvelyTime = solvedProblem2.getSolvelyTime()) == null) ? "" : solvelyTime;
            String strA0 = this.this$0.A0();
            int iB0 = this.this$0.B0();
            String str3 = this.$stepTitle;
            String str4 = str3 == null ? "" : str3;
            String str5 = this.$stepContent;
            companion.start(fragmentActivity, new AskIntentData(0, strH0, str, str2, iB0, strA0, "", true, str4, str5 == null ? "" : str5, null, this.$solveLanguage, null, false, 13312, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, FragmentActivity fragmentActivity, String str, String str2, Continuation<? super AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$act = fragmentActivity;
        this.$stepTitle = str;
        this.$stepContent = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1(this.this$0, this.$act, this.$stepTitle, this.$stepContent, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:25:0x0066, B:27:0x006b, B:29:0x0071, B:41:0x0091, B:36:0x007e, B:38:0x0086, B:40:0x008c, B:16:0x002a, B:22:0x0048, B:19:0x0031), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0086 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:14:0x0025, B:25:0x0066, B:27:0x006b, B:29:0x0071, B:41:0x0091, B:36:0x007e, B:38:0x0086, B:40:0x008c, B:16:0x002a, B:22:0x0048, B:19:0x0031), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[RETURN] */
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
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$act, solvedProblem2, this.$stepTitle, this.$stepContent, str, null);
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
            anonymousClass1 = new AnonymousClass1(this.this$0, this.$act, solvedProblem2, this.$stepTitle, this.$stepContent, str2, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "H5 step 追问失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
