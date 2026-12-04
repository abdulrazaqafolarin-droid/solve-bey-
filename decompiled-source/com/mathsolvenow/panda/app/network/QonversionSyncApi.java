package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: compiled from: QonversionSyncApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/network/QonversionSyncApi;", "", "sync", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "Lcom/mathsolvenow/panda/app/network/QonversionSyncResponse;", "authorization", "", "request", "Lcom/mathsolvenow/panda/app/network/QonversionSyncRequest;", "(Ljava/lang/String;Lcom/mathsolvenow/panda/app/network/QonversionSyncRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface QonversionSyncApi {
    @POST("/solveNowServer/v1.0/purch/qonversion/sync")
    @Nullable
    Object sync(@Header(FlashcardsHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull QonversionSyncRequest qonversionSyncRequest, @NotNull Continuation<? super ApiResponse<QonversionSyncResponse>> continuation);
}
