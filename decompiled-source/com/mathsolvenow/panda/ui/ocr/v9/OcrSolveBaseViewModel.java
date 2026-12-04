package com.mathsolvenow.panda.ui.ocr.v9;

import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Adjust;
import com.blankj.utilcode.util.LanguageUtils;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.data.model.bean.OcrErrorCode;
import com.mathsolvenow.panda.data.model.bean.QuestionCompleteStatus;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mathsolvenow.panda.ui.detail.v9.SolveV9RequestBean;
import com.mathsolvenow.panda.ui.detail.v9.render.route.CompatRenderRouteConfig;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J0\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0004H$¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H$¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H$¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010'J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010'J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u0002002\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\u0015J!\u00107\u001a\u00020\u00062\b\b\u0002\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0004H\u0004¢\u0006\u0004\b7\u00108J!\u00109\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b9\u0010:J+\u0010;\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0014¢\u0006\u0004\b=\u0010\u0003R\u001a\u0010?\u001a\u00020>8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u0010QR$\u0010S\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010\u0015\"\u0004\bV\u0010\bR$\u0010W\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u0010T\u001a\u0004\bX\u0010\u0015\"\u0004\bY\u0010\bR$\u0010Z\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010\u0015\"\u0004\b\\\u0010\bR\"\u0010]\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b]\u0010T\u001a\u0004\b^\u0010\u0015\"\u0004\b_\u0010\bR$\u0010a\u001a\u0004\u0018\u00010`8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006g"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrSolveBaseViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "status", "", "i", "(Ljava/lang/String;)V", "j", "g", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "imagePath", CampaignEx.JSON_KEY_AD_K, "(Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrimaryImagePath", "()Ljava/lang/String;", "questionText", "", "suggestions", "emitFuzzyEditorEvent", "(Ljava/lang/String;Ljava/util/List;)V", "emitSupplementSheetEvent", "emitOcrFailEvent", "", "shouldHandleFineGrainedOcrError", "()Z", "shouldWaitForQuestionType", "", "ocrErrorCode", "handleFineGrainedOcrError", "(Ljava/lang/Integer;)V", "editedText", "retryWithFuzzyQuestion", "(Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;Ljava/lang/String;)V", "instructions", "resumeWithInstructions", "startObserveSolveEventsBase", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "onSolveEventFromBase", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", "curAnswerAIType", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "buildRequestBean", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "getCurrentAnswerDisplayModel", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "error", "errorMsg", "handleOcrFail", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;Ljava/lang/String;)V", "deleteCurrentOcrData", "(Ljava/lang/String;Ljava/lang/String;)V", "reportSolveFail", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;Ljava/lang/String;Ljava/lang/String;)V", "onCleared", "Lcom/mathsolvenow/panda/data/AppDatabase;", "database", "Lcom/mathsolvenow/panda/data/AppDatabase;", "getDatabase", "()Lcom/mathsolvenow/panda/data/AppDatabase;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "solvedProblemRepository$delegate", "Lkotlin/Lazy;", "getSolvedProblemRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "solvedProblemRepository", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "answerAttemptDao$delegate", "getAnswerAttemptDao", "()Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "answerAttemptDao", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepository$delegate", "getAnswerAttemptRepository", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepository", "currentQuestionId", "Ljava/lang/String;", "getCurrentQuestionId", "setCurrentQuestionId", "currentAnswerId", "getCurrentAnswerId", "setCurrentAnswerId", "currentQuestionText", "getCurrentQuestionText", "setCurrentQuestionText", "currentRenderProtocol", "getCurrentRenderProtocol", "setCurrentRenderProtocol", "Lkotlinx/coroutines/Job;", "solveEventJob", "Lkotlinx/coroutines/Job;", "getSolveEventJob", "()Lkotlinx/coroutines/Job;", "setSolveEventJob", "(Lkotlinx/coroutines/Job;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrSolveBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrSolveBaseViewModel.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrSolveBaseViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n1#2:437\n*E\n"})
public abstract class OcrSolveBaseViewModel extends BaseViewModel {

