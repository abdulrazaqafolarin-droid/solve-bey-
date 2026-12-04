package com.mathsolvenow.panda.ui.main.history;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.QuestionBeanV2;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.AttemptKey;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository;
import com.mathsolvenow.panda.ui.ask.AskIntentData;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HistoryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J,\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019J\"\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\r2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00130\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistoryViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "attemptRepository", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "solvedProblems", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "getSolvedProblems", "()Landroidx/lifecycle/MutableLiveData;", "setSolvedProblems", "(Landroidx/lifecycle/MutableLiveData;)V", "updateAnalyzingProblems", "", "feedback", CampaignEx.JSON_KEY_TITLE, "", "description", "success", "Lkotlin/Function0;", "handleAskClick", "problem", "callback", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryViewModel extends BaseViewModel {

    @NotNull
    private final AnswerAttemptRepository attemptRepository;

    @NotNull
    private final SolveyRepository repository;

    @NotNull
    private MutableLiveData<List<SolvedProblemWithMessageSummary>> solvedProblems;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$feedback$2", f = "HistoryViewModel.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Ref.ObjectRef<Map<String, String>> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Map<String, String>> objectRef, Continuation<? super AnonymousClass2> continuation) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1", f = "HistoryViewModel.kt", i = {0}, l = {103, 118, 133}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/mathsolvenow/panda/ui/main/history/HistoryViewModel$handleAskClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<AskIntentData, Unit> $callback;
        final /* synthetic */ SolvedProblemWithMessageSummary $problem;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HistoryViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1$1", f = "HistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AskIntentData $askIntentData;
            final /* synthetic */ Function1<AskIntentData, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00491(Function1<? super AskIntentData, Unit> function1, AskIntentData askIntentData, Continuation<? super C00491> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$askIntentData = askIntentData;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00491(this.$callback, this.$askIntentData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(this.$askIntentData);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: HistoryViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$handleAskClick$1$2", f = "HistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AskIntentData $askIntentData;
            final /* synthetic */ Function1<AskIntentData, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function1<? super AskIntentData, Unit> function1, AskIntentData askIntentData, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$askIntentData = askIntentData;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, this.$askIntentData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(this.$askIntentData);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, Function1<? super AskIntentData, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$problem = solvedProblemWithMessageSummary;
            this.$callback = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$problem, this.$callback, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        public final Object invokeSuspend(Object obj) {
            String answerId;
            String questionId;
            Object attempts;
            String language;
            String solveLanguage;
            String answerId2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        questionId = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        attempts = obj;
                    } else {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                questionId = this.$problem.getProblem().getQuestionId();
                AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                this.L$0 = questionId;
                this.label = 1;
                attempts = answerAttemptDao.getAttempts(questionId, this);
                if (attempts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str = questionId;
                AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) CollectionsKt.lastOrNull((List) attempts);
                if (answerAttemptEntity == null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                    AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = App.INSTANCE.getAppResolveDetailViewModelV2();
                    language = this.$problem.getProblem().getLanguage();
                    if (language == null) {
                        language = "";
                    }
                    solveLanguage = appResolveDetailViewModelV2.getSolveLanguage(language);
                } else {
                    if (solveLanguage.length() <= 0) {
                        solveLanguage = null;
                    }
                    if (solveLanguage == null) {
                        AppResolveDetailViewModelV2 appResolveDetailViewModelV3 = App.INSTANCE.getAppResolveDetailViewModelV2();
                        language = this.$problem.getProblem().getLanguage();
                        if (language == null) {
                            language = "";
                        }
                        solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
                    }
                }
                String str2 = solveLanguage;
                String questionText = this.$problem.getProblem().getQuestionText();
                String str3 = questionText == null ? "" : questionText;
                String solvelyTime = this.$problem.getProblem().getSolvelyTime();
                String str4 = solvelyTime == null ? "" : solvelyTime;
                ProblemMessage message = this.$problem.getMessage();
                AskIntentData askIntentData = new AskIntentData(1, str, str3, str4, 0, (message == null || (answerId2 = message.getAnswerId()) == null) ? "" : answerId2, null, false, null, null, null, str2, null, false, 14288, null);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00491 c00491 = new C00491(this.$callback, askIntentData, null);
                this.L$0 = null;
                this.label = 2;
                if (BuildersKt.withContext(main, c00491, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("HistoryViewModel", "从历史记录获取最后一个答案语言失败: " + e.getMessage());
                String questionId2 = this.$problem.getProblem().getQuestionId();
                String questionText2 = this.$problem.getProblem().getQuestionText();
                String str5 = questionText2 == null ? "" : questionText2;
                String solvelyTime2 = this.$problem.getProblem().getSolvelyTime();
                String str6 = solvelyTime2 == null ? "" : solvelyTime2;
                ProblemMessage message2 = this.$problem.getMessage();
                String str7 = (message2 == null || (answerId = message2.getAnswerId()) == null) ? "" : answerId;
                AppResolveDetailViewModelV2 appResolveDetailViewModelV4 = App.INSTANCE.getAppResolveDetailViewModelV2();
                String language2 = this.$problem.getProblem().getLanguage();
                AskIntentData askIntentData2 = new AskIntentData(1, questionId2, str5, str6, 0, str7, null, false, null, null, null, appResolveDetailViewModelV4.getSolveLanguage(language2 != null ? language2 : ""), null, false, 14288, null);
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, askIntentData2, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$updateAnalyzingProblems$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$updateAnalyzingProblems$1", f = "HistoryViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/mathsolvenow/panda/ui/main/history/HistoryViewModel$updateAnalyzingProblems$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1869#2,2:142\n*S KotlinDebug\n*F\n+ 1 HistoryViewModel.kt\ncom/mathsolvenow/panda/ui/main/history/HistoryViewModel$updateAnalyzingProblems$1\n*L\n51#1:142,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistoryViewModel$updateAnalyzingProblems$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HistoryViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$updateAnalyzingProblems$1$1", f = "HistoryViewModel.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00501 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends QuestionBeanV2>>>, Object> {
            final /* synthetic */ List<AttemptKey> $analyzingAnswerIds;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00501(List<AttemptKey> list, Continuation<? super C00501> continuation) {
                super(1, continuation);
                this.$analyzingAnswerIds = list;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00501(this.$analyzingAnswerIds, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    QuestionStatusRepository questionStatusRepository = QuestionStatusRepository.INSTANCE;
                    List<AttemptKey> list = this.$analyzingAnswerIds;
                    this.label = 1;
                    obj = questionStatusRepository.fetchQuestionStatus(list, this);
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

            public final Object invoke(Continuation<? super BaseResponse<List<QuestionBeanV2>>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public static final Unit d(HistoryViewModel historyViewModel, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(historyViewModel), (CoroutineContext) null, (CoroutineStart) null, new HistoryViewModel$updateAnalyzingProblems$1$2$1$1(historyViewModel, (QuestionBeanV2) it.next(), null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(AppException appException) {
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HistoryViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepository = HistoryViewModel.this.attemptRepository;
                this.label = 1;
                obj = answerAttemptRepository.getAttemptKeysNeedingUpdate(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            HistoryViewModel historyViewModel = HistoryViewModel.this;
            C00501 c00501 = new C00501(list, null);
            final HistoryViewModel historyViewModel2 = HistoryViewModel.this;
            BaseViewModelExtKt.request$default(historyViewModel, c00501, new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.u
                public final Object invoke(Object obj2) {
                    return HistoryViewModel.AnonymousClass1.d(historyViewModel2, (List) obj2);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.v
                public final Object invoke(Object obj2) {
                    return HistoryViewModel.AnonymousClass1.e((AppException) obj2);
                }
            }, false, null, 24, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HistoryViewModel() {
        AppDatabase.Companion companion = AppDatabase.INSTANCE;
        this.attemptRepository = new AnswerAttemptRepository(companion.getDatabase().answerAttemptDao());
        this.solvedProblems = new MutableLiveData<>();
        this.repository = new SolveyRepository(companion.getDatabase().solvedProblemDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void feedback$default(HistoryViewModel historyViewModel, List list, String str, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.main.history.t
                public final Object invoke() {
                    return HistoryViewModel.e();
                }
            };
        }
        historyViewModel.feedback(list, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        ToastUtils.showShort(appException.getMessage(), new Object[0]);
        return Unit.INSTANCE;
    }

    public final void feedback(@NotNull List<String> title, @NotNull String description, @NotNull final Function0<Unit> success) {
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
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(objectRef, null), new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.r
            public final Object invoke(Object obj) {
                return HistoryViewModel.f(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.s
            public final Object invoke(Object obj) {
                return HistoryViewModel.g((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final SolveyRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final MutableLiveData<List<SolvedProblemWithMessageSummary>> getSolvedProblems() {
        return this.solvedProblems;
    }

    public final void handleAskClick(@NotNull SolvedProblemWithMessageSummary problem, @NotNull Function1<? super AskIntentData, Unit> callback) {
        Intrinsics.checkNotNullParameter(problem, "problem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(problem, callback, null), 2, (Object) null);
    }

    public final void setSolvedProblems(@NotNull MutableLiveData<List<SolvedProblemWithMessageSummary>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.solvedProblems = mutableLiveData;
    }

    public final void updateAnalyzingProblems() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
