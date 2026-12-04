package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import androidx.lifecycle.ViewModelKt;
import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.LanguageUtils;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.MoreAITypeKt;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0006Z[\\]^_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\u001fJ \u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b%\u0010\u001fJ\u0018\u0010'\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b'\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0004\b)\u0010\u0019J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\u0003J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010,\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010-\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010\u0010J\u0017\u0010/\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b/\u0010\u0010J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b3\u0010\u001bJ\u001a\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b4\u0010\u001bR\u0014\u00105\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109R\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110:8\u0006¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\bC\u0010DR(\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\bE\u0010DR(\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\bF\u0010DR$\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR$\u0010\n\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bJ\u0010IR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020V078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u00109R\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020V0:8\u0006¢\u0006\f\n\u0004\bX\u0010<\u001a\u0004\bY\u0010>¨\u0006`"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "imagePath", "", "fromScan", "fromHistory", "", "initArgs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "chunk", "appendThinkingContent", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "updateSolvingEvent", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", "resetRenderingState", "updateUnreadStatus", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult;", "loadAttempts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFirstAnswerSolving", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerDisplayModel", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult;", "buildRetryFirstSolveRequest", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult;", "buildRetryAnswerRequest", "fromAnswerId", "modelId", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult;", "createNewAnswerForReAnswer", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "checkAnswerStatus", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getProblemForStayTime", "synchronizeQuestionStatus", "recordLog", "initLanguageButtonState", "updateLanguageButtonState", "solveLanguage", "updateLanguageButtonStateWithLanguage", "isSolving", "updateLanguageButtonEnabled", "(Z)V", "getCurrentSolveLanguage", "e", "TAG", "Ljava/lang/String;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_thinkingText", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "thinkingText", "Lkotlinx/coroutines/flow/StateFlow;", "getThinkingText", "()Lkotlinx/coroutines/flow/StateFlow;", "_latestSolvingEvent", "latestSolvingEvent", "getLatestSolvingEvent", "value", "getQuestionId", "()Ljava/lang/String;", "getAnswerId", "getImagePath", "Z", "getFromScan", "()Z", "getFromHistory", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepo$delegate", "Lkotlin/Lazy;", "getAnswerAttemptRepo", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepo", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "solvedProblemRepo$delegate", "f", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "solvedProblemRepo", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LanguageButtonState;", "_languageButtonState", "languageButtonState", "getLanguageButtonState", "LoadAttemptsResult", "RetryFirstSolveResult", "RetryAnswerResult", "CreateAnswerResult", "AnswerStatusResult", "LanguageButtonState", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n1#2:686\n*E\n"})
public final class SolveDetailV9ViewModel extends BaseViewModel {

    @NotNull
    private final String TAG = "SolveDetailV9ViewModel";

    @NotNull
    private final MutableStateFlow<LanguageButtonState> _languageButtonState;

    @NotNull
    private final MutableStateFlow<SolveDetailV9Event> _latestSolvingEvent;

    @NotNull
    private final MutableStateFlow<String> _thinkingText;

    /* JADX INFO: renamed from: answerAttemptRepo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy answerAttemptRepo;

    @Nullable
    private String answerId;
    private boolean fromHistory;
    private boolean fromScan;

    @Nullable
    private String imagePath;

    @NotNull
    private final StateFlow<LanguageButtonState> languageButtonState;

    @NotNull
    private final StateFlow<SolveDetailV9Event> latestSolvingEvent;

    @Nullable
    private String questionId;

    /* JADX INFO: renamed from: solvedProblemRepo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy solvedProblemRepo;

    @NotNull
    private final StateFlow<String> thinkingText;

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "NotSuccess", "NotFound", "Error", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$NotFound;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$NotSuccess;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class AnswerStatusResult {

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$Error;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends AnswerStatusResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Error copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$NotFound;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotFound extends AnswerStatusResult {

            @NotNull
            public static final NotFound INSTANCE = new NotFound();

            public NotFound() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$NotSuccess;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "", "status", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$NotSuccess;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStatus", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotSuccess extends AnswerStatusResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int status;

            public NotSuccess(int i) {
                super(null);
                this.status = i;
            }

            public static /* synthetic */ NotSuccess copy$default(NotSuccess notSuccess, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = notSuccess.status;
                }
                return notSuccess.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            @NotNull
            public final NotSuccess copy(int status) {
                return new NotSuccess(status);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotSuccess) && this.status == ((NotSuccess) other).status;
            }

            public final int getStatus() {
                return this.status;
            }

            public int hashCode() {
                return Integer.hashCode(this.status);
            }

            @NotNull
            public String toString() {
                return "NotSuccess(status=" + this.status + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult$Success;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success extends AnswerStatusResult {

            @NotNull
            public static final Success INSTANCE = new Success();

            public Success() {
                super(null);
            }
        }

        public /* synthetic */ AnswerStatusResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AnswerStatusResult() {
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Error", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class CreateAnswerResult {

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Error;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends CreateAnswerResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Error copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JZ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0017¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Success;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult;", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "answerData", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "fromAnswerId", "modelId", "imagePath", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)V", "component1", "()Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "copy", "(Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult$Success;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "getAnswerData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getQuestionId", "c", "getAnswerId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getFromAnswerId", "e", "getModelId", "f", "getImagePath", "g", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getProblem", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends CreateAnswerResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final AnswerFragmentDataV9 answerData;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String questionId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String answerId;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fromAnswerId;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final String modelId;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final String imagePath;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @Nullable
            public final SolvedProblem problem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull AnswerFragmentDataV9 answerFragmentDataV9, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable SolvedProblem solvedProblem) {
                super(null);
                Intrinsics.checkNotNullParameter(answerFragmentDataV9, "answerData");
                Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(str2, "answerId");
                Intrinsics.checkNotNullParameter(str3, "fromAnswerId");
                Intrinsics.checkNotNullParameter(str4, "modelId");
                this.answerData = answerFragmentDataV9;
                this.questionId = str;
                this.answerId = str2;
                this.fromAnswerId = str3;
                this.modelId = str4;
                this.imagePath = str5;
                this.problem = solvedProblem;
            }

            public static /* synthetic */ Success copy$default(Success success, AnswerFragmentDataV9 answerFragmentDataV9, String str, String str2, String str3, String str4, String str5, SolvedProblem solvedProblem, int i, Object obj) {
                if ((i & 1) != 0) {
                    answerFragmentDataV9 = success.answerData;
                }
                if ((i & 2) != 0) {
                    str = success.questionId;
                }
                String str6 = str;
                if ((i & 4) != 0) {
                    str2 = success.answerId;
                }
                String str7 = str2;
                if ((i & 8) != 0) {
                    str3 = success.fromAnswerId;
                }
                String str8 = str3;
                if ((i & 16) != 0) {
                    str4 = success.modelId;
                }
                String str9 = str4;
                if ((i & 32) != 0) {
                    str5 = success.imagePath;
                }
                String str10 = str5;
                if ((i & 64) != 0) {
                    solvedProblem = success.problem;
                }
                return success.copy(answerFragmentDataV9, str6, str7, str8, str9, str10, solvedProblem);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AnswerFragmentDataV9 getAnswerData() {
                return this.answerData;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getQuestionId() {
                return this.questionId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAnswerId() {
                return this.answerId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getFromAnswerId() {
                return this.fromAnswerId;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getModelId() {
                return this.modelId;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getImagePath() {
                return this.imagePath;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final SolvedProblem getProblem() {
                return this.problem;
            }

            @NotNull
            public final Success copy(@NotNull AnswerFragmentDataV9 answerData, @NotNull String questionId, @NotNull String answerId, @NotNull String fromAnswerId, @NotNull String modelId, @Nullable String imagePath, @Nullable SolvedProblem problem) {
                Intrinsics.checkNotNullParameter(answerData, "answerData");
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(answerId, "answerId");
                Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                return new Success(answerData, questionId, answerId, fromAnswerId, modelId, imagePath, problem);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.answerData, success.answerData) && Intrinsics.areEqual(this.questionId, success.questionId) && Intrinsics.areEqual(this.answerId, success.answerId) && Intrinsics.areEqual(this.fromAnswerId, success.fromAnswerId) && Intrinsics.areEqual(this.modelId, success.modelId) && Intrinsics.areEqual(this.imagePath, success.imagePath) && Intrinsics.areEqual(this.problem, success.problem);
            }

            @NotNull
            public final AnswerFragmentDataV9 getAnswerData() {
                return this.answerData;
            }

            @NotNull
            public final String getAnswerId() {
                return this.answerId;
            }

            @NotNull
            public final String getFromAnswerId() {
                return this.fromAnswerId;
            }

            @Nullable
            public final String getImagePath() {
                return this.imagePath;
            }

            @NotNull
            public final String getModelId() {
                return this.modelId;
            }

            @Nullable
            public final SolvedProblem getProblem() {
                return this.problem;
            }

            @NotNull
            public final String getQuestionId() {
                return this.questionId;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.answerData.hashCode() * 31) + this.questionId.hashCode()) * 31) + this.answerId.hashCode()) * 31) + this.fromAnswerId.hashCode()) * 31) + this.modelId.hashCode()) * 31;
                String str = this.imagePath;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                SolvedProblem solvedProblem = this.problem;
                return iHashCode2 + (solvedProblem != null ? solvedProblem.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Success(answerData=" + this.answerData + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", fromAnswerId=" + this.fromAnswerId + ", modelId=" + this.modelId + ", imagePath=" + this.imagePath + ", problem=" + this.problem + ")";
            }
        }

        public /* synthetic */ CreateAnswerResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CreateAnswerResult() {
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LanguageButtonState;", "", "isVisible", "", "displayText", "", "isEnabled", "currentSolveLanguage", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;)V", "()Z", "getDisplayText", "()Ljava/lang/String;", "getCurrentSolveLanguage", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LanguageButtonState {

        @Nullable
        private final String currentSolveLanguage;

        @Nullable
        private final String displayText;
        private final boolean isEnabled;
        private final boolean isVisible;

        public LanguageButtonState() {
            this(false, null, false, null, 15, null);
        }

        public static /* synthetic */ LanguageButtonState copy$default(LanguageButtonState languageButtonState, boolean z, String str, boolean z2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = languageButtonState.isVisible;
            }
            if ((i & 2) != 0) {
                str = languageButtonState.displayText;
            }
            if ((i & 4) != 0) {
                z2 = languageButtonState.isEnabled;
            }
            if ((i & 8) != 0) {
                str2 = languageButtonState.currentSolveLanguage;
            }
            return languageButtonState.copy(z, str, z2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsVisible() {
            return this.isVisible;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCurrentSolveLanguage() {
            return this.currentSolveLanguage;
        }

        @NotNull
        public final LanguageButtonState copy(boolean isVisible, @Nullable String displayText, boolean isEnabled, @Nullable String currentSolveLanguage) {
            return new LanguageButtonState(isVisible, displayText, isEnabled, currentSolveLanguage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LanguageButtonState)) {
                return false;
            }
            LanguageButtonState languageButtonState = (LanguageButtonState) other;
            return this.isVisible == languageButtonState.isVisible && Intrinsics.areEqual(this.displayText, languageButtonState.displayText) && this.isEnabled == languageButtonState.isEnabled && Intrinsics.areEqual(this.currentSolveLanguage, languageButtonState.currentSolveLanguage);
        }

        @Nullable
        public final String getCurrentSolveLanguage() {
            return this.currentSolveLanguage;
        }

        @Nullable
        public final String getDisplayText() {
            return this.displayText;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isVisible) * 31;
            String str = this.displayText;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
            String str2 = this.currentSolveLanguage;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final boolean isVisible() {
            return this.isVisible;
        }

        @NotNull
        public String toString() {
            return "LanguageButtonState(isVisible=" + this.isVisible + ", displayText=" + this.displayText + ", isEnabled=" + this.isEnabled + ", currentSolveLanguage=" + this.currentSolveLanguage + ")";
        }

        public LanguageButtonState(boolean z, @Nullable String str, boolean z2, @Nullable String str2) {
            this.isVisible = z;
            this.displayText = str;
            this.isEnabled = z2;
            this.currentSolveLanguage = str2;
        }

        public /* synthetic */ LanguageButtonState(boolean z, String str, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult;", "", "<init>", "()V", "Empty", InitializationStatus.SUCCESS, "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult$Empty;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class LoadAttemptsResult {

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult$Empty;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Empty extends LoadAttemptsResult {

            @NotNull
            public static final Empty INSTANCE = new Empty();

            public Empty() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult$Success;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult;", "", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "attemptDataList", "", "questionRenderProtocol", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult$Success;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getAttemptDataList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getQuestionRenderProtocol", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends LoadAttemptsResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<AnswerFragmentDataV9> attemptDataList;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String questionRenderProtocol;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<AnswerFragmentDataV9> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "attemptDataList");
                Intrinsics.checkNotNullParameter(str, "questionRenderProtocol");
                this.attemptDataList = list;
                this.questionRenderProtocol = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = success.attemptDataList;
                }
                if ((i & 2) != 0) {
                    str = success.questionRenderProtocol;
                }
                return success.copy(list, str);
            }

            @NotNull
            public final List<AnswerFragmentDataV9> component1() {
                return this.attemptDataList;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getQuestionRenderProtocol() {
                return this.questionRenderProtocol;
            }

            @NotNull
            public final Success copy(@NotNull List<AnswerFragmentDataV9> attemptDataList, @NotNull String questionRenderProtocol) {
                Intrinsics.checkNotNullParameter(attemptDataList, "attemptDataList");
                Intrinsics.checkNotNullParameter(questionRenderProtocol, "questionRenderProtocol");
                return new Success(attemptDataList, questionRenderProtocol);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.attemptDataList, success.attemptDataList) && Intrinsics.areEqual(this.questionRenderProtocol, success.questionRenderProtocol);
            }

            @NotNull
            public final List<AnswerFragmentDataV9> getAttemptDataList() {
                return this.attemptDataList;
            }

            @NotNull
            public final String getQuestionRenderProtocol() {
                return this.questionRenderProtocol;
            }

            public int hashCode() {
                return (this.attemptDataList.hashCode() * 31) + this.questionRenderProtocol.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(attemptDataList=" + this.attemptDataList + ", questionRenderProtocol=" + this.questionRenderProtocol + ")";
            }
        }

        public /* synthetic */ LoadAttemptsResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LoadAttemptsResult() {
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Error", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class RetryAnswerResult {

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Error;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends RetryAnswerResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Error copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012Jn\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u001aJ\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001aR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u0010\u0012¨\u0006="}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Success;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult;", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "fromAnswerId", "modelId", "imagePath", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "", "attemptNo", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "requestBean", "solveLanguage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;ILcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "component7", "()I", "component8", "()Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;ILcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult$Success;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAnswerId", "c", "getFromAnswerId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getModelId", "e", "getImagePath", "f", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getProblem", "g", "I", "getAttemptNo", "h", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "getRequestBean", "i", "getSolveLanguage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends RetryAnswerResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String questionId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String answerId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fromAnswerId;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String modelId;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final String imagePath;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final SolvedProblem problem;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final int attemptNo;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @NotNull
            public final SolveV9RequestBean requestBean;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @NotNull
            public final String solveLanguage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable SolvedProblem solvedProblem, int i, @NotNull SolveV9RequestBean solveV9RequestBean, @NotNull String str6) {
                super(null);
                Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(str2, "answerId");
                Intrinsics.checkNotNullParameter(str3, "fromAnswerId");
                Intrinsics.checkNotNullParameter(str4, "modelId");
                Intrinsics.checkNotNullParameter(solveV9RequestBean, "requestBean");
                Intrinsics.checkNotNullParameter(str6, "solveLanguage");
                this.questionId = str;
                this.answerId = str2;
                this.fromAnswerId = str3;
                this.modelId = str4;
                this.imagePath = str5;
                this.problem = solvedProblem;
                this.attemptNo = i;
                this.requestBean = solveV9RequestBean;
                this.solveLanguage = str6;
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuestionId() {
                return this.questionId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAnswerId() {
                return this.answerId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getFromAnswerId() {
                return this.fromAnswerId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getModelId() {
                return this.modelId;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getImagePath() {
                return this.imagePath;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final SolvedProblem getProblem() {
                return this.problem;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getAttemptNo() {
                return this.attemptNo;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final SolveV9RequestBean getRequestBean() {
                return this.requestBean;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getSolveLanguage() {
                return this.solveLanguage;
            }

            @NotNull
            public final Success copy(@NotNull String questionId, @NotNull String answerId, @NotNull String fromAnswerId, @NotNull String modelId, @Nullable String imagePath, @Nullable SolvedProblem problem, int attemptNo, @NotNull SolveV9RequestBean requestBean, @NotNull String solveLanguage) {
                Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                Intrinsics.checkNotNullParameter(answerId, "answerId");
                Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
                Intrinsics.checkNotNullParameter(modelId, "modelId");
                Intrinsics.checkNotNullParameter(requestBean, "requestBean");
                Intrinsics.checkNotNullParameter(solveLanguage, "solveLanguage");
                return new Success(questionId, answerId, fromAnswerId, modelId, imagePath, problem, attemptNo, requestBean, solveLanguage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.questionId, success.questionId) && Intrinsics.areEqual(this.answerId, success.answerId) && Intrinsics.areEqual(this.fromAnswerId, success.fromAnswerId) && Intrinsics.areEqual(this.modelId, success.modelId) && Intrinsics.areEqual(this.imagePath, success.imagePath) && Intrinsics.areEqual(this.problem, success.problem) && this.attemptNo == success.attemptNo && Intrinsics.areEqual(this.requestBean, success.requestBean) && Intrinsics.areEqual(this.solveLanguage, success.solveLanguage);
            }

            @NotNull
            public final String getAnswerId() {
                return this.answerId;
            }

            public final int getAttemptNo() {
                return this.attemptNo;
            }

            @NotNull
            public final String getFromAnswerId() {
                return this.fromAnswerId;
            }

            @Nullable
            public final String getImagePath() {
                return this.imagePath;
            }

            @NotNull
            public final String getModelId() {
                return this.modelId;
            }

            @Nullable
            public final SolvedProblem getProblem() {
                return this.problem;
            }

            @NotNull
            public final String getQuestionId() {
                return this.questionId;
            }

            @NotNull
            public final SolveV9RequestBean getRequestBean() {
                return this.requestBean;
            }

            @NotNull
            public final String getSolveLanguage() {
                return this.solveLanguage;
            }

            public int hashCode() {
                int iHashCode = ((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.fromAnswerId.hashCode()) * 31) + this.modelId.hashCode()) * 31;
                String str = this.imagePath;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                SolvedProblem solvedProblem = this.problem;
                return ((((((iHashCode2 + (solvedProblem != null ? solvedProblem.hashCode() : 0)) * 31) + Integer.hashCode(this.attemptNo)) * 31) + this.requestBean.hashCode()) * 31) + this.solveLanguage.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(questionId=" + this.questionId + ", answerId=" + this.answerId + ", fromAnswerId=" + this.fromAnswerId + ", modelId=" + this.modelId + ", imagePath=" + this.imagePath + ", problem=" + this.problem + ", attemptNo=" + this.attemptNo + ", requestBean=" + this.requestBean + ", solveLanguage=" + this.solveLanguage + ")";
            }
        }

        public /* synthetic */ RetryAnswerResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RetryAnswerResult() {
        }
    }

    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Error", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class RetryFirstSolveResult {

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Error;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Error;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends RetryFirstSolveResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Error copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Success;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "requestBean", "", "imagePath", "questionText", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult$Success;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "getRequestBean", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getImagePath", "c", "getQuestionText", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends RetryFirstSolveResult {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final SolveV9RequestBean requestBean;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final String imagePath;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            public final String questionText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull SolveV9RequestBean solveV9RequestBean, @Nullable String str, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(solveV9RequestBean, "requestBean");
                this.requestBean = solveV9RequestBean;
                this.imagePath = str;
                this.questionText = str2;
            }

            public static /* synthetic */ Success copy$default(Success success, SolveV9RequestBean solveV9RequestBean, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    solveV9RequestBean = success.requestBean;
                }
                if ((i & 2) != 0) {
                    str = success.imagePath;
                }
                if ((i & 4) != 0) {
                    str2 = success.questionText;
                }
                return success.copy(solveV9RequestBean, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SolveV9RequestBean getRequestBean() {
                return this.requestBean;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getImagePath() {
                return this.imagePath;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final Success copy(@NotNull SolveV9RequestBean requestBean, @Nullable String imagePath, @Nullable String questionText) {
                Intrinsics.checkNotNullParameter(requestBean, "requestBean");
                return new Success(requestBean, imagePath, questionText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.requestBean, success.requestBean) && Intrinsics.areEqual(this.imagePath, success.imagePath) && Intrinsics.areEqual(this.questionText, success.questionText);
            }

            @Nullable
            public final String getImagePath() {
                return this.imagePath;
            }

            @Nullable
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final SolveV9RequestBean getRequestBean() {
                return this.requestBean;
            }

            public int hashCode() {
                int iHashCode = this.requestBean.hashCode() * 31;
                String str = this.imagePath;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.questionText;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Success(requestBean=" + this.requestBean + ", imagePath=" + this.imagePath + ", questionText=" + this.questionText + ")";
            }
        }

        public /* synthetic */ RetryFirstSolveResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RetryFirstSolveResult() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$buildRetryAnswerRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryAnswerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$buildRetryAnswerRequest$2", f = "SolveDetailV9ViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3}, l = {295, 299, 308, 315}, m = "invokeSuspend", n = {"$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "problem", "$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "problem", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "problem", "attempt", "solveLanguage"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$buildRetryAnswerRequest$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n1#2:686\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RetryAnswerResult>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ String $answerId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$answerDisplayModel = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SolveDetailV9ViewModel.this.new AnonymousClass2(this.$answerId, this.$answerDisplayModel, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:103:0x0204 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:108:0x0215 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:109:0x0217 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:111:0x021e  */
        /* JADX WARN: Code duplicated, block: B:114:0x0228 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x022f  */
        /* JADX WARN: Code duplicated, block: B:45:0x010b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x0110 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0121 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0129 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x012e  */
        /* JADX WARN: Code duplicated, block: B:61:0x0136 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x0155 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:68:0x0156  */
        /* JADX WARN: Code duplicated, block: B:75:0x016f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0177 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0181  */
        /* JADX WARN: Code duplicated, block: B:85:0x0193  */
        /* JADX WARN: Code duplicated, block: B:87:0x0199  */
        /* JADX WARN: Code duplicated, block: B:89:0x019e A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:92:0x01a9 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:96:0x01cc A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:9:0x002a, B:69:0x015c, B:71:0x0166, B:78:0x0177, B:83:0x0184, B:89:0x019e, B:92:0x01a9, B:94:0x01b2, B:96:0x01cc, B:101:0x01d8, B:103:0x0204, B:105:0x020a, B:106:0x020d, B:109:0x0217, B:112:0x0220, B:114:0x0228, B:116:0x0231, B:16:0x0048, B:46:0x010c, B:48:0x0110, B:50:0x0116, B:61:0x0136, B:65:0x013f, B:55:0x0121, B:57:0x0129, B:59:0x0130, B:20:0x0060, B:43:0x00f5, B:23:0x006e, B:33:0x00a2, B:35:0x00a7, B:37:0x00ad, B:39:0x00b4, B:29:0x008d), top: B:123:0x0010 }] */
        public final Object invokeSuspend(Object obj) {
            Object error;
            Object byQuestionId;
            CoroutineScope coroutineScope;
            String str;
            SolvedProblem solvedProblem;
            CoroutineScope coroutineScope2;
            String str2;
            Integer questionType;
            Object byAnswerId;
            SolvedProblem solvedProblem2;
            String str3;
            AnswerAttemptEntity answerAttemptEntity;
            String language;
            String solveLanguage;
            Object objLoadAttempts;
            String str4;
            String str5;
            AnswerAttemptEntity answerAttemptEntity2;
            String fromAnswerId;
            String questionRenderProtocol;
            SolveV9RequestBean solveV9RequestBean;
            String str6;
            String questionText;
            String pictureKey;
            IUserInfoProvider userInfo;
            String str7;
            String imagePath;
            String imagePath2;
            int attemptNo;
            List<String> multiPictureKeyList;
            String userId;
            AnswerAttemptEntity answerAttemptEntity3;
            String answerId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        String str8 = (String) this.L$1;
                        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str8;
                        coroutineScope = coroutineScope3;
                        byQuestionId = obj;
                    } else if (i == 2) {
                        solvedProblem = (SolvedProblem) this.L$2;
                        str2 = (String) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                        String str9 = this.$answerId;
                        this.L$0 = coroutineScope2;
                        this.L$1 = str2;
                        this.L$2 = solvedProblem;
                        this.label = 3;
                        byAnswerId = answerAttemptRepo.getByAnswerId(str9, this);
                        if (byAnswerId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str10 = str2;
                        solvedProblem2 = solvedProblem;
                        str3 = str10;
                        answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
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
                        if (answerAttemptEntity != null) {
                        }
                        AnswerAttemptRepository answerAttemptRepo2 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                        this.L$0 = str3;
                        this.L$1 = solvedProblem2;
                        this.L$2 = answerAttemptEntity;
                        this.L$3 = solveLanguage;
                        this.label = 4;
                        objLoadAttempts = answerAttemptRepo2.loadAttempts(str3, this);
                        if (objLoadAttempts == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = solveLanguage;
                        str5 = str3;
                        answerAttemptEntity2 = answerAttemptEntity;
                    } else {
                        if (i == 3) {
                            solvedProblem = (SolvedProblem) this.L$2;
                            str2 = (String) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            byAnswerId = obj;
                            String str11 = str2;
                            solvedProblem2 = solvedProblem;
                            str3 = str11;
                            answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                            if (answerAttemptEntity != null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                                AppResolveDetailViewModelV3 solveVMV5 = App.INSTANCE.getSolveVMV3();
                                if (solvedProblem2 != null) {
                                    language = solvedProblem2.getLanguage();
                                } else {
                                    language = null;
                                }
                                solveLanguage = solveVMV5.getSolveLanguage(language);
                            } else {
                                if (solveLanguage.length() <= 0) {
                                    solveLanguage = null;
                                }
                                if (solveLanguage == null) {
                                    AppResolveDetailViewModelV3 solveVMV6 = App.INSTANCE.getSolveVMV3();
                                    if (solvedProblem2 != null) {
                                        language = solvedProblem2.getLanguage();
                                    } else {
                                        language = null;
                                    }
                                    solveLanguage = solveVMV6.getSolveLanguage(language);
                                }
                            }
                            if (answerAttemptEntity != null || (fromAnswerId = answerAttemptEntity.getFromAnswerId()) == null) {
                                AnswerAttemptRepository answerAttemptRepo3 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                                this.L$0 = str3;
                                this.L$1 = solvedProblem2;
                                this.L$2 = answerAttemptEntity;
                                this.L$3 = solveLanguage;
                                this.label = 4;
                                objLoadAttempts = answerAttemptRepo3.loadAttempts(str3, this);
                                if (objLoadAttempts == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str4 = solveLanguage;
                                str5 = str3;
                                answerAttemptEntity2 = answerAttemptEntity;
                            } else {
                                str4 = solveLanguage;
                            }
                            if (solvedProblem2 != null || (questionRenderProtocol = solvedProblem2.getQuestionRenderProtocol()) == null) {
                                questionRenderProtocol = RenderProtocol.LEGACY_V4;
                            }
                            String str12 = questionRenderProtocol;
                            String str13 = this.$answerId;
                            if (CacheUtil.INSTANCE.isPlusUser()) {
                                str6 = "unlimited";
                            } else {
                                str6 = "ad";
                            }
                            String str14 = str6;
                            if (solvedProblem2 != null) {
                                questionText = solvedProblem2.getQuestionText();
                            } else {
                                questionText = null;
                            }
                            if (solvedProblem2 != null) {
                                pictureKey = solvedProblem2.getPictureKey();
                            } else {
                                pictureKey = null;
                            }
                            String requestDisplayModelId = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$answerDisplayModel);
                            String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                            userInfo = UserManager.INSTANCE.getUserInfo();
                            if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                                str7 = "";
                            } else {
                                str7 = userId;
                            }
                            solveV9RequestBean = new SolveV9RequestBean(str3, str13, str4, "standard", str14, questionText, null, pictureKey, null, null, requestDisplayModelId, registrationID, null, str7, null, str4, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str12, 742208, null);
                            if (solvedProblem2 != null && (multiPictureKeyList = solvedProblem2.getMultiPictureKeyList()) != null) {
                                solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                            }
                            imagePath = SolveDetailV9ViewModel.this.getImagePath();
                            if (imagePath == null) {
                                imagePath2 = solvedProblem2 != null ? solvedProblem2.getImagePath() : null;
                            } else {
                                imagePath2 = imagePath;
                            }
                            String str15 = this.$answerId;
                            String str16 = this.$answerDisplayModel;
                            if (answerAttemptEntity != null) {
                                attemptNo = answerAttemptEntity.getAttemptNo();
                            } else {
                                attemptNo = 0;
                            }
                            error = new RetryAnswerResult.Success(str3, str15, fromAnswerId, str16, imagePath2, solvedProblem2, attemptNo, solveV9RequestBean, str4);
                            return error;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = (String) this.L$3;
                        answerAttemptEntity2 = (AnswerAttemptEntity) this.L$2;
                        solvedProblem2 = (SolvedProblem) this.L$1;
                        str5 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objLoadAttempts = obj;
                    }
                    answerAttemptEntity3 = (AnswerAttemptEntity) CollectionsKt.lastOrNull((List) objLoadAttempts);
                    if (answerAttemptEntity3 != null || (answerId = answerAttemptEntity3.getAnswerId()) == null) {
                        fromAnswerId = "";
                    } else {
                        fromAnswerId = answerId;
                    }
                    String str17 = str5;
                    answerAttemptEntity = answerAttemptEntity2;
                    str3 = str17;
                    if (solvedProblem2 != null) {
                        questionRenderProtocol = RenderProtocol.LEGACY_V4;
                    } else {
                        questionRenderProtocol = RenderProtocol.LEGACY_V4;
                    }
                    String str18 = questionRenderProtocol;
                    String str19 = this.$answerId;
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        str6 = "unlimited";
                    } else {
                        str6 = "ad";
                    }
                    String str110 = str6;
                    if (solvedProblem2 != null) {
                        questionText = solvedProblem2.getQuestionText();
                    } else {
                        questionText = null;
                    }
                    if (solvedProblem2 != null) {
                        pictureKey = solvedProblem2.getPictureKey();
                    } else {
                        pictureKey = null;
                    }
                    String requestDisplayModelId2 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$answerDisplayModel);
                    String registrationID2 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null) {
                        str7 = "";
                    } else {
                        str7 = "";
                    }
                    solveV9RequestBean = new SolveV9RequestBean(str3, str19, str4, "standard", str110, questionText, null, pictureKey, null, null, requestDisplayModelId2, registrationID2, null, str7, null, str4, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str18, 742208, null);
                    if (solvedProblem2 != null) {
                        solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                    }
                    imagePath = SolveDetailV9ViewModel.this.getImagePath();
                    if (imagePath == null) {
                        imagePath2 = solvedProblem2 != null ? solvedProblem2.getImagePath() : null;
                    } else {
                        imagePath2 = imagePath;
                    }
                    String str111 = this.$answerId;
                    String str112 = this.$answerDisplayModel;
                    if (answerAttemptEntity != null) {
                        attemptNo = answerAttemptEntity.getAttemptNo();
                    } else {
                        attemptNo = 0;
                    }
                    error = new RetryAnswerResult.Success(str3, str111, fromAnswerId, str112, imagePath2, solvedProblem2, attemptNo, solveV9RequestBean, str4);
                    return error;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                String questionId = SolveDetailV9ViewModel.this.getQuestionId();
                if (questionId == null) {
                    return new RetryAnswerResult.Error("questionId为空");
                }
                SolveyRepository solveyRepositoryF = SolveDetailV9ViewModel.this.f();
                this.L$0 = coroutineScope4;
                this.L$1 = questionId;
                this.label = 1;
                byQuestionId = solveyRepositoryF.getByQuestionId(questionId, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope4;
                str = questionId;
                SolvedProblem solvedProblem3 = (SolvedProblem) byQuestionId;
                int iIntValue = (solvedProblem3 == null || (questionType = solvedProblem3.getQuestionType()) == null) ? 0 : questionType.intValue();
                AnswerAttemptRepository answerAttemptRepo4 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                String str20 = this.$answerId;
                int value = SolvedProblemStatus.ANALYZING.getValue();
                this.L$0 = coroutineScope;
                this.L$1 = str;
                this.L$2 = solvedProblem3;
                this.label = 2;
                CoroutineScope coroutineScope5 = coroutineScope;
                String str21 = str;
                if (answerAttemptRepo4.updateStreamingForAnswerId(str20, null, value, iIntValue, (96 & 16) != 0 ? null : null, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem = solvedProblem3;
                coroutineScope2 = coroutineScope5;
                str2 = str21;
                AnswerAttemptRepository answerAttemptRepo5 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                String str22 = this.$answerId;
                this.L$0 = coroutineScope2;
                this.L$1 = str2;
                this.L$2 = solvedProblem;
                this.label = 3;
                byAnswerId = answerAttemptRepo5.getByAnswerId(str22, this);
                if (byAnswerId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str113 = str2;
                solvedProblem2 = solvedProblem;
                str3 = str113;
                answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity != null) {
                    AppResolveDetailViewModelV3 solveVMV7 = App.INSTANCE.getSolveVMV3();
                    if (solvedProblem2 != null) {
                        language = solvedProblem2.getLanguage();
                    } else {
                        language = null;
                    }
                    solveLanguage = solveVMV7.getSolveLanguage(language);
                } else {
                    AppResolveDetailViewModelV3 solveVMV8 = App.INSTANCE.getSolveVMV3();
                    if (solvedProblem2 != null) {
                        language = solvedProblem2.getLanguage();
                    } else {
                        language = null;
                    }
                    solveLanguage = solveVMV8.getSolveLanguage(language);
                }
                if (answerAttemptEntity != null) {
                }
                AnswerAttemptRepository answerAttemptRepo6 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                this.L$0 = str3;
                this.L$1 = solvedProblem2;
                this.L$2 = answerAttemptEntity;
                this.L$3 = solveLanguage;
                this.label = 4;
                objLoadAttempts = answerAttemptRepo6.loadAttempts(str3, this);
                if (objLoadAttempts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = solveLanguage;
                str5 = str3;
                answerAttemptEntity2 = answerAttemptEntity;
                answerAttemptEntity3 = (AnswerAttemptEntity) CollectionsKt.lastOrNull((List) objLoadAttempts);
                if (answerAttemptEntity3 != null) {
                    fromAnswerId = "";
                } else {
                    fromAnswerId = "";
                }
                String str114 = str5;
                answerAttemptEntity = answerAttemptEntity2;
                str3 = str114;
                if (solvedProblem2 != null) {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                } else {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str115 = questionRenderProtocol;
                String str116 = this.$answerId;
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    str6 = "unlimited";
                } else {
                    str6 = "ad";
                }
                String str117 = str6;
                if (solvedProblem2 != null) {
                    questionText = solvedProblem2.getQuestionText();
                } else {
                    questionText = null;
                }
                if (solvedProblem2 != null) {
                    pictureKey = solvedProblem2.getPictureKey();
                } else {
                    pictureKey = null;
                }
                String requestDisplayModelId3 = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$answerDisplayModel);
                String registrationID3 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo != null) {
                    str7 = "";
                } else {
                    str7 = "";
                }
                solveV9RequestBean = new SolveV9RequestBean(str3, str116, str4, "standard", str117, questionText, null, pictureKey, null, null, requestDisplayModelId3, registrationID3, null, str7, null, str4, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str115, 742208, null);
                if (solvedProblem2 != null) {
                    solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                }
                imagePath = SolveDetailV9ViewModel.this.getImagePath();
                if (imagePath == null) {
                    imagePath2 = solvedProblem2 != null ? solvedProblem2.getImagePath() : null;
                } else {
                    imagePath2 = imagePath;
                }
                String str118 = this.$answerId;
                String str119 = this.$answerDisplayModel;
                if (answerAttemptEntity != null) {
                    attemptNo = answerAttemptEntity.getAttemptNo();
                } else {
                    attemptNo = 0;
                }
                error = new RetryAnswerResult.Success(str3, str118, fromAnswerId, str119, imagePath2, solvedProblem2, attemptNo, solveV9RequestBean, str4);
                return error;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "构建答案重试请求失败: " + e.getMessage());
                String message = e.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                error = new RetryAnswerResult.Error(message);
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RetryAnswerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$buildRetryFirstSolveRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$RetryFirstSolveResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$buildRetryFirstSolveRequest$2", f = "SolveDetailV9ViewModel.kt", i = {0}, l = {234}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$buildRetryFirstSolveRequest$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n1#2:686\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RetryFirstSolveResult>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ String $answerId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$answerDisplayModel = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(this.$answerId, this.$answerDisplayModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object error;
            Object byQuestionId;
            String str;
            String questionRenderProtocol;
            String userId;
            List<String> multiPictureKeyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String questionId = SolveDetailV9ViewModel.this.getQuestionId();
                    if (questionId == null) {
                        return new RetryFirstSolveResult.Error("questionId为空");
                    }
                    SolveyRepository solveyRepositoryF = SolveDetailV9ViewModel.this.f();
                    this.L$0 = questionId;
                    this.label = 1;
                    byQuestionId = solveyRepositoryF.getByQuestionId(questionId, this);
                    if (byQuestionId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = questionId;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    byQuestionId = obj;
                    str = str2;
                }
                SolvedProblem solvedProblem = (SolvedProblem) byQuestionId;
                if (solvedProblem == null || (questionRenderProtocol = solvedProblem.getQuestionRenderProtocol()) == null) {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str3 = questionRenderProtocol;
                String str4 = this.$answerId;
                LanguageUtil languageUtil = LanguageUtil.INSTANCE;
                String language = languageUtil.getLanguage();
                String str5 = CacheUtil.INSTANCE.isPlusUser() ? "unlimited" : "ad";
                String questionText = solvedProblem != null ? solvedProblem.getQuestionText() : null;
                String pictureKey = solvedProblem != null ? solvedProblem.getPictureKey() : null;
                String requestDisplayModelId = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$answerDisplayModel);
                String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo == null || (userId = userInfo.getUserId()) == null) {
                    userId = "";
                }
                SolveV9RequestBean solveV9RequestBean = new SolveV9RequestBean(str, str4, language, "standard", str5, questionText, null, pictureKey, null, null, requestDisplayModelId, registrationID, null, userId, null, languageUtil.getLanguage(), null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, str3, 742208, null);
                if (solvedProblem != null && (multiPictureKeyList = solvedProblem.getMultiPictureKeyList()) != null) {
                    solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
                }
                String imagePath = SolveDetailV9ViewModel.this.getImagePath();
                if (imagePath == null) {
                    imagePath = solvedProblem != null ? solvedProblem.getImagePath() : null;
                }
                error = new RetryFirstSolveResult.Success(solveV9RequestBean, imagePath, solvedProblem != null ? solvedProblem.getQuestionText() : null);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "构建首解重试请求失败: " + e.getMessage());
                String message = e.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                error = new RetryFirstSolveResult.Error(message);
            }
            return error;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RetryFirstSolveResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$checkAnswerStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$AnswerStatusResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$checkAnswerStatus$2", f = "SolveDetailV9ViewModel.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnswerStatusResult>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                    String str = this.$answerId;
                    this.label = 1;
                    obj = answerAttemptRepo.getByAnswerId(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
                if (answerAttemptEntity == null) {
                    return AnswerStatusResult.NotFound.INSTANCE;
                }
                if (answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                    return AnswerStatusResult.Success.INSTANCE;
                }
                error = new AnswerStatusResult.NotSuccess(answerAttemptEntity.getStatus());
                return error;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "检查答案状态失败: " + e.getMessage());
                String message = e.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                error = new AnswerStatusResult.Error(message);
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AnswerStatusResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$checkFirstAnswerSolving$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$checkFirstAnswerSolving$2", f = "SolveDetailV9ViewModel.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                String str = this.$answerId;
                this.label = 1;
                obj = answerAttemptRepo.getByAnswerId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            boolean z = false;
            if (answerAttemptEntity != null && answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                z = true;
            }
            return Boxing.boxBoolean(!z);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$createNewAnswerForReAnswer$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$CreateAnswerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$createNewAnswerForReAnswer$2", f = "SolveDetailV9ViewModel.kt", i = {0, 1, 1, 2, 2, 2}, l = {373, 378, 385}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "nextAttemptNo", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "problem", "nextAttemptNo"}, s = {"L$0", "L$0", "I$0", "L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$createNewAnswerForReAnswer$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n1#2:686\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CreateAnswerResult>, Object> {
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ String $modelId;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fromAnswerId = str;
            this.$modelId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(this.$fromAnswerId, this.$modelId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e3 A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:8:0x001e, B:58:0x010e, B:61:0x011a, B:64:0x0123, B:66:0x0133, B:71:0x0140, B:15:0x0039, B:43:0x00c8, B:45:0x00cd, B:47:0x00d3, B:50:0x00db, B:52:0x00e3, B:54:0x00e9, B:18:0x0046, B:27:0x0070, B:37:0x00ac, B:39:0x00b2, B:30:0x0080, B:31:0x008e, B:33:0x0094, B:24:0x005f), top: B:78:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:56:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:57:0x010a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0118 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:61:0x011a A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:8:0x001e, B:58:0x010e, B:61:0x011a, B:64:0x0123, B:66:0x0133, B:71:0x0140, B:15:0x0039, B:43:0x00c8, B:45:0x00cd, B:47:0x00d3, B:50:0x00db, B:52:0x00e3, B:54:0x00e9, B:18:0x0046, B:27:0x0070, B:37:0x00ac, B:39:0x00b2, B:30:0x0080, B:31:0x008e, B:33:0x0094, B:24:0x005f), top: B:78:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0121  */
        /* JADX WARN: Code duplicated, block: B:70:0x013d  */
        public final Object invokeSuspend(Object obj) {
            String questionId;
            Object objLoadAttempts;
            Integer numBoxInt;
            Object byQuestionId;
            String str;
            int i;
            SolvedProblem solvedProblem;
            int iIntValue;
            String language;
            Object objCreateAttempt;
            int i2;
            String str2;
            SolvedProblem solvedProblem2;
            Integer questionType;
            String imagePath;
            String imagePath2;
            String questionRenderProtocol;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        questionId = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objLoadAttempts = obj;
                    } else if (i3 == 2) {
                        int i4 = this.I$0;
                        String str3 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i4;
                        str = str3;
                        byQuestionId = obj;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null || (questionType = solvedProblem.getQuestionType()) == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = questionType.intValue();
                        }
                        int i5 = iIntValue;
                        AppResolveDetailViewModelV3 solveVMV3 = App.INSTANCE.getSolveVMV3();
                        if (solvedProblem != null) {
                            language = solvedProblem.getLanguage();
                        } else {
                            language = null;
                        }
                        String solveLanguage = solveVMV3.getSolveLanguage(language);
                        AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                        String str4 = this.$fromAnswerId;
                        String str5 = this.$modelId;
                        this.L$0 = str;
                        this.L$1 = solvedProblem;
                        this.I$0 = i;
                        this.label = 3;
                        objCreateAttempt = answerAttemptRepo.createAttempt(str, i5, i, str4, str5, solveLanguage, this);
                        if (objCreateAttempt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = i;
                        str2 = str;
                        solvedProblem2 = solvedProblem;
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = this.I$0;
                        SolvedProblem solvedProblem3 = (SolvedProblem) this.L$1;
                        str2 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i6;
                        solvedProblem2 = solvedProblem3;
                        objCreateAttempt = obj;
                    }
                    AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                    imagePath = SolveDetailV9ViewModel.this.getImagePath();
                    if (imagePath == null) {
                        imagePath2 = solvedProblem2 != null ? solvedProblem2.getImagePath() : null;
                    } else {
                        imagePath2 = imagePath;
                    }
                    String answerId = answerAttemptEntity.getAnswerId();
                    String str6 = this.$modelId;
                    int status = answerAttemptEntity.getStatus();
                    if (solvedProblem2 != null || (questionRenderProtocol = solvedProblem2.getQuestionRenderProtocol()) == null) {
                        questionRenderProtocol = RenderProtocol.LEGACY_V4;
                    }
                    return new CreateAnswerResult.Success(new AnswerFragmentDataV9(str2, answerId, i2, str6, status, questionRenderProtocol, this.$fromAnswerId), str2, answerAttemptEntity.getAnswerId(), this.$fromAnswerId, this.$modelId, imagePath2, solvedProblem2);
                }
                ResultKt.throwOnFailure(obj);
                questionId = SolveDetailV9ViewModel.this.getQuestionId();
                if (questionId == null) {
                    return new CreateAnswerResult.Error("questionId为空");
                }
                AnswerAttemptRepository answerAttemptRepo2 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                this.L$0 = questionId;
                this.label = 1;
                objLoadAttempts = answerAttemptRepo2.loadAttempts(questionId, this);
                if (objLoadAttempts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Iterator it = ((List) objLoadAttempts).iterator();
                if (it.hasNext()) {
                    numBoxInt = Boxing.boxInt(((AnswerAttemptEntity) it.next()).getAttemptNo());
                    while (it.hasNext()) {
                        Integer numBoxInt2 = Boxing.boxInt(((AnswerAttemptEntity) it.next()).getAttemptNo());
                        if (numBoxInt.compareTo(numBoxInt2) < 0) {
                            numBoxInt = numBoxInt2;
                        }
                    }
                } else {
                    numBoxInt = null;
                }
                int iIntValue2 = (numBoxInt != null ? numBoxInt.intValue() : -1) + 1;
                SolveyRepository solveyRepositoryF = SolveDetailV9ViewModel.this.f();
                this.L$0 = questionId;
                this.I$0 = iIntValue2;
                this.label = 2;
                byQuestionId = solveyRepositoryF.getByQuestionId(questionId, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = questionId;
                i = iIntValue2;
                solvedProblem = (SolvedProblem) byQuestionId;
                if (solvedProblem != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                int i7 = iIntValue;
                AppResolveDetailViewModelV3 solveVMV4 = App.INSTANCE.getSolveVMV3();
                if (solvedProblem != null) {
                    language = solvedProblem.getLanguage();
                } else {
                    language = null;
                }
                String solveLanguage2 = solveVMV4.getSolveLanguage(language);
                AnswerAttemptRepository answerAttemptRepo3 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                String str7 = this.$fromAnswerId;
                String str8 = this.$modelId;
                this.L$0 = str;
                this.L$1 = solvedProblem;
                this.I$0 = i;
                this.label = 3;
                objCreateAttempt = answerAttemptRepo3.createAttempt(str, i7, i, str7, str8, solveLanguage2, this);
                if (objCreateAttempt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i;
                str2 = str;
                solvedProblem2 = solvedProblem;
                AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) objCreateAttempt;
                imagePath = SolveDetailV9ViewModel.this.getImagePath();
                if (imagePath == null) {
                    imagePath2 = solvedProblem2 != null ? solvedProblem2.getImagePath() : null;
                } else {
                    imagePath2 = imagePath;
                }
                String answerId2 = answerAttemptEntity2.getAnswerId();
                String str9 = this.$modelId;
                int status2 = answerAttemptEntity2.getStatus();
                if (solvedProblem2 != null) {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                } else {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                return new CreateAnswerResult.Success(new AnswerFragmentDataV9(str2, answerId2, i2, str9, status2, questionRenderProtocol, this.$fromAnswerId), str2, answerAttemptEntity2.getAnswerId(), this.$fromAnswerId, this.$modelId, imagePath2, solvedProblem2);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "创建新答案失败: " + e.getMessage());
                String message = e.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                return new CreateAnswerResult.Error(message);
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CreateAnswerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$getCurrentSolveLanguage$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$getCurrentSolveLanguage$2", f = "SolveDetailV9ViewModel.kt", i = {}, l = {676}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                String str = this.$answerId;
                this.label = 1;
                obj = answerAttemptRepo.getByAnswerId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null) {
                return answerAttemptEntity.getSolveLanguage();
            }
            return null;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$getProblemForStayTime$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$getProblemForStayTime$2", f = "SolveDetailV9ViewModel.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SolvedProblem>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String questionId = SolveDetailV9ViewModel.this.getQuestionId();
                if (questionId == null) {
                    return null;
                }
                SolveyRepository solveyRepositoryF = SolveDetailV9ViewModel.this.f();
                this.label = 1;
                obj = solveyRepositoryF.getByQuestionId(questionId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SolvedProblem> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$initLanguageButtonState$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$initLanguageButtonState$1", f = "SolveDetailV9ViewModel.kt", i = {}, l = {600}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass1(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) != 3) {
                    SolveDetailV9ViewModel.this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
                    return Unit.INSTANCE;
                }
                String str2 = this.$answerId;
                if (str2 == null || str2.length() == 0) {
                    str = null;
                } else {
                    SolveDetailV9ViewModel solveDetailV9ViewModel = SolveDetailV9ViewModel.this;
                    String str3 = this.$answerId;
                    this.label = 1;
                    obj = solveDetailV9ViewModel.e(str3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                SolveDetailV9ViewModel.this.updateLanguageButtonStateWithLanguage(str);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            SolveDetailV9ViewModel.this.updateLanguageButtonStateWithLanguage(str);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$loadAttempts$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$LoadAttemptsResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$loadAttempts$2", f = "SolveDetailV9ViewModel.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {158, 161, 186}, m = "invokeSuspend", n = {"$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "renderProtocol", "enableMultiModel", "$this$withContext", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "renderProtocol", "attemptDataList", "initialAnswerId", "enableMultiModel"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
    @SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$loadAttempts$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,685:1\n1869#2,2:686\n*S KotlinDebug\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$loadAttempts$2\n*L\n164#1:686,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LoadAttemptsResult>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SolveDetailV9ViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c9 A[LOOP:0: B:32:0x00c3->B:34:0x00c9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:39:0x0100  */
        /* JADX WARN: Code duplicated, block: B:41:0x011a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x011b  */
        /* JADX WARN: Code duplicated, block: B:47:0x012b  */
        /* JADX WARN: Code duplicated, block: B:50:0x0146  */
        /* JADX WARN: Code duplicated, block: B:52:0x014c  */
        /* JADX WARN: Code duplicated, block: B:54:0x0155  */
        /* JADX WARN: Code duplicated, block: B:56:0x015b  */
        public final Object invokeSuspend(Object obj) {
            String questionId;
            CoroutineScope coroutineScope;
            String questionRenderProtocol;
            String str;
            String str2;
            boolean z;
            List<AnswerAttemptEntity> list;
            List arrayList;
            String answerId;
            Object byAnswerId;
            String str3;
            boolean z2;
            String str4;
            AnswerAttemptEntity answerAttemptEntity;
            String string;
            int value;
            String fromAnswerId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    questionId = (String) this.L$1;
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope2;
                } else {
                    if (i == 2) {
                        z = this.Z$0;
                        String str5 = (String) this.L$2;
                        String str6 = (String) this.L$1;
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str5;
                        str2 = str6;
                        list = (List) obj;
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            answerId = SolveDetailV9ViewModel.this.getAnswerId();
                            if (answerId == null) {
                                return LoadAttemptsResult.Empty.INSTANCE;
                            }
                            AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                            this.L$0 = coroutineScope;
                            this.L$1 = str2;
                            this.L$2 = str;
                            this.L$3 = arrayList;
                            this.L$4 = answerId;
                            this.Z$0 = z;
                            this.label = 3;
                            byAnswerId = answerAttemptRepo.getByAnswerId(answerId, this);
                            if (byAnswerId == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = answerId;
                            z2 = z;
                            obj = byAnswerId;
                            str4 = str2;
                        } else {
                            for (AnswerAttemptEntity answerAttemptEntity2 : list) {
                                arrayList.add(new AnswerFragmentDataV9(str2, answerAttemptEntity2.getAnswerId(), answerAttemptEntity2.getAttemptNo(), SolveAIModelConfig.INSTANCE.normalizeRememberedModel(answerAttemptEntity2.getAnswerDisplayModel(), z), answerAttemptEntity2.getStatus(), str, answerAttemptEntity2.getFromAnswerId()));
                            }
                        }
                        return new LoadAttemptsResult.Success(arrayList, str);
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = this.Z$0;
                    String str7 = (String) this.L$4;
                    List list2 = (List) this.L$3;
                    String str8 = (String) this.L$2;
                    String str9 = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    str3 = str7;
                    arrayList = list2;
                    str = str8;
                    str4 = str9;
                }
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                SolveAIModelConfig solveAIModelConfig = SolveAIModelConfig.INSTANCE;
                if (answerAttemptEntity != null || (string = answerAttemptEntity.getAnswerDisplayModel()) == null) {
                    string = Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue());
                }
                String strNormalizeRememberedModel = solveAIModelConfig.normalizeRememberedModel(string, z2);
                if (answerAttemptEntity != null) {
                    value = answerAttemptEntity.getStatus();
                } else {
                    value = SolvedProblemStatus.ANALYZING.getValue();
                }
                int i2 = value;
                if (answerAttemptEntity != null) {
                    fromAnswerId = answerAttemptEntity.getFromAnswerId();
                } else {
                    fromAnswerId = null;
                }
                arrayList.add(new AnswerFragmentDataV9(str4, str3, 0, strNormalizeRememberedModel, i2, str, fromAnswerId));
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "首解创建初始答案: answerId=" + str3 + ", answerDisplayModel=" + strNormalizeRememberedModel);
                return new LoadAttemptsResult.Success(arrayList, str);
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            questionId = SolveDetailV9ViewModel.this.getQuestionId();
            if (questionId == null) {
                return LoadAttemptsResult.Empty.INSTANCE;
            }
            SolveyRepository solveyRepositoryF = SolveDetailV9ViewModel.this.f();
            this.L$0 = coroutineScope3;
            this.L$1 = questionId;
            this.label = 1;
            Object byQuestionId = solveyRepositoryF.getByQuestionId(questionId, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope3;
            obj = byQuestionId;
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (solvedProblem == null || (questionRenderProtocol = solvedProblem.getQuestionRenderProtocol()) == null) {
                questionRenderProtocol = RenderProtocol.LEGACY_V4;
            }
            boolean zShouldEnableMultiModelForRenderProtocol = SolveAIModelConfig.INSTANCE.shouldEnableMultiModelForRenderProtocol(questionRenderProtocol);
            AnswerAttemptRepository answerAttemptRepo2 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
            this.L$0 = coroutineScope;
            this.L$1 = questionId;
            this.L$2 = questionRenderProtocol;
            this.Z$0 = zShouldEnableMultiModelForRenderProtocol;
            this.label = 2;
            Object objLoadAttempts = answerAttemptRepo2.loadAttempts(questionId, this);
            if (objLoadAttempts == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = questionRenderProtocol;
            str2 = questionId;
            obj = objLoadAttempts;
            z = zShouldEnableMultiModelForRenderProtocol;
            list = (List) obj;
            arrayList = new ArrayList();
            if (list.isEmpty()) {
                while (r15.hasNext()) {
                    arrayList.add(new AnswerFragmentDataV9(str2, answerAttemptEntity2.getAnswerId(), answerAttemptEntity2.getAttemptNo(), SolveAIModelConfig.INSTANCE.normalizeRememberedModel(answerAttemptEntity2.getAnswerDisplayModel(), z), answerAttemptEntity2.getStatus(), str, answerAttemptEntity2.getFromAnswerId()));
                }
            } else {
                answerId = SolveDetailV9ViewModel.this.getAnswerId();
                if (answerId == null) {
                    return LoadAttemptsResult.Empty.INSTANCE;
                }
                AnswerAttemptRepository answerAttemptRepo3 = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
                this.L$0 = coroutineScope;
                this.L$1 = str2;
                this.L$2 = str;
                this.L$3 = arrayList;
                this.L$4 = answerId;
                this.Z$0 = z;
                this.label = 3;
                byAnswerId = answerAttemptRepo3.getByAnswerId(answerId, this);
                if (byAnswerId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = answerId;
                z2 = z;
                obj = byAnswerId;
                str4 = str2;
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                SolveAIModelConfig solveAIModelConfig2 = SolveAIModelConfig.INSTANCE;
                if (answerAttemptEntity != null) {
                    string = Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue());
                } else {
                    string = Preferences.INSTANCE.getGlobal().getString(MoreAITypeKt.KEY_USER_SELECT_AI_TYPE, MoreAIType.Solvely.getValue());
                }
                String strNormalizeRememberedModel2 = solveAIModelConfig2.normalizeRememberedModel(string, z2);
                if (answerAttemptEntity != null) {
                    value = answerAttemptEntity.getStatus();
                } else {
                    value = SolvedProblemStatus.ANALYZING.getValue();
                }
                int i3 = value;
                if (answerAttemptEntity != null) {
                    fromAnswerId = answerAttemptEntity.getFromAnswerId();
                } else {
                    fromAnswerId = null;
                }
                arrayList.add(new AnswerFragmentDataV9(str4, str3, 0, strNormalizeRememberedModel2, i3, str, fromAnswerId));
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "首解创建初始答案: answerId=" + str3 + ", answerDisplayModel=" + strNormalizeRememberedModel2);
            }
            return new LoadAttemptsResult.Success(arrayList, str);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LoadAttemptsResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$recordLog$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$recordLog$1", f = "SolveDetailV9ViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                CacheUtil cacheUtil = CacheUtil.INSTANCE;
                if (cacheUtil.isFirstInSolveyDetail()) {
                    FirebaseLogger.INSTANCE.logEvent("Solve_Solving_FirstPageEnter");
                }
                cacheUtil.recordInSolveyDetail();
                String questionId = SolveDetailV9ViewModel.this.getQuestionId();
                if (questionId == null) {
                    questionId = "";
                }
                cacheUtil.recordUniqueSolveyDetail(questionId);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Boolean isMultipleMode = App.INSTANCE.getSolveVMV3().getIsMultipleMode();
                if (isMultipleMode != null) {
                    linkedHashMap.put(FirebaseEvent.QNumber, isMultipleMode.booleanValue() ? FirebaseEvent.Multiple : FirebaseEvent.Single);
                }
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                firebaseLogger.logEvent(FirebaseEvent.Solve_Solving_PageEnter, linkedHashMap);
                if (SolveDetailV9ViewModel.this.getFromScan()) {
                    firebaseLogger.logEvent(FirebaseEvent.Answer_Page_From_Scan);
                }
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "页面进入: questionId=" + SolveDetailV9ViewModel.this.getQuestionId());
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveDetailV9ViewModel.this.TAG, "记录日志失败: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$synchronizeQuestionStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$synchronizeQuestionStatus$1", f = "SolveDetailV9ViewModel.kt", i = {0}, l = {458, 462, 466}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSolveDetailV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$synchronizeQuestionStatus$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,685:1\n295#2,2:686\n*S KotlinDebug\n*F\n+ 1 SolveDetailV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9ViewModel$synchronizeQuestionStatus$1\n*L\n460#1:686,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0086  */
        /* JADX WARN: Code duplicated, block: B:38:0x009b  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b2 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            String questionId;
            Object next;
            SolvedProblem solvedProblem;
            SolveDetailV9ViewModel solveDetailV9ViewModel;
            Integer status;
            SolvedProblemStatus solvedProblemStatus;
            SolveyRepository solveyRepositoryF;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    questionId = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    solvedProblem = (SolvedProblem) obj;
                    if (solvedProblem != null) {
                        solveDetailV9ViewModel = SolveDetailV9ViewModel.this;
                        status = solvedProblem.getStatus();
                        solvedProblemStatus = SolvedProblemStatus.SUCCESS;
                        int value = solvedProblemStatus.getValue();
                        if (status != null || status.intValue() != value) {
                            solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus.getValue()));
                            solveyRepositoryF = solveDetailV9ViewModel.f();
                            this.label = 3;
                            if (solveyRepositoryF.update(solvedProblem, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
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
            questionId = SolveDetailV9ViewModel.this.getQuestionId();
            if (questionId == null) {
                return Unit.INSTANCE;
            }
            AnswerAttemptRepository answerAttemptRepo = SolveDetailV9ViewModel.this.getAnswerAttemptRepo();
            this.L$0 = questionId;
            this.label = 1;
            obj = answerAttemptRepo.loadAttempts(questionId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            Iterator it = ((List) obj).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AnswerAttemptEntity) next).getStatus() != SolvedProblemStatus.SUCCESS.getValue());
            if (((AnswerAttemptEntity) next) != null) {
                SolveyRepository solveyRepositoryF2 = SolveDetailV9ViewModel.this.f();
                this.L$0 = null;
                this.label = 2;
                obj = solveyRepositoryF2.getByQuestionId(questionId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null) {
                    solveDetailV9ViewModel = SolveDetailV9ViewModel.this;
                    status = solvedProblem.getStatus();
                    solvedProblemStatus = SolvedProblemStatus.SUCCESS;
                    int value2 = solvedProblemStatus.getValue();
                    if (status != null) {
                        solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus.getValue()));
                        solveyRepositoryF = solveDetailV9ViewModel.f();
                        this.label = 3;
                        if (solveyRepositoryF.update(solvedProblem, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus.getValue()));
                        solveyRepositoryF = solveDetailV9ViewModel.f();
                        this.label = 3;
                        if (solveyRepositoryF.update(solvedProblem, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$updateLanguageButtonState$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$updateLanguageButtonState$1", f = "SolveDetailV9ViewModel.kt", i = {}, l = {625}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveDetailV9ViewModel.this.new AnonymousClass1(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) != 3) {
                    SolveDetailV9ViewModel.this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
                    return Unit.INSTANCE;
                }
                String str2 = this.$answerId;
                if (str2 == null || str2.length() == 0) {
                    str = null;
                } else {
                    SolveDetailV9ViewModel solveDetailV9ViewModel = SolveDetailV9ViewModel.this;
                    String str3 = this.$answerId;
                    this.label = 1;
                    obj = solveDetailV9ViewModel.e(str3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                SolveDetailV9ViewModel.this.updateLanguageButtonStateWithLanguage(str);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            SolveDetailV9ViewModel.this.updateLanguageButtonStateWithLanguage(str);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$updateUnreadStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel$updateUnreadStatus$1", f = "SolveDetailV9ViewModel.kt", i = {0}, l = {127, 131}, m = "invokeSuspend", n = {"solvedProblemRepository"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionId;
        Object L$0;
        int label;
        final /* synthetic */ SolveDetailV9ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SolveDetailV9ViewModel solveDetailV9ViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.this$0 = solveDetailV9ViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$questionId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            SolveyRepository solveyRepository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        solveyRepository = (SolveyRepository) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "更新已读状态: questionId=" + this.$questionId + ", unread=false");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                solveyRepository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
                String str = this.$questionId;
                this.L$0 = solveyRepository;
                this.label = 1;
                obj = solveyRepository.getByQuestionId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SolvedProblem solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null) {
                    Integer status = solvedProblem.getStatus();
                    int value = SolvedProblemStatus.SUCCESS.getValue();
                    if (status != null && status.intValue() == value) {
                        String str2 = this.$questionId;
                        this.L$0 = null;
                        this.label = 2;
                        if (solveyRepository.updateUnread(str2, false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "更新已读状态: questionId=" + this.$questionId + ", unread=false");
                    }
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "更新已读状态失败: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SolveDetailV9ViewModel() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._thinkingText = MutableStateFlow;
        this.thinkingText = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<SolveDetailV9Event> MutableStateFlow2 = StateFlowKt.MutableStateFlow((Object) null);
        this._latestSolvingEvent = MutableStateFlow2;
        this.latestSolvingEvent = FlowKt.asStateFlow(MutableStateFlow2);
        this.answerAttemptRepo = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.i2
            public final Object invoke() {
                return SolveDetailV9ViewModel.d();
            }
        });
        this.solvedProblemRepo = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.j2
            public final Object invoke() {
                return SolveDetailV9ViewModel.g();
            }
        });
        MutableStateFlow<LanguageButtonState> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new LanguageButtonState(false, null, false, null, 15, null));
        this._languageButtonState = MutableStateFlow3;
        this.languageButtonState = FlowKt.asStateFlow(MutableStateFlow3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnswerAttemptRepository d() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, Continuation<? super String> continuation) {
        SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1 solveDetailV9ViewModel$getSolveLanguageFromAnswer$1;
        String solveLanguage;
        if (continuation instanceof SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1) {
            solveDetailV9ViewModel$getSolveLanguageFromAnswer$1 = (SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1) continuation;
            int i = solveDetailV9ViewModel$getSolveLanguageFromAnswer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                solveDetailV9ViewModel$getSolveLanguageFromAnswer$1.label = i - Integer.MIN_VALUE;
            } else {
                solveDetailV9ViewModel$getSolveLanguageFromAnswer$1 = new SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1(this, continuation);
            }
        } else {
            solveDetailV9ViewModel$getSolveLanguageFromAnswer$1 = new SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1(this, continuation);
        }
        Object byAnswerId = solveDetailV9ViewModel$getSolveLanguageFromAnswer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = solveDetailV9ViewModel$getSolveLanguageFromAnswer$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(byAnswerId);
            AnswerAttemptRepository answerAttemptRepo = getAnswerAttemptRepo();
            solveDetailV9ViewModel$getSolveLanguageFromAnswer$1.label = 1;
            byAnswerId = answerAttemptRepo.getByAnswerId(str, solveDetailV9ViewModel$getSolveLanguageFromAnswer$1);
            if (byAnswerId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(byAnswerId);
        }
        AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
        if (answerAttemptEntity == null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null || solveLanguage.length() <= 0) {
            return null;
        }
        return solveLanguage;
    }

    public static final SolveyRepository g() {
        return new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnswerAttemptRepository getAnswerAttemptRepo() {
        return (AnswerAttemptRepository) this.answerAttemptRepo.getValue();
    }

    public final void appendThinkingContent(@NotNull String chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        MutableStateFlow<String> mutableStateFlow = this._thinkingText;
        mutableStateFlow.setValue(mutableStateFlow.getValue() + chunk);
    }

    @Nullable
    public final Object buildRetryAnswerRequest(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super RetryAnswerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    @Nullable
    public final Object buildRetryFirstSolveRequest(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super RetryFirstSolveResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    @Nullable
    public final Object checkAnswerStatus(@NotNull String str, @NotNull Continuation<? super AnswerStatusResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object checkFirstAnswerSolving(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object createNewAnswerForReAnswer(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super CreateAnswerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    public final SolveyRepository f() {
        return (SolveyRepository) this.solvedProblemRepo.getValue();
    }

    @Nullable
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final Object getCurrentSolveLanguage(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    public final boolean getFromHistory() {
        return this.fromHistory;
    }

    public final boolean getFromScan() {
        return this.fromScan;
    }

    @Nullable
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    public final StateFlow<LanguageButtonState> getLanguageButtonState() {
        return this.languageButtonState;
    }

    @NotNull
    public final StateFlow<SolveDetailV9Event> getLatestSolvingEvent() {
        return this.latestSolvingEvent;
    }

    @Nullable
    public final Object getProblemForStayTime(@NotNull Continuation<? super SolvedProblem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    @Nullable
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final StateFlow<String> getThinkingText() {
        return this.thinkingText;
    }

    public final void initArgs(@Nullable String questionId, @Nullable String answerId, @Nullable String imagePath, boolean fromScan, boolean fromHistory) {
        if (this.questionId == null) {
            this.questionId = questionId;
        }
        if (this.answerId == null) {
            this.answerId = answerId;
        }
        if (this.imagePath == null) {
            this.imagePath = imagePath;
        }
        this.fromScan = fromScan;
        this.fromHistory = fromHistory;
    }

    public final void initLanguageButtonState(@Nullable String answerId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(answerId, null), 2, (Object) null);
    }

    @Nullable
    public final Object loadAttempts(@NotNull Continuation<? super LoadAttemptsResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    public final void recordLog() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public final void resetRenderingState() {
        this._thinkingText.setValue("");
        this._latestSolvingEvent.setValue((Object) null);
    }

    public final void synchronizeQuestionStatus() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public final void updateLanguageButtonEnabled(boolean isSolving) {
        MutableStateFlow<LanguageButtonState> mutableStateFlow = this._languageButtonState;
        mutableStateFlow.setValue(LanguageButtonState.copy$default((LanguageButtonState) mutableStateFlow.getValue(), false, null, !isSolving, null, 11, null));
    }

    public final void updateLanguageButtonState(@Nullable String answerId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(answerId, null), 2, (Object) null);
    }

    public final void updateLanguageButtonStateWithLanguage(@Nullable String solveLanguage) {
        if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) != 3) {
            this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
            return;
        }
        if (solveLanguage != null && solveLanguage.length() != 0) {
            this._languageButtonState.setValue(new LanguageButtonState(true, SolveLanguageConfig.INSTANCE.getDisplayTextForLanguage(solveLanguage), ((LanguageButtonState) this._languageButtonState.getValue()).isEnabled(), solveLanguage));
        } else {
            this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
        }
    }

    public final void updateSolvingEvent(@NotNull SolveDetailV9Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._latestSolvingEvent.setValue(event);
    }

    public final void updateUnreadStatus() {
        String str = this.questionId;
        if (str == null) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(str, this, null), 2, (Object) null);
    }
}
