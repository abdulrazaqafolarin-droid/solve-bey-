package io.cloudx.adapter.vungle;

import android.os.Bundle;
import com.vungle.ads.VungleError;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VungleUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"getVungleAppId", "", "Landroid/os/Bundle;", "getVunglePlacementId", "convertToCloudXError", "Lio/cloudx/sdk/CloudXError;", "Lcom/vungle/ads/VungleError;", "isAdPresentError", "", "adapter-vungle_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VungleUtilsKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    @NotNull
    public static final CloudXError convertToCloudXError(@NotNull VungleError vungleError, boolean z) {
        CloudXErrorCode adapter_invalid_configuration;
        Intrinsics.checkNotNullParameter(vungleError, "<this>");
        int code = vungleError.getCode();
        if (code == 2) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
        } else if (code == 6) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED();
        } else if (code == 118 || code == 119) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
        } else if (code == 304) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED();
        } else if (code == 305) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
        } else if (code == 2000 || code == 2001) {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_WEBVIEW_ERROR();
        } else if (code != 10001 && code != 10002) {
            switch (code) {
                case 6:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED();
                    break;
                case 109:
                case AD_INTERNAL_INTEGRATION_ERROR_VALUE:
                case CONFIG_NOT_FOUND_ERROR_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                    break;
                case 200:
                case AD_CONSUMED_VALUE:
                case AD_IS_LOADING_VALUE:
                case AD_ALREADY_LOADED_VALUE:
                case AD_IS_PLAYING_VALUE:
                case AD_ALREADY_FAILED_VALUE:
                case INVALID_BID_PAYLOAD_VALUE:
                case INVALID_JSON_BID_PAYLOAD_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                    break;
                case 201:
                case PLACEMENT_AD_TYPE_MISMATCH_VALUE:
                case 500:
                case AD_PUBLISHER_MISMATCH_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                    break;
                case AD_NOT_LOADED_VALUE:
                    adapter_invalid_configuration = !z ? CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE() : CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY();
                    break;
                case PLACEMENT_SLEEP_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
                    break;
                case INVALID_IFA_STATUS_VALUE:
                case 400:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                    break;
                case AD_EXPIRED_ON_PLAY_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED();
                    break;
                case WEBVIEW_ERROR_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_WEBVIEW_ERROR();
                    break;
                case NATIVE_ASSET_ERROR_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_MISSING_NATIVE_AD_ASSETS();
                    break;
                case 2009:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_MISSING_ACTIVITY();
                    break;
                case AD_SERVER_ERROR_VALUE:
                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_SERVER_ERROR();
                    break;
                default:
                    switch (code) {
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                            break;
                        case 106:
                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                            break;
                        default:
                            switch (code) {
                                case 111:
                                case 112:
                                case 113:
                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                                    break;
                                case 114:
                                case 116:
                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                                    break;
                                case 115:
                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                                    break;
                                default:
                                    switch (code) {
                                        case INVALID_GZIP_BID_PAYLOAD_VALUE:
                                        case AD_RESPONSE_EMPTY_VALUE:
                                        case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
                                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                                            break;
                                        case AD_RESPONSE_TIMED_OUT_VALUE:
                                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_TIMEOUT();
                                            break;
                                        default:
                                            switch (code) {
                                                case AD_RESPONSE_RETRY_AFTER_VALUE:
                                                case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_SERVER_ERROR();
                                                    break;
                                                case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                                                    break;
                                                case STALE_CACHED_RESPONSE_VALUE:
                                                    adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                                                    break;
                                                default:
                                                    switch (code) {
                                                        case JSON_PARAMS_ENCODE_ERROR_VALUE:
                                                        case GENERATE_JSON_DATA_ERROR_VALUE:
                                                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                                                            break;
                                                        case AD_CLOSED_TEMPLATE_ERROR_VALUE:
                                                        case AD_CLOSED_MISSING_HEARTBEAT_VALUE:
                                                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                                                            break;
                                                        default:
                                                            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            adapter_invalid_configuration = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
        }
        return CloudXErrorKt.toCloudXError$default(adapter_invalid_configuration, "[Vungle] code=" + vungleError.getCode() + ", message=" + vungleError.getErrorMessage(), null, 2, null);
    }

    public static /* synthetic */ CloudXError convertToCloudXError$default(VungleError vungleError, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return convertToCloudXError(vungleError, z);
    }

    @Nullable
    public static final String getVungleAppId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("appID");
    }

    @Nullable
    public static final String getVunglePlacementId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("placement_id");
    }
}
