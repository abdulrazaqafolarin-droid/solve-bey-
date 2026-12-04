package com.mathsolvenow.panda.viewmodel;

import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.AnswerType;
import com.mathsolvenow.panda.data.model.bean.QuestionAnwserRequest;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.detail.SolveModel;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$reAnswerRequest$1", f = "AppResolveDetailViewModelV2.kt", i = {1, 2}, l = {721, 726, 758}, m = "invokeSuspend", n = {"uploadUrls", "questionAnswerRequest"}, s = {"L$7", "L$1"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$reAnswerRequest$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1715:1\n1761#2,3:1716\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$reAnswerRequest$1\n*L\n719#1:1716,3\n*E\n"})
public final class AppResolveDetailViewModelV2$reAnswerRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $fromAnswerId;
    final /* synthetic */ List<String> $pathUrls;
    final /* synthetic */ String $questionId;
    final /* synthetic */ String $selectTagString;
    final /* synthetic */ String $solveLanguage;
    final /* synthetic */ String $userInput;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$reAnswerRequest$1(List<String> list, AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super AppResolveDetailViewModelV2$reAnswerRequest$1> continuation) {
        super(2, continuation);
        this.$pathUrls = list;
        this.this$0 = appResolveDetailViewModelV2;
        this.$questionId = str;
        this.$solveLanguage = str2;
        this.$fromAnswerId = str3;
        this.$answerId = str4;
        this.$userInput = str5;
        this.$selectTagString = str6;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$reAnswerRequest$1 appResolveDetailViewModelV2$reAnswerRequest$1 = new AppResolveDetailViewModelV2$reAnswerRequest$1(this.$pathUrls, this.this$0, this.$questionId, this.$solveLanguage, this.$fromAnswerId, this.$answerId, this.$userInput, this.$selectTagString, continuation);
        appResolveDetailViewModelV2$reAnswerRequest$1.L$0 = obj;
        return appResolveDetailViewModelV2$reAnswerRequest$1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0105 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    /* JADX WARN: Code duplicated, block: B:64:0x0149 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0166 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0175 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:80:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x018e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:92:0x019c  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f1 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:101:0x021c, B:15:0x004c, B:41:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0114, B:51:0x0127, B:56:0x0133, B:58:0x013b, B:64:0x0149, B:69:0x0155, B:71:0x015d, B:72:0x015f, B:74:0x0169, B:76:0x0175, B:82:0x0184, B:88:0x0192, B:93:0x019e, B:95:0x01f1, B:97:0x01f8, B:73:0x0166, B:18:0x0074, B:35:0x00d7, B:37:0x00de, B:21:0x0092, B:23:0x009b, B:26:0x00a5, B:27:0x00a9, B:29:0x00af, B:31:0x00be), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        List<String> list;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object objR;
        String str7;
        Object byQuestionId;
        String str8;
        String str9;
        String str10;
        SolvedProblem solvedProblem;
        String solveLanguage;
        String str11;
        IUserInfoProvider userInfo;
        String str12;
        String str13;
        SolveModel solveModel;
        String subject;
        String str14;
        String str15;
        QuestionAnwserRequest questionAnwserRequest;
        String json;
        AnswerAttemptRepository answerAttemptRepositoryR;
        QuestionAnwserRequest questionAnwserRequest2;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        String realSubject;
        String questionCategory;
        String pictureKey;
        String userId;
        String questionText;
        String language;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    String str16 = (String) this.L$6;
                    str7 = (String) this.L$5;
                    str4 = (String) this.L$4;
                    str3 = (String) this.L$3;
                    str2 = (String) this.L$2;
                    str = (String) this.L$1;
                    appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str6 = str16;
                    objR = obj;
                } else if (i == 2) {
                    list = (List) this.L$7;
                    String str17 = (String) this.L$6;
                    String str18 = (String) this.L$5;
                    String str19 = (String) this.L$4;
                    String str20 = (String) this.L$3;
                    str2 = (String) this.L$2;
                    str = (String) this.L$1;
                    appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    byQuestionId = obj;
                    str5 = str18;
                    str9 = str20;
                    str10 = str17;
                    str8 = str19;
                    solvedProblem = (SolvedProblem) byQuestionId;
                    if (str2 == null) {
                        if (solvedProblem != null) {
                            language = solvedProblem.getLanguage();
                        } else {
                            language = null;
                        }
                        solveLanguage = appResolveDetailViewModelV2.getSolveLanguage(language);
                    } else {
                        solveLanguage = str2;
                    }
                    String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
                    Intrinsics.checkNotNullExpressionValue(registrationID, "getRegistrationID(...)");
                    if (solvedProblem != null || (questionText = solvedProblem.getQuestionText()) == null) {
                        str11 = "";
                    } else {
                        str11 = questionText;
                    }
                    userInfo = UserManager.INSTANCE.getUserInfo();
                    if (userInfo != null || (userId = userInfo.getUserId()) == null) {
                        str12 = "";
                    } else {
                        str12 = userId;
                    }
                    if (solvedProblem != null || (pictureKey = solvedProblem.getPictureKey()) == null) {
                        str13 = "";
                    } else {
                        str13 = pictureKey;
                    }
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        solveModel = SolveModel.UNLIMITED;
                    } else {
                        solveModel = SolveModel.AD;
                    }
                    String type = solveModel.getType();
                    String strQ = appResolveDetailViewModelV2.q();
                    String typeName = AnswerType.RE_GENERATION.getTypeName();
                    if (solvedProblem != null || (subject = solvedProblem.getSubject()) == null) {
                        subject = "math";
                    }
                    String str21 = subject;
                    if (solvedProblem != null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                        str14 = "";
                    } else {
                        str14 = questionCategory;
                    }
                    if (solvedProblem != null || (realSubject = solvedProblem.getRealSubject()) == null) {
                        str15 = "";
                    } else {
                        str15 = realSubject;
                    }
                    questionAnwserRequest = new QuestionAnwserRequest(null, registrationID, null, null, str, str11, str21, solveLanguage, null, null, str12, type, null, str13, strQ, str15, str14, null, str9, str8, null, solveLanguage, typeName, str5, str10, list, null, 68293389, null);
                    LogUtils.INSTANCE.debugInfo("流式", "重试生成答案，当前类型：" + appResolveDetailViewModelV2.getMCurrentQuestionType());
                    if (list.isEmpty()) {
                        json = "";
                    } else {
                        json = GsonUtils.toJson(list);
                    }
                    answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
                    this.L$0 = appResolveDetailViewModelV2;
                    this.L$1 = questionAnwserRequest;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.label = 3;
                    if (answerAttemptRepositoryR.updateUserInputs(str, str8, str10, str5, json, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    questionAnwserRequest2 = questionAnwserRequest;
                    appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    questionAnwserRequest2 = (QuestionAnwserRequest) this.L$1;
                    appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                appResolveDetailViewModelV3.E(questionAnwserRequest2, SolveStreamHelper.SOLVE_RE_ANSWER_URL);
                Result.constructor-impl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            list = this.$pathUrls;
            appResolveDetailViewModelV2 = this.this$0;
            str = this.$questionId;
            str2 = this.$solveLanguage;
            str3 = this.$fromAnswerId;
            str4 = this.$answerId;
            str5 = this.$userInput;
            str6 = this.$selectTagString;
            Result.Companion companion = Result.Companion;
            List<String> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (!StringsKt.startsWith$default((String) it.next(), "http", false, 2, (Object) null)) {
                        this.L$0 = appResolveDetailViewModelV2;
                        this.L$1 = str;
                        this.L$2 = str2;
                        this.L$3 = str3;
                        this.L$4 = str4;
                        this.L$5 = str5;
                        this.L$6 = str6;
                        this.label = 1;
                        objR = appResolveDetailViewModelV2.R(list, this);
                        if (objR == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str7 = str5;
                    }
                }
            }
            SolveyRepository solveyRepositoryS = appResolveDetailViewModelV2.s();
            this.L$0 = appResolveDetailViewModelV2;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = str3;
            this.L$4 = str4;
            this.L$5 = str5;
            this.L$6 = str6;
            this.L$7 = list;
            this.label = 2;
            byQuestionId = solveyRepositoryS.getByQuestionId(str, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            str8 = str4;
            str9 = str3;
            str10 = str6;
            solvedProblem = (SolvedProblem) byQuestionId;
            if (str2 == null) {
                if (solvedProblem != null) {
                    language = solvedProblem.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = appResolveDetailViewModelV2.getSolveLanguage(language);
            } else {
                solveLanguage = str2;
            }
            String registrationID2 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
            Intrinsics.checkNotNullExpressionValue(registrationID2, "getRegistrationID(...)");
            if (solvedProblem != null) {
                str11 = "";
            } else {
                str11 = "";
            }
            userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo != null) {
                str12 = "";
            } else {
                str12 = "";
            }
            if (solvedProblem != null) {
                str13 = "";
            } else {
                str13 = "";
            }
            if (CacheUtil.INSTANCE.isPlusUser()) {
                solveModel = SolveModel.UNLIMITED;
            } else {
                solveModel = SolveModel.AD;
            }
            String type2 = solveModel.getType();
            String strQ2 = appResolveDetailViewModelV2.q();
            String typeName2 = AnswerType.RE_GENERATION.getTypeName();
            if (solvedProblem != null) {
                subject = "math";
            } else {
                subject = "math";
            }
            String str22 = subject;
            if (solvedProblem != null) {
                str14 = "";
            } else {
                str14 = "";
            }
            if (solvedProblem != null) {
                str15 = "";
            } else {
                str15 = "";
            }
            questionAnwserRequest = new QuestionAnwserRequest(null, registrationID2, null, null, str, str11, str22, solveLanguage, null, null, str12, type2, null, str13, strQ2, str15, str14, null, str9, str8, null, solveLanguage, typeName2, str5, str10, list, null, 68293389, null);
            LogUtils.INSTANCE.debugInfo("流式", "重试生成答案，当前类型：" + appResolveDetailViewModelV2.getMCurrentQuestionType());
            if (list.isEmpty()) {
                json = GsonUtils.toJson(list);
            } else {
                json = "";
            }
            answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
            this.L$0 = appResolveDetailViewModelV2;
            this.L$1 = questionAnwserRequest;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.label = 3;
            if (answerAttemptRepositoryR.updateUserInputs(str, str8, str10, str5, json, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            questionAnwserRequest2 = questionAnwserRequest;
            appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
            appResolveDetailViewModelV3.E(questionAnwserRequest2, SolveStreamHelper.SOLVE_RE_ANSWER_URL);
            Result.constructor-impl(Unit.INSTANCE);
            return Unit.INSTANCE;
            list = (List) objR;
            str5 = str7;
            SolveyRepository solveyRepositoryS2 = appResolveDetailViewModelV2.s();
            this.L$0 = appResolveDetailViewModelV2;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = str3;
            this.L$4 = str4;
            this.L$5 = str5;
            this.L$6 = str6;
            this.L$7 = list;
            this.label = 2;
            byQuestionId = solveyRepositoryS2.getByQuestionId(str, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            str8 = str4;
            str9 = str3;
            str10 = str6;
            solvedProblem = (SolvedProblem) byQuestionId;
            if (str2 == null) {
                if (solvedProblem != null) {
                    language = solvedProblem.getLanguage();
                } else {
                    language = null;
                }
                solveLanguage = appResolveDetailViewModelV2.getSolveLanguage(language);
            } else {
                solveLanguage = str2;
            }
            String registrationID3 = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
            Intrinsics.checkNotNullExpressionValue(registrationID3, "getRegistrationID(...)");
            if (solvedProblem != null) {
                str11 = "";
            } else {
                str11 = "";
            }
            userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo != null) {
                str12 = "";
            } else {
                str12 = "";
            }
            if (solvedProblem != null) {
                str13 = "";
            } else {
                str13 = "";
            }
            if (CacheUtil.INSTANCE.isPlusUser()) {
                solveModel = SolveModel.UNLIMITED;
            } else {
                solveModel = SolveModel.AD;
            }
            String type3 = solveModel.getType();
            String strQ3 = appResolveDetailViewModelV2.q();
            String typeName3 = AnswerType.RE_GENERATION.getTypeName();
            if (solvedProblem != null) {
                subject = "math";
            } else {
                subject = "math";
            }
            String str23 = subject;
            if (solvedProblem != null) {
                str14 = "";
            } else {
                str14 = "";
            }
            if (solvedProblem != null) {
                str15 = "";
            } else {
                str15 = "";
            }
            questionAnwserRequest = new QuestionAnwserRequest(null, registrationID3, null, null, str, str11, str23, solveLanguage, null, null, str12, type3, null, str13, strQ3, str15, str14, null, str9, str8, null, solveLanguage, typeName3, str5, str10, list, null, 68293389, null);
            LogUtils.INSTANCE.debugInfo("流式", "重试生成答案，当前类型：" + appResolveDetailViewModelV2.getMCurrentQuestionType());
            if (list.isEmpty()) {
                json = GsonUtils.toJson(list);
            } else {
                json = "";
            }
            answerAttemptRepositoryR = appResolveDetailViewModelV2.r();
            this.L$0 = appResolveDetailViewModelV2;
            this.L$1 = questionAnwserRequest;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.label = 3;
            if (answerAttemptRepositoryR.updateUserInputs(str, str8, str10, str5, json, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            questionAnwserRequest2 = questionAnwserRequest;
            appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
            appResolveDetailViewModelV3.E(questionAnwserRequest2, SolveStreamHelper.SOLVE_RE_ANSWER_URL);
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
