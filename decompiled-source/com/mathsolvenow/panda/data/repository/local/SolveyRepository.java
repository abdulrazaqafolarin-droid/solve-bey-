package com.mathsolvenow.panda.data.repository.local;

import androidx.lifecycle.LiveData;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.model.bean.QuestionBeanV2;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveyRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001f\u0010\nJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 H\u0086@¢\u0006\u0004\b!\u0010\u001bJ\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060 2\u0006\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0\u001c¢\u0006\u0004\b&\u0010\u001eJ\u0019\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0\u001c¢\u0006\u0004\b(\u0010\u001eJ\u0019\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0)¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b-\u0010\u0015J\u001a\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b/\u0010\u0015J \u00101\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "", "Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "dao", "<init>", "(Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;)V", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "solvedProblem", "", "save", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "problem", "Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "bean", "", "applyQuestionStatusMedia", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "readProblem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feedback", "setFeedback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getUnreadCount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LiveData;", "observeUnreadCount", "()Landroidx/lifecycle/LiveData;", "delete", "", "getAll", "Lcom/mathsolvenow/panda/app/service/SolvedProblemStatus;", "status", "getSolvedProblemByState", "(Lcom/mathsolvenow/panda/app/service/SolvedProblemStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeData", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "observeSolvedMsgData", "Lkotlinx/coroutines/flow/Flow;", "observeSelectionHistory", "()Lkotlinx/coroutines/flow/Flow;", "id", "getByQuestionId", "solvelyTime", "getBySolvelyTime", "unread", "updateUnread", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolveyRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SolvedProblemDao dao;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveyRepository$applyQuestionStatusMedia$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveyRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveyRepository", f = "SolveyRepository.kt", i = {0}, l = {35}, m = "applyQuestionStatusMedia", n = {"changed"}, s = {"Z$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveyRepository.this.applyQuestionStatusMedia(null, null, this);
        }
    }

    public SolveyRepository(@NotNull SolvedProblemDao solvedProblemDao) {
        Intrinsics.checkNotNullParameter(solvedProblemDao, "dao");
        this.dao = solvedProblemDao;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object applyQuestionStatusMedia(@NotNull SolvedProblem solvedProblem, @NotNull QuestionBeanV2 questionBeanV2, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean zApplyQuestionMedia;
        boolean z;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zApplyQuestionMedia = QuestionStatusFieldMapper.INSTANCE.applyQuestionMedia(solvedProblem, questionBeanV2);
            if (zApplyQuestionMedia) {
                SolvedProblemDao solvedProblemDao = this.dao;
                String questionId = solvedProblem.getQuestionId();
                String htmlVideoStatus = solvedProblem.getHtmlVideoStatus();
                String htmlVideoUrl = solvedProblem.getHtmlVideoUrl();
                String htmlVideoCoverUrl = solvedProblem.getHtmlVideoCoverUrl();
                String htmlImageStatus = solvedProblem.getHtmlImageStatus();
                String htmlImages = solvedProblem.getHtmlImages();
                anonymousClass2.Z$0 = zApplyQuestionMedia;
                anonymousClass2.label = 1;
                if (solvedProblemDao.updateQuestionMedia(questionId, htmlVideoStatus, htmlVideoUrl, htmlVideoCoverUrl, htmlImageStatus, htmlImages, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zApplyQuestionMedia;
            }
            return Boxing.boxBoolean(zApplyQuestionMedia);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = anonymousClass2.Z$0;
        ResultKt.throwOnFailure(obj);
        zApplyQuestionMedia = z;
        return Boxing.boxBoolean(zApplyQuestionMedia);
    }

    @Nullable
    public final Object delete(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation) {
        Object objDelete = this.dao.delete(solvedProblem, continuation);
        return objDelete == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelete : Unit.INSTANCE;
    }

    @Nullable
    public final Object getAll(@NotNull Continuation<? super List<SolvedProblem>> continuation) {
        return this.dao.getAll(continuation);
    }

    @Nullable
    public final Object getByQuestionId(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation) {
        return this.dao.getByQuestionId(str, continuation);
    }

    @Nullable
    public final Object getBySolvelyTime(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation) {
        return this.dao.getBySolvelyTime(str, continuation);
    }

    @Nullable
    public final Object getSolvedProblemByState(@NotNull SolvedProblemStatus solvedProblemStatus, @NotNull Continuation<? super List<SolvedProblem>> continuation) {
        return this.dao.getSolvedProblemByState(solvedProblemStatus.getValue(), continuation);
    }

    @Nullable
    public final Object getUnreadCount(@NotNull Continuation<? super Integer> continuation) {
        return this.dao.getUnreadCount(continuation);
    }

    @NotNull
    public final LiveData<List<SolvedProblem>> observeData() {
        return this.dao.observeData();
    }

    @NotNull
    public final Flow<List<SolvedProblemWithMessageSummary>> observeSelectionHistory() {
        return this.dao.observeSelectionHistory();
    }

    @NotNull
    public final LiveData<List<SolvedProblemWithMessageSummary>> observeSolvedMsgData() {
        return this.dao.observeSolvedMsgData();
    }

    @NotNull
    public final LiveData<Integer> observeUnreadCount() {
        return this.dao.observeUnreadCount();
    }

    @Nullable
    public final Object readProblem(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object problem = this.dao.readProblem(str, continuation);
        return problem == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? problem : Unit.INSTANCE;
    }

    @Nullable
    public final Object save(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation) {
        Object objSave = this.dao.save(solvedProblem, continuation);
        return objSave == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSave : Unit.INSTANCE;
    }

    @Nullable
    public final Object setFeedback(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object feedback = this.dao.setFeedback(str, str2, continuation);
        return feedback == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? feedback : Unit.INSTANCE;
    }

    @Nullable
    public final Object update(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdate = this.dao.update(solvedProblem, continuation);
        return objUpdate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdate : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateUnread(@NotNull String str, boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateUnread = this.dao.updateUnread(str, z, continuation);
        return objUpdateUnread == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateUnread : Unit.INSTANCE;
    }
}
