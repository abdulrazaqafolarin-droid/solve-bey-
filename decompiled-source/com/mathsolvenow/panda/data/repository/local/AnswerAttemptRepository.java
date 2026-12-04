package com.mathsolvenow.panda.data.repository.local;

import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.AnswerHighlightAnnotationFields;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.AttemptKey;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnswerAttemptRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u000bJ \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J2\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJV\u0010\"\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b$\u0010%J \u0010)\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\fH\u0086@¢\u0006\u0004\b+\u0010\u0013J*\u0010-\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\fH\u0086@¢\u0006\u0004\b-\u0010.J>\u00102\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b2\u00103J\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002040\b2\u0006\u0010\u001d\u001a\u00020\fH\u0086@¢\u0006\u0004\b5\u00106J\u001e\u00107\u001a\b\u0012\u0004\u0012\u0002040\b2\u0006\u0010\u001d\u001a\u00020\fH\u0086@¢\u0006\u0004\b7\u00106J\u0016\u00108\u001a\b\u0012\u0004\u0012\u0002040\bH\u0086@¢\u0006\u0004\b8\u00109J&\u0010;\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b;\u0010%J\"\u0010<\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b<\u0010%J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b=\u0010\u000bJ \u0010>\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b>\u0010%J\u0018\u0010?\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b?\u0010\u000bJ\u0018\u0010@\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b@\u0010\u000bJ/\u0010C\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010E¨\u0006F"}, d2 = {"Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "dao", "<init>", "(Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;)V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "loadAttempts", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "count", "answerId", "getByAnswerId", V9EventType.ContentSection.QUESTION_TYPE, "", "updateQuestionTypeForAnswerId", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptNo", "fromAnswerId", "answerDisplayModel", "solveLanguage", "createAttempt", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "content", "status", "updateStreaming", "(JLjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", V9EventType.ContentSection.THINKING, "displayModules", "updateStreamingForAnswerId", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDisplayModulesForAnswerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "fields", "", "updateHighlightAnnotationForAnswerId", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAnswerStatus", "feedback", "setFeedback", "(Ljava/lang/String;Ljava/lang/Integer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectedTags", "userInput", "imageUrls", "updateUserInputs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/model/entity/AttemptKey;", "getAttemptKeysByStatus", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttemptKeysByStatusNotEqual", "getAttemptKeysNeedingUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "modelType", "getAttemptsByModel", "getLatestAttemptByModel", "getAllModelAttempts", "countByModel", "deleteByQuestionId", "deleteByAnswerId", "previousStatus", "newStatus", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnswerAttemptRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptRepository.kt\ncom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n1617#2,9:256\n1869#2:265\n1870#2:267\n1626#2:268\n1669#2,8:269\n1#3:266\n*S KotlinDebug\n*F\n+ 1 AnswerAttemptRepository.kt\ncom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository\n*L\n198#1:256,9\n198#1:265\n198#1:267\n198#1:268\n212#1:269,8\n198#1:266\n*E\n"})
public final class AnswerAttemptRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AnswerAttemptDao dao;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository$createAttempt$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository", f = "AnswerAttemptRepository.kt", i = {0}, l = {43}, m = "createAttempt", n = {"e"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerAttemptRepository.this.createAttempt(null, 0, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository$getAttemptKeysNeedingUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository", f = "AnswerAttemptRepository.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {194, 195, 196, 197}, m = "getAttemptKeysNeedingUpdate", n = {"this", "this", "notSuccessKeys", "this", "notSuccessKeys", "questionMediaGeneratingKeys", "notSuccessKeys", "questionMediaGeneratingKeys", "highlightAnnotationGeneratingKeys"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerAttemptRepository.this.getAttemptKeysNeedingUpdate(this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository$updateHighlightAnnotationForAnswerId$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository", f = "AnswerAttemptRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {92, 104}, m = "updateHighlightAnnotationForAnswerId", n = {"this", "answerId", "fields", "this", "answerId", "curAnswer", "previousStatus", "finalVisualAnnotationsStatus"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerAttemptRepository.this.updateHighlightAnnotationForAnswerId(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository$updateStreamingForAnswerId$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository", f = "AnswerAttemptRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {68, 73}, m = "updateStreamingForAnswerId", n = {"this", "answerId", "content", V9EventType.ContentSection.THINKING, "solveLanguage", "displayModules", "status", V9EventType.ContentSection.QUESTION_TYPE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerAttemptRepository.this.updateStreamingForAnswerId(null, null, 0, 0, null, null, null, this);
        }
    }

    public AnswerAttemptRepository(@NotNull AnswerAttemptDao answerAttemptDao) {
        Intrinsics.checkNotNullParameter(answerAttemptDao, "dao");
        this.dao = answerAttemptDao;
    }

    public final void a(String questionId, String answerId, String previousStatus, String newStatus) {
        VisualAnnotationAnalytics visualAnnotationAnalytics;
        String strNormalizeResult;
        if (Intrinsics.areEqual(previousStatus, newStatus) || (strNormalizeResult = (visualAnnotationAnalytics = VisualAnnotationAnalytics.INSTANCE).normalizeResult(newStatus)) == null) {
            return;
        }
        visualAnnotationAnalytics.logGenerateResult(questionId, answerId, strNormalizeResult, visualAnnotationAnalytics.resolveSource(answerId, previousStatus));
    }

    @Nullable
    public final Object count(@NotNull String str, @NotNull Continuation<? super Integer> continuation) {
        return this.dao.countByQid(str, continuation);
    }

    @Nullable
    public final Object countByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Integer> continuation) {
        return this.dao.countByModel(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object createAttempt(@NotNull String str, int i, int i2, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super AnswerAttemptEntity> continuation) {
        AnonymousClass1 anonymousClass1;
        AnswerAttemptEntity answerAttemptEntity;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            AnswerAttemptEntity answerAttemptEntity2 = new AnswerAttemptEntity(0L, str, str + "#" + jCurrentTimeMillis, str2, i2, 1, i, null, null, null, null, null, null, null, str3, jCurrentTimeMillis, 0L, null, 0, 0, str4, null, false, null, null, null, 66011009, null);
            AnswerAttemptDao answerAttemptDao = this.dao;
            anonymousClass1.L$0 = answerAttemptEntity2;
            anonymousClass1.label = 1;
            Object objInsertAttempt = answerAttemptDao.insertAttempt(answerAttemptEntity2, anonymousClass1);
            if (objInsertAttempt == coroutine_suspended) {
                return coroutine_suspended;
            }
            answerAttemptEntity = answerAttemptEntity2;
            obj = objInsertAttempt;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            answerAttemptEntity = (AnswerAttemptEntity) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return answerAttemptEntity.copy((67108862 & 1) != 0 ? answerAttemptEntity.id : ((Number) obj).longValue(), (67108862 & 2) != 0 ? answerAttemptEntity.questionId : null, (67108862 & 4) != 0 ? answerAttemptEntity.answerId : null, (67108862 & 8) != 0 ? answerAttemptEntity.fromAnswerId : null, (67108862 & 16) != 0 ? answerAttemptEntity.attemptNo : 0, (67108862 & 32) != 0 ? answerAttemptEntity.status : 0, (67108862 & 64) != 0 ? answerAttemptEntity.questionType : 0, (67108862 & 128) != 0 ? answerAttemptEntity.renderType : null, (67108862 & 256) != 0 ? answerAttemptEntity.streamContent : null, (67108862 & 512) != 0 ? answerAttemptEntity.thinking : null, (67108862 & 1024) != 0 ? answerAttemptEntity.selectedTags : null, (67108862 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? answerAttemptEntity.userInput : null, (67108862 & 4096) != 0 ? answerAttemptEntity.imageUrls : null, (67108862 & 8192) != 0 ? answerAttemptEntity.feedback : null, (67108862 & 16384) != 0 ? answerAttemptEntity.answerDisplayModel : null, (67108862 & 32768) != 0 ? answerAttemptEntity.createdAt : 0L, (67108862 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? answerAttemptEntity.updatedAt : 0L, (67108862 & 131072) != 0 ? answerAttemptEntity.extra : null, (262144 & 67108862) != 0 ? answerAttemptEntity.schemaVersion : 0, (67108862 & 524288) != 0 ? answerAttemptEntity.isLegacyData : 0, (67108862 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? answerAttemptEntity.solveLanguage : null, (67108862 & 2097152) != 0 ? answerAttemptEntity.displayModules : null, (67108862 & 4194304) != 0 ? answerAttemptEntity.hasHighlightAnnotation : false, (67108862 & 8388608) != 0 ? answerAttemptEntity.visualAnnotationsStatus : null, (67108862 & C.DEFAULT_MUXED_BUFFER_SIZE) != 0 ? answerAttemptEntity.visualAnnotations : null, (67108862 & 33554432) != 0 ? answerAttemptEntity.answerJsonWithReferences : null);
    }

    @Nullable
    public final Object deleteByAnswerId(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objDeleteByAnswerId = this.dao.deleteByAnswerId(str, continuation);
        return objDeleteByAnswerId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteByAnswerId : Unit.INSTANCE;
    }

    @Nullable
    public final Object deleteByQuestionId(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objDeleteByQuestionId = this.dao.deleteByQuestionId(str, continuation);
        return objDeleteByQuestionId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteByQuestionId : Unit.INSTANCE;
    }

    @Nullable
    public final Object getAllModelAttempts(@NotNull String str, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation) {
        return this.dao.getAllModelAttempts(str, continuation);
    }

    @Nullable
    public final Object getAttemptKeysByStatus(int i, @NotNull Continuation<? super List<AttemptKey>> continuation) {
        return this.dao.getAttemptKeysByStatus(i, continuation);
    }

    @Nullable
    public final Object getAttemptKeysByStatusNotEqual(int i, @NotNull Continuation<? super List<AttemptKey>> continuation) {
        return this.dao.getAttemptKeysByStatusNotEqual(i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1 A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:40:0x00da, B:43:0x00e1, B:45:0x00ee, B:47:0x00f6, B:50:0x0100, B:52:0x0106), top: B:64:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 A[Catch: Exception -> 0x0114, TRY_LEAVE, TryCatch #0 {Exception -> 0x0114, blocks: (B:40:0x00da, B:43:0x00e1, B:45:0x00ee, B:47:0x00f6, B:50:0x0100, B:52:0x0106), top: B:64:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAttemptKeysNeedingUpdate(@NotNull Continuation<? super List<AttemptKey>> continuation) {
        AnonymousClass1 anonymousClass1;
        AnswerAttemptRepository answerAttemptRepository;
        List list;
        AnswerAttemptRepository answerAttemptRepository2;
        List list2;
        Object highlightAnnotationGeneratingAttemptKeys;
        List list3;
        List list4;
        Object successAttemptsWithChemistryPic;
        List list5;
        List list6;
        List list7;
        ArrayList arrayList;
        HashSet hashSet;
        ArrayList arrayList2;
        AttemptKey attemptKey;
        String streamContent;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object attemptKeysByStatusNotEqual = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                answerAttemptRepository = (AnswerAttemptRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(attemptKeysByStatusNotEqual);
            } else if (i2 == 2) {
                list = (List) anonymousClass1.L$1;
                answerAttemptRepository2 = (AnswerAttemptRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(attemptKeysByStatusNotEqual);
                list2 = (List) attemptKeysByStatusNotEqual;
                AnswerAttemptDao answerAttemptDao = answerAttemptRepository2.dao;
                anonymousClass1.L$0 = answerAttemptRepository2;
                anonymousClass1.L$1 = list;
                anonymousClass1.L$2 = list2;
                anonymousClass1.label = 3;
                highlightAnnotationGeneratingAttemptKeys = answerAttemptDao.getHighlightAnnotationGeneratingAttemptKeys(anonymousClass1);
                if (highlightAnnotationGeneratingAttemptKeys == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list2;
                attemptKeysByStatusNotEqual = highlightAnnotationGeneratingAttemptKeys;
                list4 = (List) attemptKeysByStatusNotEqual;
                AnswerAttemptDao answerAttemptDao2 = answerAttemptRepository2.dao;
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = list3;
                anonymousClass1.L$2 = list4;
                anonymousClass1.label = 4;
                successAttemptsWithChemistryPic = answerAttemptDao2.getSuccessAttemptsWithChemistryPic(anonymousClass1);
                if (successAttemptsWithChemistryPic == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list4;
                attemptKeysByStatusNotEqual = successAttemptsWithChemistryPic;
                list6 = list;
                list7 = list3;
            } else if (i2 == 3) {
                List list8 = (List) anonymousClass1.L$2;
                List list9 = (List) anonymousClass1.L$1;
                answerAttemptRepository2 = (AnswerAttemptRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(attemptKeysByStatusNotEqual);
                list3 = list8;
                list = list9;
                list4 = (List) attemptKeysByStatusNotEqual;
                AnswerAttemptDao answerAttemptDao3 = answerAttemptRepository2.dao;
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = list3;
                anonymousClass1.L$2 = list4;
                anonymousClass1.label = 4;
                successAttemptsWithChemistryPic = answerAttemptDao3.getSuccessAttemptsWithChemistryPic(anonymousClass1);
                if (successAttemptsWithChemistryPic == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list4;
                attemptKeysByStatusNotEqual = successAttemptsWithChemistryPic;
                list6 = list;
                list7 = list3;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list5 = (List) anonymousClass1.L$2;
                list7 = (List) anonymousClass1.L$1;
                list6 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(attemptKeysByStatusNotEqual);
            }
            arrayList = new ArrayList();
            for (AnswerAttemptEntity answerAttemptEntity : (Iterable) attemptKeysByStatusNotEqual) {
                attemptKey = null;
                try {
                    streamContent = answerAttemptEntity.getStreamContent();
                    if (streamContent != null) {
                        jSONObjectOptJSONObject = new JSONObject(streamContent).optJSONObject("answer_chemistry_pic");
                        if (jSONObjectOptJSONObject != null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(DataSchemeDataSource.SCHEME_DATA)) == null) {
                            jSONArrayOptJSONArray = null;
                        } else {
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("contentImages");
                        }
                        if (jSONArrayOptJSONArray != null || jSONArrayOptJSONArray.length() == 0) {
                        }
                    }
                } catch (Exception unused) {
                }
                if (attemptKey != null) {
                    arrayList.add(attemptKey);
                }
            }
            List listPlus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(list6, list7), list5), arrayList);
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            for (Object obj : listPlus) {
                if (hashSet.add(((AttemptKey) obj).getAnswerId())) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
        ResultKt.throwOnFailure(attemptKeysByStatusNotEqual);
        AnswerAttemptDao answerAttemptDao4 = this.dao;
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        attemptKeysByStatusNotEqual = answerAttemptDao4.getAttemptKeysByStatusNotEqual(0, anonymousClass1);
        if (attemptKeysByStatusNotEqual == coroutine_suspended) {
            return coroutine_suspended;
        }
        answerAttemptRepository = this;
        List list10 = (List) attemptKeysByStatusNotEqual;
        AnswerAttemptDao answerAttemptDao5 = answerAttemptRepository.dao;
        anonymousClass1.L$0 = answerAttemptRepository;
        anonymousClass1.L$1 = list10;
        anonymousClass1.label = 2;
        Object questionMediaGeneratingAttemptKeys = answerAttemptDao5.getQuestionMediaGeneratingAttemptKeys(anonymousClass1);
        if (questionMediaGeneratingAttemptKeys == coroutine_suspended) {
            return coroutine_suspended;
        }
        AnswerAttemptRepository answerAttemptRepository3 = answerAttemptRepository;
        list = list10;
        attemptKeysByStatusNotEqual = questionMediaGeneratingAttemptKeys;
        answerAttemptRepository2 = answerAttemptRepository3;
        list2 = (List) attemptKeysByStatusNotEqual;
        AnswerAttemptDao answerAttemptDao6 = answerAttemptRepository2.dao;
        anonymousClass1.L$0 = answerAttemptRepository2;
        anonymousClass1.L$1 = list;
        anonymousClass1.L$2 = list2;
        anonymousClass1.label = 3;
        highlightAnnotationGeneratingAttemptKeys = answerAttemptDao6.getHighlightAnnotationGeneratingAttemptKeys(anonymousClass1);
        if (highlightAnnotationGeneratingAttemptKeys == coroutine_suspended) {
            return coroutine_suspended;
        }
        list3 = list2;
        attemptKeysByStatusNotEqual = highlightAnnotationGeneratingAttemptKeys;
        list4 = (List) attemptKeysByStatusNotEqual;
        AnswerAttemptDao answerAttemptDao7 = answerAttemptRepository2.dao;
        anonymousClass1.L$0 = list;
        anonymousClass1.L$1 = list3;
        anonymousClass1.L$2 = list4;
        anonymousClass1.label = 4;
        successAttemptsWithChemistryPic = answerAttemptDao7.getSuccessAttemptsWithChemistryPic(anonymousClass1);
        if (successAttemptsWithChemistryPic == coroutine_suspended) {
            return coroutine_suspended;
        }
        list5 = list4;
        attemptKeysByStatusNotEqual = successAttemptsWithChemistryPic;
        list6 = list;
        list7 = list3;
        arrayList = new ArrayList();
        while (r10.hasNext()) {
            attemptKey = null;
            streamContent = answerAttemptEntity.getStreamContent();
            if (streamContent != null) {
                jSONObjectOptJSONObject = new JSONObject(streamContent).optJSONObject("answer_chemistry_pic");
                if (jSONObjectOptJSONObject != null) {
                    jSONArrayOptJSONArray = null;
                } else {
                    jSONArrayOptJSONArray = null;
                }
                attemptKey = jSONArrayOptJSONArray != null ? new AttemptKey(answerAttemptEntity.getQuestionId(), answerAttemptEntity.getAnswerId()) : new AttemptKey(answerAttemptEntity.getQuestionId(), answerAttemptEntity.getAnswerId());
            }
            if (attemptKey != null) {
                arrayList.add(attemptKey);
            }
        }
        List listPlus2 = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(list6, list7), list5), arrayList);
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        while (r10.hasNext()) {
            if (hashSet.add(((AttemptKey) obj).getAnswerId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Nullable
    public final Object getAttemptsByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation) {
        return this.dao.getAttemptsByModel(str, str2, continuation);
    }

    @Nullable
    public final Object getByAnswerId(@NotNull String str, @NotNull Continuation<? super AnswerAttemptEntity> continuation) {
        return this.dao.getByAnswerId(str, continuation);
    }

    @Nullable
    public final Object getLatestAttemptByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super AnswerAttemptEntity> continuation) {
        return this.dao.getLatestAttemptByModel(str, str2, continuation);
    }

    @Nullable
    public final Object loadAttempts(@NotNull String str, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation) {
        return this.dao.getAttempts(str, continuation);
    }

    @Nullable
    public final Object setFeedback(@NotNull String str, @Nullable Integer num, int i, @NotNull Continuation<? super Unit> continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (num != null) {
            Object attemptFeedback = this.dao.setAttemptFeedback(str, num.intValue(), i, jCurrentTimeMillis, continuation);
            return attemptFeedback == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? attemptFeedback : Unit.INSTANCE;
        }
        Object latestAttemptFeedback = this.dao.setLatestAttemptFeedback(str, i, jCurrentTimeMillis, continuation);
        return latestAttemptFeedback == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? latestAttemptFeedback : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateAnswerStatus(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateStatusForAnswerId = this.dao.updateStatusForAnswerId(str, i, System.currentTimeMillis(), continuation);
        return objUpdateStatusForAnswerId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateStatusForAnswerId : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateDisplayModulesForAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateDisplayModulesForAnswerId = this.dao.updateDisplayModulesForAnswerId(str, str2, System.currentTimeMillis(), continuation);
        return objUpdateDisplayModulesForAnswerId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateDisplayModulesForAnswerId : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Nullable
    public final Object updateHighlightAnnotationForAnswerId(@NotNull String str, @NotNull AnswerHighlightAnnotationFields answerHighlightAnnotationFields, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        AnswerHighlightAnnotationFields answerHighlightAnnotationFields2;
        AnswerAttemptRepository answerAttemptRepository;
        String str2;
        AnswerAttemptEntity answerAttemptEntity;
        AnswerAttemptRepository answerAttemptRepository2;
        String str3;
        String str4;
        String str5 = str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object byAnswerId = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                AnswerHighlightAnnotationFields answerHighlightAnnotationFields3 = (AnswerHighlightAnnotationFields) anonymousClass2.L$2;
                String str6 = (String) anonymousClass2.L$1;
                AnswerAttemptRepository answerAttemptRepository3 = (AnswerAttemptRepository) anonymousClass2.L$0;
                ResultKt.throwOnFailure(byAnswerId);
                answerAttemptRepository = answerAttemptRepository3;
                answerHighlightAnnotationFields2 = answerHighlightAnnotationFields3;
                str5 = str6;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) anonymousClass2.L$4;
                str3 = (String) anonymousClass2.L$3;
                answerAttemptEntity = (AnswerAttemptEntity) anonymousClass2.L$2;
                str2 = (String) anonymousClass2.L$1;
                answerAttemptRepository2 = (AnswerAttemptRepository) anonymousClass2.L$0;
                ResultKt.throwOnFailure(byAnswerId);
            }
            answerAttemptRepository2.a(answerAttemptEntity.getQuestionId(), str2, str3, str4);
            return Boxing.boxBoolean(true);
        }
        ResultKt.throwOnFailure(byAnswerId);
        if (!answerHighlightAnnotationFields.hasData()) {
            return Boxing.boxBoolean(false);
        }
        AnswerAttemptDao answerAttemptDao = this.dao;
        anonymousClass2.L$0 = this;
        anonymousClass2.L$1 = str5;
        answerHighlightAnnotationFields2 = answerHighlightAnnotationFields;
        anonymousClass2.L$2 = answerHighlightAnnotationFields2;
        anonymousClass2.label = 1;
        byAnswerId = answerAttemptDao.getByAnswerId(str5, anonymousClass2);
        if (byAnswerId == coroutine_suspended) {
            return coroutine_suspended;
        }
        answerAttemptRepository = this;
        AnswerAttemptEntity answerAttemptEntity2 = (AnswerAttemptEntity) byAnswerId;
        if (answerAttemptEntity2 == null) {
            return Boxing.boxBoolean(false);
        }
        String visualAnnotationsStatus = answerAttemptEntity2.getVisualAnnotationsStatus();
        Boolean hasHighlightAnnotation = answerHighlightAnnotationFields2.getHasHighlightAnnotation();
        boolean zBooleanValue = hasHighlightAnnotation != null ? hasHighlightAnnotation.booleanValue() : answerAttemptEntity2.getHasHighlightAnnotation();
        String visualAnnotationsStatus2 = answerHighlightAnnotationFields2.getVisualAnnotationsStatus();
        String str7 = visualAnnotationsStatus2 == null ? visualAnnotationsStatus : visualAnnotationsStatus2;
        String visualAnnotationsJson = answerHighlightAnnotationFields2.getVisualAnnotationsJson();
        if (visualAnnotationsJson == null) {
            visualAnnotationsJson = answerAttemptEntity2.getVisualAnnotations();
        }
        String answerJsonWithReferences = answerHighlightAnnotationFields2.getAnswerJsonWithReferences();
        if (answerJsonWithReferences == null) {
            answerJsonWithReferences = answerAttemptEntity2.getAnswerJsonWithReferences();
        }
        String str8 = answerJsonWithReferences;
        if (zBooleanValue == answerAttemptEntity2.getHasHighlightAnnotation() && Intrinsics.areEqual(str7, visualAnnotationsStatus) && Intrinsics.areEqual(visualAnnotationsJson, answerAttemptEntity2.getVisualAnnotations()) && Intrinsics.areEqual(str8, answerAttemptEntity2.getAnswerJsonWithReferences())) {
            return Boxing.boxBoolean(false);
        }
        AnswerAttemptDao answerAttemptDao2 = answerAttemptRepository.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        anonymousClass2.L$0 = answerAttemptRepository;
        anonymousClass2.L$1 = str5;
        anonymousClass2.L$2 = answerAttemptEntity2;
        anonymousClass2.L$3 = visualAnnotationsStatus;
        anonymousClass2.L$4 = str7;
        anonymousClass2.label = 2;
        String str9 = str7;
        if (answerAttemptDao2.updateHighlightAnnotationForAnswerId(str5, zBooleanValue, str7, visualAnnotationsJson, str8, jCurrentTimeMillis, anonymousClass2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str5;
        answerAttemptEntity = answerAttemptEntity2;
        answerAttemptRepository2 = answerAttemptRepository;
        str3 = visualAnnotationsStatus;
        str4 = str9;
        answerAttemptRepository2.a(answerAttemptEntity.getQuestionId(), str2, str3, str4);
        return Boxing.boxBoolean(true);
    }

    @Nullable
    public final Object updateQuestionTypeForAnswerId(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateQuestionTypeForAnswerId = this.dao.updateQuestionTypeForAnswerId(str, i, continuation);
        return objUpdateQuestionTypeForAnswerId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateQuestionTypeForAnswerId : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateStreaming(long j, @Nullable String str, int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateStream = this.dao.updateStream(j, i, str, System.currentTimeMillis(), i2, continuation);
        return objUpdateStream == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateStream : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Nullable
    public final Object updateStreamingForAnswerId(@NotNull String str, @Nullable String str2, int i, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String thinking;
        String str6;
        String str7;
        int i3;
        int i4;
        String str8;
        String str9;
        AnswerAttemptRepository answerAttemptRepository;
        String str10;
        String solveLanguage;
        String displayModules;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object byAnswerId = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = anonymousClass2.label;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = anonymousClass2.I$1;
                int i8 = anonymousClass2.I$0;
                String str11 = (String) anonymousClass2.L$5;
                String str12 = (String) anonymousClass2.L$4;
                String str13 = (String) anonymousClass2.L$3;
                String str14 = (String) anonymousClass2.L$2;
                str8 = (String) anonymousClass2.L$1;
                AnswerAttemptRepository answerAttemptRepository2 = (AnswerAttemptRepository) anonymousClass2.L$0;
                ResultKt.throwOnFailure(byAnswerId);
                i3 = i7;
                str9 = str14;
                str7 = str11;
                i4 = i8;
                answerAttemptRepository = answerAttemptRepository2;
                str6 = str12;
                thinking = str13;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(byAnswerId);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(byAnswerId);
        AnswerAttemptDao answerAttemptDao = this.dao;
        anonymousClass2.L$0 = this;
        anonymousClass2.L$1 = str;
        anonymousClass2.L$2 = str2;
        thinking = str3;
        anonymousClass2.L$3 = thinking;
        str6 = str4;
        anonymousClass2.L$4 = str6;
        str7 = str5;
        anonymousClass2.L$5 = str7;
        anonymousClass2.I$0 = i;
        i3 = i2;
        anonymousClass2.I$1 = i3;
        anonymousClass2.label = 1;
        byAnswerId = answerAttemptDao.getByAnswerId(str, anonymousClass2);
        if (byAnswerId == coroutine_suspended) {
            return coroutine_suspended;
        }
        i4 = i;
        str8 = str;
        str9 = str2;
        answerAttemptRepository = this;
        AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) byAnswerId;
        if (thinking != null) {
            str10 = thinking;
        } else if (answerAttemptEntity != null) {
            thinking = answerAttemptEntity.getThinking();
            str10 = thinking;
        } else {
            str10 = null;
        }
        if (str6 == null) {
            solveLanguage = answerAttemptEntity != null ? answerAttemptEntity.getSolveLanguage() : null;
        } else {
            solveLanguage = str6;
        }
        if (str7 == null) {
            displayModules = answerAttemptEntity != null ? answerAttemptEntity.getDisplayModules() : null;
            if (displayModules == null) {
                displayModules = "[]";
            }
        } else {
            displayModules = str7;
        }
        AnswerAttemptDao answerAttemptDao2 = answerAttemptRepository.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.L$3 = null;
        anonymousClass2.L$4 = null;
        anonymousClass2.L$5 = null;
        anonymousClass2.label = 2;
        if (answerAttemptDao2.updateStreamForAnswerId(str8, i4, str9, jCurrentTimeMillis, i3, str10, solveLanguage, displayModules, anonymousClass2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object updateUserInputs(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateUserInputs = this.dao.updateUserInputs(str, str2, str3, str4, str5, System.currentTimeMillis(), continuation);
        return objUpdateUserInputs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateUserInputs : Unit.INSTANCE;
    }
}
