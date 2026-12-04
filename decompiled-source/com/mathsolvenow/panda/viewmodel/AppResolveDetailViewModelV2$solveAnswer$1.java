package com.mathsolvenow.panda.viewmodel;

import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.AppUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.AnswerType;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.bean.QuestionAnwserRequest;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.detail.SolveModel;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$solveAnswer$1", f = "AppResolveDetailViewModelV2.kt", i = {1}, l = {875, 879}, m = "invokeSuspend", n = {"problem"}, s = {"L$4"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$solveAnswer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1#2:1716\n*E\n"})
public final class AppResolveDetailViewModelV2$solveAnswer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $curAnswerAIType;
    final /* synthetic */ String $questionId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$solveAnswer$1(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, String str2, String str3, Continuation<? super AppResolveDetailViewModelV2$solveAnswer$1> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$questionId = str;
        this.$answerId = str2;
        this.$curAnswerAIType = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$solveAnswer$1 appResolveDetailViewModelV2$solveAnswer$1 = new AppResolveDetailViewModelV2$solveAnswer$1(this.this$0, this.$questionId, this.$answerId, this.$curAnswerAIType, continuation);
        appResolveDetailViewModelV2$solveAnswer$1.L$0 = obj;
        return appResolveDetailViewModelV2$solveAnswer$1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:7:0x0024, B:25:0x009a, B:27:0x009f, B:29:0x00a5, B:40:0x00c0, B:43:0x00d3, B:49:0x00df, B:55:0x00eb, B:61:0x00f9, B:67:0x0108, B:73:0x0116, B:78:0x0122, B:80:0x012a, B:81:0x012c, B:83:0x0136, B:85:0x013e, B:90:0x014a, B:82:0x0133, B:37:0x00b5, B:39:0x00bb, B:14:0x0049, B:21:0x007c, B:17:0x0060), top: B:95:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0120  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:7:0x0024, B:25:0x009a, B:27:0x009f, B:29:0x00a5, B:40:0x00c0, B:43:0x00d3, B:49:0x00df, B:55:0x00eb, B:61:0x00f9, B:67:0x0108, B:73:0x0116, B:78:0x0122, B:80:0x012a, B:81:0x012c, B:83:0x0136, B:85:0x013e, B:90:0x014a, B:82:0x0133, B:37:0x00b5, B:39:0x00bb, B:14:0x0049, B:21:0x007c, B:17:0x0060), top: B:95:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0133 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:7:0x0024, B:25:0x009a, B:27:0x009f, B:29:0x00a5, B:40:0x00c0, B:43:0x00d3, B:49:0x00df, B:55:0x00eb, B:61:0x00f9, B:67:0x0108, B:73:0x0116, B:78:0x0122, B:80:0x012a, B:81:0x012c, B:83:0x0136, B:85:0x013e, B:90:0x014a, B:82:0x0133, B:37:0x00b5, B:39:0x00bb, B:14:0x0049, B:21:0x007c, B:17:0x0060), top: B:95:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object byQuestionId;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        String str3;
        Object byAnswerId;
        SolvedProblem solvedProblem;
        String str4;
        String str5;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        AnswerAttemptEntity answerAttemptEntity;
        String language;
        String solveLanguage;
        String str6;
        String str7;
        String str8;
        String subject;
        String str9;
        String str10;
        SolveModel solveModel;
        IUserInfoProvider userInfo;
        String str11;
        String userId;
        String realSubject;
        String questionCategory;
        String pictureKey;
        String solvelyTime;
        String questionText;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    str3 = (String) this.L$3;
                    String str12 = (String) this.L$2;
                    str = (String) this.L$1;
                    AppResolveDetailViewModelV2 appResolveDetailViewModelV4 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    appResolveDetailViewModelV2 = appResolveDetailViewModelV4;
                    str2 = str12;
                    byQuestionId = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    solvedProblem = (SolvedProblem) this.L$4;
                    str3 = (String) this.L$3;
                    String str13 = (String) this.L$2;
                    String str14 = (String) this.L$1;
                    appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    byAnswerId = obj;
                    str5 = str13;
                    str4 = str14;
                }
                answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity != null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                    if (solvedProblem != null) {
                        language = solvedProblem.getLanguage();
                    } else {
                        language = null;
                    }
                    solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
                } else {
                    if (solveLanguage.length() <= 0) {
                        solveLanguage = null;
                    }
                    if (solveLanguage == null) {
                        if (solvedProblem != null) {
                            language = solvedProblem.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
                    }
                }
                String str15 = solveLanguage;
                String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                Intrinsics.checkNotNullExpressionValue(registrationID, "getRegistrationID(...)");
                if (solvedProblem != null || (questionText = solvedProblem.getQuestionText()) == null) {
                    str6 = "";
                } else {
                    str6 = questionText;
                }
                if (solvedProblem != null || (solvelyTime = solvedProblem.getSolvelyTime()) == null) {
                    str7 = "";
                } else {
                    str7 = solvelyTime;
                }
                if (solvedProblem != null || (pictureKey = solvedProblem.getPictureKey()) == null) {
                    str8 = "";
                } else {
                    str8 = pictureKey;
                }
                if (solvedProblem != null || (subject = solvedProblem.getSubject()) == null) {
                    subject = "math";
                }
                String str16 = subject;
                if (solvedProblem != null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                    str9 = "";
                } else {
                    str9 = questionCategory;
                }
                if (solvedProblem != null || (realSubject = solvedProblem.getRealSubject()) == null) {
                    str10 = "";
                } else {
                    str10 = realSubject;
                }
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    solveModel = SolveModel.UNLIMITED;
                } else {
                    solveModel = SolveModel.AD;
                }
                String type = solveModel.getType();
                userInfo = UserManager.INSTANCE.getUserInfo();
                if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                    str11 = "";
                } else {
                    str11 = userId;
                }
                String strQ = appResolveDetailViewModelV3.q();
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String appVersionName = AppUtils.getAppVersionName();
                Intrinsics.checkNotNullExpressionValue(appVersionName, "getAppVersionName(...)");
                AppResolveDetailViewModelV2.F(appResolveDetailViewModelV3, new QuestionAnwserRequest(str7, registrationID, null, strValueOf, str4, str6, str16, str15, null, null, str11, type, appVersionName, str8, strQ, str10, str9, null, null, str5, null, str15, AnswerType.GENERATION.getTypeName(), null, null, null, MoreAIType.INSTANCE.toRealValue(str3), 60162820, null), null, 2, null);
                Result.constructor-impl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AppResolveDetailViewModelV2 appResolveDetailViewModelV5 = this.this$0;
            str = this.$questionId;
            str2 = this.$answerId;
            String str17 = this.$curAnswerAIType;
            Result.Companion companion = Result.Companion;
            SolveyRepository solveyRepositoryS = appResolveDetailViewModelV5.s();
            this.L$0 = appResolveDetailViewModelV5;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = str17;
            this.label = 1;
            byQuestionId = solveyRepositoryS.getByQuestionId(str, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            appResolveDetailViewModelV2 = appResolveDetailViewModelV5;
            str3 = str17;
            SolvedProblem solvedProblem2 = (SolvedProblem) byQuestionId;
            AnswerAttemptRepository answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
            this.L$0 = appResolveDetailViewModelV2;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = str3;
            this.L$4 = solvedProblem2;
            this.label = 2;
            byAnswerId = answerAttemptRepositoryR.getByAnswerId(str2, this);
            if (byAnswerId == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = solvedProblem2;
            str4 = str;
            str5 = str2;
            appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
            answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
            if (answerAttemptEntity != null) {
                if (solvedProblem != null) {
                    language = solvedProblem.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
            } else {
                if (solvedProblem != null) {
                    language = solvedProblem.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = appResolveDetailViewModelV3.getSolveLanguage(language);
            }
            String str18 = solveLanguage;
            String registrationID2 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
            Intrinsics.checkNotNullExpressionValue(registrationID2, "getRegistrationID(...)");
            if (solvedProblem != null) {
                str6 = "";
            } else {
                str6 = "";
            }
            if (solvedProblem != null) {
                str7 = "";
            } else {
                str7 = "";
            }
            if (solvedProblem != null) {
                str8 = "";
            } else {
                str8 = "";
            }
            if (solvedProblem != null) {
                subject = "math";
            } else {
                subject = "math";
            }
            String str19 = subject;
            if (solvedProblem != null) {
                str9 = "";
            } else {
                str9 = "";
            }
            if (solvedProblem != null) {
                str10 = "";
            } else {
                str10 = "";
            }
            if (CacheUtil.INSTANCE.isPlusUser()) {
                solveModel = SolveModel.UNLIMITED;
            } else {
                solveModel = SolveModel.AD;
            }
            String type2 = solveModel.getType();
            userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo != null) {
                str11 = "";
            } else {
                str11 = "";
            }
            String strQ2 = appResolveDetailViewModelV3.q();
            String strValueOf2 = String.valueOf(System.currentTimeMillis());
            String appVersionName2 = AppUtils.getAppVersionName();
            Intrinsics.checkNotNullExpressionValue(appVersionName2, "getAppVersionName(...)");
            AppResolveDetailViewModelV2.F(appResolveDetailViewModelV3, new QuestionAnwserRequest(str7, registrationID2, null, strValueOf2, str4, str6, str19, str18, null, null, str11, type2, appVersionName2, str8, strQ2, str10, str9, null, null, str5, null, str18, AnswerType.GENERATION.getTypeName(), null, null, null, MoreAIType.INSTANCE.toRealValue(str3), 60162820, null), null, 2, null);
            Result.constructor-impl(Unit.INSTANCE);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
