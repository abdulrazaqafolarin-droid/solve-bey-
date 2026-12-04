package com.mathsolvenow.panda.ui.welcome.onboarding;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import com.mathsolvenow.panda.app.network.V9HeaderInterceptor;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OnboardingRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$uploadPending$success$1", f = "OnboardingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOnboardingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$uploadPending$success$1\n+ 2 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n*L\n1#1,106:1\n563#2:107\n*S KotlinDebug\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$uploadPending$success$1\n*L\n97#1:107\n*E\n"})
public final class OnboardingRepository$uploadPending$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ JsonObject $payload;
    final /* synthetic */ IdTokenResult.Success $token;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ OnboardingRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingRepository$uploadPending$success$1(IdTokenResult.Success success, JsonObject jsonObject, OnboardingRepository onboardingRepository, String str, Continuation<? super OnboardingRepository$uploadPending$success$1> continuation) {
        super(2, continuation);
        this.$token = success;
        this.$payload = jsonObject;
        this.this$0 = onboardingRepository;
        this.$uid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OnboardingRepository$uploadPending$success$1(this.$token, this.$payload, this.this$0, this.$uid, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Request.Builder builderHeader = new Request.Builder().url(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getPURCHASE_INFO_API_URL(), new char[]{'/'}) + "/solveNowServer/user/roleAndGrade/v1.0").header(FlashcardsHeaders.AUTHORIZATION, "Bearer " + this.$token.getToken());
        RequestBody.Companion companion = RequestBody.Companion;
        String string = this.$payload.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request requestBuild = builderHeader.post(companion.create(string, MediaType.Companion.get("application/json"))).build();
        OkHttpClient.Builder builderAddInterceptor = this.this$0.client.newBuilder().addInterceptor(new V9HeaderInterceptor());
        final String str = this.$uid;
        Response responseExecute = FirebasePerfOkHttpClient.execute(builderAddInterceptor.addInterceptor(new Interceptor() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$uploadPending$success$1$invokeSuspend$$inlined$-addInterceptor$1
            @NotNull
            public final Response intercept(@NotNull Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return chain.proceed(chain.request().newBuilder().header("deviceId", str).header("x-solvely-device-id", str).build());
            }
        }).build().newCall(requestBuild));
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                JsonElement jsonElement = JsonParser.parseString(strString).getAsJsonObject().get("statusCode");
                if (jsonElement != null && jsonElement.getAsInt() == 200) {
                    z = true;
                }
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            CloseableKt.closeFinally(responseExecute, (Throwable) null);
            return boolBoxBoolean;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
