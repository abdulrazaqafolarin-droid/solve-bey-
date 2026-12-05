package io.cloudx.sdk.internal.privacy;

import io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterPrivacyForwarder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0004\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lio/cloudx/sdk/internal/privacy/CXAdapterPrivacySettings;", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "", "hasUserConsent", "isDoNotSell", "manualHasUserConsent", "manualIsDoNotSell", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "getHasUserConsent", "()Ljava/lang/Boolean;", "b", "c", "getManualHasUserConsent", "d", "getManualIsDoNotSell", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class CXAdapterPrivacySettings implements CloudXAdapterPrivacySettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean hasUserConsent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean isDoNotSell;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean manualHasUserConsent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean manualIsDoNotSell;

    public CXAdapterPrivacySettings(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        this.hasUserConsent = bool;
        this.isDoNotSell = bool2;
        this.manualHasUserConsent = bool3;
        this.manualIsDoNotSell = bool4;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CXAdapterPrivacySettings)) {
            return false;
        }
        CXAdapterPrivacySettings cXAdapterPrivacySettings = (CXAdapterPrivacySettings) other;
        return Intrinsics.areEqual(this.hasUserConsent, cXAdapterPrivacySettings.hasUserConsent) && Intrinsics.areEqual(this.isDoNotSell, cXAdapterPrivacySettings.isDoNotSell) && Intrinsics.areEqual(this.manualHasUserConsent, cXAdapterPrivacySettings.manualHasUserConsent) && Intrinsics.areEqual(this.manualIsDoNotSell, cXAdapterPrivacySettings.manualIsDoNotSell);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings
    @Nullable
    public Boolean getHasUserConsent() {
        return this.hasUserConsent;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings
    @Nullable
    public Boolean getManualHasUserConsent() {
        return this.manualHasUserConsent;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings
    @Nullable
    public Boolean getManualIsDoNotSell() {
        return this.manualIsDoNotSell;
    }

    public int hashCode() {
        Boolean bool = this.hasUserConsent;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isDoNotSell;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.manualHasUserConsent;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.manualIsDoNotSell;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings
    @Nullable
    /* JADX INFO: renamed from: isDoNotSell, reason: from getter */
    public Boolean getIsDoNotSell() {
        return this.isDoNotSell;
    }

    @NotNull
    public String toString() {
        return "CXAdapterPrivacySettings(hasUserConsent=" + this.hasUserConsent + ", isDoNotSell=" + this.isDoNotSell + ", manualHasUserConsent=" + this.manualHasUserConsent + ", manualIsDoNotSell=" + this.manualIsDoNotSell + ')';
    }
}
