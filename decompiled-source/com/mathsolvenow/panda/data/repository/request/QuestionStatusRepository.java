package com.mathsolvenow.panda.data.repository.request;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.Answer;
import com.mathsolvenow.panda.data.model.bean.AnswerHighlightAnnotationFields;
import com.mathsolvenow.panda.data.model.bean.AnswerType;
import com.mathsolvenow.panda.data.model.bean.ArtQuestionMultipleInfo;
import com.mathsolvenow.panda.data.model.bean.ArtQuestionSingleInfo;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.model.bean.QuestionBeanV2;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.detail.JsonRenderCategory;
import com.mathsolvenow.panda.ui.detail.SolveQuestionType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nJ>\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016JR\u0010\u001b\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u001d\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/data/repository/request/QuestionStatusRepository;", "", "<init>", "()V", "", "Lcom/mathsolvenow/panda/data/model/entity/AttemptKey;", "keys", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "fetchQuestionStatus", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "bean", "", "fallbackAnswerId", "", "initialQuestionType", "", "saveStreamAnswerOnlyWhenSuccess", "Lcom/mathsolvenow/panda/data/repository/request/QuestionStatusApplyResult;", "applyStatusResult", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resultAnswerId", "displayModulesJson", "annotationChanged", "mediaChanged", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;Ljava/lang/String;Ljava/lang/String;ZZIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "fields", "h", "(Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;)Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "a", "Lkotlin/Lazy;", "g", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "problemRepository", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionStatusRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionStatusRepository.kt\ncom/mathsolvenow/panda/data/repository/request/QuestionStatusRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1869#2:238\n1870#2:246\n384#3,7:239\n216#4,2:247\n1#5:249\n*S KotlinDebug\n*F\n+ 1 QuestionStatusRepository.kt\ncom/mathsolvenow/panda/data/repository/request/QuestionStatusRepository\n*L\n50#1:238\n50#1:246\n52#1:239,7\n57#1:247,2\n*E\n"})
public final class QuestionStatusRepository {

