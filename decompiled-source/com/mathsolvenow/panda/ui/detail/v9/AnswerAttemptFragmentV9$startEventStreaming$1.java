package com.mathsolvenow.panda.ui.detail.v9;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.json.JSONException;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startEventStreaming$1", f = "AnswerAttemptFragmentV9.kt", i = {0, 1}, l = {489, 490, 494}, m = "invokeSuspend", n = {"database", "attempt"}, s = {"L$0", "L$0"})
public final class AnswerAttemptFragmentV9$startEventStreaming$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startEventStreaming$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startEventStreaming$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnswerAttemptEntity $attempt;
        final /* synthetic */ boolean $isStreaming;
        final /* synthetic */ String $renderProtocol;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startEventStreaming$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$startEventStreaming$1$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AnswerAttemptFragmentV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00391(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super C00391> continuation) {
                super(2, continuation);
                this.this$0 = answerAttemptFragmentV9;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00391(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<SolveDetailV9Event> flowObserveAnswerEvents = App.INSTANCE.getSolveVMV3().observeAnswerEvents(this.this$0.A0());
                    final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9.startEventStreaming.1.1.1.1
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object emit(SolveDetailV9Event solveDetailV9Event, Continuation<? super Unit> continuation) throws JSONException, NoWhenBranchMatchedException {
                            if (!answerAttemptFragmentV9.isActive() || answerAttemptFragmentV9.getView() == null) {
                                return Unit.INSTANCE;
                            }
                            LogUtils.INSTANCE.debugInfo(answerAttemptFragmentV9.TAG, "收到V9事件: " + solveDetailV9Event.getClass().getSimpleName() + ", answerId=" + answerAttemptFragmentV9.A0() + ", isLast=" + answerAttemptFragmentV9.p1());
                            answerAttemptFragmentV9.a1(solveDetailV9Event);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowObserveAnswerEvents.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, boolean z, AnswerAttemptEntity answerAttemptEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$renderProtocol = str;
            this.$isStreaming = z;
            this.$attempt = answerAttemptEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$renderProtocol, this.$isStreaming, this.$attempt, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            this.this$0.currentQuestionRenderProtocol = this.$renderProtocol;
            TeXViewV4 teXViewV4 = this.this$0.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.resetBottomState();
            }
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(this.this$0.TAG, "重置WebView滑动到底部状态");
            if (!this.$isStreaming && !this.this$0.p1()) {
                logUtils.debugInfo(this.this$0.TAG, "非流式状态且非最后一页，不监听新事件: answerId=" + this.this$0.A0() + ", isLast=" + this.this$0.p1());
                return Unit.INSTANCE;
            }
            AnswerAttemptEntity answerAttemptEntity = this.$attempt;
            if (answerAttemptEntity != null && answerAttemptEntity.getStatus() == SolvedProblemStatus.FAIL.getValue()) {
                this.this$0.b2();
            }
            Job job = this.this$0.eventStreamJob;
            if (job != null && job.isActive()) {
                logUtils.debugInfo(this.this$0.TAG, "事件流监听已存在且活跃，跳过重新创建: answerId=" + this.this$0.A0() + ", isLast=" + this.this$0.p1());
                return Unit.INSTANCE;
            }
            logUtils.debugInfo(this.this$0.TAG, "事件流监听，没有活跃的job, 开始创建新的job: answerId=" + this.this$0.A0() + ", isLast=" + this.this$0.p1() + ", isStreaming=" + this.$isStreaming);
            Job job2 = this.this$0.eventStreamJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.e2();
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
            LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            answerAttemptFragmentV9.eventStreamJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00391(this.this$0, null), 3, (Object) null);
            logUtils.debugInfo(this.this$0.TAG, "开始监听V9事件流: answerId=" + this.this$0.A0() + ", isLast=" + this.this$0.p1() + ", isStreaming=" + this.$isStreaming);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$startEventStreaming$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$startEventStreaming$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$startEventStreaming$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        AppDatabase database;
        AnswerAttemptEntity answerAttemptEntity;
        SolvedProblem solvedProblem;
        String questionRenderProtocol;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                database = (AppDatabase) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                answerAttemptEntity = answerAttemptEntity2;
                solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null || (questionRenderProtocol = solvedProblem.getQuestionRenderProtocol()) == null) {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str = questionRenderProtocol;
                if (answerAttemptEntity != null && SetsKt.setOf(Boxing.boxInt(SolvedProblemStatus.SUCCESS.getValue())).contains(Boxing.boxInt(answerAttemptEntity.getStatus()))) {
                    z = false;
                }
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, str, z, answerAttemptEntity, null);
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
        if (!this.this$0.isActive()) {
            return Unit.INSTANCE;
        }
        database = AppDatabase.INSTANCE.getDatabase();
        AnswerAttemptDao answerAttemptDao = database.answerAttemptDao();
        String strA0 = this.this$0.A0();
        this.L$0 = database;
        this.label = 1;
        obj = answerAttemptDao.getByAnswerId(strA0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        AnswerAttemptEntity answerAttemptEntity3 = (AnswerAttemptEntity) obj;
        SolvedProblemDao solvedProblemDao = database.solvedProblemDao();
        String strH0 = this.this$0.H0();
        this.L$0 = answerAttemptEntity3;
        this.label = 2;
        Object byQuestionId = solvedProblemDao.getByQuestionId(strH0, this);
        if (byQuestionId == coroutine_suspended) {
            return coroutine_suspended;
        }
        answerAttemptEntity = answerAttemptEntity3;
        obj = byQuestionId;
        solvedProblem = (SolvedProblem) obj;
        if (solvedProblem != null) {
            questionRenderProtocol = RenderProtocol.LEGACY_V4;
        } else {
            questionRenderProtocol = RenderProtocol.LEGACY_V4;
        }
        String str2 = questionRenderProtocol;
        if (answerAttemptEntity != null) {
            z = false;
        }
        main = Dispatchers.getMain();
        anonymousClass1 = new AnonymousClass1(this.this$0, str2, z, answerAttemptEntity, null);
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
