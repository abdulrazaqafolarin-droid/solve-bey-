package io.cloudx.adapter.inmobi;

import android.os.Bundle;
import com.inmobi.ads.InMobiAdRequestStatus;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InMobiUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0005H\u0000\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\u0005H\u0000\u001a\u0014\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b*\u00020\u0005H\u0000\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u0005H\u0000¢\u0006\u0002\u0010\u000b\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000eH\u0000¨\u0006\u000f"}, d2 = {"getInMobiExtras", "", "", "sdkVersion", "getInMobiAccountId", "Landroid/os/Bundle;", "getInMobiPartnerName", "getInMobiPlacementIds", "", "getInMobiPlacementId", "", "(Landroid/os/Bundle;)Ljava/lang/Long;", "convertToCloudXError", "Lio/cloudx/sdk/CloudXError;", "Lcom/inmobi/ads/InMobiAdRequestStatus;", "adapter-inmobi_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InMobiUtilsKt {

    /* JADX INFO: compiled from: InMobiUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InMobiAdRequestStatus.StatusCode.values().length];
            try {
                iArr[InMobiAdRequestStatus.StatusCode.NO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.NO_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.REQUEST_INVALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.LOW_MEMORY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.SERVER_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.AD_ACTIVE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.REQUEST_PENDING.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final CloudXError convertToCloudXError(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        CloudXErrorCode adapter_internal_error;
        Intrinsics.checkNotNullParameter(inMobiAdRequestStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[inMobiAdRequestStatus.getStatusCode().ordinal()]) {
            case 1:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                break;
            case 2:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_NO_CONNECTION();
                break;
            case 3:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
                break;
            case 4:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_BAD_REQUEST();
                break;
            case 5:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_TIMEOUT();
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                break;
            case 13:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_SERVER_ERROR();
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
                break;
            case 19:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED();
                break;
            case 20:
            case 21:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
                break;
            default:
                adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
                break;
        }
        return CloudXErrorKt.toCloudXError$default(adapter_internal_error, "[InMobi] code=" + inMobiAdRequestStatus.getStatusCode() + ", message=" + inMobiAdRequestStatus.getMessage(), null, 2, null);
    }

    @Nullable
    public static final String getInMobiAccountId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("accountId");
    }

    @NotNull
    public static final Map<String, String> getInMobiExtras(@NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String partnerName = Initializer.INSTANCE.getPartnerName();
        if (partnerName != null && partnerName.length() != 0) {
            linkedHashMap.put("tp", partnerName);
        }
        linkedHashMap.put("tp-ver", sdkVersion);
        return linkedHashMap;
    }

    @Nullable
    public static final String getInMobiPartnerName(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("tp");
    }

    @Nullable
    public static final Long getInMobiPlacementId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("placement_id");
        if (string != null) {
            return StringsKt.toLongOrNull(string);
        }
        return null;
    }

    @Nullable
    public static final List<String> getInMobiPlacementIds(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String[] stringArray = bundle.getStringArray("placementIds");
        if (stringArray != null) {
            return ArraysKt.toList(stringArray);
        }
        return null;
    }
}