    @NotNull
    public static final QuestionStatusRepository INSTANCE = new QuestionStatusRepository();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy problemRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.data.repository.request.b
        public final Object invoke() {
            return QuestionStatusRepository.i();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy attemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.data.repository.request.c
        public final Object invoke() {
            return QuestionStatusRepository.e();
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository$applyStatusResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuestionStatusRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository", f = "QuestionStatusRepository.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {89, 94, 97, 103, 114}, m = "applyStatusResult", n = {"this", "problem", "bean", "fallbackAnswerId", "initialQuestionType", "saveStreamAnswerOnlyWhenSuccess", "this", "problem", "bean", "displayModulesJson", "annotationFields", "resultAnswerId", "initialQuestionType", "saveStreamAnswerOnlyWhenSuccess", "mediaChanged", "this", "problem", "bean", "displayModulesJson", "resultAnswerId", "initialQuestionType", "saveStreamAnswerOnlyWhenSuccess", "mediaChanged"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "Z$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuestionStatusRepository.this.applyStatusResult(null, null, null, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository$fetchQuestionStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuestionStatusRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository", f = "QuestionStatusRepository.kt", i = {0, 0, 1, 1, 1}, l = {51, 58}, m = "fetchQuestionStatus", n = {"groupedKeys", "key", "statusCode", "message", "mergedData"}, s = {"L$0", "L$2", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuestionStatusRepository.this.fetchQuestionStatus(null, this);
        }
    }

    public static /* synthetic */ Object applyStatusResult$default(QuestionStatusRepository questionStatusRepository, SolvedProblem solvedProblem, QuestionBeanV2 questionBeanV2, String str, int i, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            i = SolveQuestionType.NORMAL.getValue();
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = false;
        }
        return questionStatusRepository.applyStatusResult(solvedProblem, questionBeanV2, str2, i3, z, continuation);
    }

    public static final AnswerAttemptRepository e() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    public static final SolveyRepository i() {
        return new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c9 A[PHI: r3
  0x01c9: PHI (r3v20 java.lang.Object) = (r3v14 java.lang.Object), (r3v1 java.lang.Object) binds: [B:67:0x01c6, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Nullable
    public final Object applyStatusResult(@NotNull SolvedProblem solvedProblem, @NotNull QuestionBeanV2 questionBeanV2, @NotNull String str, int i, boolean z, @NotNull Continuation<? super QuestionStatusApplyResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i2;
        boolean z2;
        QuestionStatusRepository questionStatusRepository;
        String str3;
        int i3;
        SolvedProblem solvedProblem2;
        boolean z3;
        AnswerHighlightAnnotationFields answerHighlightAnnotationFields;
        String str4;
        QuestionStatusRepository questionStatusRepository2;
        QuestionBeanV2 questionBeanV3;
        boolean z4;
        QuestionBeanV2 questionBeanV4;
        QuestionStatusRepository questionStatusRepository3;
        AnswerHighlightAnnotationFields answerHighlightAnnotationFields2;
        boolean zBooleanValue;
        String str5;
        QuestionBeanV2 questionBeanV5;
        String str6;
        SolvedProblem solvedProblem3;
        QuestionStatusRepository questionStatusRepository4;
        SolvedProblem solvedProblem4 = solvedProblem;
        QuestionBeanV2 questionBeanV6 = questionBeanV2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objApplyQuestionStatusMedia = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
            SolveyRepository solveyRepositoryG = g();
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = solvedProblem4;
            anonymousClass1.L$2 = questionBeanV6;
            str2 = str;
            anonymousClass1.L$3 = str2;
            i2 = i;
            anonymousClass1.I$0 = i2;
            z2 = z;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.label = 1;
            objApplyQuestionStatusMedia = solveyRepositoryG.applyQuestionStatusMedia(solvedProblem4, questionBeanV6, anonymousClass1);
            if (objApplyQuestionStatusMedia == coroutine_suspended) {
                return coroutine_suspended;
            }
            questionStatusRepository = this;
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 4) {
                            ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
                        }
                        if (i5 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
                        return objApplyQuestionStatusMedia;
                    }
                    z3 = anonymousClass1.Z$1;
                    z4 = anonymousClass1.Z$0;
                    i3 = anonymousClass1.I$0;
                    str5 = (String) anonymousClass1.L$4;
                    str6 = (String) anonymousClass1.L$3;
                    questionBeanV3 = (QuestionBeanV2) anonymousClass1.L$2;
                    solvedProblem3 = (SolvedProblem) anonymousClass1.L$1;
                    questionStatusRepository2 = (QuestionStatusRepository) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
                    zBooleanValue = ((Boolean) objApplyQuestionStatusMedia).booleanValue();
                    questionBeanV5 = questionBeanV3;
                    solvedProblem2 = solvedProblem3;
                    boolean z5 = z4;
                    int i6 = i3;
                    questionStatusRepository4 = questionStatusRepository2;
                    if (!Intrinsics.areEqual(solvedProblem2.isStream(), Boxing.boxBoolean(true)) && questionBeanV5.getAnswerJsonObject() != null) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 4;
                        objApplyQuestionStatusMedia = questionStatusRepository4.d(solvedProblem2, questionBeanV5, str5, str6, zBooleanValue, z3, i6, z5, anonymousClass1);
                        return objApplyQuestionStatusMedia == coroutine_suspended ? coroutine_suspended : objApplyQuestionStatusMedia;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 5;
                    objApplyQuestionStatusMedia = questionStatusRepository4.c(solvedProblem2, questionBeanV5, str5, z3, zBooleanValue, anonymousClass1);
                    if (objApplyQuestionStatusMedia == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objApplyQuestionStatusMedia;
                }
                z3 = anonymousClass1.Z$1;
                z4 = anonymousClass1.Z$0;
                i3 = anonymousClass1.I$0;
                str3 = (String) anonymousClass1.L$5;
                answerHighlightAnnotationFields2 = (AnswerHighlightAnnotationFields) anonymousClass1.L$4;
                str4 = (String) anonymousClass1.L$3;
                questionBeanV4 = (QuestionBeanV2) anonymousClass1.L$2;
                solvedProblem2 = (SolvedProblem) anonymousClass1.L$1;
                questionStatusRepository3 = (QuestionStatusRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
                answerHighlightAnnotationFields = answerHighlightAnnotationFields2;
                questionBeanV3 = questionBeanV4;
                questionStatusRepository2 = questionStatusRepository3;
                if (answerHighlightAnnotationFields.hasData() || StringsKt.isBlank(str3)) {
                    zBooleanValue = false;
                    str5 = str3;
                    questionBeanV5 = questionBeanV3;
                    str6 = str4;
                } else {
                    AnswerAttemptRepository answerAttemptRepositoryF = questionStatusRepository2.f();
                    anonymousClass1.L$0 = questionStatusRepository2;
                    anonymousClass1.L$1 = solvedProblem2;
                    anonymousClass1.L$2 = questionBeanV3;
                    anonymousClass1.L$3 = str4;
                    anonymousClass1.L$4 = str3;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.I$0 = i3;
                    anonymousClass1.Z$0 = z4;
                    anonymousClass1.Z$1 = z3;
                    anonymousClass1.label = 3;
                    objApplyQuestionStatusMedia = answerAttemptRepositoryF.updateHighlightAnnotationForAnswerId(str3, answerHighlightAnnotationFields, anonymousClass1);
                    if (objApplyQuestionStatusMedia == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str3;
                    str6 = str4;
                    solvedProblem3 = solvedProblem2;
                    zBooleanValue = ((Boolean) objApplyQuestionStatusMedia).booleanValue();
                    questionBeanV5 = questionBeanV3;
                    solvedProblem2 = solvedProblem3;
                }
                boolean z6 = z4;
                int i7 = i3;
                questionStatusRepository4 = questionStatusRepository2;
                if (!Intrinsics.areEqual(solvedProblem2.isStream(), Boxing.boxBoolean(true))) {
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.label = 5;
                objApplyQuestionStatusMedia = questionStatusRepository4.c(solvedProblem2, questionBeanV5, str5, z3, zBooleanValue, anonymousClass1);
                if (objApplyQuestionStatusMedia == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objApplyQuestionStatusMedia;
            }
            boolean z7 = anonymousClass1.Z$0;
            int i8 = anonymousClass1.I$0;
            str2 = (String) anonymousClass1.L$3;
            QuestionBeanV2 questionBeanV7 = (QuestionBeanV2) anonymousClass1.L$2;
            SolvedProblem solvedProblem5 = (SolvedProblem) anonymousClass1.L$1;
            questionStatusRepository = (QuestionStatusRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objApplyQuestionStatusMedia);
            z2 = z7;
            solvedProblem4 = solvedProblem5;
            i2 = i8;
            questionBeanV6 = questionBeanV7;
        }
        boolean zBooleanValue2 = ((Boolean) objApplyQuestionStatusMedia).booleanValue();
        QuestionStatusFieldMapper questionStatusFieldMapper = QuestionStatusFieldMapper.INSTANCE;
        String strExtractDisplayModulesJson = questionStatusFieldMapper.extractDisplayModulesJson(questionBeanV6);
        AnswerHighlightAnnotationFields answerHighlightAnnotationFieldsH = questionStatusRepository.h(questionStatusFieldMapper.extractAnswerAnnotationFields(questionBeanV6));
        String answerId = questionBeanV6.getAnswerId();
        if (answerId != null) {
            if (StringsKt.isBlank(answerId)) {
                answerId = null;
            }
            if (answerId != null) {
                str2 = answerId;
            }
        }
        if (strExtractDisplayModulesJson == null || StringsKt.isBlank(strExtractDisplayModulesJson) || StringsKt.isBlank(str2)) {
            str3 = str2;
            i3 = i2;
            solvedProblem2 = solvedProblem4;
            z3 = zBooleanValue2;
            answerHighlightAnnotationFields = answerHighlightAnnotationFieldsH;
            str4 = strExtractDisplayModulesJson;
            questionStatusRepository2 = questionStatusRepository;
            questionBeanV3 = questionBeanV6;
            z4 = z2;
        } else {
            AnswerAttemptRepository answerAttemptRepositoryF2 = questionStatusRepository.f();
            anonymousClass1.L$0 = questionStatusRepository;
            anonymousClass1.L$1 = solvedProblem4;
            anonymousClass1.L$2 = questionBeanV6;
            anonymousClass1.L$3 = strExtractDisplayModulesJson;
            anonymousClass1.L$4 = answerHighlightAnnotationFieldsH;
            anonymousClass1.L$5 = str2;
            anonymousClass1.I$0 = i2;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.label = 2;
            if (answerAttemptRepositoryF2.updateDisplayModulesForAnswerId(str2, strExtractDisplayModulesJson, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            i3 = i2;
            solvedProblem2 = solvedProblem4;
            z3 = zBooleanValue2;
            questionBeanV4 = questionBeanV6;
            z4 = z2;
            questionStatusRepository3 = questionStatusRepository;
            answerHighlightAnnotationFields2 = answerHighlightAnnotationFieldsH;
            str4 = strExtractDisplayModulesJson;
            answerHighlightAnnotationFields = answerHighlightAnnotationFields2;
            questionBeanV3 = questionBeanV4;
            questionStatusRepository2 = questionStatusRepository3;
        }
        if (answerHighlightAnnotationFields.hasData()) {
        }
        zBooleanValue = false;
        str5 = str3;
        questionBeanV5 = questionBeanV3;
        str6 = str4;
        boolean z8 = z4;
        int i9 = i3;
        questionStatusRepository4 = questionStatusRepository2;
        if (!Intrinsics.areEqual(solvedProblem2.isStream(), Boxing.boxBoolean(true))) {
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.L$5 = null;
        anonymousClass1.label = 5;
        objApplyQuestionStatusMedia = questionStatusRepository4.c(solvedProblem2, questionBeanV5, str5, z3, zBooleanValue, anonymousClass1);
        if (objApplyQuestionStatusMedia == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objApplyQuestionStatusMedia;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(SolvedProblem solvedProblem, QuestionBeanV2 questionBeanV2, String str, boolean z, boolean z2, Continuation<? super QuestionStatusApplyResult> continuation) {
        QuestionStatusRepository$applyLegacyAnswer$1 questionStatusRepository$applyLegacyAnswer$1;
        if (continuation instanceof QuestionStatusRepository$applyLegacyAnswer$1) {
            questionStatusRepository$applyLegacyAnswer$1 = (QuestionStatusRepository$applyLegacyAnswer$1) continuation;
            int i = questionStatusRepository$applyLegacyAnswer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                questionStatusRepository$applyLegacyAnswer$1.label = i - Integer.MIN_VALUE;
            } else {
                questionStatusRepository$applyLegacyAnswer$1 = new QuestionStatusRepository$applyLegacyAnswer$1(this, continuation);
            }
        } else {
            questionStatusRepository$applyLegacyAnswer$1 = new QuestionStatusRepository$applyLegacyAnswer$1(this, continuation);
        }
        Object obj = questionStatusRepository$applyLegacyAnswer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = questionStatusRepository$applyLegacyAnswer$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = z;
            Answer answer = questionBeanV2.getAnswer();
            if (answer != null) {
                solvedProblem.setAnswer(answer.getSteps());
                solvedProblem.setStatus(questionBeanV2.getAnswerStatus());
                booleanRef.element = true;
            }
            if (booleanRef.element) {
                SolveyRepository solveyRepositoryG = g();
                questionStatusRepository$applyLegacyAnswer$1.L$0 = solvedProblem;
                questionStatusRepository$applyLegacyAnswer$1.L$1 = str;
                questionStatusRepository$applyLegacyAnswer$1.Z$0 = z;
                questionStatusRepository$applyLegacyAnswer$1.Z$1 = z2;
                questionStatusRepository$applyLegacyAnswer$1.label = 1;
                if (solveyRepositoryG.update(solvedProblem, questionStatusRepository$applyLegacyAnswer$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = questionStatusRepository$applyLegacyAnswer$1.Z$1;
            z = questionStatusRepository$applyLegacyAnswer$1.Z$0;
            str = (String) questionStatusRepository$applyLegacyAnswer$1.L$1;
            solvedProblem = (SolvedProblem) questionStatusRepository$applyLegacyAnswer$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        String str2 = str;
        boolean z3 = z;
        boolean z4 = z2;
        Integer questionType = solvedProblem.getQuestionType();
        return new QuestionStatusApplyResult(questionType != null ? questionType.intValue() : SolveQuestionType.NORMAL.getValue(), str2, false, z4, z3);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x012e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0174  */
    /* JADX WARN: Code duplicated, block: B:48:0x0185  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0217  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(SolvedProblem solvedProblem, QuestionBeanV2 questionBeanV2, String str, String str2, boolean z, boolean z2, int i, boolean z3, Continuation<? super QuestionStatusApplyResult> continuation) {
        QuestionStatusRepository$applyStreamAnswer$1 questionStatusRepository$applyStreamAnswer$1;
        int iIntValue;
        int i2;
        String str3;
        int value;
        String json;
        boolean z4;
        SolvedProblem solvedProblem2;
        QuestionBeanV2 questionBeanV3;
        String str4;
        boolean z5;
        Map<String, Object> map;
        int i3;
        QuestionStatusRepository questionStatusRepository;
        AnswerAttemptRepository answerAttemptRepositoryF;
        String thinking;
        int i4;
        QuestionStatusRepository questionStatusRepository2;
        int i5;
        SolveyRepository solveyRepositoryG;
        String str5;
        boolean z6;
        Map<String, Object> map2;
        String str6;
        Integer status;
        Object obj;
        String string;
        if (continuation instanceof QuestionStatusRepository$applyStreamAnswer$1) {
            questionStatusRepository$applyStreamAnswer$1 = (QuestionStatusRepository$applyStreamAnswer$1) continuation;
            int i6 = questionStatusRepository$applyStreamAnswer$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                questionStatusRepository$applyStreamAnswer$1.label = i6 - Integer.MIN_VALUE;
            } else {
                questionStatusRepository$applyStreamAnswer$1 = new QuestionStatusRepository$applyStreamAnswer$1(this, continuation);
            }
        } else {
            questionStatusRepository$applyStreamAnswer$1 = new QuestionStatusRepository$applyStreamAnswer$1(this, continuation);
        }
        Object obj2 = questionStatusRepository$applyStreamAnswer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = questionStatusRepository$applyStreamAnswer$1.label;
        boolean z7 = true;
        if (i7 != 0) {
            if (i7 == 1) {
                i3 = questionStatusRepository$applyStreamAnswer$1.I$1;
                i5 = questionStatusRepository$applyStreamAnswer$1.I$0;
                boolean z8 = questionStatusRepository$applyStreamAnswer$1.Z$1;
                z5 = questionStatusRepository$applyStreamAnswer$1.Z$0;
                map = (Map) questionStatusRepository$applyStreamAnswer$1.L$4;
                str4 = (String) questionStatusRepository$applyStreamAnswer$1.L$3;
                questionBeanV3 = (QuestionBeanV2) questionStatusRepository$applyStreamAnswer$1.L$2;
                solvedProblem2 = (SolvedProblem) questionStatusRepository$applyStreamAnswer$1.L$1;
                questionStatusRepository2 = (QuestionStatusRepository) questionStatusRepository$applyStreamAnswer$1.L$0;
                ResultKt.throwOnFailure(obj2);
                z4 = z8;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = questionStatusRepository$applyStreamAnswer$1.I$0;
                boolean z9 = questionStatusRepository$applyStreamAnswer$1.Z$1;
                z6 = questionStatusRepository$applyStreamAnswer$1.Z$0;
                map2 = (Map) questionStatusRepository$applyStreamAnswer$1.L$1;
                str6 = (String) questionStatusRepository$applyStreamAnswer$1.L$0;
                ResultKt.throwOnFailure(obj2);
                z4 = z9;
                str5 = null;
                z7 = true;
            }
            str4 = str6;
            map = map2;
            z5 = z6;
            obj = map.get("finalAnswer");
            if (obj != null) {
                string = obj.toString();
            } else {
                string = str5;
            }
            if (string == null) {
                string = "";
            }
            return new QuestionStatusApplyResult(i3, str4, Regex.find$default(new Regex(App.INSTANCE.getAppResolveDetailViewModelV2().getGRAPH_REGEX()), string, 0, 2, str5) != null ? z7 : false, z5, z4);
        }
        ResultKt.throwOnFailure(obj2);
        if (z3) {
            Integer answerStatus = questionBeanV2.getAnswerStatus();
            int value2 = SolvedProblemStatus.SUCCESS.getValue();
            if (answerStatus == null || answerStatus.intValue() != value2) {
                return new QuestionStatusApplyResult(i, str, false, z, z2);
            }
        }
        Map<String, Object> answerJsonObject = questionBeanV2.getAnswerJsonObject();
        if (answerJsonObject == null) {
            return new QuestionStatusApplyResult(i, str, false, z, z2);
        }
        String json2 = GsonUtils.toJson(answerJsonObject);
        Integer answerStatus2 = questionBeanV2.getAnswerStatus();
        iIntValue = answerStatus2 != null ? answerStatus2.intValue() : SolvedProblemStatus.SUCCESS.getValue();
        JsonRenderCategory jsonRenderCategory = JsonRenderCategory.QUESTION_SINGLE;
        boolean zContainsKey = answerJsonObject.containsKey(jsonRenderCategory.getTypeName());
        JsonRenderCategory jsonRenderCategory2 = JsonRenderCategory.QUESTION_MULTIPLE;
        if (!answerJsonObject.containsKey(jsonRenderCategory2.getTypeName())) {
            if (zContainsKey) {
                value = SolveQuestionType.ART_SINGLE.getValue();
                json = GsonUtils.toJson(((ArtQuestionSingleInfo) GsonUtils.fromJson(GsonUtils.toJson(answerJsonObject.get(jsonRenderCategory.getTypeName())), ArtQuestionSingleInfo.class)).getData());
            } else {
                i2 = i;
                str3 = json2;
            }
            if (StringsKt.isBlank(str)) {
                z4 = z2;
                int i8 = i2;
                z7 = true;
                solvedProblem2 = solvedProblem;
                questionBeanV3 = questionBeanV2;
                str4 = str;
                z5 = z;
                map = answerJsonObject;
                i3 = i8;
                questionStatusRepository = this;
            } else {
                answerAttemptRepositoryF = f();
                thinking = questionBeanV2.getThinking();
                questionStatusRepository$applyStreamAnswer$1.L$0 = this;
                questionStatusRepository$applyStreamAnswer$1.L$1 = solvedProblem;
                questionStatusRepository$applyStreamAnswer$1.L$2 = questionBeanV2;
                questionStatusRepository$applyStreamAnswer$1.L$3 = str;
                questionStatusRepository$applyStreamAnswer$1.L$4 = answerJsonObject;
                questionStatusRepository$applyStreamAnswer$1.Z$0 = z;
                z4 = z2;
                questionStatusRepository$applyStreamAnswer$1.Z$1 = z4;
                questionStatusRepository$applyStreamAnswer$1.I$0 = iIntValue;
                questionStatusRepository$applyStreamAnswer$1.I$1 = i2;
                questionStatusRepository$applyStreamAnswer$1.label = 1;
                i4 = i2;
                if (answerAttemptRepositoryF.updateStreamingForAnswerId(str, str3, iIntValue, i2, (96 & 16) != 0 ? null : thinking, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : str2, questionStatusRepository$applyStreamAnswer$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem2 = solvedProblem;
                questionBeanV3 = questionBeanV2;
                str4 = str;
                z5 = z;
                questionStatusRepository2 = this;
                map = answerJsonObject;
                i3 = i4;
                i5 = iIntValue;
            }
            if (!Intrinsics.areEqual(questionBeanV3.getAnswerType(), AnswerType.GENERATION.getTypeName()) || (status = solvedProblem2.getStatus()) == null || status.intValue() != iIntValue || z4) {
                solvedProblem2.setQuestionType(Boxing.boxInt(i3));
                solvedProblem2.setStatus(Boxing.boxInt(iIntValue));
                solveyRepositoryG = questionStatusRepository.g();
                questionStatusRepository$applyStreamAnswer$1.L$0 = str4;
                questionStatusRepository$applyStreamAnswer$1.L$1 = map;
                str5 = null;
                questionStatusRepository$applyStreamAnswer$1.L$2 = null;
                questionStatusRepository$applyStreamAnswer$1.L$3 = null;
                questionStatusRepository$applyStreamAnswer$1.L$4 = null;
                questionStatusRepository$applyStreamAnswer$1.Z$0 = z5;
                questionStatusRepository$applyStreamAnswer$1.Z$1 = z4;
                questionStatusRepository$applyStreamAnswer$1.I$0 = i3;
                questionStatusRepository$applyStreamAnswer$1.label = 2;
                if (solveyRepositoryG.update(solvedProblem2, questionStatusRepository$applyStreamAnswer$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z6 = z5;
                map2 = map;
                str6 = str4;
                str4 = str6;
                map = map2;
                z5 = z6;
            } else {
                str5 = null;
            }
            obj = map.get("finalAnswer");
            if (obj != null) {
                string = obj.toString();
            } else {
                string = str5;
            }
            if (string == null) {
                string = "";
            }
            return new QuestionStatusApplyResult(i3, str4, Regex.find$default(new Regex(App.INSTANCE.getAppResolveDetailViewModelV2().getGRAPH_REGEX()), string, 0, 2, str5) != null ? z7 : false, z5, z4);
        }
        value = SolveQuestionType.ART_MORE.getValue();
        json = GsonUtils.toJson(((ArtQuestionMultipleInfo) GsonUtils.fromJson(GsonUtils.toJson(answerJsonObject.get(jsonRenderCategory2.getTypeName())), ArtQuestionMultipleInfo.class)).getData());
        i2 = value;
        str3 = json;
        if (StringsKt.isBlank(str)) {
            answerAttemptRepositoryF = f();
            thinking = questionBeanV2.getThinking();
            questionStatusRepository$applyStreamAnswer$1.L$0 = this;
            questionStatusRepository$applyStreamAnswer$1.L$1 = solvedProblem;
            questionStatusRepository$applyStreamAnswer$1.L$2 = questionBeanV2;
            questionStatusRepository$applyStreamAnswer$1.L$3 = str;
            questionStatusRepository$applyStreamAnswer$1.L$4 = answerJsonObject;
            questionStatusRepository$applyStreamAnswer$1.Z$0 = z;
            z4 = z2;
            questionStatusRepository$applyStreamAnswer$1.Z$1 = z4;
            questionStatusRepository$applyStreamAnswer$1.I$0 = iIntValue;
            questionStatusRepository$applyStreamAnswer$1.I$1 = i2;
            questionStatusRepository$applyStreamAnswer$1.label = 1;
            i4 = i2;
            if (answerAttemptRepositoryF.updateStreamingForAnswerId(str, str3, iIntValue, i2, (96 & 16) != 0 ? null : thinking, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : str2, questionStatusRepository$applyStreamAnswer$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem2 = solvedProblem;
            questionBeanV3 = questionBeanV2;
            str4 = str;
            z5 = z;
            questionStatusRepository2 = this;
            map = answerJsonObject;
            i3 = i4;
            i5 = iIntValue;
        } else {
            z4 = z2;
            int i9 = i2;
            z7 = true;
            solvedProblem2 = solvedProblem;
            questionBeanV3 = questionBeanV2;
            str4 = str;
            z5 = z;
            map = answerJsonObject;
            i3 = i9;
            questionStatusRepository = this;
        }
        if (Intrinsics.areEqual(questionBeanV3.getAnswerType(), AnswerType.GENERATION.getTypeName())) {
        }
        solvedProblem2.setQuestionType(Boxing.boxInt(i3));
        solvedProblem2.setStatus(Boxing.boxInt(iIntValue));
        solveyRepositoryG = questionStatusRepository.g();
        questionStatusRepository$applyStreamAnswer$1.L$0 = str4;
        questionStatusRepository$applyStreamAnswer$1.L$1 = map;
        str5 = null;
        questionStatusRepository$applyStreamAnswer$1.L$2 = null;
        questionStatusRepository$applyStreamAnswer$1.L$3 = null;
        questionStatusRepository$applyStreamAnswer$1.L$4 = null;
        questionStatusRepository$applyStreamAnswer$1.Z$0 = z5;
        questionStatusRepository$applyStreamAnswer$1.Z$1 = z4;
        questionStatusRepository$applyStreamAnswer$1.I$0 = i3;
        questionStatusRepository$applyStreamAnswer$1.label = 2;
        if (solveyRepositoryG.update(solvedProblem2, questionStatusRepository$applyStreamAnswer$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        z6 = z5;
        map2 = map;
        str6 = str4;
        str4 = str6;
        map = map2;
        z5 = z6;
        obj = map.get("finalAnswer");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = str5;
        }
        if (string == null) {
            string = "";
        }
        return new QuestionStatusApplyResult(i3, str4, Regex.find$default(new Regex(App.INSTANCE.getAppResolveDetailViewModelV2().getGRAPH_REGEX()), string, 0, 2, str5) != null ? z7 : false, z5, z4);
        questionStatusRepository = questionStatusRepository2;
        iIntValue = i5;
        if (Intrinsics.areEqual(questionBeanV3.getAnswerType(), AnswerType.GENERATION.getTypeName())) {
        }
        solvedProblem2.setQuestionType(Boxing.boxInt(i3));
        solvedProblem2.setStatus(Boxing.boxInt(iIntValue));
        solveyRepositoryG = questionStatusRepository.g();
        questionStatusRepository$applyStreamAnswer$1.L$0 = str4;
        questionStatusRepository$applyStreamAnswer$1.L$1 = map;
        str5 = null;
        questionStatusRepository$applyStreamAnswer$1.L$2 = null;
        questionStatusRepository$applyStreamAnswer$1.L$3 = null;
        questionStatusRepository$applyStreamAnswer$1.L$4 = null;
        questionStatusRepository$applyStreamAnswer$1.Z$0 = z5;
        questionStatusRepository$applyStreamAnswer$1.Z$1 = z4;
        questionStatusRepository$applyStreamAnswer$1.I$0 = i3;
        questionStatusRepository$applyStreamAnswer$1.label = 2;
        if (solveyRepositoryG.update(solvedProblem2, questionStatusRepository$applyStreamAnswer$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        z6 = z5;
        map2 = map;
        str6 = str4;
        str4 = str6;
        map = map2;
        z5 = z6;
        obj = map.get("finalAnswer");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = str5;
        }
        if (string == null) {
            string = "";
        }
        return new QuestionStatusApplyResult(i3, str4, Regex.find$default(new Regex(App.INSTANCE.getAppResolveDetailViewModelV2().getGRAPH_REGEX()), string, 0, 2, str5) != null ? z7 : false, z5, z4);
    }

    public final AnswerAttemptRepository f() {
        return (AnswerAttemptRepository) attemptRepository.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009b -> B:26:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x012b -> B:42:0x012e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object fetchQuestionStatus(@org.jetbrains.annotations.NotNull java.util.List<com.mathsolvenow.panda.data.model.entity.AttemptKey> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.mathsolvenow.libbaseimpl.network.response.ApiResponse<java.util.List<com.mathsolvenow.panda.data.model.bean.QuestionBeanV2>>> r12) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository.fetchQuestionStatus(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final SolveyRepository g() {
        return (SolveyRepository) problemRepository.getValue();
    }

    public final AnswerHighlightAnnotationFields h(AnswerHighlightAnnotationFields fields) {
        CommonGenerationState commonGenerationStateFromRaw = CommonGenerationState.INSTANCE.fromRaw(fields.getVisualAnnotationsStatus());
        String visualAnnotationsJson = fields.getVisualAnnotationsJson();
        boolean z = visualAnnotationsJson == null || StringsKt.isBlank(visualAnnotationsJson);
        CommonGenerationState commonGenerationState = CommonGenerationState.NOT_SUPPORTED;
        return (commonGenerationStateFromRaw == commonGenerationState || (commonGenerationStateFromRaw == CommonGenerationState.SUCCESS && z)) ? AnswerHighlightAnnotationFields.copy$default(fields, null, commonGenerationState.getRawValue(), null, null, 13, null) : fields;
    }
}
