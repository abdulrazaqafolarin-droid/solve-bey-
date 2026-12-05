package io.cloudx.sdk.internal.ilrd.model;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IlrdEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JZ\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0015¨\u00060"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/model/IlrdEvent;", "", "", "accountId", JsonStorageKeyNames.SESSION_ID_KEY, "os", "sdkVersion", "cxAuctionId", "cxAdUnitId", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "providerEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;)Lio/cloudx/sdk/internal/ilrd/model/IlrdEvent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAccountId", "b", "getSessionId", "c", "getOs", "d", "getSdkVersion", "e", "getCxAuctionId", "f", "getCxAdUnitId", "g", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "getProviderEvent", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IlrdEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String os;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String cxAuctionId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String cxAdUnitId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final IlrdProviderEvent providerEvent;

    public IlrdEvent(@NotNull String accountId, @NotNull String sessionId, @NotNull String os, @NotNull String sdkVersion, @Nullable String str, @Nullable String str2, @NotNull IlrdProviderEvent providerEvent) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(providerEvent, "providerEvent");
        this.accountId = accountId;
        this.sessionId = sessionId;
        this.os = os;
        this.sdkVersion = sdkVersion;
        this.cxAuctionId = str;
        this.cxAdUnitId = str2;
        this.providerEvent = providerEvent;
    }

    public static /* synthetic */ IlrdEvent copy$default(IlrdEvent ilrdEvent, String str, String str2, String str3, String str4, String str5, String str6, IlrdProviderEvent ilrdProviderEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ilrdEvent.accountId;
        }
        if ((i & 2) != 0) {
            str2 = ilrdEvent.sessionId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = ilrdEvent.os;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = ilrdEvent.sdkVersion;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = ilrdEvent.cxAuctionId;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = ilrdEvent.cxAdUnitId;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            ilrdProviderEvent = ilrdEvent.providerEvent;
        }
        return ilrdEvent.copy(str, str7, str8, str9, str10, str11, ilrdProviderEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCxAuctionId() {
        return this.cxAuctionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCxAdUnitId() {
        return this.cxAdUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IlrdProviderEvent getProviderEvent() {
        return this.providerEvent;
    }

    @NotNull
    public final IlrdEvent copy(@NotNull String accountId, @NotNull String sessionId, @NotNull String os, @NotNull String sdkVersion, @Nullable String cxAuctionId, @Nullable String cxAdUnitId, @NotNull IlrdProviderEvent providerEvent) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(providerEvent, "providerEvent");
        return new IlrdEvent(accountId, sessionId, os, sdkVersion, cxAuctionId, cxAdUnitId, providerEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IlrdEvent)) {
            return false;
        }
        IlrdEvent ilrdEvent = (IlrdEvent) other;
        return Intrinsics.areEqual(this.accountId, ilrdEvent.accountId) && Intrinsics.areEqual(this.sessionId, ilrdEvent.sessionId) && Intrinsics.areEqual(this.os, ilrdEvent.os) && Intrinsics.areEqual(this.sdkVersion, ilrdEvent.sdkVersion) && Intrinsics.areEqual(this.cxAuctionId, ilrdEvent.cxAuctionId) && Intrinsics.areEqual(this.cxAdUnitId, ilrdEvent.cxAdUnitId) && Intrinsics.areEqual(this.providerEvent, ilrdEvent.providerEvent);
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @Nullable
    public final String getCxAdUnitId() {
        return this.cxAdUnitId;
    }

    @Nullable
    public final String getCxAuctionId() {
        return this.cxAuctionId;
    }

    @NotNull
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final IlrdProviderEvent getProviderEvent() {
        return this.providerEvent;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.accountId.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.os.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31;
        String str = this.cxAuctionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cxAdUnitId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.providerEvent.hashCode();
    }

    @NotNull
    public String toString() {
        return "IlrdEvent(accountId=" + this.accountId + ", sessionId=" + this.sessionId + ", os=" + this.os + ", sdkVersion=" + this.sdkVersion + ", cxAuctionId=" + this.cxAuctionId + ", cxAdUnitId=" + this.cxAdUnitId + ", providerEvent=" + this.providerEvent + ')';
    }
}
