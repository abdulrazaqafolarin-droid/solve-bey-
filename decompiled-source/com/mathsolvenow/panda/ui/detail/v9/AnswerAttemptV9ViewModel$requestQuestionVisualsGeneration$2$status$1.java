package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.bean.QuestionVisualsGeneratorResultBean;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.Map;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $questionId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1(String str, Continuation<? super AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1> continuation) {
        super(2, continuation);
        this.$questionId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1(this.$questionId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String htmlImageStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId), TuplesKt.to("platform", "android"), TuplesKt.to("clickTime", Boxing.boxLong(System.currentTimeMillis()))}));
                this.label = 1;
                obj = apiService.questionVisualsGenerator(mapAddCommonParts, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ApiResponse apiResponse = (ApiResponse) obj;
            if (!apiResponse.isSucces()) {
                return null;
            }
            QuestionVisualsGeneratorResultBean questionVisualsGeneratorResultBean = (QuestionVisualsGeneratorResultBean) apiResponse.getData();
            if (questionVisualsGeneratorResultBean != null && (htmlImageStatus = questionVisualsGeneratorResultBean.getHtmlImageStatus()) != null) {
                return htmlImageStatus;
            }
            return QuestionStatusFieldMapper.VIDEO_STATUS_GENERATING;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
