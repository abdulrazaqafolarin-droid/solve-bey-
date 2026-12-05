package io.cloudx.sdk.adapter;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXAdapterPrivacySettings.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\t\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "", "hasUserConsent", "", "getHasUserConsent", "()Ljava/lang/Boolean;", "isDoNotSell", "manualHasUserConsent", "getManualHasUserConsent", "manualIsDoNotSell", "getManualIsDoNotSell", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterPrivacySettings {
    @Nullable
    Boolean getHasUserConsent();

    @Nullable
    Boolean getManualHasUserConsent();

    @Nullable
    Boolean getManualIsDoNotSell();

    @Nullable
    Boolean isDoNotSell();
}