    @Nullable
    private String currentAnswerId;

    @Nullable
    private String currentQuestionId;

    @Nullable
    private String currentQuestionText;

    @Nullable
    private Job solveEventJob;

    @NotNull
    private final AppDatabase database = AppDatabase.INSTANCE.getDatabase();

    /* JADX INFO: renamed from: solvedProblemRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy solvedProblemRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.e0
        public final Object invoke() {
            return OcrSolveBaseViewModel.l(this.a);
        }
    });

    /* JADX INFO: renamed from: answerAttemptDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy answerAttemptDao = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.f0
        public final Object invoke() {
            return OcrSolveBaseViewModel.e(this.a);
        }
    });

    /* JADX INFO: renamed from: answerAttemptRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy answerAttemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.g0
        public final Object invoke() {
            return OcrSolveBaseViewModel.f(this.a);
        }
    });

    @NotNull
    private String currentRenderProtocol = RenderProtocol.LEGACY_V4;

    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OcrErrorCode.values().length];
            try {
                iArr[OcrErrorCode.FUZZY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OcrErrorCode.INCOMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$deleteCurrentOcrData$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$deleteCurrentOcrData$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {410, 411, 413}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass1(this.$questionId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AnswerAttemptRepository answerAttemptRepository;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        answerAttemptRepository = OcrSolveBaseViewModel.this.getAnswerAttemptRepository();
                        str = this.$questionId;
                        this.label = 3;
                        if (answerAttemptRepository.deleteByQuestionId(str, this) == coroutine_suspended) {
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
                SolveyRepository solvedProblemRepository = OcrSolveBaseViewModel.this.getSolvedProblemRepository();
                String str2 = this.$questionId;
                this.label = 1;
                obj = solvedProblemRepository.getByQuestionId(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SolvedProblem solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null) {
                    SolveyRepository solvedProblemRepository2 = OcrSolveBaseViewModel.this.getSolvedProblemRepository();
                    this.label = 2;
                    if (solvedProblemRepository2.delete(solvedProblem, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                answerAttemptRepository = OcrSolveBaseViewModel.this.getAnswerAttemptRepository();
                str = this.$questionId;
                this.label = 3;
                if (answerAttemptRepository.deleteByQuestionId(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("OcrSolveBaseViewModel", "删除失败数据时出错: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$handleFineGrainedOcrError$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$handleFineGrainedOcrError$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OcrSolveBaseViewModel.this.emitSupplementSheetEvent();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$handleFineGrainedOcrError$2, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$handleFineGrainedOcrError$2", f = "OcrSolveBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OcrSolveBaseViewModel.this.emitOcrFailEvent();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$resumeWithInstructions$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$resumeWithInstructions$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OcrSolveBaseViewModel.this.emitOcrFailEvent();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$resumeWithInstructions$2, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$resumeWithInstructions$2", f = "OcrSolveBaseViewModel.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ String $questionId;
        final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$solveViewModel = appResolveDetailViewModelV3;
            this.$questionId = str;
            this.$answerId = str2;
            this.$imagePath = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass2(this.$solveViewModel, this.$questionId, this.$answerId, this.$imagePath, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OcrSolveBaseViewModel ocrSolveBaseViewModel = OcrSolveBaseViewModel.this;
                AppResolveDetailViewModelV3 appResolveDetailViewModelV3 = this.$solveViewModel;
                String str = this.$questionId;
                String str2 = this.$answerId;
                String str3 = this.$imagePath;
                this.label = 1;
                if (ocrSolveBaseViewModel.k(appResolveDetailViewModelV3, str, str2, str3, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$retryWithFuzzyQuestion$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$retryWithFuzzyQuestion$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OcrSolveBaseViewModel.this.emitOcrFailEvent();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$retryWithFuzzyQuestion$2, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$retryWithFuzzyQuestion$2", f = "OcrSolveBaseViewModel.kt", i = {}, l = {199, 206, 211, 215}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ String $normalizedText;
        final /* synthetic */ String $questionId;
        final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$retryWithFuzzyQuestion$2$WhenMappings */
        /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuestionCompleteStatus.values().length];
                try {
                    iArr[QuestionCompleteStatus.COMPLETE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[QuestionCompleteStatus.INCOMPLETE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[QuestionCompleteStatus.FUZZY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str2, String str3, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$normalizedText = str;
            this.$solveViewModel = appResolveDetailViewModelV3;
            this.$questionId = str2;
            this.$answerId = str3;
            this.$imagePath = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrSolveBaseViewModel.this.new AnonymousClass2(this.$normalizedText, this.$solveViewModel, this.$questionId, this.$answerId, this.$imagePath, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00bd A[Catch: Exception -> 0x0109, TryCatch #0 {Exception -> 0x0109, blocks: (B:8:0x0015, B:30:0x0097, B:32:0x00bd, B:33:0x00c1, B:12:0x0022, B:13:0x0027, B:19:0x0042, B:26:0x0062, B:27:0x007a, B:34:0x00c5, B:37:0x00e7, B:22:0x0054, B:16:0x002e), top: B:43:0x000b }] */
        public final Object invokeSuspend(Object obj) {
            List<String> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        OcrSolveBaseViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
                        OcrSolveBaseViewModel.this.setCurrentQuestionText(this.$normalizedText);
                        OcrSolveBaseViewModel ocrSolveBaseViewModel = OcrSolveBaseViewModel.this;
                        String str = this.$normalizedText;
                        listEmptyList = (List) ((ApiResponse) obj).getData();
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        ocrSolveBaseViewModel.emitFuzzyEditorEvent(str, listEmptyList);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                OcrSolveBaseViewModel$retryWithFuzzyQuestion$2$checkResult$1 ocrSolveBaseViewModel$retryWithFuzzyQuestion$2$checkResult$1 = new OcrSolveBaseViewModel$retryWithFuzzyQuestion$2$checkResult$1(this.$normalizedText, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, ocrSolveBaseViewModel$retryWithFuzzyQuestion$2$checkResult$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                QuestionCompleteStatus questionCompleteStatusFromCode = QuestionCompleteStatus.INSTANCE.fromCode((Integer) ((ApiResponse) obj).getData());
                int i2 = questionCompleteStatusFromCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[questionCompleteStatusFromCode.ordinal()];
                if (i2 == 1) {
                    OcrSolveBaseViewModel.this.j(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    OcrSolveBaseViewModel.this.setCurrentQuestionText(this.$normalizedText);
                    OcrSolveBaseViewModel ocrSolveBaseViewModel2 = OcrSolveBaseViewModel.this;
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV3 = this.$solveViewModel;
                    String str2 = this.$questionId;
                    String str3 = this.$answerId;
                    String str4 = this.$imagePath;
                    this.label = 2;
                    if (ocrSolveBaseViewModel2.k(appResolveDetailViewModelV3, str2, str3, str4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 2) {
                    OcrSolveBaseViewModel.this.j("incomplete");
                    OcrSolveBaseViewModel.this.setCurrentQuestionText(this.$normalizedText);
                    OcrSolveBaseViewModel ocrSolveBaseViewModel3 = OcrSolveBaseViewModel.this;
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV4 = this.$solveViewModel;
                    String str5 = this.$questionId;
                    String str6 = this.$answerId;
                    String str7 = this.$imagePath;
                    this.label = 3;
                    if (ocrSolveBaseViewModel3.k(appResolveDetailViewModelV4, str5, str6, str7, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 != 3) {
                    OcrSolveBaseViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
                    OcrSolveBaseViewModel.this.emitSupplementSheetEvent();
                } else {
                    OcrSolveBaseViewModel.this.j("fuzzy");
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    OcrSolveBaseViewModel$retryWithFuzzyQuestion$2$response$1 ocrSolveBaseViewModel$retryWithFuzzyQuestion$2$response$1 = new OcrSolveBaseViewModel$retryWithFuzzyQuestion$2$response$1(this.$normalizedText, this.$questionId, null);
                    this.label = 4;
                    obj = BuildersKt.withContext(io2, ocrSolveBaseViewModel$retryWithFuzzyQuestion$2$response$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    OcrSolveBaseViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
                    OcrSolveBaseViewModel.this.setCurrentQuestionText(this.$normalizedText);
                    OcrSolveBaseViewModel ocrSolveBaseViewModel4 = OcrSolveBaseViewModel.this;
                    String str8 = this.$normalizedText;
                    listEmptyList = (List) ((ApiResponse) obj).getData();
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    ocrSolveBaseViewModel4.emitFuzzyEditorEvent(str8, listEmptyList);
                }
            } catch (Exception unused) {
                OcrSolveBaseViewModel.this.emitOcrFailEvent();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$startObserveSolveEventsBase$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$startObserveSolveEventsBase$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ AppResolveDetailViewModelV3 $solveViewModel;
        int label;
        final /* synthetic */ OcrSolveBaseViewModel this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$startObserveSolveEventsBase$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$startObserveSolveEventsBase$1$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00561 extends SuspendLambda implements Function2<SolveDetailV9Event, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OcrSolveBaseViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00561(OcrSolveBaseViewModel ocrSolveBaseViewModel, Continuation<? super C00561> continuation) {
                super(2, continuation);
                this.this$0 = ocrSolveBaseViewModel;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SolveDetailV9Event solveDetailV9Event, Continuation<? super Unit> continuation) {
                return create(solveDetailV9Event, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00561 c00561 = new C00561(this.this$0, continuation);
                c00561.L$0 = obj;
                return c00561;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.onSolveEventFromBase((SolveDetailV9Event) this.L$0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, OcrSolveBaseViewModel ocrSolveBaseViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$solveViewModel = appResolveDetailViewModelV3;
            this.$answerId = str;
            this.this$0 = ocrSolveBaseViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$solveViewModel, this.$answerId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<SolveDetailV9Event> flowObserveAnswerEvents = this.$solveViewModel.observeAnswerEvents(this.$answerId);
                C00561 c00561 = new C00561(this.this$0, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowObserveAnswerEvents, c00561, this) == coroutine_suspended) {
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

    public static final AnswerAttemptDao e(OcrSolveBaseViewModel ocrSolveBaseViewModel) {
        return ocrSolveBaseViewModel.database.answerAttemptDao();
    }

    public static final AnswerAttemptRepository f(OcrSolveBaseViewModel ocrSolveBaseViewModel) {
        return new AnswerAttemptRepository(ocrSolveBaseViewModel.getAnswerAttemptDao());
    }

    public static /* synthetic */ void handleOcrFail$default(OcrSolveBaseViewModel ocrSolveBaseViewModel, SolveDetailV9Event.ErrorEvent.ErrorType errorType, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleOcrFail");
        }
        if ((i & 1) != 0) {
            errorType = SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR;
        }
        ocrSolveBaseViewModel.handleOcrFail(errorType, str);
    }

    public static final SolveyRepository l(OcrSolveBaseViewModel ocrSolveBaseViewModel) {
        return new SolveyRepository(ocrSolveBaseViewModel.database.solvedProblemDao());
    }

    @NotNull
    public final SolveV9RequestBean buildRequestBean(@NotNull String questionId, @NotNull String answerId, @NotNull String curAnswerAIType) {
        String preferredSolveLanguage;
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(curAnswerAIType, "curAnswerAIType");
        SolveV9RequestBean solveV9RequestBean = new SolveV9RequestBean(questionId, answerId, (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) == 3 && (preferredSolveLanguage = LanguageUtil.INSTANCE.getPreferredSolveLanguage()) != null && SolveLanguageConfig.INSTANCE.isLanguageSupported(preferredSolveLanguage)) ? preferredSolveLanguage : "", "standard", CacheUtil.INSTANCE.isPlusUser() ? "unlimited" : "ad", null, null, null, null, "false", MoreAIType.INSTANCE.toRealValue(curAnswerAIType), null, null, null, null, LanguageUtil.INSTANCE.getLanguage(), null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, this.currentRenderProtocol, 752096, null);
        String adid = Adjust.getAdid();
        if (adid != null) {
            solveV9RequestBean.setAdid(adid);
        }
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo != null) {
            solveV9RequestBean.setDeviceId(userInfo.getUserId());
        }
        return solveV9RequestBean;
    }

    public final void deleteCurrentOcrData(@Nullable String questionId, @Nullable String answerId) {
        if (questionId == null || questionId.length() == 0) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(questionId, null), 2, (Object) null);
    }

    public abstract void emitFuzzyEditorEvent(@Nullable String questionText, @NotNull List<String> suggestions);

    public abstract void emitOcrFailEvent();

    public abstract void emitSupplementSheetEvent();

    public final void g() {
        String str = this.currentQuestionText;
        String str2 = this.currentQuestionId;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$1(this, null), 3, (Object) null);
        } else {
            getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.analyzing));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2(this, str, str2, null), 3, (Object) null);
        }
    }

    @NotNull
    public final AnswerAttemptDao getAnswerAttemptDao() {
        return (AnswerAttemptDao) this.answerAttemptDao.getValue();
    }

    @NotNull
    public final AnswerAttemptRepository getAnswerAttemptRepository() {
        return (AnswerAttemptRepository) this.answerAttemptRepository.getValue();
    }

    @NotNull
    public final String getCurrentAnswerDisplayModel() {
        if (!CacheUtil.INSTANCE.isPlusUser()) {
            return MoreAIType.Solvely.getValue();
        }
        SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
        return solveAIModelConfig.normalizeRememberedModel(Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue()), solveAIModelConfig.shouldEnableMultiModelForRenderProtocol(this.currentRenderProtocol));
    }

    @Nullable
    public final String getCurrentAnswerId() {
        return this.currentAnswerId;
    }

    @Nullable
    public final String getCurrentQuestionId() {
        return this.currentQuestionId;
    }

    @Nullable
    public final String getCurrentQuestionText() {
        return this.currentQuestionText;
    }

    @NotNull
    public final String getCurrentRenderProtocol() {
        return this.currentRenderProtocol;
    }

    @NotNull
    public final AppDatabase getDatabase() {
        return this.database;
    }

    @Nullable
    /* JADX INFO: renamed from: getPrimaryImagePath */
    public abstract String getFirstCropPath();

    @Nullable
    public final Job getSolveEventJob() {
        return this.solveEventJob;
    }

    @NotNull
    public final SolveyRepository getSolvedProblemRepository() {
        return (SolveyRepository) this.solvedProblemRepository.getValue();
    }

    public final Object h(String str, String str2, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new OcrSolveBaseViewModel$markQuestionResumingStatus$2(this, str2, str, null), continuation);
    }

    public final void handleFineGrainedOcrError(@Nullable Integer ocrErrorCode) {
        OcrErrorCode ocrErrorCodeFromCode = OcrErrorCode.INSTANCE.fromCode(ocrErrorCode);
        int i = ocrErrorCodeFromCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ocrErrorCodeFromCode.ordinal()];
        if (i == 1) {
            i("fuzzy");
            g();
            Unit unit = Unit.INSTANCE;
        } else if (i != 2) {
            getLoadingChange().getDismissDialog().postValue(Boolean.TRUE);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        } else {
            i("incomplete");
            getLoadingChange().getDismissDialog().postValue(Boolean.TRUE);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    public final void handleOcrFail(@NotNull SolveDetailV9Event.ErrorEvent.ErrorType error, @NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String str = error == SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR ? "netError" : "serverError";
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Photograph_OCR_Fail, MapsKt.mapOf(new Pair[]{TuplesKt.to("errorType", str), TuplesKt.to("error", errorMsg)}));
        firebaseLogger.logEvent(FirebaseEvent.Purchase_TryToPurchase, MapsKt.mapOf(new Pair[]{TuplesKt.to("trigger", "Photograph"), TuplesKt.to("PurchaseStatus", "OcrFail")}));
    }

    public final void i(String status) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("status", status);
        String str = this.currentQuestionId;
        if (str == null) {
            str = "";
        }
        Pair pair2 = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str);
        String str2 = this.currentAnswerId;
        firebaseLogger.logEvent(FirebaseEvent.QuestionComplete_CheckResult, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("answerId", str2 != null ? str2 : "")}));
    }

    public final void j(String status) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("status", status);
        String str = this.currentQuestionId;
        if (str == null) {
            str = "";
        }
        Pair pair2 = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, str);
        String str2 = this.currentAnswerId;
        firebaseLogger.logEvent(FirebaseEvent.QuestionEdit_CheckResult, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("answerId", str2 != null ? str2 : "")}));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, String str2, String str3, Continuation<? super Unit> continuation) {
        OcrSolveBaseViewModel$resumeQuestion$1 ocrSolveBaseViewModel$resumeQuestion$1;
        OcrSolveBaseViewModel ocrSolveBaseViewModel;
        String string;
        if (continuation instanceof OcrSolveBaseViewModel$resumeQuestion$1) {
            ocrSolveBaseViewModel$resumeQuestion$1 = (OcrSolveBaseViewModel$resumeQuestion$1) continuation;
            int i = ocrSolveBaseViewModel$resumeQuestion$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                ocrSolveBaseViewModel$resumeQuestion$1.label = i - Integer.MIN_VALUE;
            } else {
                ocrSolveBaseViewModel$resumeQuestion$1 = new OcrSolveBaseViewModel$resumeQuestion$1(this, continuation);
            }
        } else {
            ocrSolveBaseViewModel$resumeQuestion$1 = new OcrSolveBaseViewModel$resumeQuestion$1(this, continuation);
        }
        Object obj = ocrSolveBaseViewModel$resumeQuestion$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ocrSolveBaseViewModel$resumeQuestion$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ocrSolveBaseViewModel$resumeQuestion$1.L$0 = this;
            ocrSolveBaseViewModel$resumeQuestion$1.L$1 = appResolveDetailViewModelV3;
            ocrSolveBaseViewModel$resumeQuestion$1.L$2 = str;
            ocrSolveBaseViewModel$resumeQuestion$1.L$3 = str2;
            ocrSolveBaseViewModel$resumeQuestion$1.L$4 = str3;
            ocrSolveBaseViewModel$resumeQuestion$1.label = 1;
            if (h(str, str2, ocrSolveBaseViewModel$resumeQuestion$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ocrSolveBaseViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) ocrSolveBaseViewModel$resumeQuestion$1.L$4;
            str2 = (String) ocrSolveBaseViewModel$resumeQuestion$1.L$3;
            str = (String) ocrSolveBaseViewModel$resumeQuestion$1.L$2;
            appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) ocrSolveBaseViewModel$resumeQuestion$1.L$1;
            ocrSolveBaseViewModel = (OcrSolveBaseViewModel) ocrSolveBaseViewModel$resumeQuestion$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        SolveV9RequestBean solveV9RequestBeanBuildRequestBean = ocrSolveBaseViewModel.buildRequestBean(str, str2, ocrSolveBaseViewModel.getCurrentAnswerDisplayModel());
        String instructions = solveV9RequestBeanBuildRequestBean.getInstructions();
        String str4 = null;
        if (instructions != null && (string = StringsKt.trim(instructions).toString()) != null) {
            if (Boxing.boxBoolean(string.length() > 0).booleanValue()) {
                str4 = string;
            }
        }
        solveV9RequestBeanBuildRequestBean.setInstructions(str4);
        solveV9RequestBeanBuildRequestBean.setResumingQuestion("true");
        solveV9RequestBeanBuildRequestBean.setQuestionText(ocrSolveBaseViewModel.currentQuestionText);
        appResolveDetailViewModelV3.cleanup();
        ocrSolveBaseViewModel.startObserveSolveEventsBase(appResolveDetailViewModelV3, str2);
        appResolveDetailViewModelV3.streamSolveV9Data(str3, ocrSolveBaseViewModel.currentQuestionText, solveV9RequestBeanBuildRequestBean);
        return Unit.INSTANCE;
    }

    public void onCleared() {
        super.onCleared();
        Job job = this.solveEventJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.solveEventJob = null;
    }

    public void onSolveEventFromBase(@NotNull SolveDetailV9Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void reportSolveFail(@NotNull SolveDetailV9Event.ErrorEvent.ErrorType error, @Nullable String questionId, @Nullable String answerId) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == SolveDetailV9Event.ErrorEvent.ErrorType.CLIENT_ERROR) {
            SNAnalytics.INSTANCE.solveFailWithUserConnect(questionId, answerId);
        } else {
            SNAnalytics.INSTANCE.solveFailWithGPTTimeOut(questionId, answerId);
        }
    }

    public final void resumeWithInstructions(@NotNull AppResolveDetailViewModelV3 solveViewModel, @Nullable String instructions) {
        Intrinsics.checkNotNullParameter(solveViewModel, "solveViewModel");
        String str = this.currentQuestionId;
        String str2 = this.currentAnswerId;
        String primaryImagePath = getFirstCropPath();
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2) || primaryImagePath == null || StringsKt.isBlank(primaryImagePath)) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        } else {
            getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.analyzing));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(solveViewModel, str, str2, primaryImagePath, null), 3, (Object) null);
        }
    }

    public final void retryWithFuzzyQuestion(@NotNull AppResolveDetailViewModelV3 solveViewModel, @NotNull String editedText) {
        Intrinsics.checkNotNullParameter(solveViewModel, "solveViewModel");
        Intrinsics.checkNotNullParameter(editedText, "editedText");
        String str = this.currentQuestionId;
        String str2 = this.currentAnswerId;
        String primaryImagePath = getFirstCropPath();
        String string = StringsKt.trim(editedText).toString();
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2) || primaryImagePath == null || StringsKt.isBlank(primaryImagePath) || string.length() == 0) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        } else {
            getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.analyzing));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(string, solveViewModel, str, str2, primaryImagePath, null), 3, (Object) null);
        }
    }

    public final void setCurrentAnswerId(@Nullable String str) {
        this.currentAnswerId = str;
    }

    public final void setCurrentQuestionId(@Nullable String str) {
        this.currentQuestionId = str;
    }

    public final void setCurrentQuestionText(@Nullable String str) {
        this.currentQuestionText = str;
    }

    public final void setCurrentRenderProtocol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentRenderProtocol = str;
    }

    public final void setSolveEventJob(@Nullable Job job) {
        this.solveEventJob = job;
    }

    public final boolean shouldHandleFineGrainedOcrError() {
        return Intrinsics.areEqual(this.currentRenderProtocol, RenderProtocol.COMPAT_V1) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(this.currentRenderProtocol);
    }

    public final boolean shouldWaitForQuestionType() {
        return Intrinsics.areEqual(this.currentRenderProtocol, RenderProtocol.COMPAT_V1) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(this.currentRenderProtocol);
    }

    public void startObserveSolveEventsBase(@NotNull AppResolveDetailViewModelV3 solveViewModel, @NotNull String answerId) {
        Intrinsics.checkNotNullParameter(solveViewModel, "solveViewModel");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Job job = this.solveEventJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.solveEventJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(solveViewModel, answerId, this, null), 3, (Object) null);
    }
}
