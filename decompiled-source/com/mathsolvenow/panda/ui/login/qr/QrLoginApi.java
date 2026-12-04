package com.mathsolvenow.panda.ui.login.qr;

import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* JADX INFO: compiled from: QrLoginApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginApi;", "", "exchange", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginReply;", "deviceId", "", "version", "idToken", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledge", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface QrLoginApi {
    @FormUrlEncoded
    @POST("/solveNowServer/login/success/v1.0")
    @Nullable
    Object acknowledge(@Field("qrCodeId") @NotNull String str, @NotNull Continuation<? super QrLoginReply> continuation);

    @FormUrlEncoded
    @POST("/solveNowServer/login/qrData/v1.0")
    @Nullable
    Object exchange(@Field("deviceId") @NotNull String str, @Field(FlashcardsHeaders.APP_VERSION) @NotNull String str2, @Field("idToken") @NotNull String str3, @Field("qrCodeId") @NotNull String str4, @NotNull Continuation<? super QrLoginReply> continuation);
}
