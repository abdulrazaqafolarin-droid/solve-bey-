package com.mathsolvenow.panda.app.service;

import android.app.Activity;
import android.content.Context;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.config.StreamConfig;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.bean.RefreshReason;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.SolveyDetailActivity;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.main.MainActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PushNavigationHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/app/service/PushNavigationHandler;", "", "<init>", "()V", "handleClickEvent", "", "context", "Landroid/content/Context;", "message", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "reason", "Lcom/mathsolvenow/panda/data/model/bean/RefreshReason;", "openVisualAnnotationFromBanner", "activity", "Landroid/app/Activity;", "payload", "Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "openQuestionFromVideoBanner", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushNavigationHandler {

    @NotNull
    public static final PushNavigationHandler INSTANCE = new PushNavigationHandler();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.PushNavigationHandler$handleClickEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: PushNavigationHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.PushNavigationHandler$handleClickEvent$1", f = "PushNavigationHandler.kt", i = {1, 2}, l = {48, 49, 51}, m = "invokeSuspend", n = {"solvedProblem", "attempts"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Context $context;
        final /* synthetic */ JPushMessageBean $message;
        final /* synthetic */ RefreshReason $reason;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.PushNavigationHandler$handleClickEvent$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PushNavigationHandler.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.service.PushNavigationHandler$handleClickEvent$1$1", f = "PushNavigationHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $isV9;
            final /* synthetic */ JPushMessageBean $message;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00271(Activity activity, boolean z, JPushMessageBean jPushMessageBean, Context context, Continuation<? super C00271> continuation) {
                super(2, continuation);
                this.$activity = activity;
                this.$isV9 = z;
                this.$message = jPushMessageBean;
                this.$context = context;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00271(this.$activity, this.$isV9, this.$message, this.$context, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Activity activity = this.$activity;
                if (activity == null) {
                    MainActivity.INSTANCE.start(this.$context, Boxing.boxInt(1));
                } else if (this.$isV9) {
                    SolveyStreamDetailActivityV9.INSTANCE.launchFromHistory(activity, this.$message.getExtras().getQuestionId());
                } else {
                    SolveyStreamDetailActivityV2.INSTANCE.toSolveyStreamDetailActivity(activity, this.$message.getExtras().getQuestionId(), "push");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(JPushMessageBean jPushMessageBean, RefreshReason refreshReason, Activity activity, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = jPushMessageBean;
            this.$reason = refreshReason;
            this.$activity = activity;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, this.$reason, this.$activity, this.$context, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        /* JADX WARN: Code duplicated, block: B:21:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x008c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0094  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
        public final Object invokeSuspend(Object obj) {
            SolvedProblem solvedProblem;
            List list;
            String apiVersion;
            MainCoroutineDispatcher main;
            C00271 c00271;
            List list2;
            AnswerAttemptEntity answerAttemptEntity;
            String answerId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    solvedProblem = (SolvedProblem) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = (List) obj;
                    if (solvedProblem != null) {
                        apiVersion = solvedProblem.getApiVersion();
                    } else {
                        apiVersion = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(apiVersion, "v9");
                    main = Dispatchers.getMain();
                    c00271 = new C00271(this.$activity, zAreEqual, this.$message, this.$context, null);
                    this.L$0 = list;
                    this.label = 3;
                    if (BuildersKt.withContext(main, c00271, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (this.$reason == RefreshReason.CHEMISTRY_DRAWING) {
                    FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                    Pair pair = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$message.getExtras().getQuestionId());
                    answerAttemptEntity = (AnswerAttemptEntity) CollectionsKt.lastOrNull(list2);
                    if (answerAttemptEntity != null || (answerId = answerAttemptEntity.getAnswerId()) == null) {
                        answerId = "";
                    }
                    firebaseLogger.logEvent(FirebaseEvent.chem_structure_banner_tap, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("answerId", answerId)}));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            JPushSolveDataRepository jPushSolveDataRepository = JPushSolveDataRepository.INSTANCE;
            String questionId = this.$message.getExtras().getQuestionId();
            this.label = 1;
            obj = jPushSolveDataRepository.getProblem(questionId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = (SolvedProblem) obj;
            JPushSolveDataRepository jPushSolveDataRepository2 = JPushSolveDataRepository.INSTANCE;
            String questionId2 = this.$message.getExtras().getQuestionId();
            this.L$0 = solvedProblem;
            this.label = 2;
            obj = jPushSolveDataRepository2.loadAttempts(questionId2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = (List) obj;
            if (solvedProblem != null) {
                apiVersion = solvedProblem.getApiVersion();
            } else {
                apiVersion = null;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(apiVersion, "v9");
            main = Dispatchers.getMain();
            c00271 = new C00271(this.$activity, zAreEqual2, this.$message, this.$context, null);
            this.L$0 = list;
            this.label = 3;
            if (BuildersKt.withContext(main, c00271, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
            if (this.$reason == RefreshReason.CHEMISTRY_DRAWING) {
                FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                Pair pair2 = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$message.getExtras().getQuestionId());
                answerAttemptEntity = (AnswerAttemptEntity) CollectionsKt.lastOrNull(list2);
                if (answerAttemptEntity != null) {
                    answerId = "";
                } else {
                    answerId = "";
                }
                firebaseLogger2.logEvent(FirebaseEvent.chem_structure_banner_tap, MapsKt.mapOf(new Pair[]{pair2, TuplesKt.to("answerId", answerId)}));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.PushNavigationHandler$openQuestionFromVideoBanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: PushNavigationHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.PushNavigationHandler$openQuestionFromVideoBanner$1", f = "PushNavigationHandler.kt", i = {}, l = {106, 108}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ JPushMessageBean $message;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.PushNavigationHandler$openQuestionFromVideoBanner$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PushNavigationHandler.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.service.PushNavigationHandler$openQuestionFromVideoBanner$1$1", f = "PushNavigationHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ boolean $isV9;
            final /* synthetic */ JPushMessageBean $message;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00281(boolean z, Activity activity, JPushMessageBean jPushMessageBean, Continuation<? super C00281> continuation) {
                super(2, continuation);
                this.$isV9 = z;
                this.$activity = activity;
                this.$message = jPushMessageBean;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00281(this.$isV9, this.$activity, this.$message, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$isV9) {
                    SolveyStreamDetailActivityV9.INSTANCE.launchFromHistory(this.$activity, this.$message.getExtras().getQuestionId());
                } else {
                    SolveyStreamDetailActivityV2.INSTANCE.toSolveyStreamDetailActivity(this.$activity, this.$message.getExtras().getQuestionId(), "push");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(JPushMessageBean jPushMessageBean, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = jPushMessageBean;
            this.$activity = activity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, this.$activity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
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
            JPushSolveDataRepository jPushSolveDataRepository = JPushSolveDataRepository.INSTANCE;
            String questionId = this.$message.getExtras().getQuestionId();
            this.label = 1;
            obj = jPushSolveDataRepository.getProblem(questionId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            boolean zAreEqual = Intrinsics.areEqual(solvedProblem != null ? solvedProblem.getApiVersion() : null, "v9");
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C00281 c00281 = new C00281(zAreEqual, this.$activity, this.$message, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c00281, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void handleClickEvent$default(PushNavigationHandler pushNavigationHandler, Context context, JPushMessageBean jPushMessageBean, RefreshReason refreshReason, int i, Object obj) {
        if ((i & 4) != 0) {
            refreshReason = null;
        }
        pushNavigationHandler.handleClickEvent(context, jPushMessageBean, refreshReason);
    }

    public final void handleClickEvent(@NotNull Context context, @NotNull JPushMessageBean message, @Nullable RefreshReason reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (message.getExtras().getMessageType() != CustomMessageType.solve.getValue() && message.getExtras().getMessageType() != CustomMessageType.refreshData.getValue()) {
            if (message.getExtras().getMessageType() == CustomMessageType.aitutor.getValue()) {
                MainActivity.INSTANCE.start(context, 2);
            }
        } else {
            if (message.getExtras().getRequestStatus() != SolvedProblemStatus.SUCCESS.getValue()) {
                MainActivity.INSTANCE.start(context, 1);
                return;
            }
            if (StreamConfig.INSTANCE.isUseStream()) {
                if ((activity instanceof SolveyStreamDetailActivityV2) || (activity instanceof SolveyStreamDetailActivityV9)) {
                    return;
                }
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(message, reason, activity, context, null), 3, (Object) null);
                return;
            }
            if (activity != null) {
                SolveyDetailActivity.INSTANCE.toSolveyDetailActivity(activity, message.getExtras().getQuestionId(), "push");
            } else {
                MainActivity.INSTANCE.start(context, 1);
            }
        }
    }

    public final void openQuestionFromVideoBanner(@NotNull Activity activity, @NotNull JPushMessageBean message) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        if ((activity instanceof SolveyStreamDetailActivityV2) || (activity instanceof SolveyStreamDetailActivityV9)) {
            return;
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(message, activity, null), 3, (Object) null);
    }

    public final void openVisualAnnotationFromBanner(@NotNull Activity activity, @NotNull VisualAnnotationBannerPayload payload) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payload, "payload");
        activity.startActivity(VisualAnnotationFullscreenActivity.INSTANCE.createIntent(activity, payload.getImagePath(), payload.getAnnotationsJson(), payload.getQuestionId(), payload.getAnswerId(), payload.getInitialAnnotationId()));
    }
}
