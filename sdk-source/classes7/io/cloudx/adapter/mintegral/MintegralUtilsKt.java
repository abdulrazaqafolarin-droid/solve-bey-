package io.cloudx.adapter.mintegral;

import android.os.Bundle;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MintegralUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\u0001H\u0000¨\u0006\b"}, d2 = {"getMintegralAppId", "", "Landroid/os/Bundle;", "getMintegralAppKey", "getMintegralPlacementId", "getMintegralAdUnitId", "toMintegralError", "Lio/cloudx/sdk/CloudXError;", "adapter-mintegral_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MintegralUtilsKt {
    @Nullable
    public static final String getMintegralAdUnitId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("ad_unit_id");
    }

    @Nullable
    public static final String getMintegralAppId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("appID");
    }

    @Nullable
    public static final String getMintegralAppKey(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("appKey");
    }

    @Nullable
    public static final String getMintegralPlacementId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("placement_id");
    }

    @NotNull
    public static final CloudXError toMintegralError(@Nullable String str) {
        CloudXErrorCode adapter_not_initialized;
        if (str == null) {
            str = "Unknown Mintegral error";
        }
        if (Intrinsics.areEqual(str, "init error") || StringsKt.contains$default(str, "EXCEPTION_IV_RECALLNET_INVALIDATE", false, 2, (Object) null)) {
            adapter_not_initialized = CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED();
        } else if (StringsKt.contains$default(str, "no ads available can show", false, 2, (Object) null) || StringsKt.contains$default(str, "no ads available", false, 2, (Object) null) || StringsKt.contains$default(str, "no server ads available", false, 2, (Object) null) || StringsKt.contains$default(str, "no ads source", false, 2, (Object) null) || StringsKt.contains$default(str, "load no ad", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_RETURN_EMPTY", false, 2, (Object) null)) {
            adapter_not_initialized = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
        } else if (StringsKt.equals(str, "network exception", true) || StringsKt.contains$default(str, "Network error,I/O exception", false, 2, (Object) null)) {
            adapter_not_initialized = CloudXErrorCode.INSTANCE.getADAPTER_NO_CONNECTION();
        } else if (StringsKt.equals(str, "request parameter is null", true)) {
            adapter_not_initialized = CloudXErrorCode.INSTANCE.getADAPTER_BAD_REQUEST();
        } else if (StringsKt.equals(str, "load timeout", true) || StringsKt.contains$default(str, "EXCEPTION_TIMEOUT", false, 2, (Object) null)) {
            adapter_not_initialized = CloudXErrorCode.INSTANCE.getADAPTER_TIMEOUT();
        } else {
            adapter_not_initialized = (StringsKt.contains$default(str, "EXCEPTION_SIGN_ERROR", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_UNIT_NOT_FOUND", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_UNIT_ID_EMPTY", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_UNIT_NOT_FOUND_IN_APP", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_UNIT_ADTYPE_ERROR", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_APP_ID_EMPTY", false, 2, (Object) null) || StringsKt.contains$default(str, "EXCEPTION_APP_NOT_FOUND", false, 2, (Object) null) || StringsKt.contains$default(str, "UnitId is null", false, 2, (Object) null)) ? CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION() : CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
        }
        return CloudXErrorKt.toCloudXError$default(adapter_not_initialized, "[Mintegral] " + str, null, 2, null);
    }
}
