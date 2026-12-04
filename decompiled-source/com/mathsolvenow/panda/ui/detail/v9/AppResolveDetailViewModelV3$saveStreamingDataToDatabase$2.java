package com.mathsolvenow.panda.ui.detail.v9;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2", f = "AppResolveDetailViewModelV3.kt", i = {0, 0, 1, 3, 3, 4, 6, 6, 7, 9, 9, 9, 10, 10, 11, 11, 12, 13, 13, 14, 15, 16}, l = {1398, 1399, 1407, 1414, 1415, 1423, 1430, 1431, 1439, 1445, 1446, 1454, 1459, 1468, 1469, 1477, 1484, 1485, 1494}, m = "invokeSuspend", n = {"latestThinking", "contentJson", "contentJson", "latestThinking", "contentJson", "contentJson", "latestThinking", "contentJson", "contentJson", "latestThinking", "graphMarkdown", GraphActivity.GRAPH_DATA, "graphMarkdown", GraphActivity.GRAPH_DATA, "graphMarkdown", GraphActivity.GRAPH_DATA, "graphMarkdown", "latestThinking", "markdownContent", "markdownContent", "markdownContent", "latestThinking"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2058:1\n1#2:2059\n*E\n"})
public final class AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $questionId;
    final /* synthetic */ int $status;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, int i, String str2, Continuation<? super AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV3;
        this.$answerId = str;
        this.$status = i;
        this.$questionId = str2;
    }

    public static final Unit c(String str, SolvedProblem solvedProblem) {
        solvedProblem.setGraphDesc(str);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2(this.this$0, this.$answerId, this.$status, this.$questionId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:104:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x035e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0360  */
    /* JADX WARN: Code duplicated, block: B:115:0x0364 A[PHI: r2
  0x0364: PHI (r2v39 java.lang.String) = (r2v38 java.lang.String), (r2v41 java.lang.String) binds: [B:112:0x035c, B:114:0x0360] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0366  */
    /* JADX WARN: Code duplicated, block: B:118:0x0369  */
    /* JADX WARN: Code duplicated, block: B:119:0x036f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0396 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x0397  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:130:0x03cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:141:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x042b  */
    /* JADX WARN: Code duplicated, block: B:143:0x042f A[PHI: r1
  0x042f: PHI (r1v62 java.lang.String) = (r1v61 java.lang.String), (r1v64 java.lang.String) binds: [B:140:0x0427, B:142:0x042b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x0431  */
    /* JADX WARN: Code duplicated, block: B:146:0x0434  */
    /* JADX WARN: Code duplicated, block: B:147:0x043a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0459 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:151:0x045a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0470 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:167:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:170:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:171:0x04da  */
    /* JADX WARN: Code duplicated, block: B:173:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:174:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:177:0x04fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x018f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0193 A[PHI: r1
  0x0193: PHI (r1v10 java.lang.String) = (r1v9 java.lang.String), (r1v14 java.lang.String) binds: [B:48:0x018b, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0195  */
    /* JADX WARN: Code duplicated, block: B:54:0x0198  */
    /* JADX WARN: Code duplicated, block: B:55:0x019e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01be  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0228 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x022a  */
    /* JADX WARN: Code duplicated, block: B:72:0x022e A[PHI: r1
  0x022e: PHI (r1v22 java.lang.String) = (r1v21 java.lang.String), (r1v26 java.lang.String) binds: [B:69:0x0226, B:71:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    /* JADX WARN: Code duplicated, block: B:75:0x0233  */
    /* JADX WARN: Code duplicated, block: B:76:0x0239  */
    /* JADX WARN: Code duplicated, block: B:79:0x0258 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x0259  */
    /* JADX WARN: Code duplicated, block: B:83:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c9 A[PHI: r1
  0x02c9: PHI (r1v34 java.lang.String) = (r1v33 java.lang.String), (r1v38 java.lang.String) binds: [B:90:0x02c1, B:92:0x02c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d4  */
    public final Object invokeSuspend(Object obj) {
        String string;
        Object byAnswerId;
        String str;
        Object byAnswerId2;
        String str2;
        Object byAnswerId3;
        String thinking;
        String str3;
        RawGraphData rawGraphData;
        String json;
        Object byAnswerId4;
        String json2;
        Object byAnswerId5;
        String json3;
        Object byAnswerId6;
        String str4;
        AnswerAttemptEntity answerAttemptEntity;
        AnswerAttemptRepository answerAttemptRepository;
        String str5;
        int i;
        String str6;
        String solveLanguage;
        String str7;
        SolvedProblemDao solvedProblemDao;
        String str8;
        String str9;
        AnswerAttemptEntity answerAttemptEntity2;
        AnswerAttemptRepository answerAttemptRepository2;
        String str10;
        int i2;
        String str11;
        String solveLanguage2;
        String str12;
        SolvedProblemDao solvedProblemDao2;
        String str13;
        String str14;
        AnswerAttemptEntity answerAttemptEntity3;
        AnswerAttemptRepository answerAttemptRepository3;
        String str15;
        int i3;
        String str16;
        String solveLanguage3;
        String str17;
        SolvedProblemDao solvedProblemDao3;
        String str18;
        AnswerAttemptEntity answerAttemptEntity4;
        AnswerAttemptRepository answerAttemptRepository4;
        String str19;
        int i4;
        String str20;
        String solveLanguage4;
        String str21;
        RawGraphData rawGraphData2;
        RawGraphData rawGraphData3;
        String str22;
        SolvedProblemDao solvedProblemDao4;
        String str23;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        String str24;
        Function1 function1;
        String str25;
        AnswerAttemptEntity answerAttemptEntity5;
        AnswerAttemptRepository answerAttemptRepository5;
        String str26;
        int i5;
        String str27;
        String solveLanguage5;
        String str28;
        String str29;
        SolvedProblemDao solvedProblemDao5;
        String str30;
        AnswerAttemptEntity answerAttemptEntity6;
        AnswerAttemptRepository answerAttemptRepository6;
        String str31;
        String streamContent;
        int i6;
        int questionType;
        String solveLanguage6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                V9SolvingData v9SolvingData = (V9SolvingData) this.this$0.solvingDataMap.remove(this.$answerId);
                StringBuilder sb = (StringBuilder) this.this$0.thinkingContentMap.remove(this.$answerId);
                if (sb == null || (string = sb.toString()) == null || string.length() <= 0) {
                    string = null;
                }
                V9QuestionSingle v9QuestionSingle = (V9QuestionSingle) this.this$0.questionSingleMap.remove(this.$answerId);
                V9QuestionMultiple v9QuestionMultiple = (V9QuestionMultiple) this.this$0.questionMultipleMap.remove(this.$answerId);
                StringBuilder sb2 = (StringBuilder) this.this$0.graphMarkdownMap.remove(this.$answerId);
                String string2 = sb2 != null ? sb2.toString() : null;
                RawGraphData rawGraphData4 = (RawGraphData) this.this$0.graphDataMap.remove(this.$answerId);
                StringBuilder sb3 = (StringBuilder) this.this$0.markdownContentMap.remove(this.$answerId);
                String string3 = sb3 != null ? sb3.toString() : null;
                if (v9SolvingData != null) {
                    json3 = GsonUtils.toJson(v9SolvingData);
                    AnswerAttemptDao answerAttemptDao = this.this$0.answerAttemptDao;
                    String str32 = this.$answerId;
                    this.L$0 = string;
                    this.L$1 = json3;
                    this.label = 1;
                    byAnswerId6 = answerAttemptDao.getByAnswerId(str32, this);
                    if (byAnswerId6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = json3;
                    answerAttemptEntity = (AnswerAttemptEntity) byAnswerId6;
                    answerAttemptRepository = this.this$0.answerAttemptRepository;
                    str5 = this.$answerId;
                    i = this.$status;
                    if (string != null) {
                        str6 = string;
                    } else if (answerAttemptEntity != null) {
                        string = answerAttemptEntity.getThinking();
                        str6 = string;
                    } else {
                        str6 = null;
                    }
                    if (answerAttemptEntity != null) {
                        solveLanguage = answerAttemptEntity.getSolveLanguage();
                    } else {
                        solveLanguage = null;
                    }
                    this.L$0 = str4;
                    this.L$1 = null;
                    this.label = 2;
                    if (answerAttemptRepository.updateStreamingForAnswerId(str5, str4, i, 0, (96 & 16) != 0 ? null : str6, (96 & 32) != 0 ? null : solveLanguage, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str7 = str4;
                    solvedProblemDao = this.this$0.solvedProblemDao;
                    Intrinsics.checkNotNull(str7);
                    str8 = this.$questionId;
                    this.L$0 = null;
                    this.label = 3;
                    if (solvedProblemDao.updateStreamContent(str7, str8, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存理科题数据到数据库(强制落盘点): answerId=" + this.$answerId + ", status=" + this.$status);
                } else if (v9QuestionSingle != null) {
                    json2 = GsonUtils.toJson(v9QuestionSingle.getData());
                    AnswerAttemptDao answerAttemptDao2 = this.this$0.answerAttemptDao;
                    String str33 = this.$answerId;
                    this.L$0 = string;
                    this.L$1 = json2;
                    this.label = 4;
                    byAnswerId5 = answerAttemptDao2.getByAnswerId(str33, this);
                    if (byAnswerId5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str9 = json2;
                    answerAttemptEntity2 = (AnswerAttemptEntity) byAnswerId5;
                    answerAttemptRepository2 = this.this$0.answerAttemptRepository;
                    str10 = this.$answerId;
                    i2 = this.$status;
                    if (string != null) {
                        str11 = string;
                    } else if (answerAttemptEntity2 != null) {
                        string = answerAttemptEntity2.getThinking();
                        str11 = string;
                    } else {
                        str11 = null;
                    }
                    if (answerAttemptEntity2 != null) {
                        solveLanguage2 = answerAttemptEntity2.getSolveLanguage();
                    } else {
                        solveLanguage2 = null;
                    }
                    this.L$0 = str9;
                    this.L$1 = null;
                    this.label = 5;
                    if (answerAttemptRepository2.updateStreamingForAnswerId(str10, str9, i2, 1, (96 & 16) != 0 ? null : str11, (96 & 32) != 0 ? null : solveLanguage2, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str12 = str9;
                    solvedProblemDao2 = this.this$0.solvedProblemDao;
                    Intrinsics.checkNotNull(str12);
                    str13 = this.$questionId;
                    this.L$0 = null;
                    this.label = 6;
                    if (solvedProblemDao2.updateStreamContent(str12, str13, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科单题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                } else if (v9QuestionMultiple != null) {
                    json = GsonUtils.toJson(v9QuestionMultiple.getData());
                    AnswerAttemptDao answerAttemptDao3 = this.this$0.answerAttemptDao;
                    String str34 = this.$answerId;
                    this.L$0 = string;
                    this.L$1 = json;
                    this.label = 7;
                    byAnswerId4 = answerAttemptDao3.getByAnswerId(str34, this);
                    if (byAnswerId4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str14 = json;
                    answerAttemptEntity3 = (AnswerAttemptEntity) byAnswerId4;
                    answerAttemptRepository3 = this.this$0.answerAttemptRepository;
                    str15 = this.$answerId;
                    i3 = this.$status;
                    if (string != null) {
                        str16 = string;
                    } else if (answerAttemptEntity3 != null) {
                        string = answerAttemptEntity3.getThinking();
                        str16 = string;
                    } else {
                        str16 = null;
                    }
                    if (answerAttemptEntity3 != null) {
                        solveLanguage3 = answerAttemptEntity3.getSolveLanguage();
                    } else {
                        solveLanguage3 = null;
                    }
                    this.L$0 = str14;
                    this.L$1 = null;
                    this.label = 8;
                    if (answerAttemptRepository3.updateStreamingForAnswerId(str15, str14, i3, 2, (96 & 16) != 0 ? null : str16, (96 & 32) != 0 ? null : solveLanguage3, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str17 = str14;
                    solvedProblemDao3 = this.this$0.solvedProblemDao;
                    Intrinsics.checkNotNull(str17);
                    str18 = this.$questionId;
                    this.L$0 = null;
                    this.label = 9;
                    if (solvedProblemDao3.updateStreamContent(str17, str18, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科多题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                } else if (string2 != null) {
                    AnswerAttemptDao answerAttemptDao4 = this.this$0.answerAttemptDao;
                    String str35 = this.$answerId;
                    this.L$0 = string;
                    this.L$1 = string2;
                    this.L$2 = rawGraphData4;
                    this.label = 10;
                    byAnswerId3 = answerAttemptDao4.getByAnswerId(str35, this);
                    if (byAnswerId3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    thinking = string;
                    str3 = string2;
                    rawGraphData = rawGraphData4;
                    answerAttemptEntity4 = (AnswerAttemptEntity) byAnswerId3;
                    answerAttemptRepository4 = this.this$0.answerAttemptRepository;
                    str19 = this.$answerId;
                    i4 = this.$status;
                    if (thinking != null) {
                        str20 = thinking;
                    } else if (answerAttemptEntity4 != null) {
                        thinking = answerAttemptEntity4.getThinking();
                        str20 = thinking;
                    } else {
                        str20 = null;
                    }
                    if (answerAttemptEntity4 != null) {
                        solveLanguage4 = answerAttemptEntity4.getSolveLanguage();
                    } else {
                        solveLanguage4 = null;
                    }
                    this.L$0 = str3;
                    this.L$1 = rawGraphData;
                    this.L$2 = null;
                    this.label = 11;
                    str21 = str3;
                    rawGraphData2 = rawGraphData;
                    if (answerAttemptRepository4.updateStreamingForAnswerId(str19, str3, i4, 0, (96 & 16) != 0 ? null : str20, (96 & 32) != 0 ? null : solveLanguage4, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    rawGraphData3 = rawGraphData2;
                    str22 = str21;
                    solvedProblemDao4 = this.this$0.solvedProblemDao;
                    str23 = this.$questionId;
                    this.L$0 = str22;
                    this.L$1 = rawGraphData3;
                    this.label = 12;
                    if (solvedProblemDao4.updateStreamContent(str22, str23, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (rawGraphData3 != null) {
                        appResolveDetailViewModelV3 = this.this$0;
                        str24 = this.$questionId;
                        final String json4 = GsonUtils.toJson(rawGraphData3);
                        function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.a2
                            public final Object invoke(Object obj2) {
                                return AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2.c(json4, (SolvedProblem) obj2);
                            }
                        };
                        this.L$0 = str22;
                        this.L$1 = null;
                        this.label = 13;
                        if (appResolveDetailViewModelV3.F(str24, function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str25 = str22;
                        str22 = str25;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存画图题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", markdownLength=" + str22.length());
                } else if (string3 != null) {
                    AnswerAttemptDao answerAttemptDao5 = this.this$0.answerAttemptDao;
                    String str36 = this.$answerId;
                    this.L$0 = string;
                    this.L$1 = string3;
                    this.label = 14;
                    byAnswerId2 = answerAttemptDao5.getByAnswerId(str36, this);
                    if (byAnswerId2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = string3;
                    answerAttemptEntity5 = (AnswerAttemptEntity) byAnswerId2;
                    answerAttemptRepository5 = this.this$0.answerAttemptRepository;
                    str26 = this.$answerId;
                    i5 = this.$status;
                    if (string != null) {
                        str27 = string;
                    } else if (answerAttemptEntity5 != null) {
                        string = answerAttemptEntity5.getThinking();
                        str27 = string;
                    } else {
                        str27 = null;
                    }
                    if (answerAttemptEntity5 != null) {
                        solveLanguage5 = answerAttemptEntity5.getSolveLanguage();
                    } else {
                        solveLanguage5 = null;
                    }
                    this.L$0 = str2;
                    this.L$1 = null;
                    this.label = 15;
                    str28 = str2;
                    if (answerAttemptRepository5.updateStreamingForAnswerId(str26, str2, i5, 0, (96 & 16) != 0 ? null : str27, (96 & 32) != 0 ? null : solveLanguage5, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str29 = str28;
                    solvedProblemDao5 = this.this$0.solvedProblemDao;
                    str30 = this.$questionId;
                    this.L$0 = str29;
                    this.label = 16;
                    if (solvedProblemDao5.updateStreamContent(str29, str30, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存Markdown内容到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", length=" + str29.length());
                } else if (string == null || string.length() == 0) {
                    AnswerAttemptRepository answerAttemptRepository7 = this.this$0.answerAttemptRepository;
                    String str37 = this.$answerId;
                    int i7 = this.$status;
                    this.label = 19;
                    if (answerAttemptRepository7.updateAnswerStatus(str37, i7, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    AnswerAttemptDao answerAttemptDao6 = this.this$0.answerAttemptDao;
                    String str38 = this.$answerId;
                    this.L$0 = string;
                    this.label = 17;
                    byAnswerId = answerAttemptDao6.getByAnswerId(str38, this);
                    if (byAnswerId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = string;
                    answerAttemptEntity6 = (AnswerAttemptEntity) byAnswerId;
                    answerAttemptRepository6 = this.this$0.answerAttemptRepository;
                    str31 = this.$answerId;
                    if (answerAttemptEntity6 != null) {
                        streamContent = answerAttemptEntity6.getStreamContent();
                    } else {
                        streamContent = null;
                    }
                    i6 = this.$status;
                    if (answerAttemptEntity6 != null) {
                        questionType = answerAttemptEntity6.getQuestionType();
                    } else {
                        questionType = 0;
                    }
                    if (answerAttemptEntity6 != null) {
                        solveLanguage6 = answerAttemptEntity6.getSolveLanguage();
                    } else {
                        solveLanguage6 = null;
                    }
                    this.L$0 = null;
                    this.label = 18;
                    if (answerAttemptRepository6.updateStreamingForAnswerId(str31, streamContent, i6, questionType, (96 & 16) != 0 ? null : str, (96 & 32) != 0 ? null : solveLanguage6, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                json3 = (String) this.L$1;
                string = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                byAnswerId6 = obj;
                str4 = json3;
                answerAttemptEntity = (AnswerAttemptEntity) byAnswerId6;
                answerAttemptRepository = this.this$0.answerAttemptRepository;
                str5 = this.$answerId;
                i = this.$status;
                if (string != null) {
                    str6 = string;
                } else if (answerAttemptEntity != null) {
                    string = answerAttemptEntity.getThinking();
                    str6 = string;
                } else {
                    str6 = null;
                }
                if (answerAttemptEntity != null) {
                    solveLanguage = answerAttemptEntity.getSolveLanguage();
                } else {
                    solveLanguage = null;
                }
                this.L$0 = str4;
                this.L$1 = null;
                this.label = 2;
                if (answerAttemptRepository.updateStreamingForAnswerId(str5, str4, i, 0, (96 & 16) != 0 ? null : str6, (96 & 32) != 0 ? null : solveLanguage, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str7 = str4;
                solvedProblemDao = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str7);
                str8 = this.$questionId;
                this.L$0 = null;
                this.label = 3;
                if (solvedProblemDao.updateStreamContent(str7, str8, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存理科题数据到数据库(强制落盘点): answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 2:
                str7 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblemDao = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str7);
                str8 = this.$questionId;
                this.L$0 = null;
                this.label = 3;
                if (solvedProblemDao.updateStreamContent(str7, str8, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存理科题数据到数据库(强制落盘点): answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存理科题数据到数据库(强制落盘点): answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 4:
                json2 = (String) this.L$1;
                string = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                byAnswerId5 = obj;
                str9 = json2;
                answerAttemptEntity2 = (AnswerAttemptEntity) byAnswerId5;
                answerAttemptRepository2 = this.this$0.answerAttemptRepository;
                str10 = this.$answerId;
                i2 = this.$status;
                if (string != null) {
                    str11 = string;
                } else if (answerAttemptEntity2 != null) {
                    string = answerAttemptEntity2.getThinking();
                    str11 = string;
                } else {
                    str11 = null;
                }
                if (answerAttemptEntity2 != null) {
                    solveLanguage2 = answerAttemptEntity2.getSolveLanguage();
                } else {
                    solveLanguage2 = null;
                }
                this.L$0 = str9;
                this.L$1 = null;
                this.label = 5;
                if (answerAttemptRepository2.updateStreamingForAnswerId(str10, str9, i2, 1, (96 & 16) != 0 ? null : str11, (96 & 32) != 0 ? null : solveLanguage2, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str12 = str9;
                solvedProblemDao2 = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str12);
                str13 = this.$questionId;
                this.L$0 = null;
                this.label = 6;
                if (solvedProblemDao2.updateStreamContent(str12, str13, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科单题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 5:
                str12 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblemDao2 = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str12);
                str13 = this.$questionId;
                this.L$0 = null;
                this.label = 6;
                if (solvedProblemDao2.updateStreamContent(str12, str13, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科单题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科单题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 7:
                json = (String) this.L$1;
                string = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                byAnswerId4 = obj;
                str14 = json;
                answerAttemptEntity3 = (AnswerAttemptEntity) byAnswerId4;
                answerAttemptRepository3 = this.this$0.answerAttemptRepository;
                str15 = this.$answerId;
                i3 = this.$status;
                if (string != null) {
                    str16 = string;
                } else if (answerAttemptEntity3 != null) {
                    string = answerAttemptEntity3.getThinking();
                    str16 = string;
                } else {
                    str16 = null;
                }
                if (answerAttemptEntity3 != null) {
                    solveLanguage3 = answerAttemptEntity3.getSolveLanguage();
                } else {
                    solveLanguage3 = null;
                }
                this.L$0 = str14;
                this.L$1 = null;
                this.label = 8;
                if (answerAttemptRepository3.updateStreamingForAnswerId(str15, str14, i3, 2, (96 & 16) != 0 ? null : str16, (96 & 32) != 0 ? null : solveLanguage3, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str17 = str14;
                solvedProblemDao3 = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str17);
                str18 = this.$questionId;
                this.L$0 = null;
                this.label = 9;
                if (solvedProblemDao3.updateStreamContent(str17, str18, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科多题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 8:
                str17 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblemDao3 = this.this$0.solvedProblemDao;
                Intrinsics.checkNotNull(str17);
                str18 = this.$questionId;
                this.L$0 = null;
                this.label = 9;
                if (solvedProblemDao3.updateStreamContent(str17, str18, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科多题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 9:
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存文科多题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status);
                return Unit.INSTANCE;
            case 10:
                RawGraphData rawGraphData5 = (RawGraphData) this.L$2;
                String str39 = (String) this.L$1;
                thinking = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                rawGraphData = rawGraphData5;
                str3 = str39;
                byAnswerId3 = obj;
                answerAttemptEntity4 = (AnswerAttemptEntity) byAnswerId3;
                answerAttemptRepository4 = this.this$0.answerAttemptRepository;
                str19 = this.$answerId;
                i4 = this.$status;
                if (thinking != null) {
                    str20 = thinking;
                } else if (answerAttemptEntity4 != null) {
                    thinking = answerAttemptEntity4.getThinking();
                    str20 = thinking;
                } else {
                    str20 = null;
                }
                if (answerAttemptEntity4 != null) {
                    solveLanguage4 = answerAttemptEntity4.getSolveLanguage();
                } else {
                    solveLanguage4 = null;
                }
                this.L$0 = str3;
                this.L$1 = rawGraphData;
                this.L$2 = null;
                this.label = 11;
                str21 = str3;
                rawGraphData2 = rawGraphData;
                if (answerAttemptRepository4.updateStreamingForAnswerId(str19, str3, i4, 0, (96 & 16) != 0 ? null : str20, (96 & 32) != 0 ? null : solveLanguage4, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rawGraphData3 = rawGraphData2;
                str22 = str21;
                solvedProblemDao4 = this.this$0.solvedProblemDao;
                str23 = this.$questionId;
                this.L$0 = str22;
                this.L$1 = rawGraphData3;
                this.label = 12;
                if (solvedProblemDao4.updateStreamContent(str22, str23, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (rawGraphData3 != null) {
                    appResolveDetailViewModelV3 = this.this$0;
                    str24 = this.$questionId;
                    final String json5 = GsonUtils.toJson(rawGraphData3);
                    function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.a2
                        public final Object invoke(Object obj2) {
                            return AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2.c(json5, (SolvedProblem) obj2);
                        }
                    };
                    this.L$0 = str22;
                    this.L$1 = null;
                    this.label = 13;
                    if (appResolveDetailViewModelV3.F(str24, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str25 = str22;
                    str22 = str25;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存画图题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", markdownLength=" + str22.length());
                return Unit.INSTANCE;
            case 11:
                rawGraphData3 = (RawGraphData) this.L$1;
                str22 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblemDao4 = this.this$0.solvedProblemDao;
                str23 = this.$questionId;
                this.L$0 = str22;
                this.L$1 = rawGraphData3;
                this.label = 12;
                if (solvedProblemDao4.updateStreamContent(str22, str23, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (rawGraphData3 != null) {
                    appResolveDetailViewModelV3 = this.this$0;
                    str24 = this.$questionId;
                    final String json6 = GsonUtils.toJson(rawGraphData3);
                    function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.a2
                        public final Object invoke(Object obj2) {
                            return AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2.c(json6, (SolvedProblem) obj2);
                        }
                    };
                    this.L$0 = str22;
                    this.L$1 = null;
                    this.label = 13;
                    if (appResolveDetailViewModelV3.F(str24, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str25 = str22;
                    str22 = str25;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存画图题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", markdownLength=" + str22.length());
                return Unit.INSTANCE;
            case 12:
                rawGraphData3 = (RawGraphData) this.L$1;
                str22 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (rawGraphData3 != null) {
                    appResolveDetailViewModelV3 = this.this$0;
                    str24 = this.$questionId;
                    final String json7 = GsonUtils.toJson(rawGraphData3);
                    function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.a2
                        public final Object invoke(Object obj2) {
                            return AppResolveDetailViewModelV3$saveStreamingDataToDatabase$2.c(json7, (SolvedProblem) obj2);
                        }
                    };
                    this.L$0 = str22;
                    this.L$1 = null;
                    this.label = 13;
                    if (appResolveDetailViewModelV3.F(str24, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str25 = str22;
                    str22 = str25;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存画图题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", markdownLength=" + str22.length());
                return Unit.INSTANCE;
            case 13:
                str25 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str22 = str25;
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存画图题数据到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", markdownLength=" + str22.length());
                return Unit.INSTANCE;
            case 14:
                String str40 = (String) this.L$1;
                string = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str40;
                byAnswerId2 = obj;
                answerAttemptEntity5 = (AnswerAttemptEntity) byAnswerId2;
                answerAttemptRepository5 = this.this$0.answerAttemptRepository;
                str26 = this.$answerId;
                i5 = this.$status;
                if (string != null) {
                    str27 = string;
                } else if (answerAttemptEntity5 != null) {
                    string = answerAttemptEntity5.getThinking();
                    str27 = string;
                } else {
                    str27 = null;
                }
                if (answerAttemptEntity5 != null) {
                    solveLanguage5 = answerAttemptEntity5.getSolveLanguage();
                } else {
                    solveLanguage5 = null;
                }
                this.L$0 = str2;
                this.L$1 = null;
                this.label = 15;
                str28 = str2;
                if (answerAttemptRepository5.updateStreamingForAnswerId(str26, str2, i5, 0, (96 & 16) != 0 ? null : str27, (96 & 32) != 0 ? null : solveLanguage5, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str29 = str28;
                solvedProblemDao5 = this.this$0.solvedProblemDao;
                str30 = this.$questionId;
                this.L$0 = str29;
                this.label = 16;
                if (solvedProblemDao5.updateStreamContent(str29, str30, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存Markdown内容到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", length=" + str29.length());
                return Unit.INSTANCE;
            case 15:
                str29 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                solvedProblemDao5 = this.this$0.solvedProblemDao;
                str30 = this.$questionId;
                this.L$0 = str29;
                this.label = 16;
                if (solvedProblemDao5.updateStreamContent(str29, str30, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存Markdown内容到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", length=" + str29.length());
                return Unit.INSTANCE;
            case 16:
                str29 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "保存Markdown内容到数据库: answerId=" + this.$answerId + ", status=" + this.$status + ", length=" + str29.length());
                return Unit.INSTANCE;
            case 17:
                String str41 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str41;
                byAnswerId = obj;
                answerAttemptEntity6 = (AnswerAttemptEntity) byAnswerId;
                answerAttemptRepository6 = this.this$0.answerAttemptRepository;
                str31 = this.$answerId;
                if (answerAttemptEntity6 != null) {
                    streamContent = answerAttemptEntity6.getStreamContent();
                } else {
                    streamContent = null;
                }
                i6 = this.$status;
                if (answerAttemptEntity6 != null) {
                    questionType = answerAttemptEntity6.getQuestionType();
                } else {
                    questionType = 0;
                }
                if (answerAttemptEntity6 != null) {
                    solveLanguage6 = answerAttemptEntity6.getSolveLanguage();
                } else {
                    solveLanguage6 = null;
                }
                this.L$0 = null;
                this.label = 18;
                if (answerAttemptRepository6.updateStreamingForAnswerId(str31, streamContent, i6, questionType, (96 & 16) != 0 ? null : str, (96 & 32) != 0 ? null : solveLanguage6, (96 & 64) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 18:
            case 19:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
