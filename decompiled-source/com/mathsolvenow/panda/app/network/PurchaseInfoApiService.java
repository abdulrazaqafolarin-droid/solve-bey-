package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.data.model.bean.PurchaseInfoRequest;
import com.mathsolvenow.panda.data.model.bean.PurchaseInfoV2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmSuppressWildcards;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: PurchaseInfoApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH§@¢\u0006\u0002\u0010\u000bJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH§@¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/app/network/PurchaseInfoApiService;", "", "purchaseInfo", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "Lcom/mathsolvenow/panda/data/model/bean/PurchaseInfoV2;", "request", "Lcom/mathsolvenow/panda/data/model/bean/PurchaseInfoRequest;", "(Lcom/mathsolvenow/panda/data/model/bean/PurchaseInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spCancelSubscription", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spReactivateSubscription", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PurchaseInfoApiService {
    @POST("/solveNowServer/purch/purchaseInfo/v2.0")
    @Nullable
    Object purchaseInfo(@Body @NotNull PurchaseInfoRequest purchaseInfoRequest, @NotNull Continuation<? super ApiResponse<PurchaseInfoV2>> continuation);

    @POST("/solveNowServer/sp/subscription/cancel/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object spCancelSubscription(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);

    @POST("/solveNowServer/sp/subscription/reactivate/v1.0")
    @JvmSuppressWildcards
    @Nullable
    Object spReactivateSubscription(@Body @NotNull Map<String, Object> map, @NotNull Continuation<ApiResponse<Object>> continuation);
}
