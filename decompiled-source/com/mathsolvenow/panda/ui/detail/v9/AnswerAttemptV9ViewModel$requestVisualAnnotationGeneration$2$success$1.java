package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.data.model.bean.AnswerHighlightAnnotationFields;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {278, 284, 297, 301}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ AnswerAttemptV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1(String str, AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str2, Continuation<? super AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1> continuation) {
        super(2, continuation);
        this.$answerId = str;
        this.this$0 = answerAttemptV9ViewModel;
        this.$questionId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1(this.$answerId, this.this$0, this.$questionId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb A[Catch: Exception -> 0x00c8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c8, blocks: (B:11:0x0023, B:12:0x0028, B:27:0x00b1, B:30:0x00bb, B:13:0x002f, B:19:0x0064, B:21:0x0082, B:24:0x008a, B:16:0x0036), top: B:39:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String userId;
        Object objVisualAnnotationGenerator;
        AnswerAttemptV9ViewModel answerAttemptV9ViewModel;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        objVisualAnnotationGenerator = obj;
                        if (((ApiResponse) objVisualAnnotationGenerator).isSucces()) {
                            z = true;
                        } else {
                            answerAttemptV9ViewModel = this.this$0;
                            str = this.$answerId;
                            this.label = 3;
                            if (answerAttemptV9ViewModel.A(str, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Boxing.boxBoolean(z);
                    }
                    if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                z = false;
                return Boxing.boxBoolean(z);
            }
            ResultKt.throwOnFailure(obj);
            VisualAnnotationAutoTriggerTracker.INSTANCE.markWaiting(this.$answerId);
            AnswerAttemptRepository answerAttemptRepositoryS = this.this$0.s();
            String str2 = this.$answerId;
            AnswerHighlightAnnotationFields answerHighlightAnnotationFields = new AnswerHighlightAnnotationFields(null, CommonGenerationState.GENERATING.getRawValue(), null, null, 13, null);
            this.label = 1;
            if (answerAttemptRepositoryS.updateHighlightAnnotationForAnswerId(str2, answerHighlightAnnotationFields, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ApiService apiService = ApiServiceKt.getApiService();
            Pair pair = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId);
            Pair pair2 = TuplesKt.to("answerId", this.$answerId);
            IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo == null || (userId = userInfo.getUserId()) == null) {
                userId = "";
            }
            Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("deviceId", userId), TuplesKt.to("clickTime", Boxing.boxLong(System.currentTimeMillis()))}));
            this.label = 2;
            objVisualAnnotationGenerator = apiService.visualAnnotationGenerator(mapAddCommonParts, this);
            if (objVisualAnnotationGenerator == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((ApiResponse) objVisualAnnotationGenerator).isSucces()) {
                z = true;
            } else {
                answerAttemptV9ViewModel = this.this$0;
                str = this.$answerId;
                this.label = 3;
                if (answerAttemptV9ViewModel.A(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = false;
            }
        } catch (Exception unused) {
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel2 = this.this$0;
            String str3 = this.$answerId;
            this.label = 4;
            if (answerAttemptV9ViewModel2.A(str3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(z);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
