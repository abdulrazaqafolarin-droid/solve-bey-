package com.mathsolvenow.panda.ui.detail.v9;

import android.util.Log;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.model.bean.QuestionVideoGeneratorResultBean;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {211, 220}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ AnswerAttemptV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1(String str, AnswerAttemptV9ViewModel answerAttemptV9ViewModel, Continuation<? super AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1> continuation) {
        super(2, continuation);
        this.$questionId = str;
        this.this$0 = answerAttemptV9ViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1(this.$questionId, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String userId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = false;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            }
            ResultKt.throwOnFailure(obj);
            ApiService apiService = ApiServiceKt.getApiService();
            Pair pair = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId);
            IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("deviceId", userId)}));
            this.label = 1;
            obj = apiService.questionVideoCoverGenerator(mapAddCommonParts, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ApiResponse apiResponse = (ApiResponse) obj;
            if (apiResponse.isSucces()) {
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = this.this$0;
                String str = this.$questionId;
                QuestionVideoGeneratorResultBean questionVideoGeneratorResultBean = (QuestionVideoGeneratorResultBean) apiResponse.getData();
                this.label = 2;
                obj = answerAttemptV9ViewModel.l(str, questionVideoGeneratorResultBean, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        } catch (Exception e) {
            Log.d(LogExtKt.TAG, "requestQuestionVideoCoverGeneration failed: " + e.getMessage());
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
