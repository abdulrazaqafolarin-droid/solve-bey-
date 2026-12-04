package com.mathsolvenow.panda.ui.detail;

import android.util.Log;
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
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswerAttemptViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J]\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u0010\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/AnswerAttemptViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "feedBack", "", "attemptNo", "answerId", "Lkotlin/Function1;", "", "", "callback", "questionFeedback", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "feedback", "setFeedback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "solveTime", "", CampaignEx.JSON_KEY_TITLE, "description", "starNumber", "Lkotlin/Function0;", "success", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository$delegate", "Lkotlin/Lazy;", "l", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerAttemptViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: attemptRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy attemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.d1
        public final Object invoke() {
            return AnswerAttemptViewModel.h();
        }
    });

    @NotNull
    private final SolveyRepository repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$feedback$2", f = "AnswerAttemptViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Map<String, Object> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, Object> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$map = map;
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
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(this.$map);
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$questionFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$questionFeedback$1", f = "AnswerAttemptViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $feedBack;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, int i, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$questionId = str;
            this.$feedBack = str2;
            this.$attemptNo = i;
            this.$answerId = str3;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$questionId, this.$feedBack, this.$attemptNo, this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId), TuplesKt.to("feedBack", this.$feedBack), TuplesKt.to("answerPosition", Boxing.boxInt(this.$attemptNo)), TuplesKt.to("answerId", this.$answerId)}));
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$setFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptViewModel$setFeedback$1", f = "AnswerAttemptViewModel.kt", i = {}, l = {63, 66}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $attemptNo;
        final /* synthetic */ String $feedback;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Integer num, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$feedback = str;
            this.$questionId = str2;
            this.$attemptNo = num;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptViewModel.this.new AnonymousClass1(this.$feedback, this.$questionId, this.$attemptNo, continuation);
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
            SolveyRepository repository = AnswerAttemptViewModel.this.getRepository();
            String str = this.$feedback;
            String str2 = this.$questionId;
            this.label = 1;
            if (repository.setFeedback(str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Integer intOrNull = StringsKt.toIntOrNull(this.$feedback);
            if (intOrNull != null) {
                AnswerAttemptRepository answerAttemptRepositoryL = AnswerAttemptViewModel.this.l();
                String str3 = this.$questionId;
                Integer num = this.$attemptNo;
                int iIntValue = intOrNull.intValue();
                this.label = 2;
                if (answerAttemptRepositoryL.setFeedback(str3, num, iIntValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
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

    public static /* synthetic */ void setFeedback$default(AnswerAttemptViewModel answerAttemptViewModel, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        answerAttemptViewModel.setFeedback(str, str2, num);
    }

    public final void feedback(@NotNull String questionId, @NotNull String solveTime, @NotNull List<String> title, @NotNull String description, @Nullable Integer starNumber, int attemptNo, @NotNull String answerId, @NotNull final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(solveTime, "solveTime");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(success, "success");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!title.isEmpty()) {
            linkedHashMap.put(CampaignEx.JSON_KEY_TITLE, CollectionsKt.joinToString$default(title, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (description.length() > 0) {
            linkedHashMap.put("description", description);
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        if (starNumber != null) {
            linkedHashMap.put("star", starNumber);
        }
        linkedHashMap.put("scene", "solve");
        linkedHashMap.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        linkedHashMap.put("solvelyTime", solveTime);
        linkedHashMap.put("answerPosition", Integer.valueOf(attemptNo));
        linkedHashMap.put("answerId", answerId);
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(linkedHashMap, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.g1
            public final Object invoke(Object obj) {
                return AnswerAttemptViewModel.j(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.h1
            public final Object invoke(Object obj) {
                return AnswerAttemptViewModel.k((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final SolveyRepository getRepository() {
        return this.repository;
    }

    public final AnswerAttemptRepository l() {
        return (AnswerAttemptRepository) this.attemptRepository.getValue();
    }

    public final void questionFeedback(@NotNull String questionId, @NotNull String feedBack, int attemptNo, @NotNull String answerId, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(feedBack, "feedBack");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(questionId, feedBack, attemptNo, answerId, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.e1
            public final Object invoke(Object obj) {
                return AnswerAttemptViewModel.m(callback, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.f1
            public final Object invoke(Object obj) {
                return AnswerAttemptViewModel.n(callback, (AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void setFeedback(@NotNull String feedback, @NotNull String questionId, @Nullable Integer attemptNo) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(feedback, questionId, attemptNo, null), 3, (Object) null);
    }
}
