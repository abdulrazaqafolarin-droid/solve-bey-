package com.mathsolvenow.panda.ui.main.aitutor;

import cn.jpush.android.api.JPushInterface;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$requestAiTutorForPush$1", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AiTutorViewModel$requestAiTutorForPush$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AiTutor $aiTutor;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$requestAiTutorForPush$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$requestAiTutorForPush$1$1", f = "AiTutorViewModel.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ApiResponse<Object>>, Object> {
        final /* synthetic */ Map<String, String> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map<String, String> map, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$params = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(this.$params);
                this.label = 1;
                obj = apiService.aiTutor(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super ApiResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$requestAiTutorForPush$1(AiTutor aiTutor, AiTutorViewModel aiTutorViewModel, Continuation<? super AiTutorViewModel$requestAiTutorForPush$1> continuation) {
        super(2, continuation);
        this.$aiTutor = aiTutor;
        this.this$0 = aiTutorViewModel;
    }

    public static final Unit d(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, ApiResponse apiResponse) {
        LogUtils.INSTANCE.debugInfo("requestAiTutorAnswer: " + apiResponse);
        if (apiResponse.getStatusCode() == 200) {
            aiTutorViewModel.t();
        } else {
            aiTutorViewModel.s(aiTutor, new Exception("服务端返回错误，status" + apiResponse.getStatusCode()), false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, AppException appException) {
        aiTutorViewModel.s(aiTutor, appException, true);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$requestAiTutorForPush$1(this.$aiTutor, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("askTime", String.valueOf(this.$aiTutor.getAskTime())), TuplesKt.to("dialogueText", this.$aiTutor.getDialogueText()), TuplesKt.to("requestTime", String.valueOf(this.$aiTutor.getRequestTime())), TuplesKt.to("pushToken", JPushInterface.getRegistrationID(App.INSTANCE.getInstance())), TuplesKt.to("experimental", ABTest.INSTANCE.getABTestParams())});
        AiTutorViewModel aiTutorViewModel = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(mapMapOf, null);
        final AiTutorViewModel aiTutorViewModel2 = this.this$0;
        final AiTutor aiTutor = this.$aiTutor;
        Function1 function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.s
            public final Object invoke(Object obj2) {
                return AiTutorViewModel$requestAiTutorForPush$1.d(aiTutorViewModel2, aiTutor, (ApiResponse) obj2);
            }
        };
        final AiTutorViewModel aiTutorViewModel3 = this.this$0;
        final AiTutor aiTutor2 = this.$aiTutor;
        BaseViewModelExtKt.requestNoCheck$default(aiTutorViewModel, anonymousClass1, function1, new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.t
            public final Object invoke(Object obj2) {
                return AiTutorViewModel$requestAiTutorForPush$1.e(aiTutorViewModel3, aiTutor2, (AppException) obj2);
            }
        }, false, null, 24, null);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
