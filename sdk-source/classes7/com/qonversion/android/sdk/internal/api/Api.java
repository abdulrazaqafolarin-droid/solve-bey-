package com.qonversion.android.sdk.internal.api;

import com.qonversion.android.sdk.dto.QRemoteConfig;
import com.qonversion.android.sdk.dto.properties.QUserProperty;
import com.qonversion.android.sdk.internal.Constants;
import com.qonversion.android.sdk.internal.dto.BaseResponse;
import com.qonversion.android.sdk.internal.dto.Data;
import com.qonversion.android.sdk.internal.dto.QLaunchResult;
import com.qonversion.android.sdk.internal.dto.Response;
import com.qonversion.android.sdk.internal.dto.SendPropertiesResult;
import com.qonversion.android.sdk.internal.dto.eligibility.EligibilityResult;
import com.qonversion.android.sdk.internal.dto.identity.IdentityResult;
import com.qonversion.android.sdk.internal.dto.redemption.RedeemResponse;
import com.qonversion.android.sdk.internal.dto.redemption.RedeemStatusResponse;
import com.qonversion.android.sdk.internal.dto.request.AttachUserRequest;
import com.qonversion.android.sdk.internal.dto.request.AttributionRequest;
import com.qonversion.android.sdk.internal.dto.request.CrashRequest;
import com.qonversion.android.sdk.internal.dto.request.EligibilityRequest;
import com.qonversion.android.sdk.internal.dto.request.IdentityRequest;
import com.qonversion.android.sdk.internal.dto.request.InitRequest;
import com.qonversion.android.sdk.internal.dto.request.PurchaseRequest;
import com.qonversion.android.sdk.internal.dto.request.RedeemReissueRequest;
import com.qonversion.android.sdk.internal.dto.request.RedeemRequest;
import com.qonversion.android.sdk.internal.dto.request.RedeemStatusRequest;
import com.qonversion.android.sdk.internal.dto.request.RestoreRequest;
import com.qonversion.android.sdk.internal.dto.request.data.UserPropertyRequestData;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: compiled from: Api.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH'J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\u001e\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00032\b\b\u0001\u0010\b\u001a\u00020\u000eH'J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u0006H'J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\u001e\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\f0\u00032\b\b\u0001\u0010\b\u001a\u00020\u0016H'J\u001e\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\u001e\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00032\b\b\u0001\u0010\b\u001a\u00020\u001dH'J(\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u00032\b\b\u0001\u0010\b\u001a\u00020 2\b\b\u0001\u0010!\u001a\u00020\u0006H'J2\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u00032\b\b\u0001\u0010\b\u001a\u00020#2\b\b\u0001\u0010!\u001a\u00020\u00062\b\b\u0001\u0010$\u001a\u00020%H'J\"\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00032\b\b\u0001\u0010\b\u001a\u00020(2\b\b\u0001\u0010)\u001a\u00020\u0006H'J\"\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020+2\b\b\u0001\u0010)\u001a\u00020\u0006H'J\"\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010\b\u001a\u00020.2\b\b\u0001\u0010)\u001a\u00020\u0006H'J$\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0006H'J(\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00180\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u00103\u001a\u000204H'J8\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00180\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u000e\b\u0001\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\b\b\u0001\u00106\u001a\u000204H'J(\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u00032\b\b\u0001\u0010\b\u001a\u0002082\b\b\u0001\u0010!\u001a\u00020\u0006H'J(\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u000e\b\u0001\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0018H'¨\u0006="}, d2 = {"Lcom/qonversion/android/sdk/internal/api/Api;", "", "attachUserToExperiment", "Lretrofit2/Call;", "Ljava/lang/Void;", "experimentId", "", "userId", AdActivity.REQUEST_KEY_EXTRA, "Lcom/qonversion/android/sdk/internal/dto/request/AttachUserRequest;", "attachUserToRemoteConfiguration", "attribution", "Lcom/qonversion/android/sdk/internal/dto/BaseResponse;", "Lcom/qonversion/android/sdk/internal/dto/Response;", "Lcom/qonversion/android/sdk/internal/dto/request/AttributionRequest;", "crashLogs", "Lcom/qonversion/android/sdk/internal/dto/request/CrashRequest;", "url", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "eligibility", "Lcom/qonversion/android/sdk/internal/dto/eligibility/EligibilityResult;", "Lcom/qonversion/android/sdk/internal/dto/request/EligibilityRequest;", "getProperties", "", "Lcom/qonversion/android/sdk/dto/properties/QUserProperty;", "identify", "Lcom/qonversion/android/sdk/internal/dto/Data;", "Lcom/qonversion/android/sdk/internal/dto/identity/IdentityResult;", "Lcom/qonversion/android/sdk/internal/dto/request/IdentityRequest;", "init", "Lcom/qonversion/android/sdk/internal/dto/QLaunchResult;", "Lcom/qonversion/android/sdk/internal/dto/request/InitRequest;", "trigger", "purchase", "Lcom/qonversion/android/sdk/internal/dto/request/PurchaseRequest;", "attemptNumber", "", "redeem", "Lcom/qonversion/android/sdk/internal/dto/redemption/RedeemResponse;", "Lcom/qonversion/android/sdk/internal/dto/request/RedeemRequest;", "idempotencyKey", "redeemReissue", "Lcom/qonversion/android/sdk/internal/dto/request/RedeemReissueRequest;", "redeemStatus", "Lcom/qonversion/android/sdk/internal/dto/redemption/RedeemStatusResponse;", "Lcom/qonversion/android/sdk/internal/dto/request/RedeemStatusRequest;", "remoteConfig", "Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "contextKey", "remoteConfigList", "allContextKeys", "", "contextKeys", "includeEmptyContextKey", "restore", "Lcom/qonversion/android/sdk/internal/dto/request/RestoreRequest;", "sendProperties", "Lcom/qonversion/android/sdk/internal/dto/SendPropertiesResult;", "properties", "Lcom/qonversion/android/sdk/internal/dto/request/data/UserPropertyRequestData;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface Api {

    /* JADX INFO: compiled from: Api.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Call crashLogs$default(Api api, CrashRequest crashRequest, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: crashLogs");
            }
            if ((i & 2) != 0) {
                str = Constants.CRASH_LOGS_URL;
            }
            return api.crashLogs(crashRequest, str);
        }

        public static /* synthetic */ Call remoteConfigList$default(Api api, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: remoteConfigList");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return api.remoteConfigList(str, z);
        }
    }

    @POST("v3/experiments/{id}/users/{user_id}")
    @NotNull
    Call<Void> attachUserToExperiment(@Path("id") @NotNull String experimentId, @Path("user_id") @NotNull String userId, @Body @NotNull AttachUserRequest request);

    @POST("v3/remote-configurations/{id}/users/{user_id}")
    @NotNull
    Call<Void> attachUserToRemoteConfiguration(@Path("id") @NotNull String experimentId, @Path("user_id") @NotNull String userId);

    @POST("attribution")
    @NotNull
    Call<BaseResponse<Response>> attribution(@Body @NotNull AttributionRequest request);

    @Headers({"Content-Type: application/json"})
    @POST
    @NotNull
    Call<Void> crashLogs(@Body @NotNull CrashRequest request, @Url @NotNull String url);

    @DELETE("v3/experiments/{id}/users/{user_id}")
    @NotNull
    Call<Void> detachUserFromExperiment(@Path("id") @NotNull String experimentId, @Path("user_id") @NotNull String userId);

    @DELETE("v3/remote-configurations/{id}/users/{user_id}")
    @NotNull
    Call<Void> detachUserFromRemoteConfiguration(@Path("id") @NotNull String experimentId, @Path("user_id") @NotNull String userId);

    @POST("v1/products/get")
    @NotNull
    Call<BaseResponse<EligibilityResult>> eligibility(@Body @NotNull EligibilityRequest request);

    @GET("v3/users/{user_id}/properties")
    @NotNull
    Call<List<QUserProperty>> getProperties(@Path("user_id") @NotNull String userId);

    @POST("v2/identities")
    @NotNull
    Call<Data<IdentityResult>> identify(@Body @NotNull IdentityRequest request);

    @POST("v1/user/init")
    @NotNull
    Call<BaseResponse<QLaunchResult>> init(@Body @NotNull InitRequest request, @Header("Trigger") @NotNull String trigger);

    @POST("v1/user/purchase")
    @NotNull
    Call<BaseResponse<QLaunchResult>> purchase(@Body @NotNull PurchaseRequest request, @Header("Trigger") @NotNull String trigger, @Header("Attempt") int attemptNumber);

    @POST("v4/web/redeem")
    @NotNull
    Call<RedeemResponse> redeem(@Body @NotNull RedeemRequest request, @Header("Idempotency-Key") @NotNull String idempotencyKey);

    @POST("v4/web/redeem/reissue")
    @NotNull
    Call<Void> redeemReissue(@Body @NotNull RedeemReissueRequest request, @Header("Idempotency-Key") @NotNull String idempotencyKey);

    @POST("v4/web/redeem/status")
    @NotNull
    Call<RedeemStatusResponse> redeemStatus(@Body @NotNull RedeemStatusRequest request, @Header("Idempotency-Key") @NotNull String idempotencyKey);

    @GET("v3/remote-config")
    @NotNull
    Call<QRemoteConfig> remoteConfig(@NotNull @Query("user_id") String userId, @Nullable @Query("context_key") String contextKey);

    @GET("v3/remote-configs")
    @NotNull
    Call<List<QRemoteConfig>> remoteConfigList(@NotNull @Query("user_id") String userId, @NotNull @Query("context_key") List<String> contextKeys, @Query("with_empty_context_key") boolean includeEmptyContextKey);

    @GET("v3/remote-configs")
    @NotNull
    Call<List<QRemoteConfig>> remoteConfigList(@NotNull @Query("user_id") String userId, @Query("all_context_keys") boolean allContextKeys);

    @POST("v1/user/restore")
    @NotNull
    Call<BaseResponse<QLaunchResult>> restore(@Body @NotNull RestoreRequest request, @Header("Trigger") @NotNull String trigger);

    @POST("v3/users/{user_id}/properties")
    @NotNull
    Call<SendPropertiesResult> sendProperties(@Path("user_id") @NotNull String userId, @Body @NotNull List<UserPropertyRequestData> properties);
}
