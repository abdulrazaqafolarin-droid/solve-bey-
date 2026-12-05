package io.cloudx.adapter.meta;

import android.os.Bundle;
import com.facebook.ads.AdError;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0003H\u0000\u001a\u000e\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u0007H\u0000¨\u0006\b"}, d2 = {"getMetaPlacementIds", "", "", "Landroid/os/Bundle;", "getMetaPlacementId", "toCloudXError", "Lio/cloudx/sdk/CloudXError;", "Lcom/facebook/ads/AdError;", "adapter-meta_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MetaUtilsKt {
    @Nullable
    public static final String getMetaPlacementId(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString("placement_id");
    }

    @NotNull
    public static final List<String> getMetaPlacementIds(@NotNull Bundle bundle) {
        List<String> list;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String[] stringArray = bundle.getStringArray("placementIds");
        return (stringArray == null || (list = ArraysKt.toList(stringArray)) == null) ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public static final CloudXError toCloudXError(@Nullable AdError adError) {
        CloudXErrorCode adapter_internal_error;
        Integer numValueOf = adError != null ? Integer.valueOf(adError.getErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1000) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_NO_CONNECTION();
        } else if (numValueOf != null && numValueOf.intValue() == 1001) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_NO_FILL();
        } else if ((numValueOf != null && numValueOf.intValue() == 2000) || (numValueOf != null && numValueOf.intValue() == 2008)) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_SERVER_ERROR();
        } else if ((numValueOf != null && numValueOf.intValue() == 2001) || (numValueOf != null && numValueOf.intValue() == 2009)) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_TIMEOUT();
        } else if ((numValueOf != null && numValueOf.intValue() == 2002) || ((numValueOf != null && numValueOf.intValue() == 2100) || ((numValueOf != null && numValueOf.intValue() == 7001) || ((numValueOf != null && numValueOf.intValue() == 7002) || ((numValueOf != null && numValueOf.intValue() == 1002) || ((numValueOf != null && numValueOf.intValue() == 7007) || (numValueOf != null && numValueOf.intValue() == 7004))))))) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE();
        } else if ((numValueOf != null && numValueOf.intValue() == 2003) || ((numValueOf != null && numValueOf.intValue() == 2004) || (numValueOf != null && numValueOf.intValue() == 2006))) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
        } else if ((numValueOf != null && numValueOf.intValue() == 6001) || ((numValueOf != null && numValueOf.intValue() == 6002) || (numValueOf != null && numValueOf.intValue() == 6003))) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_MISSING_NATIVE_AD_ASSETS();
        } else if (numValueOf != null && numValueOf.intValue() == 7003) {
            adapter_internal_error = CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION();
        } else {
            adapter_internal_error = ((numValueOf != null && numValueOf.intValue() == 7005) || !((numValueOf != null && numValueOf.intValue() == 7006) || numValueOf == null || numValueOf.intValue() == 9001)) ? CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR() : CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[Meta] code=");
        sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
        sb.append(", message=");
        sb.append(adError != null ? adError.getErrorMessage() : null);
        return CloudXErrorKt.toCloudXError$default(adapter_internal_error, sb.toString(), null, 2, null);
    }
}
