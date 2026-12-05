package io.cloudx.adapter.unityads;

import android.os.Bundle;
import com.unity3d.ads.UnityAdsError;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnityAdsUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"getUnityAdsGameId", "", "Landroid/os/Bundle;", "getUnityAdsPlacementId", "toCloudXError", "Lio/cloudx/sdk/CloudXError;", "Lcom/unity3d/ads/UnityAdsError;", "adapter-unityads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsUtilsKt {
    @Nullable
    public static final String getUnityAdsGameId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("game_id");
    }

    @Nullable
    public static final String getUnityAdsPlacementId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("placement_id");
    }

    @NotNull
    public static final CloudXError toCloudXError(@NotNull UnityAdsError unityAdsError) {
        CloudXErrorCode adapter_timeout;
        Intrinsics.checkNotNullParameter(unityAdsError, "<this>");
        int code = unityAdsError.getCode();
        if (code != 2) {
            switch (code) {
                case PUBLIC_ERROR_CODE_INIT_UNKNOWN_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR();
                    break;
                case PUBLIC_ERROR_CODE_INIT_NOT_FOUND_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                    break;
                case PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                    break;
                case PUBLIC_ERROR_CODE_INIT_PROTO_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                    break;
                case PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                    break;
                case PUBLIC_ERROR_CODE_INIT_NETWORK_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_NO_CONNECTION();
                    break;
                case PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM_VALUE:
                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                    break;
                default:
                    switch (code) {
                        case PUBLIC_ERROR_CODE_LOAD_NO_FILL_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_PROTO_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_NETWORK_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_NO_CONNECTION();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                            break;
                        case PUBLIC_ERROR_CODE_LOAD_ADVIEWER_VALUE:
                            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                            break;
                        default:
                            switch (code) {
                                case PUBLIC_ERROR_CODE_SHOW_EXPIRED_VALUE:
                                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED();
                                    break;
                                case PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN_VALUE:
                                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                                    break;
                                case PUBLIC_ERROR_CODE_SHOW_INTERNAL_VALUE:
                                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                                    break;
                                default:
                                    adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            adapter_timeout = CloudXErrorCode.INSTANCE.getADAPTER_TIMEOUT();
        }
        return CloudXErrorKt.toCloudXError$default(adapter_timeout, "[Unity Ads] error " + unityAdsError.getCode() + ": " + unityAdsError.getMessage(), null, 2, null);
    }
}
