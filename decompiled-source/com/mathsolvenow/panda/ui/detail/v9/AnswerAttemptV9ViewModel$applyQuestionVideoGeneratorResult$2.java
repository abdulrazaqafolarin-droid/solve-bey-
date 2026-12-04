package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.data.model.bean.QuestionVideoGeneratorResultBean;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2", f = "AnswerAttemptV9ViewModel.kt", i = {1}, l = {336, 361}, m = "invokeSuspend", n = {"changed"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAnswerAttemptV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n1#2:452\n*E\n"})
public final class AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $fallbackStatus;
    final /* synthetic */ String $questionId;
    final /* synthetic */ QuestionVideoGeneratorResultBean $result;
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, QuestionVideoGeneratorResultBean questionVideoGeneratorResultBean, String str2, Continuation<? super AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptV9ViewModel;
        this.$questionId = str;
        this.$result = questionVideoGeneratorResultBean;
        this.$fallbackStatus = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2(this.this$0, this.$questionId, this.$result, this.$fallbackStatus, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef2 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            booleanRef = booleanRef2;
            return Boxing.boxBoolean(booleanRef.element);
        }
        ResultKt.throwOnFailure(obj);
        SolveyRepository solveyRepository = this.this$0.repository;
        String str = this.$questionId;
        this.label = 1;
        obj = solveyRepository.getByQuestionId(str, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        SolvedProblem solvedProblem = (SolvedProblem) obj;
        if (solvedProblem == null) {
            return Boxing.boxBoolean(false);
        }
        booleanRef = new Ref.BooleanRef();
        String htmlVideoUrl = this.$result.getHtmlVideoUrl();
        if (htmlVideoUrl == null) {
            htmlVideoUrl = "";
        }
        String htmlVideoStatus = this.$result.getHtmlVideoStatus();
        if (htmlVideoStatus != null) {
            if (StringsKt.isBlank(htmlVideoStatus)) {
                htmlVideoStatus = null;
            }
            if (htmlVideoStatus == null) {
                if (StringsKt.isBlank(htmlVideoUrl)) {
                    htmlVideoStatus = this.$fallbackStatus;
                } else {
                    htmlVideoStatus = "success";
                }
            }
        } else if (StringsKt.isBlank(htmlVideoUrl)) {
            htmlVideoStatus = "success";
        } else {
            htmlVideoStatus = this.$fallbackStatus;
        }
        if (htmlVideoStatus != null) {
            if (StringsKt.isBlank(htmlVideoStatus)) {
                htmlVideoStatus = null;
            }
            if (htmlVideoStatus != null && !Intrinsics.areEqual(solvedProblem.getHtmlVideoStatus(), htmlVideoStatus)) {
                solvedProblem.setHtmlVideoStatus(htmlVideoStatus);
                booleanRef.element = true;
            }
        }
        if (!StringsKt.isBlank(htmlVideoUrl) && !Intrinsics.areEqual(solvedProblem.getHtmlVideoUrl(), htmlVideoUrl)) {
            solvedProblem.setHtmlVideoUrl(htmlVideoUrl);
            booleanRef.element = true;
        }
        String htmlVideoCoverUrl = this.$result.getHtmlVideoCoverUrl();
        if (htmlVideoCoverUrl != null) {
            String str2 = StringsKt.isBlank(htmlVideoCoverUrl) ? null : htmlVideoCoverUrl;
            if (str2 != null && !Intrinsics.areEqual(solvedProblem.getHtmlVideoCoverUrl(), str2)) {
                solvedProblem.setHtmlVideoCoverUrl(str2);
                booleanRef.element = true;
            }
        }
        if (booleanRef.element) {
            SolveyRepository solveyRepository2 = this.this$0.repository;
            this.L$0 = booleanRef;
            this.label = 2;
            if (solveyRepository2.update(solvedProblem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef2 = booleanRef;
            booleanRef = booleanRef2;
        }
        return Boxing.boxBoolean(booleanRef.element);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
