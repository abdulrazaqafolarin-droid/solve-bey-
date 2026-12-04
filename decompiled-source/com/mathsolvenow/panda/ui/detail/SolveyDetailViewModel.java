package com.mathsolvenow.panda.ui.detail;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.SolveLanguageConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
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

/* JADX INFO: compiled from: SolveyDetailViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0014\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\r\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d¢\u0006\u0004\b\r\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010\fJ\u0017\u0010!\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\fJ\u0017\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0003J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b(\u0010\u0007R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\fR\"\u00102\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u0010\fR(\u00106\u001a\b\u0012\u0004\u0012\u00020\u0016058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020C0F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "answerId", "l", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getSolveProblemByQuestionId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "readProblem", "(Ljava/lang/String;)V", "feedback", "setFeedback", "(Ljava/lang/String;Ljava/lang/String;)V", "feedBack", "Lkotlin/Function1;", "", "callback", "questionFeedback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "", CampaignEx.JSON_KEY_TITLE, "description", "", "starNumber", "Lkotlin/Function0;", "success", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "initLanguageButtonState", "updateLanguageButtonState", "solveLanguage", "updateLanguageButtonStateWithLanguage", "synchronizeQuestionStatus", "isSolving", "updateLanguageButtonEnabled", "(Z)V", "getCurrentSolveLanguage", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Ljava/lang/String;", "getQuestionId", "()Ljava/lang/String;", "setQuestionId", "from", "getFrom", "setFrom", "Landroidx/lifecycle/MutableLiveData;", "solvedProblem", "Landroidx/lifecycle/MutableLiveData;", "getSolvedProblem", "()Landroidx/lifecycle/MutableLiveData;", "setSolvedProblem", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepo$delegate", "Lkotlin/Lazy;", "getAnswerAttemptRepo", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "answerAttemptRepo", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel$LanguageButtonState;", "_languageButtonState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "languageButtonState", "Lkotlinx/coroutines/flow/StateFlow;", "getLanguageButtonState", "()Lkotlinx/coroutines/flow/StateFlow;", "LanguageButtonState", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveyDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyDetailViewModel.kt\ncom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
public class SolveyDetailViewModel extends BaseViewModel {

    @NotNull
    private final MutableStateFlow<LanguageButtonState> _languageButtonState;

    @NotNull
    private final StateFlow<LanguageButtonState> languageButtonState;

    @NotNull
    private final SolveyRepository repository;

    @NotNull
    private String questionId = "";

    @NotNull
    private String from = "";

    @NotNull
    private MutableLiveData<SolvedProblem> solvedProblem = new MutableLiveData<>();

    /* JADX INFO: renamed from: answerAttemptRepo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy answerAttemptRepo = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.l2
        public final Object invoke() {
            return SolveyDetailViewModel.h();
        }
    });

    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveyDetailViewModel$LanguageButtonState;", "", "isVisible", "", "displayText", "", "isEnabled", "currentSolveLanguage", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;)V", "()Z", "getDisplayText", "()Ljava/lang/String;", "getCurrentSolveLanguage", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$feedback$2", f = "SolveyDetailViewModel.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Ref.ObjectRef<Map<String, Object>> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Map<String, Object>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$map = objectRef;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$map, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts((Map) this.$map.element);
                this.label = 1;
                obj = apiService.feedback(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$getCurrentSolveLanguage$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$getCurrentSolveLanguage$2", f = "SolveyDetailViewModel.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String str = this.$answerId;
                this.label = 1;
                obj = answerAttemptDao.getByAnswerId(str, this);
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$initLanguageButtonState$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$initLanguageButtonState$1", f = "SolveyDetailViewModel.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyDetailViewModel.this.new AnonymousClass1(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) != 3) {
                    SolveyDetailViewModel.this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
                    return Unit.INSTANCE;
                }
                String str2 = this.$answerId;
                if (str2 == null || str2.length() == 0) {
                    str = null;
                } else {
                    SolveyDetailViewModel solveyDetailViewModel = SolveyDetailViewModel.this;
                    String str3 = this.$answerId;
                    this.label = 1;
                    obj = solveyDetailViewModel.l(str3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                SolveyDetailViewModel.this.updateLanguageButtonStateWithLanguage(str);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            SolveyDetailViewModel.this.updateLanguageButtonStateWithLanguage(str);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$questionFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$questionFeedback$1", f = "SolveyDetailViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ String $feedBack;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$questionId = str;
            this.$feedBack = str2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$questionId, this.$feedBack, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId), TuplesKt.to("feedBack", this.$feedBack)}));
                this.label = 1;
                obj = apiService.questionFeedback(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$readProblem$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$readProblem$1", f = "SolveyDetailViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyDetailViewModel.this.new AnonymousClass1(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository repository = SolveyDetailViewModel.this.getRepository();
                String str = this.$questionId;
                this.label = 1;
                if (repository.readProblem(str, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$setFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$setFeedback$1", f = "SolveyDetailViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $feedback;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$feedback = str;
            this.$questionId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyDetailViewModel.this.new AnonymousClass1(this.$feedback, this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository repository = SolveyDetailViewModel.this.getRepository();
                String str = this.$feedback;
                String str2 = this.$questionId;
                this.label = 1;
                if (repository.setFeedback(str, str2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$synchronizeQuestionStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$synchronizeQuestionStatus$1", f = "SolveyDetailViewModel.kt", i = {}, l = {239, 243}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyDetailViewModel.this.new AnonymousClass1(continuation);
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
            String questionId = SolveyDetailViewModel.this.getQuestionId();
            SolveyRepository repository = SolveyDetailViewModel.this.getRepository();
            this.label = 1;
            obj = repository.getByQuestionId(questionId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (solvedProblem != null) {
                SolveyDetailViewModel solveyDetailViewModel = SolveyDetailViewModel.this;
                Integer status = solvedProblem.getStatus();
                SolvedProblemStatus solvedProblemStatus = SolvedProblemStatus.SUCCESS;
                int value = solvedProblemStatus.getValue();
                if (status == null || status.intValue() != value) {
                    solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus.getValue()));
                    SolveyRepository repository2 = solveyDetailViewModel.getRepository();
                    this.label = 2;
                    if (repository2.update(solvedProblem, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$updateLanguageButtonState$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$updateLanguageButtonState$1", f = "SolveyDetailViewModel.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveyDetailViewModel.this.new AnonymousClass1(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) != 3) {
                    SolveyDetailViewModel.this._languageButtonState.setValue(new LanguageButtonState(false, null, false, null, 14, null));
                    return Unit.INSTANCE;
                }
                String str2 = this.$answerId;
                if (str2 == null || str2.length() == 0) {
                    str = null;
                } else {
                    SolveyDetailViewModel solveyDetailViewModel = SolveyDetailViewModel.this;
                    String str3 = this.$answerId;
                    this.label = 1;
                    obj = solveyDetailViewModel.l(str3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                SolveyDetailViewModel.this.updateLanguageButtonStateWithLanguage(str);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            SolveyDetailViewModel.this.updateLanguageButtonStateWithLanguage(str);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SolveyDetailViewModel() {
        MutableStateFlow<LanguageButtonState> MutableStateFlow = StateFlowKt.MutableStateFlow(new LanguageButtonState(false, null, false, null, 15, null));
        this._languageButtonState = MutableStateFlow;
        this.languageButtonState = FlowKt.asStateFlow(MutableStateFlow);
        this.repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void feedback$default(SolveyDetailViewModel solveyDetailViewModel, SolvedProblem solvedProblem, List list, String str, Integer num, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedback");
        }
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.detail.i2
                public final Object invoke() {
                    return SolveyDetailViewModel.i();
                }
            };
        }
        solveyDetailViewModel.feedback(solvedProblem, list, str, num, function0);
    }

    public static final AnswerAttemptRepository h() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    public static final Unit i() {
        return Unit.INSTANCE;
    }

    public static final Unit j(Function0 function0, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit k(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        ToastUtils.showShort(appException.getMessage(), new Object[0]);
        return Unit.INSTANCE;
    }

    public static final Unit m(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function1.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static final Unit n(Function1 function1, AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        function1.invoke(Boolean.FALSE);
        Log.d(LogExtKt.TAG, "questionFeedback: " + appException);
        return Unit.INSTANCE;
    }

    public final void feedback(@Nullable SolvedProblem problem, @NotNull List<String> title, @NotNull String description, @Nullable Integer starNumber, @NotNull final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(success, "success");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        if (!title.isEmpty()) {
            ((Map) objectRef.element).put(CampaignEx.JSON_KEY_TITLE, CollectionsKt.joinToString$default(title, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (description.length() > 0) {
            ((Map) objectRef.element).put("description", description);
        }
        if (((Map) objectRef.element).isEmpty()) {
            return;
        }
        if (starNumber != null) {
            ((Map) objectRef.element).put("star", starNumber);
        }
        ((Map) objectRef.element).put("scene", "solve");
        String questionId = problem != null ? problem.getQuestionId() : null;
        if (TextUtils.isEmpty(questionId)) {
            questionId = this.questionId;
        }
        Map map = (Map) objectRef.element;
        if (questionId == null) {
            questionId = "";
        }
        map.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        String solvelyTime = problem != null ? problem.getSolvelyTime() : null;
        if (solvelyTime != null) {
            ((Map) objectRef.element).put("solvelyTime", solvelyTime);
        }
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(objectRef, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.m2
            public final Object invoke(Object obj) {
                return SolveyDetailViewModel.j(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.n2
            public final Object invoke(Object obj) {
                return SolveyDetailViewModel.k((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final AnswerAttemptRepository getAnswerAttemptRepo() {
        return (AnswerAttemptRepository) this.answerAttemptRepo.getValue();
    }

    @Nullable
    public final Object getCurrentSolveLanguage(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    @NotNull
    public final StateFlow<LanguageButtonState> getLanguageButtonState() {
        return this.languageButtonState;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final SolveyRepository getRepository() {
        return this.repository;
    }

    public final void getSolveProblemByQuestionId() {
        String str = this.questionId;
        if (str != null) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveyDetailViewModel$getSolveProblemByQuestionId$1$1(this, str, null), 3, (Object) null);
        }
    }

    @NotNull
    public final MutableLiveData<SolvedProblem> getSolvedProblem() {
        return this.solvedProblem;
    }

    public final void initLanguageButtonState(@Nullable String answerId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(answerId, null), 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, Continuation<? super String> continuation) {
        SolveyDetailViewModel$getSolveLanguageFromAnswer$1 solveyDetailViewModel$getSolveLanguageFromAnswer$1;
        String solveLanguage;
        if (continuation instanceof SolveyDetailViewModel$getSolveLanguageFromAnswer$1) {
            solveyDetailViewModel$getSolveLanguageFromAnswer$1 = (SolveyDetailViewModel$getSolveLanguageFromAnswer$1) continuation;
            int i = solveyDetailViewModel$getSolveLanguageFromAnswer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                solveyDetailViewModel$getSolveLanguageFromAnswer$1.label = i - Integer.MIN_VALUE;
            } else {
                solveyDetailViewModel$getSolveLanguageFromAnswer$1 = new SolveyDetailViewModel$getSolveLanguageFromAnswer$1(this, continuation);
            }
        } else {
            solveyDetailViewModel$getSolveLanguageFromAnswer$1 = new SolveyDetailViewModel$getSolveLanguageFromAnswer$1(this, continuation);
        }
        Object byAnswerId = solveyDetailViewModel$getSolveLanguageFromAnswer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = solveyDetailViewModel$getSolveLanguageFromAnswer$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(byAnswerId);
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            solveyDetailViewModel$getSolveLanguageFromAnswer$1.label = 1;
            byAnswerId = answerAttemptDao.getByAnswerId(str, solveyDetailViewModel$getSolveLanguageFromAnswer$1);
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

    public final void questionFeedback(@NotNull String questionId, @NotNull String feedBack, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(feedBack, "feedBack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(questionId, feedBack, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.j2
            public final Object invoke(Object obj) {
                return SolveyDetailViewModel.m(callback, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.k2
            public final Object invoke(Object obj) {
                return SolveyDetailViewModel.n(callback, (AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void readProblem(@NotNull String questionId) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(questionId, null), 3, (Object) null);
    }

    public final void setFeedback(@NotNull String feedback, @NotNull String questionId) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(feedback, questionId, null), 3, (Object) null);
    }

    public final void setFrom(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setSolvedProblem(@NotNull MutableLiveData<SolvedProblem> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.solvedProblem = mutableLiveData;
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
}
