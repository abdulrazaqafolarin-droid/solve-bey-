package io.cloudx.sdk.internal.privacy;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GppConsent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0011¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/privacy/GppConsent;", "", "", "saleOptOut", "sharingOptOut", "", "purpose1", "purpose2", "vendorConsent", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "requiresPiiRemoval", "()Z", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getSaleOptOut", "b", "getSharingOptOut", "c", "Ljava/lang/Boolean;", "getPurpose1", "d", "getPurpose2", "e", "getVendorConsent", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GppConsent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer saleOptOut;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sharingOptOut;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean purpose1;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean purpose2;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean vendorConsent;

    public GppConsent() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ GppConsent copy$default(GppConsent gppConsent, Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = gppConsent.saleOptOut;
        }
        if ((i & 2) != 0) {
            num2 = gppConsent.sharingOptOut;
        }
        Integer num3 = num2;
        if ((i & 4) != 0) {
            bool = gppConsent.purpose1;
        }
        Boolean bool4 = bool;
        if ((i & 8) != 0) {
            bool2 = gppConsent.purpose2;
        }
        Boolean bool5 = bool2;
        if ((i & 16) != 0) {
            bool3 = gppConsent.vendorConsent;
        }
        return gppConsent.copy(num, num3, bool4, bool5, bool3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSaleOptOut() {
        return this.saleOptOut;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSharingOptOut() {
        return this.sharingOptOut;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getPurpose1() {
        return this.purpose1;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getPurpose2() {
        return this.purpose2;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getVendorConsent() {
        return this.vendorConsent;
    }

    @NotNull
    public final GppConsent copy(@Nullable Integer saleOptOut, @Nullable Integer sharingOptOut, @Nullable Boolean purpose1, @Nullable Boolean purpose2, @Nullable Boolean vendorConsent) {
        return new GppConsent(saleOptOut, sharingOptOut, purpose1, purpose2, vendorConsent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GppConsent)) {
            return false;
        }
        GppConsent gppConsent = (GppConsent) other;
        return Intrinsics.areEqual(this.saleOptOut, gppConsent.saleOptOut) && Intrinsics.areEqual(this.sharingOptOut, gppConsent.sharingOptOut) && Intrinsics.areEqual(this.purpose1, gppConsent.purpose1) && Intrinsics.areEqual(this.purpose2, gppConsent.purpose2) && Intrinsics.areEqual(this.vendorConsent, gppConsent.vendorConsent);
    }

    @Nullable
    public final Boolean getPurpose1() {
        return this.purpose1;
    }

    @Nullable
    public final Boolean getPurpose2() {
        return this.purpose2;
    }

    @Nullable
    public final Integer getSaleOptOut() {
        return this.saleOptOut;
    }

    @Nullable
    public final Integer getSharingOptOut() {
        return this.sharingOptOut;
    }

    @Nullable
    public final Boolean getVendorConsent() {
        return this.vendorConsent;
    }

    public int hashCode() {
        Integer num = this.saleOptOut;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.sharingOptOut;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.purpose1;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.purpose2;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.vendorConsent;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final boolean requiresPiiRemoval() {
        Integer num;
        Integer num2 = this.saleOptOut;
        if ((num2 == null || num2.intValue() != 1) && ((num = this.sharingOptOut) == null || num.intValue() != 1)) {
            Boolean bool = this.purpose1;
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.purpose2, bool2) && !Intrinsics.areEqual(this.vendorConsent, bool2)) {
                return this.purpose1 == null && this.purpose2 == null && this.vendorConsent == null && this.saleOptOut == null;
            }
        }
        return true;
    }

    @NotNull
    public String toString() {
        return "GppConsent(saleOptOut=" + this.saleOptOut + ", sharingOptOut=" + this.sharingOptOut + ", purpose1=" + this.purpose1 + ", purpose2=" + this.purpose2 + ", vendorConsent=" + this.vendorConsent + ')';
    }

    public GppConsent(@Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.saleOptOut = num;
        this.sharingOptOut = num2;
        this.purpose1 = bool;
        this.purpose2 = bool2;
        this.vendorConsent = bool3;
    }

    public /* synthetic */ GppConsent(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : bool3);
    }
}
