package com.mathsolvenow.panda.ui.ocr.v9;

import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$startSolveInternal$1", f = "OcrActivityV9ViewModel.kt", i = {0, 1}, l = {216, 242, 244}, m = "invokeSuspend", n = {"renderProtocol", "curAnswerAIType"}, s = {"L$0", "L$0"})
public final class OcrActivityV9ViewModel$startSolveInternal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $imagePath;
    final /* synthetic */ String $questionId;
    final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
    final /* synthetic */ long $timestamp;
    Object L$0;
    int label;
    final /* synthetic */ OcrActivityV9ViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$startSolveInternal$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$startSolveInternal$1$1", f = "OcrActivityV9ViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $curAnswerAIType;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ String $questionId;
        final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
        int label;
        final /* synthetic */ OcrActivityV9ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OcrActivityV9ViewModel ocrActivityV9ViewModel, String str, String str2, String str3, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = ocrActivityV9ViewModel;
            this.$questionId = str;
            this.$answerId = str2;
            this.$curAnswerAIType = str3;
            this.$solveViewModel = appResolveDetailViewModelV3;
            this.$imagePath = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$questionId, this.$answerId, this.$curAnswerAIType, this.$solveViewModel, this.$imagePath, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getFromScan()) {
                this.this$0.getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.analyzing));
            }
            this.$solveViewModel.streamSolveV9Data(this.$imagePath, null, this.this$0.buildRequestBean(this.$questionId, this.$answerId, this.$curAnswerAIType));
            this.this$0.startObserveSolveEventsBase(this.$solveViewModel, this.$answerId);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrActivityV9ViewModel$startSolveInternal$1(OcrActivityV9ViewModel ocrActivityV9ViewModel, String str, String str2, long j, String str3, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, Continuation<? super OcrActivityV9ViewModel$startSolveInternal$1> continuation) {
        super(2, continuation);
        this.this$0 = ocrActivityV9ViewModel;
        this.$questionId = str;
        this.$imagePath = str2;
        this.$timestamp = j;
        this.$answerId = str3;
        this.$solveViewModel = appResolveDetailViewModelV3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OcrActivityV9ViewModel$startSolveInternal$1(this.this$0, this.$questionId, this.$imagePath, this.$timestamp, this.$answerId, this.$solveViewModel, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0153 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        String strRenderProtocolForNewSolve;
        String value;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    strRenderProtocolForNewSolve = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    value = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    String str = value;
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$questionId, this.$answerId, str, this.$solveViewModel, this.$imagePath, null);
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
            strRenderProtocolForNewSolve = SolveAIModelConfig.INSTANCE.renderProtocolForNewSolve();
            this.this$0.setCurrentRenderProtocol(strRenderProtocolForNewSolve);
            SolvedProblem solvedProblem = new SolvedProblem(this.$questionId, null, this.$imagePath, Boxing.boxLong(this.$timestamp), null, null, null, null, Boxing.boxInt(-1), Boxing.boxBoolean(true), null, null, null, Boxing.boxBoolean(true), null, null, null, null, null, null, null, null, "v9", null, null, null, null, null, null, strRenderProtocolForNewSolve, null, null, null, null, null, -541074190, 7, null);
            SolveyRepository solvedProblemRepository = this.this$0.getSolvedProblemRepository();
            this.L$0 = strRenderProtocolForNewSolve;
            this.label = 1;
            if (solvedProblemRepository.save(solvedProblem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (CacheUtil.INSTANCE.isPlusUser()) {
                SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
                value = solveAIModelConfig.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), solveAIModelConfig.shouldEnableMultiModelForRenderProtocol(strRenderProtocolForNewSolve));
            } else {
                value = MoreAIType.Solvely.getValue();
            }
            String str2 = this.$questionId;
            String str3 = this.$answerId;
            long j = this.$timestamp;
            AnswerAttemptEntity answerAttemptEntity = new AnswerAttemptEntity(0L, str2, str3, null, 0, 1, 0, null, "", null, null, null, null, null, value, j, j, null, 1, 0, null, null, false, null, null, null, 66207369, null);
            AnswerAttemptDao answerAttemptDao = this.this$0.getAnswerAttemptDao();
            this.L$0 = value;
            this.label = 2;
            if (answerAttemptDao.insertAttempt(answerAttemptEntity, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str4 = value;
            main = Dispatchers.getMain();
            anonymousClass1 = new AnonymousClass1(this.this$0, this.$questionId, this.$answerId, str4, this.$solveViewModel, this.$imagePath, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e) {
            OcrActivityV9ViewModel ocrActivityV9ViewModel = this.this$0;
            SolveDetailV9Event.ErrorEvent.ErrorType errorType = SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ocrActivityV9ViewModel.p(errorType, message);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
