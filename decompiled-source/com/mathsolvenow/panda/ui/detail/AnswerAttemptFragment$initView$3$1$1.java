package com.mathsolvenow.panda.ui.detail;

import androidx.fragment.app.FragmentActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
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

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$3$1$1", f = "AnswerAttemptFragment.kt", i = {}, l = {330, 334}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragment.kt\ncom/mathsolvenow/panda/ui/detail/AnswerAttemptFragment$initView$3$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2298:1\n1#2:2299\n*E\n"})
public final class AnswerAttemptFragment$initView$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $act;
    int label;
    final /* synthetic */ AnswerAttemptFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$3$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initView$3$1$1$1", f = "AnswerAttemptFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $act;
        final /* synthetic */ String $solveLanguage;
        int label;
        final /* synthetic */ AnswerAttemptFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragment answerAttemptFragment, String str, FragmentActivity fragmentActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragment;
            this.$solveLanguage = str;
            this.$act = fragmentActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$solveLanguage, this.$act, continuation);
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
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Bottom_send, this.this$0.K0());
            String strI0 = this.this$0.I0();
            App.Companion companion = App.INSTANCE;
            SolvedProblem solvedProblem = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            String str = (solvedProblem == null || (questionText = solvedProblem.getQuestionText()) == null) ? "" : questionText;
            SolvedProblem solvedProblem2 = (SolvedProblem) companion.getAppResolveDetailViewModelV2().getSolvedProblem().getValue();
            SolveAskActivity.INSTANCE.start(this.$act, new AskIntentData(1, strI0, str, (solvedProblem2 == null || (solvelyTime = solvedProblem2.getSolvelyTime()) == null) ? "" : solvelyTime, this.this$0.F0(), this.this$0.J0(), null, false, null, null, null, this.$solveLanguage, null, false, 14144, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragment$initView$3$1$1(AnswerAttemptFragment answerAttemptFragment, FragmentActivity fragmentActivity, Continuation<? super AnswerAttemptFragment$initView$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragment;
        this.$act = fragmentActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragment$initView$3$1$1(this.this$0, this.$act, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000e, B:12:0x001d, B:18:0x003d, B:20:0x0042, B:22:0x0048, B:28:0x005c, B:27:0x0052, B:15:0x0024), top: B:34:0x0008 }] */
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
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, solveLanguage, this.$act, null);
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
