package com.mathsolvenow.panda.app.speech.api;

import com.mathsolvenow.panda.app.speech.model.SpeechToken;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* JADX INFO: compiled from: SpeechApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/api/SpeechApiService;", "", "getSpeechToken", "Lretrofit2/Response;", "Lcom/mathsolvenow/panda/app/speech/model/SpeechToken;", "apiKey", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechApiService {
    @GET("api/v1/stt-token")
    @Nullable
    Object getSpeechToken(@Header("x-api-key") @NotNull String str, @NotNull Continuation<? super Response<SpeechToken>> continuation);
}
