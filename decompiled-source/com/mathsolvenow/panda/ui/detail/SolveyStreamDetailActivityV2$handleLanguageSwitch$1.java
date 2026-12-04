package com.mathsolvenow.panda.ui.detail;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailBinding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$handleLanguageSwitch$1", f = "SolveyStreamDetailActivityV2.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {720, 759, 762, 768}, m = "invokeSuspend", n = {"qid", "qid", "fromAnswerId", "answerDisplayModel", "attemptNo", V9EventType.ContentSection.QUESTION_TYPE, "isMultiModel", "qid", "fromAnswerId", "answerDisplayModel", "attemptNo", "isMultiModel"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1"})
public final class SolveyStreamDetailActivityV2$handleLanguageSwitch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $currentAnswerId;
    final /* synthetic */ String $newLanguageCode;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$handleLanguageSwitch$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2$handleLanguageSwitch$1$1", f = "SolveyStreamDetailActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSolveyStreamDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$handleLanguageSwitch$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2152:1\n360#2,7:2153\n*S KotlinDebug\n*F\n+ 1 SolveyStreamDetailActivityV2.kt\ncom/mathsolvenow/panda/ui/detail/SolveyStreamDetailActivityV2$handleLanguageSwitch$1$1\n*L\n773#1:2153,7\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerDisplayModel;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $currentAnswerId;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ boolean $isMultiModel;
        final /* synthetic */ AnswerAttemptEntity $newAnswer;
        final /* synthetic */ String $newLanguageCode;
        final /* synthetic */ String $qid;
        int label;
        final /* synthetic */ SolveyStreamDetailActivityV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, int i, AnswerAttemptEntity answerAttemptEntity, String str2, boolean z, String str3, String str4, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = solveyStreamDetailActivityV2;
            this.$qid = str;
            this.$attemptNo = i;
            this.$newAnswer = answerAttemptEntity;
            this.$answerDisplayModel = str2;
            this.$isMultiModel = z;
            this.$fromAnswerId = str3;
            this.$newLanguageCode = str4;
            this.$currentAnswerId = str5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$qid, this.$attemptNo, this.$newAnswer, this.$answerDisplayModel, this.$isMultiModel, this.$fromAnswerId, this.$newLanguageCode, this.$currentAnswerId, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                return Unit.INSTANCE;
            }
            AnswersPagerAdapter answersPagerAdapter = this.this$0.answersAdapter;
            if (answersPagerAdapter != null) {
                List<AnswerFragmentData> allData = answersPagerAdapter.getAllData();
                String str = this.$currentAnswerId;
                Iterator<AnswerFragmentData> it = allData.iterator();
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
                    answersPagerAdapter.updateAnswerAtPosition(i, new AnswerFragmentData(this.$qid, this.$attemptNo, this.$newAnswer.getAnswerId(), this.$answerDisplayModel));
                    ((ActivitySolveyStreamDetailBinding) this.this$0.getMDatabind()).answersPager.setCurrentItem(i, false);
                }
            }
            if (this.$isMultiModel) {
                App.INSTANCE.getAppResolveDetailViewModelV2().reAnswerForMoreAI(this.$qid, this.$newAnswer.getAnswerId(), this.$fromAnswerId, this.$attemptNo, this.$answerDisplayModel, this.$newLanguageCode);
            } else {
                App.INSTANCE.getAppResolveDetailViewModelV2().reAnswer(this.$qid, this.$newAnswer.getAnswerId(), this.$fromAnswerId, this.$attemptNo, CollectionsKt.emptyList(), "", CollectionsKt.emptyList(), this.$newLanguageCode);
            }
            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(false));
            this.this$0.t1(this.$newAnswer.getAnswerId());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV2$handleLanguageSwitch$1(SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2, String str, String str2, Continuation<? super SolveyStreamDetailActivityV2$handleLanguageSwitch$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV2;
        this.$currentAnswerId = str;
        this.$newLanguageCode = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV2$handleLanguageSwitch$1(this.this$0, this.$currentAnswerId, this.$newLanguageCode, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0190  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        String questionId;
        Object byAnswerId;
        int questionType;
        int i;
        String str;
        int i2;
        String str2;
        String str3;
        String fromAnswerId;
        Object objCreateAttempt;
        int i3;
        String str4;
        String str5;
        String str6;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
            try {
                if (i4 != 0) {
                    if (i4 == 1) {
                        questionId = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        byAnswerId = obj;
                    } else if (i4 == 2) {
                        int i5 = this.I$2;
                        int i6 = this.I$1;
                        int i7 = this.I$0;
                        String str7 = (String) this.L$2;
                        String str8 = (String) this.L$1;
                        String str9 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i5;
                        questionType = i6;
                        i2 = i7;
                        str3 = str7;
                        str2 = str8;
                        str = str9;
                        AnswerAttemptRepository answerAttemptRepo = ((SolveyDetailViewModel) this.this$0.getMViewModel()).getAnswerAttemptRepo();
                        String str10 = this.$newLanguageCode;
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.L$2 = str3;
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.label = 3;
                        objCreateAttempt = answerAttemptRepo.createAttempt(str, questionType, i2, str2, str3, str10, this);
                        if (objCreateAttempt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i2;
                        str4 = str3;
                        str5 = str2;
                        str6 = str;
                        AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) objCreateAttempt;
                        main = Dispatchers.getMain();
                        SolveyStreamDetailActivityV2 solveyStreamDetailActivityV2 = this.this$0;
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anonymousClass1 = new AnonymousClass1(solveyStreamDetailActivityV2, str6, i3, answerAttemptEntity, str4, z, str5, this.$newLanguageCode, this.$currentAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i4 == 3) {
                        int i8 = this.I$1;
                        int i9 = this.I$0;
                        String str11 = (String) this.L$2;
                        String str12 = (String) this.L$1;
                        String str13 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        i = i8;
                        i3 = i9;
                        str4 = str11;
                        str5 = str12;
                        str6 = str13;
                        objCreateAttempt = obj;
                        AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) objCreateAttempt;
                        main = Dispatchers.getMain();
                        SolveyStreamDetailActivityV2 solveyStreamDetailActivityV3 = this.this$0;
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anonymousClass1 = new AnonymousClass1(solveyStreamDetailActivityV3, str6, i3, answerAttemptEntity2, str4, z, str5, this.$newLanguageCode, this.$currentAnswerId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i4 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                questionId = ((SolveyDetailViewModel) this.this$0.getMViewModel()).getQuestionId();
                AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
                String str14 = this.$currentAnswerId;
                this.L$0 = questionId;
                this.label = 1;
                byAnswerId = answerAttemptDao.getByAnswerId(str14, this);
                if (byAnswerId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AnswerAttemptEntity answerAttemptEntity3 = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity3 == null) {
                    LogUtils.INSTANCE.debugInfo("流式", "切换语言失败：找不到当前答案 attempt");
                    return Unit.INSTANCE;
                }
                int attemptNo = answerAttemptEntity3.getAttemptNo();
                String answerId = (answerAttemptEntity3.getStatus() == SolvedProblemStatus.SUCCESS.getValue() || (fromAnswerId = answerAttemptEntity3.getFromAnswerId()) == null || fromAnswerId.length() == 0) ? answerAttemptEntity3.getAnswerId() : answerAttemptEntity3.getFromAnswerId();
                String answerDisplayModel = answerAttemptEntity3.getAnswerDisplayModel();
                if (answerDisplayModel == null) {
                    answerDisplayModel = MoreAIType.Solvely.getValue();
                }
                questionType = answerAttemptEntity3.getQuestionType();
                i = (!this.this$0.isMultiModelEnabled || Intrinsics.areEqual(answerDisplayModel, MoreAIType.Solvely.getValue())) ? 0 : 1;
                App.INSTANCE.getAppResolveDetailViewModelV2().setLanguageSwitching(true);
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                String solveLanguage = answerAttemptEntity3.getSolveLanguage();
                if (solveLanguage == null) {
                    solveLanguage = "";
                }
                firebaseLogger.logEvent(FirebaseEvent.Language_AnswerLangChange_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("FromLanguage", solveLanguage), TuplesKt.to("ButtonLanguage", this.$newLanguageCode), TuplesKt.to("AnswerID", this.$currentAnswerId)}));
                if (Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_LOCALIZATION_SOLVE_TRANS_TEST, -2) == 3) {
                    LanguageUtil.INSTANCE.savePreferredSolveLanguage(this.$newLanguageCode);
                }
                AnswerAttemptRepository answerAttemptRepo2 = ((SolveyDetailViewModel) this.this$0.getMViewModel()).getAnswerAttemptRepo();
                String str15 = this.$currentAnswerId;
                this.L$0 = questionId;
                this.L$1 = answerId;
                this.L$2 = answerDisplayModel;
                this.I$0 = attemptNo;
                this.I$1 = questionType;
                this.I$2 = i;
                this.label = 2;
                if (answerAttemptRepo2.deleteByAnswerId(str15, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = questionId;
                i2 = attemptNo;
                str2 = answerId;
                str3 = answerDisplayModel;
                AnswerAttemptRepository answerAttemptRepo3 = ((SolveyDetailViewModel) this.this$0.getMViewModel()).getAnswerAttemptRepo();
                String str16 = this.$newLanguageCode;
                this.L$0 = str;
                this.L$1 = str2;
                this.L$2 = str3;
                this.I$0 = i2;
                this.I$1 = i;
                this.label = 3;
                objCreateAttempt = answerAttemptRepo3.createAttempt(str, questionType, i2, str2, str3, str16, this);
                if (objCreateAttempt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                str4 = str3;
                str5 = str2;
                str6 = str;
                AnswerAttemptEntity answerAttemptEntity4 = (AnswerAttemptEntity) objCreateAttempt;
                main = Dispatchers.getMain();
                SolveyStreamDetailActivityV2 solveyStreamDetailActivityV4 = this.this$0;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass1 = new AnonymousClass1(solveyStreamDetailActivityV4, str6, i3, answerAttemptEntity4, str4, z, str5, this.$newLanguageCode, this.$currentAnswerId, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 4;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
                App.INSTANCE.getAppResolveDetailViewModelV2().setLanguageSwitching(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            App.INSTANCE.getAppResolveDetailViewModelV2().setLanguageSwitching(false);
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
