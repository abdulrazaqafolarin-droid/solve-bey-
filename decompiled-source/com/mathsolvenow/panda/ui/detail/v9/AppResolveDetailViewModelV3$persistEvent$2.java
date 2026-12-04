package com.mathsolvenow.panda.ui.detail.v9;

import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.AnswerHighlightAnnotationFields;
import com.mathsolvenow.panda.data.model.bean.OcrErrorCode;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$persistEvent$2", f = "AppResolveDetailViewModelV3.kt", i = {1, 1, 2, 7, 8, 8, 9, 9, 10}, l = {1507, 1521, 1568, 1640, 1648, 1653, 1656, 1667, 1678, 1685, 1692}, m = "invokeSuspend", n = {"solveLanguage", "picCount", "picCount", "incomingStatus", "attempt", "finalStatus", "attempt", "finalStatus", "finalStatus"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "I$0"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$persistEvent$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2058:1\n1563#2:2059\n1634#2,3:2060\n774#2:2063\n865#2,2:2064\n1#3:2066\n384#4,7:2067\n384#4,7:2074\n384#4,7:2081\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$persistEvent$2\n*L\n1533#1:2059\n1533#1:2060,3\n1534#1:2063\n1534#1:2064,2\n1581#1:2067,7\n1616#1:2074,7\n1633#1:2081,7\n*E\n"})
public final class AppResolveDetailViewModelV3$persistEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ SolveDetailV9Event $event;
    final /* synthetic */ String $questionId;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$persistEvent$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$persistEvent$2$3", f = "AppResolveDetailViewModelV3.kt", i = {}, l = {1538, 1541, 1551}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $displayModulesJson;
        final /* synthetic */ SolveDetailV9Event $event;
        final /* synthetic */ String $solveLanguage;
        int label;
        final /* synthetic */ AppResolveDetailViewModelV3 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, String str2, String str3, SolveDetailV9Event solveDetailV9Event, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = appResolveDetailViewModelV3;
            this.$answerId = str;
            this.$solveLanguage = str2;
            this.$displayModulesJson = str3;
            this.$event = solveDetailV9Event;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$answerId, this.$solveLanguage, this.$displayModulesJson, this.$event, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006e  */
        /* JADX WARN: Code duplicated, block: B:24:0x008e A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            AnswerAttemptRepository answerAttemptRepository;
            String str;
            AnswerHighlightAnnotationFields answerHighlightAnnotationFields;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (((SolveDetailV9Event.QuestionTypeEvent) this.$event).getHasHighlightAnnotation()) {
                        answerAttemptRepository = this.this$0.answerAttemptRepository;
                        str = this.$answerId;
                        answerHighlightAnnotationFields = new AnswerHighlightAnnotationFields(Boxing.boxBoolean(true), null, null, null, 14, null);
                        this.label = 3;
                        if (answerAttemptRepository.updateHighlightAnnotationForAnswerId(str, answerHighlightAnnotationFields, this) == coroutine_suspended) {
                            return coroutine_suspended;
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
            AnswerAttemptDao answerAttemptDao = this.this$0.answerAttemptDao;
            String str2 = this.$answerId;
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null) {
                AnswerAttemptRepository answerAttemptRepository2 = this.this$0.answerAttemptRepository;
                String str3 = this.$answerId;
                String streamContent = answerAttemptEntity.getStreamContent();
                int status = answerAttemptEntity.getStatus();
                int questionType = answerAttemptEntity.getQuestionType();
                String thinking = answerAttemptEntity.getThinking();
                String str4 = this.$solveLanguage;
                String str5 = this.$displayModulesJson;
                this.label = 2;
                if (answerAttemptRepository2.updateStreamingForAnswerId(str3, streamContent, status, questionType, thinking, str4, str5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((SolveDetailV9Event.QuestionTypeEvent) this.$event).getHasHighlightAnnotation()) {
                    answerAttemptRepository = this.this$0.answerAttemptRepository;
                    str = this.$answerId;
                    answerHighlightAnnotationFields = new AnswerHighlightAnnotationFields(Boxing.boxBoolean(true), null, null, null, 14, null);
                    this.label = 3;
                    if (answerAttemptRepository.updateHighlightAnnotationForAnswerId(str, answerHighlightAnnotationFields, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$persistEvent$2(SolveDetailV9Event solveDetailV9Event, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, String str2, Continuation<? super AppResolveDetailViewModelV3$persistEvent$2> continuation) {
        super(2, continuation);
        this.$event = solveDetailV9Event;
        this.this$0 = appResolveDetailViewModelV3;
        this.$questionId = str;
        this.$answerId = str2;
    }

    public static final Unit f(SolveDetailV9Event solveDetailV9Event, SolvedProblem solvedProblem) {
        SolveDetailV9Event.OcrEvent ocrEvent = (SolveDetailV9Event.OcrEvent) solveDetailV9Event;
        solvedProblem.setQuestionText(ocrEvent.getQuestionText());
        solvedProblem.setPictureKey(ocrEvent.getImageUrl());
        solvedProblem.setImageSolve(Boolean.valueOf(ocrEvent.isImageSolve()));
        solvedProblem.setAutoRotateDegrees(Integer.valueOf(ocrEvent.getAutoRotateDegrees()));
        return Unit.INSTANCE;
    }

    public static final Unit g(SolveDetailV9Event solveDetailV9Event, Ref.IntRef intRef, SolvedProblem solvedProblem) {
        SolveDetailV9Event.QuestionTypeEvent questionTypeEvent = (SolveDetailV9Event.QuestionTypeEvent) solveDetailV9Event;
        solvedProblem.setQuestionCategory(questionTypeEvent.getQuestionCategory());
        solvedProblem.setRealSubject(questionTypeEvent.getRealSubject());
        solvedProblem.setSubject(questionTypeEvent.getSubject());
        solvedProblem.setGraph(Boolean.valueOf(questionTypeEvent.isGraph()));
        solvedProblem.setCodeGraph(Boolean.valueOf(questionTypeEvent.isCodeGraph()));
        solvedProblem.setLanguage(questionTypeEvent.getLanguage());
        Integer multiPhotoCount = solvedProblem.getMultiPhotoCount();
        intRef.element = multiPhotoCount != null ? multiPhotoCount.intValue() : 1;
        return Unit.INSTANCE;
    }

    public static final Unit h(SolvedProblem solvedProblem) {
        solvedProblem.setStatus(Integer.valueOf(SolvedProblemStatus.SUCCESS.getValue()));
        solvedProblem.setUnread(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final Unit i(int i, SolvedProblem solvedProblem) {
        solvedProblem.setStatus(Integer.valueOf(i));
        solvedProblem.setUnread(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV3$persistEvent$2(this.$event, this.this$0, this.$questionId, this.$answerId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x03f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x044c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0478 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x048d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x048e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0491  */
    /* JADX WARN: Code duplicated, block: B:140:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:146:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec A[LOOP:0: B:31:0x00e6->B:33:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:45:0x0128  */
    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:49:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0180  */
    /* JADX WARN: Code duplicated, block: B:54:0x0185  */
    /* JADX WARN: Code duplicated, block: B:99:0x03d2 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        final int value;
        Object byAnswerId;
        String solveLanguage;
        final Ref.IntRef intRef;
        List<String> displayModules;
        String json;
        Object byAnswerId2;
        Ref.IntRef intRef2;
        ArrayList arrayList;
        Iterator<T> it;
        ArrayList arrayList2;
        AnswerAttemptEntity answerAttemptEntity;
        int attemptNo;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        String str;
        String str2;
        int value2;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV4;
        String str3;
        String str4;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV5;
        String str5;
        AnswerAttemptEntity answerAttemptEntity2;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV6;
        String str6;
        String str7;
        int status;
        SolvedProblemStatus solvedProblemStatus;
        AnswerAttemptRepository answerAttemptRepository;
        String str8;
        AnswerAttemptEntity answerAttemptEntity3;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final SolveDetailV9Event solveDetailV9Event = this.$event;
                if (solveDetailV9Event instanceof SolveDetailV9Event.OcrEvent) {
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV7 = this.this$0;
                    String str9 = this.$questionId;
                    Function1 function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.w1
                        public final Object invoke(Object obj2) {
                            return AppResolveDetailViewModelV3$persistEvent$2.f(solveDetailV9Event, (SolvedProblem) obj2);
                        }
                    };
                    this.label = 1;
                    if (appResolveDetailViewModelV7.F(str9, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.QuestionTypeEvent) {
                    this.this$0.currentIsGraph = ((SolveDetailV9Event.QuestionTypeEvent) solveDetailV9Event).isGraph();
                    solveLanguage = this.this$0.getSolveLanguage(((SolveDetailV9Event.QuestionTypeEvent) this.$event).getLanguage());
                    intRef = new Ref.IntRef();
                    intRef.element = 1;
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV8 = this.this$0;
                    String str10 = this.$questionId;
                    final SolveDetailV9Event solveDetailV9Event2 = this.$event;
                    Function1 function2 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.x1
                        public final Object invoke(Object obj2) {
                            return AppResolveDetailViewModelV3$persistEvent$2.g(solveDetailV9Event2, intRef, (SolvedProblem) obj2);
                        }
                    };
                    this.L$0 = solveLanguage;
                    this.L$1 = intRef;
                    this.label = 2;
                    if (appResolveDetailViewModelV8.F(str10, function2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str11 = solveLanguage;
                    displayModules = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getDisplayModules();
                    if (displayModules != null) {
                        List<String> list = displayModules;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(StringsKt.trim((String) it.next()).toString());
                        }
                        arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (((String) obj2).length() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                        if (arrayList2 != null) {
                            json = GsonUtils.toJson(arrayList2);
                        } else {
                            json = null;
                        }
                    } else {
                        json = null;
                    }
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.this$0, this.$answerId, str11, json, this.$event, null), 3, (Object) null);
                    this.this$0.cachedQuestionCategory = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getQuestionCategory();
                    this.this$0.cachedRealSubject = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getRealSubject();
                    AnswerAttemptDao answerAttemptDao = this.this$0.answerAttemptDao;
                    String str12 = this.$answerId;
                    this.L$0 = intRef;
                    this.L$1 = null;
                    this.label = 3;
                    byAnswerId2 = answerAttemptDao.getByAnswerId(str12, this);
                    if (byAnswerId2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    intRef2 = intRef;
                    answerAttemptEntity = (AnswerAttemptEntity) byAnswerId2;
                    if (answerAttemptEntity != null) {
                        attemptNo = answerAttemptEntity.getAttemptNo();
                    } else {
                        attemptNo = 0;
                    }
                    this.this$0.G(this.$answerId, attemptNo);
                    this.this$0.I(this.$questionId, this.$answerId, (SolveDetailV9Event.QuestionTypeEvent) this.$event, intRef2.element);
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.ThinkingEvent) {
                    Map map = this.this$0.thinkingContentMap;
                    String str13 = this.$answerId;
                    Object sb = map.get(str13);
                    if (sb == null) {
                        sb = new StringBuilder();
                        map.put(str13, sb);
                    }
                    StringBuilder sb2 = (StringBuilder) sb;
                    sb2.append(((SolveDetailV9Event.ThinkingEvent) this.$event).getContent());
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "累积Thinking内容到内存: answerId=" + this.$answerId + ", currentLength=" + sb2.length());
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) {
                    if (((SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) solveDetailV9Event).getSolvingData() != null) {
                        AppResolveDetailViewModelV3 appResolveDetailViewModelV9 = this.this$0;
                        this.this$0.solvingDataMap.put(this.$answerId, appResolveDetailViewModelV9.w((V9SolvingData) appResolveDetailViewModelV9.solvingDataMap.get(this.$answerId), ((SolveDetailV9Event.SolvingEvent.SolvingCompleteEvent) this.$event).getSolvingData()));
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "理科题最终答案片段已合并到内存: answerId=" + this.$answerId);
                    } else {
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "Thinking阶段结束标记: answerId=" + this.$answerId);
                    }
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) {
                    this.this$0.questionSingleMap.put(this.$answerId, ((SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) this.$event).getQuestionSingle());
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "缓存文科单题数据到内存: answerId=" + this.$answerId);
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) {
                    this.this$0.questionMultipleMap.put(this.$answerId, ((SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) this.$event).getQuestionMultiple());
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "缓存文科多题数据到内存: answerId=" + this.$answerId);
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) {
                    Map map2 = this.this$0.graphMarkdownMap;
                    String str14 = this.$answerId;
                    Object sb3 = map2.get(str14);
                    if (sb3 == null) {
                        sb3 = new StringBuilder();
                        map2.put(str14, sb3);
                    }
                    ((StringBuilder) sb3).append(((SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) this.$event).getMarkdownContent());
                    RawGraphData graphData = ((SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) this.$event).getGraphData();
                    if (graphData != null) {
                        this.this$0.graphDataMap.put(this.$answerId, graphData);
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "累积画图题数据到内存: answerId=" + this.$answerId);
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent) {
                    this.this$0.graphMarkdownMap.put(this.$answerId, new StringBuilder(((SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent) this.$event).getRawJson()));
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "缓存新版画图题JSON到内存: answerId=" + this.$answerId + ", jsonLength=" + ((SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent) this.$event).getRawJson().length());
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) {
                    Map map3 = this.this$0.markdownContentMap;
                    String str15 = this.$answerId;
                    Object sb4 = map3.get(str15);
                    if (sb4 == null) {
                        sb4 = new StringBuilder();
                        map3.put(str15, sb4);
                    }
                    StringBuilder sb5 = (StringBuilder) sb4;
                    sb5.append(((SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) this.$event).getContent());
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "累积Markdown内容到内存: answerId=" + this.$answerId + ", length=" + sb5.length());
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.DoneEvent) {
                    AppResolveDetailViewModelV3 appResolveDetailViewModelV10 = this.this$0;
                    String str16 = this.$questionId;
                    Function1 function3 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.y1
                        public final Object invoke(Object obj3) {
                            return AppResolveDetailViewModelV3$persistEvent$2.h((SolvedProblem) obj3);
                        }
                    };
                    this.label = 4;
                    if (appResolveDetailViewModelV10.F(str16, function3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appResolveDetailViewModelV3 = this.this$0;
                    str = this.$questionId;
                    str2 = this.$answerId;
                    value2 = SolvedProblemStatus.SUCCESS.getValue();
                    this.label = 5;
                    if (appResolveDetailViewModelV3.E(str, str2, value2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appResolveDetailViewModelV4 = this.this$0;
                    str3 = this.$questionId;
                    str4 = this.$answerId;
                    this.label = 6;
                    if (appResolveDetailViewModelV4.g(str3, str4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appResolveDetailViewModelV5 = this.this$0;
                    str5 = this.$answerId;
                    this.label = 7;
                    if (appResolveDetailViewModelV5.H(str5, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解题完成，更新状态为成功: questionId=" + this.$questionId + ", answerId=" + this.$answerId);
                } else if (solveDetailV9Event instanceof SolveDetailV9Event.ErrorEvent) {
                    value = OcrErrorCode.INSTANCE.fromCode(((SolveDetailV9Event.ErrorEvent) solveDetailV9Event).getOcrErrorCode()) != null ? SolvedProblemStatus.RECOGNIZE_FAIL.getValue() : SolvedProblemStatus.FAIL.getValue();
                    AnswerAttemptDao answerAttemptDao2 = this.this$0.answerAttemptDao;
                    String str17 = this.$answerId;
                    this.I$0 = value;
                    this.label = 8;
                    byAnswerId = answerAttemptDao2.getByAnswerId(str17, this);
                    if (byAnswerId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    answerAttemptEntity2 = (AnswerAttemptEntity) byAnswerId;
                    if (answerAttemptEntity2 != null) {
                        status = answerAttemptEntity2.getStatus();
                        solvedProblemStatus = SolvedProblemStatus.RECOGNIZE_FAIL;
                        if (status == solvedProblemStatus.getValue() && value == SolvedProblemStatus.FAIL.getValue()) {
                            value = solvedProblemStatus.getValue();
                        }
                    }
                    appResolveDetailViewModelV6 = this.this$0;
                    str6 = this.$questionId;
                    str7 = this.$answerId;
                    this.L$0 = answerAttemptEntity2;
                    this.I$0 = value;
                    this.label = 9;
                    if (appResolveDetailViewModelV6.E(str6, str7, value, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    answerAttemptRepository = this.this$0.answerAttemptRepository;
                    str8 = this.$answerId;
                    this.L$0 = answerAttemptEntity2;
                    this.I$0 = value;
                    this.label = 10;
                    if (answerAttemptRepository.updateAnswerStatus(str8, value, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    answerAttemptEntity3 = answerAttemptEntity2;
                    if (answerAttemptEntity3 == null && answerAttemptEntity3.getAttemptNo() == 0) {
                        AppResolveDetailViewModelV3 appResolveDetailViewModelV11 = this.this$0;
                        String str18 = this.$questionId;
                        Function1 function4 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.z1
                            public final Object invoke(Object obj3) {
                                return AppResolveDetailViewModelV3$persistEvent$2.i(value, (SolvedProblem) obj3);
                            }
                        };
                        this.L$0 = null;
                        this.I$0 = value;
                        this.label = 11;
                        if (appResolveDetailViewModelV11.F(str18, function4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = value;
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首个答案失败，更新题目状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", status=" + i);
                    } else {
                        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "非首个答案失败，只更新答案状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", attemptNo=" + (answerAttemptEntity3 != null ? Boxing.boxInt(answerAttemptEntity3.getAttemptNo()) : null) + ", status=" + value);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 2:
                intRef = (Ref.IntRef) this.L$1;
                solveLanguage = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                String str19 = solveLanguage;
                displayModules = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getDisplayModules();
                if (displayModules != null) {
                    List<String> list2 = displayModules;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.trim((String) it.next()).toString());
                    }
                    arrayList2 = new ArrayList();
                    while (r4.hasNext()) {
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        json = GsonUtils.toJson(arrayList2);
                    } else {
                        json = null;
                    }
                } else {
                    json = null;
                }
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.this$0, this.$answerId, str19, json, this.$event, null), 3, (Object) null);
                this.this$0.cachedQuestionCategory = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getQuestionCategory();
                this.this$0.cachedRealSubject = ((SolveDetailV9Event.QuestionTypeEvent) this.$event).getRealSubject();
                AnswerAttemptDao answerAttemptDao3 = this.this$0.answerAttemptDao;
                String str110 = this.$answerId;
                this.L$0 = intRef;
                this.L$1 = null;
                this.label = 3;
                byAnswerId2 = answerAttemptDao3.getByAnswerId(str110, this);
                if (byAnswerId2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef2 = intRef;
                answerAttemptEntity = (AnswerAttemptEntity) byAnswerId2;
                if (answerAttemptEntity != null) {
                    attemptNo = answerAttemptEntity.getAttemptNo();
                } else {
                    attemptNo = 0;
                }
                this.this$0.G(this.$answerId, attemptNo);
                this.this$0.I(this.$questionId, this.$answerId, (SolveDetailV9Event.QuestionTypeEvent) this.$event, intRef2.element);
                return Unit.INSTANCE;
            case 3:
                intRef2 = (Ref.IntRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                byAnswerId2 = obj;
                answerAttemptEntity = (AnswerAttemptEntity) byAnswerId2;
                if (answerAttemptEntity != null) {
                    attemptNo = answerAttemptEntity.getAttemptNo();
                } else {
                    attemptNo = 0;
                }
                this.this$0.G(this.$answerId, attemptNo);
                this.this$0.I(this.$questionId, this.$answerId, (SolveDetailV9Event.QuestionTypeEvent) this.$event, intRef2.element);
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                appResolveDetailViewModelV3 = this.this$0;
                str = this.$questionId;
                str2 = this.$answerId;
                value2 = SolvedProblemStatus.SUCCESS.getValue();
                this.label = 5;
                if (appResolveDetailViewModelV3.E(str, str2, value2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV4 = this.this$0;
                str3 = this.$questionId;
                str4 = this.$answerId;
                this.label = 6;
                if (appResolveDetailViewModelV4.g(str3, str4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV5 = this.this$0;
                str5 = this.$answerId;
                this.label = 7;
                if (appResolveDetailViewModelV5.H(str5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解题完成，更新状态为成功: questionId=" + this.$questionId + ", answerId=" + this.$answerId);
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(obj);
                appResolveDetailViewModelV4 = this.this$0;
                str3 = this.$questionId;
                str4 = this.$answerId;
                this.label = 6;
                if (appResolveDetailViewModelV4.g(str3, str4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appResolveDetailViewModelV5 = this.this$0;
                str5 = this.$answerId;
                this.label = 7;
                if (appResolveDetailViewModelV5.H(str5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解题完成，更新状态为成功: questionId=" + this.$questionId + ", answerId=" + this.$answerId);
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                appResolveDetailViewModelV5 = this.this$0;
                str5 = this.$answerId;
                this.label = 7;
                if (appResolveDetailViewModelV5.H(str5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解题完成，更新状态为成功: questionId=" + this.$questionId + ", answerId=" + this.$answerId);
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "解题完成，更新状态为成功: questionId=" + this.$questionId + ", answerId=" + this.$answerId);
                return Unit.INSTANCE;
            case 8:
                value = this.I$0;
                ResultKt.throwOnFailure(obj);
                byAnswerId = obj;
                answerAttemptEntity2 = (AnswerAttemptEntity) byAnswerId;
                if (answerAttemptEntity2 != null) {
                    status = answerAttemptEntity2.getStatus();
                    solvedProblemStatus = SolvedProblemStatus.RECOGNIZE_FAIL;
                    if (status == solvedProblemStatus.getValue()) {
                        value = solvedProblemStatus.getValue();
                    }
                }
                appResolveDetailViewModelV6 = this.this$0;
                str6 = this.$questionId;
                str7 = this.$answerId;
                this.L$0 = answerAttemptEntity2;
                this.I$0 = value;
                this.label = 9;
                if (appResolveDetailViewModelV6.E(str6, str7, value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptRepository = this.this$0.answerAttemptRepository;
                str8 = this.$answerId;
                this.L$0 = answerAttemptEntity2;
                this.I$0 = value;
                this.label = 10;
                if (answerAttemptRepository.updateAnswerStatus(str8, value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptEntity3 = answerAttemptEntity2;
                if (answerAttemptEntity3 == null) {
                    break;
                }
                if (answerAttemptEntity3 != null) {
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "非首个答案失败，只更新答案状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", attemptNo=" + (answerAttemptEntity3 != null ? Boxing.boxInt(answerAttemptEntity3.getAttemptNo()) : null) + ", status=" + value);
                return Unit.INSTANCE;
            case 9:
                value = this.I$0;
                answerAttemptEntity2 = (AnswerAttemptEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                answerAttemptRepository = this.this$0.answerAttemptRepository;
                str8 = this.$answerId;
                this.L$0 = answerAttemptEntity2;
                this.I$0 = value;
                this.label = 10;
                if (answerAttemptRepository.updateAnswerStatus(str8, value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptEntity3 = answerAttemptEntity2;
                if (answerAttemptEntity3 == null) {
                    break;
                }
                if (answerAttemptEntity3 != null) {
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "非首个答案失败，只更新答案状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", attemptNo=" + (answerAttemptEntity3 != null ? Boxing.boxInt(answerAttemptEntity3.getAttemptNo()) : null) + ", status=" + value);
                return Unit.INSTANCE;
            case 10:
                value = this.I$0;
                answerAttemptEntity3 = (AnswerAttemptEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (answerAttemptEntity3 == null) {
                    break;
                }
                if (answerAttemptEntity3 != null) {
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "非首个答案失败，只更新答案状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", attemptNo=" + (answerAttemptEntity3 != null ? Boxing.boxInt(answerAttemptEntity3.getAttemptNo()) : null) + ", status=" + value);
                return Unit.INSTANCE;
            case 11:
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首个答案失败，更新题目状态: questionId=" + this.$questionId + ", answerId=" + this.$answerId + ", status=" + i);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
