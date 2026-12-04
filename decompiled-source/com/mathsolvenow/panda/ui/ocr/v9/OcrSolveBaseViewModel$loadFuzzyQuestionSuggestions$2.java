package com.mathsolvenow.panda.ui.ocr.v9;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2", f = "OcrSolveBaseViewModel.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
public final class OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $questionId;
    final /* synthetic */ String $questionText;
    int label;
    final /* synthetic */ OcrSolveBaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2(OcrSolveBaseViewModel ocrSolveBaseViewModel, String str, String str2, Continuation<? super OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2> continuation) {
        super(2, continuation);
        this.this$0 = ocrSolveBaseViewModel;
        this.$questionText = str;
        this.$questionId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2(this.this$0, this.$questionText, this.$questionId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1 ocrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1 = new OcrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1(this.$questionText, this.$questionId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, ocrSolveBaseViewModel$loadFuzzyQuestionSuggestions$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
            OcrSolveBaseViewModel ocrSolveBaseViewModel = this.this$0;
            String str = this.$questionText;
            List<String> listEmptyList = (List) ((ApiResponse) obj).getData();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ocrSolveBaseViewModel.emitFuzzyEditorEvent(str, listEmptyList);
        } catch (Exception unused) {
            this.this$0.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(true));
            this.this$0.emitOcrFailEvent();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
