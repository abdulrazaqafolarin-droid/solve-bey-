package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2", f = "AnswerAttemptFragment.kt", i = {}, l = {237, 241}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragment.kt\ncom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2298:1\n1#2:2299\n*E\n"})
public final class AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentText;
    final /* synthetic */ String $titleContent;
    int label;
    final /* synthetic */ AnswerAttemptFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2$1", f = "AnswerAttemptFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contentText;
        final /* synthetic */ String $solveLanguage;
        final /* synthetic */ String $titleContent;
        int label;
        final /* synthetic */ AnswerAttemptFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragment answerAttemptFragment, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragment;
            this.$titleContent = str;
            this.$contentText = str2;
            this.$solveLanguage = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$titleContent, this.$contentText, this.$solveLanguage, continuation);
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
            String strI0 = this.this$0.I0();
            App.Companion companion = App.INSTANCE;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str2 = (solvedProblem2 == null || (solvelyTime = solvedProblem2.getSolvelyTime()) == null) ? "" : solvelyTime;
            String strJ0 = this.this$0.J0();
            int iF0 = this.this$0.F0();
            String str3 = this.$titleContent;
            AskIntentData askIntentData = new AskIntentData(0, strI0, str, str2, iF0, strJ0, "", true, str3 == null ? "" : str3, this.$contentText, Boxing.boxInt(0), this.$solveLanguage, null, false, 12288, null);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Step_Clicked, this.this$0.K0());
            Context activity = this.this$0.getActivity();
            if (activity != null) {
                AnswerAttemptFragment answerAttemptFragment = this.this$0;
                ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
                thirdPartyModelUsageTracker.recordFollowupUsage(answerAttemptFragment.I0(), thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
                SolveAskActivity.INSTANCE.start(activity, askIntentData);
            }
            if (this.this$0.isDone) {
                this.this$0.isHaveAsk = true;
                this.this$0.q1();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2(AnswerAttemptFragment answerAttemptFragment, String str, String str2, Continuation<? super AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragment;
        this.$titleContent = str;
        this.$contentText = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragment$initView$1$1$1$1$onStepAskClick$1$2(this.this$0, this.$titleContent, this.$contentText, continuation);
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
            String strJ0 = this.this$0.J0();
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(strJ0, this);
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
            String str = solveLanguage;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$titleContent, this.$contentText, str, null);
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
