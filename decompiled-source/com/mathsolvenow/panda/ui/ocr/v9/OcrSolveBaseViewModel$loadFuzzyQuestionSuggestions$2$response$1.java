package com.mathsolvenow.panda.ui.ocr.v9;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.data.model.bean.MoreQuestionSolvelyRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1", f = "OcrSolveBaseViewModel.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
public final class OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResponse<List<? extends String>>>, Object> {
    final /* synthetic */ String $questionId;
    final /* synthetic */ String $questionText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1(String str, String str2, Continuation<? super OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1> continuation) {
        super(2, continuation);
        this.$questionText = str;
        this.$questionId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1(this.$questionText, this.$questionId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ApiService apiService = ApiServiceKt.getApiService();
            MoreQuestionSolvelyRequest moreQuestionSolvelyRequest = new MoreQuestionSolvelyRequest(this.$questionText, this.$questionId, LanguageUtil.INSTANCE.getLanguage(), null, 8, null);
            this.label = 1;
            obj = apiService.moreQuestionSolvelyClass(moreQuestionSolvelyRequest, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResponse<List<String>>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
