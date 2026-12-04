package com.mathsolvenow.panda.ui.detail.v9;

import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.LanguageUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$handleLanguageSwitch$1", f = "SolveyStreamDetailActivityV9.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {1709, 1744, 1747, 1754, 1760}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "dao", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "answerDisplayModel", "answerAttemptRepo", "attemptNo", V9EventType.ContentSection.QUESTION_TYPE, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "answerDisplayModel", "attemptNo", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "fromAnswerId", "answerDisplayModel", "newAnswer", "attemptNo"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
public final class SolveyStreamDetailActivityV9$handleLanguageSwitch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $currentAnswerId;
    final /* synthetic */ String $newLanguageCode;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$handleLanguageSwitch$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$handleLanguageSwitch$1$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$handleLanguageSwitch$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3284:1\n360#2,7:3285\n1#3:3292\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/SolveyStreamDetailActivityV9$handleLanguageSwitch$1$1\n*L\n1765#1:3285,7\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $currentAnswerId;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ AnswerAttemptEntity $newAnswer;
        final /* synthetic */ String $newLanguageCode;
        final /* synthetic */ String $persistedRenderProtocol;
        final /* synthetic */ SolvedProblem $problem;
        final /* synthetic */ String $questionId;
        int label;
        final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, AnswerAttemptEntity answerAttemptEntity, int i, String str2, String str3, String str4, SolvedProblem solvedProblem, String str5, String str6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = solveyStreamDetailActivityV9;
            this.$questionId = str;
            this.$newAnswer = answerAttemptEntity;
            this.$attemptNo = i;
            this.$answerDisplayModel = str2;
            this.$persistedRenderProtocol = str3;
            this.$fromAnswerId = str4;
            this.$problem = solvedProblem;
            this.$newLanguageCode = str5;
            this.$currentAnswerId = str6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$questionId, this.$newAnswer, this.$attemptNo, this.$answerDisplayModel, this.$persistedRenderProtocol, this.$fromAnswerId, this.$problem, this.$newLanguageCode, this.$currentAnswerId, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws JSONException {
            String userId;
            List<String> multiPictureKeyList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                return Unit.INSTANCE;
            }
            AnswersPagerAdapterV9 answersPagerAdapterV9 = this.this$0.answersAdapterV9;
            if (answersPagerAdapterV9 != null) {
                List<AnswerFragmentDataV9> allData = answersPagerAdapterV9.getAllData();
                String str = this.$currentAnswerId;
                Iterator<AnswerFragmentDataV9> it = allData.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getAnswerId(), str)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    AnswerFragmentDataV9 answerFragmentDataV9 = new AnswerFragmentDataV9(this.$questionId, this.$newAnswer.getAnswerId(), this.$attemptNo, this.$answerDisplayModel, this.$newAnswer.getStatus(), this.$persistedRenderProtocol, this.$fromAnswerId);
                    answersPagerAdapterV9.updateAnswerAtPosition(i, answerFragmentDataV9);
                    this.this$0.currentDisplayAnswerId = this.$newAnswer.getAnswerId();
                    this.this$0.e0(answerFragmentDataV9);
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "切换语言：更新 currentDisplayAnswerId=" + this.$newAnswer.getAnswerId());
                    SolveyStreamDetailActivityV9.hideThinkingView$default(this.this$0, null, 1, null);
                    ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).answersPager.setCurrentItem(i, false);
                }
            }
            String imagePath = ((SolveDetailV9ViewModel) this.this$0.getMViewModel()).getImagePath();
            if (imagePath == null) {
                SolvedProblem solvedProblem = this.$problem;
                imagePath = solvedProblem != null ? solvedProblem.getImagePath() : null;
            }
            String str2 = this.$questionId;
            String answerId = this.$newAnswer.getAnswerId();
            String str3 = this.$newLanguageCode;
            String str4 = CacheUtil.INSTANCE.isPlusUser() ? "unlimited" : "ad";
            SolvedProblem solvedProblem2 = this.$problem;
            String questionText = solvedProblem2 != null ? solvedProblem2.getQuestionText() : null;
            SolvedProblem solvedProblem3 = this.$problem;
            String pictureKey = solvedProblem3 != null ? solvedProblem3.getPictureKey() : null;
            String requestDisplayModelId = SolveAIModelConfig.INSTANCE.toRequestDisplayModelId(this.$answerDisplayModel);
            App.Companion companion = App.INSTANCE;
            String registrationID = JPushInterface.getRegistrationID(companion.getInstance());
            IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            SolveV9RequestBean solveV9RequestBean = new SolveV9RequestBean(str2, answerId, str3, "standard", str4, questionText, null, pictureKey, null, null, requestDisplayModelId, registrationID, null, userId, null, this.$newLanguageCode, null, null, LanguageUtils.getSystemLanguage().getLanguage(), null, this.$persistedRenderProtocol, 742208, null);
            SolvedProblem solvedProblem4 = this.$problem;
            if (solvedProblem4 != null && (multiPictureKeyList = solvedProblem4.getMultiPictureKeyList()) != null) {
                solveV9RequestBean.setMultiPictureKey(multiPictureKeyList);
            }
            AppResolveDetailViewModelV3 solveVMV3 = companion.getSolveVMV3();
            SolvedProblem solvedProblem5 = this.$problem;
            solveVMV3.streamReSolveV9Data(imagePath, solvedProblem5 != null ? solvedProblem5.getQuestionText() : null, solveV9RequestBean, this.$fromAnswerId);
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(false));
            this.this$0.u2(this.$newAnswer.getAnswerId());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$handleLanguageSwitch$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, String str2, Continuation<? super SolveyStreamDetailActivityV9$handleLanguageSwitch$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
        this.$currentAnswerId = str;
        this.$newLanguageCode = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$handleLanguageSwitch$1(this.this$0, this.$currentAnswerId, this.$newLanguageCode, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d0 A[Catch: Exception -> 0x0024, TryCatch #1 {Exception -> 0x0024, blocks: (B:9:0x001f, B:16:0x0041, B:72:0x01ca, B:74:0x01d0, B:79:0x01dd, B:19:0x0060, B:68:0x019a, B:22:0x007f, B:64:0x017a, B:60:0x0157), top: B:87:0x0013, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:81:0x0208 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object byAnswerId;
        String str;
        AnswerAttemptDao answerAttemptDao;
        AnswerAttemptRepository answerAttemptRepository;
        int i;
        String str2;
        String str3;
        int i2;
        String str4;
        String fromAnswerId;
        Object objCreateAttempt;
        String str5;
        String str6;
        String str7;
        AnswerAttemptEntity answerAttemptEntity;
        Object byQuestionId;
        AnswerAttemptEntity answerAttemptEntity2;
        String str8;
        String str9;
        String str10;
        int i3;
        SolvedProblem solvedProblem;
        String questionRenderProtocol;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
            try {
                if (i4 != 0) {
                    if (i4 == 1) {
                        answerAttemptDao = (AnswerAttemptDao) this.L$1;
                        String str11 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str11;
                        byAnswerId = obj;
                    } else if (i4 == 2) {
                        int i5 = this.I$1;
                        int i6 = this.I$0;
                        AnswerAttemptRepository answerAttemptRepository2 = (AnswerAttemptRepository) this.L$3;
                        String str12 = (String) this.L$2;
                        String str13 = (String) this.L$1;
                        String str14 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i6;
                        str3 = str12;
                        str2 = str13;
                        str4 = str14;
                        i2 = i5;
                        answerAttemptRepository = answerAttemptRepository2;
                        String str15 = this.$newLanguageCode;
                        this.L$0 = str4;
                        this.L$1 = str2;
                        this.L$2 = str3;
                        this.L$3 = null;
                        this.I$0 = i;
                        this.label = 3;
                        objCreateAttempt = answerAttemptRepository.createAttempt(str4, i2, i, str2, str3, str15, this);
                        if (objCreateAttempt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = str3;
                        str6 = str2;
                        str7 = str4;
                        answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                        SolveyRepository solveyRepository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
                        this.L$0 = str7;
                        this.L$1 = str6;
                        this.L$2 = str5;
                        this.L$3 = answerAttemptEntity;
                        this.I$0 = i;
                        this.label = 4;
                        byQuestionId = solveyRepository.getByQuestionId(str7, this);
                        if (byQuestionId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        answerAttemptEntity2 = answerAttemptEntity;
                        str8 = str5;
                        str9 = str6;
                        str10 = str7;
                        i3 = i;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null) {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        } else {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        }
                        String str16 = questionRenderProtocol;
                        main = Dispatchers.getMain();
                        anonymousClass1 = new AnonymousClass1(this.this$0, str10, answerAttemptEntity2, i3, str8, str16, str9, solvedProblem, this.$newLanguageCode, this.$currentAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i4 == 3) {
                        int i7 = this.I$0;
                        String str17 = (String) this.L$2;
                        String str18 = (String) this.L$1;
                        String str19 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i7;
                        str7 = str19;
                        objCreateAttempt = obj;
                        str6 = str18;
                        str5 = str17;
                        answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                        SolveyRepository solveyRepository2 = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
                        this.L$0 = str7;
                        this.L$1 = str6;
                        this.L$2 = str5;
                        this.L$3 = answerAttemptEntity;
                        this.I$0 = i;
                        this.label = 4;
                        byQuestionId = solveyRepository2.getByQuestionId(str7, this);
                        if (byQuestionId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        answerAttemptEntity2 = answerAttemptEntity;
                        str8 = str5;
                        str9 = str6;
                        str10 = str7;
                        i3 = i;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null) {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        } else {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        }
                        String str110 = questionRenderProtocol;
                        main = Dispatchers.getMain();
                        anonymousClass1 = new AnonymousClass1(this.this$0, str10, answerAttemptEntity2, i3, str8, str110, str9, solvedProblem, this.$newLanguageCode, this.$currentAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i4 == 4) {
                        int i8 = this.I$0;
                        AnswerAttemptEntity answerAttemptEntity3 = (AnswerAttemptEntity) this.L$3;
                        String str20 = (String) this.L$2;
                        String str21 = (String) this.L$1;
                        String str22 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i3 = i8;
                        answerAttemptEntity2 = answerAttemptEntity3;
                        str8 = str20;
                        str9 = str21;
                        str10 = str22;
                        byQuestionId = obj;
                        solvedProblem = (SolvedProblem) byQuestionId;
                        if (solvedProblem != null || (questionRenderProtocol = solvedProblem.getQuestionRenderProtocol()) == null) {
                            questionRenderProtocol = RenderProtocol.LEGACY_V4;
                        }
                        String str111 = questionRenderProtocol;
                        main = Dispatchers.getMain();
                        anonymousClass1 = new AnonymousClass1(this.this$0, str10, answerAttemptEntity2, i3, str8, str111, str9, solvedProblem, this.$newLanguageCode, this.$currentAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                String questionId = ((SolveDetailV9ViewModel) this.this$0.getMViewModel()).getQuestionId();
                if (questionId == null) {
                    return Unit.INSTANCE;
                }
                AnswerAttemptDao answerAttemptDao2 = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String str23 = this.$currentAnswerId;
                this.L$0 = questionId;
                this.L$1 = answerAttemptDao2;
                this.label = 1;
                byAnswerId = answerAttemptDao2.getByAnswerId(str23, this);
                if (byAnswerId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = questionId;
                answerAttemptDao = answerAttemptDao2;
                AnswerAttemptEntity answerAttemptEntity4 = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity4 == null) {
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "切换语言失败：找不到当前答案 attempt");
                    return Unit.INSTANCE;
                }
                int attemptNo = answerAttemptEntity4.getAttemptNo();
                String answerId = (answerAttemptEntity4.getStatus() == SolvedProblemStatus.SUCCESS.getValue() || (fromAnswerId = answerAttemptEntity4.getFromAnswerId()) == null || fromAnswerId.length() == 0) ? answerAttemptEntity4.getAnswerId() : answerAttemptEntity4.getFromAnswerId();
                String answerDisplayModel = answerAttemptEntity4.getAnswerDisplayModel();
                if (answerDisplayModel == null) {
                    answerDisplayModel = MoreAIType.Solvely.getValue();
                }
                int questionType = answerAttemptEntity4.getQuestionType();
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                String solveLanguage = answerAttemptEntity4.getSolveLanguage();
                if (solveLanguage == null) {
                    solveLanguage = "";
                }
                firebaseLogger.logEvent(FirebaseEvent.Language_AnswerLangChange_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("FromLanguage", solveLanguage), TuplesKt.to("ButtonLanguage", this.$newLanguageCode), TuplesKt.to("AnswerID", this.$currentAnswerId)}));
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) == 3) {
                    LanguageUtil.INSTANCE.savePreferredSolveLanguage(this.$newLanguageCode);
                }
                AnswerAttemptRepository answerAttemptRepository3 = new AnswerAttemptRepository(answerAttemptDao);
                String str24 = this.$currentAnswerId;
                this.L$0 = str;
                this.L$1 = answerId;
                this.L$2 = answerDisplayModel;
                this.L$3 = answerAttemptRepository3;
                this.I$0 = attemptNo;
                this.I$1 = questionType;
                this.label = 2;
                if (answerAttemptRepository3.deleteByAnswerId(str24, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptRepository = answerAttemptRepository3;
                i = attemptNo;
                str2 = answerId;
                str3 = answerDisplayModel;
                i2 = questionType;
                str4 = str;
                String str112 = this.$newLanguageCode;
                this.L$0 = str4;
                this.L$1 = str2;
                this.L$2 = str3;
                this.L$3 = null;
                this.I$0 = i;
                this.label = 3;
                objCreateAttempt = answerAttemptRepository.createAttempt(str4, i2, i, str2, str3, str112, this);
                if (objCreateAttempt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = str3;
                str6 = str2;
                str7 = str4;
                answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                SolveyRepository solveyRepository3 = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
                this.L$0 = str7;
                this.L$1 = str6;
                this.L$2 = str5;
                this.L$3 = answerAttemptEntity;
                this.I$0 = i;
                this.label = 4;
                byQuestionId = solveyRepository3.getByQuestionId(str7, this);
                if (byQuestionId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptEntity2 = answerAttemptEntity;
                str8 = str5;
                str9 = str6;
                str10 = str7;
                i3 = i;
                solvedProblem = (SolvedProblem) byQuestionId;
                if (solvedProblem != null) {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                } else {
                    questionRenderProtocol = RenderProtocol.LEGACY_V4;
                }
                String str113 = questionRenderProtocol;
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, str10, answerAttemptEntity2, i3, str8, str113, str9, solvedProblem, this.$newLanguageCode, this.$currentAnswerId, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 5;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "切换语言失败: " + e.getMessage());
                e.printStackTrace();
                throw e;
            }
        } catch (Exception e2) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "切换语言失败: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
