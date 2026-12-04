package com.mathsolvenow.panda.app.network;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionSyncApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JZ\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0015¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/app/network/QonversionSyncRequest;", "", "", "requestId", "qonversionUserId", "entitlementId", "transactionId", "originalTransactionId", "trigger", "", "reconcile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/mathsolvenow/panda/app/network/QonversionSyncRequest;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getQonversionUserId", "c", "getEntitlementId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTransactionId", "e", "getOriginalTransactionId", "f", "getTrigger", "g", "Z", "getReconcile", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QonversionSyncRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("requestId")
    @NotNull
    private final String requestId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("qonversionUserId")
    @NotNull
    private final String qonversionUserId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("entitlementId")
    @NotNull
    private final String entitlementId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("transactionId")
    @Nullable
    private final String transactionId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("originalTransactionId")
    @Nullable
    private final String originalTransactionId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("trigger")
    @NotNull
    private final String trigger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @SerializedName("reconcile")
    private final boolean reconcile;

    public QonversionSyncRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, boolean z) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "qonversionUserId");
        Intrinsics.checkNotNullParameter(str3, "entitlementId");
        Intrinsics.checkNotNullParameter(str6, "trigger");
        this.requestId = str;
        this.qonversionUserId = str2;
        this.entitlementId = str3;
        this.transactionId = str4;
        this.originalTransactionId = str5;
        this.trigger = str6;
        this.reconcile = z;
    }

    public static /* synthetic */ QonversionSyncRequest copy$default(QonversionSyncRequest qonversionSyncRequest, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qonversionSyncRequest.requestId;
        }
        if ((i & 2) != 0) {
            str2 = qonversionSyncRequest.qonversionUserId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = qonversionSyncRequest.entitlementId;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = qonversionSyncRequest.transactionId;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = qonversionSyncRequest.originalTransactionId;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = qonversionSyncRequest.trigger;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            z = qonversionSyncRequest.reconcile;
        }
        return qonversionSyncRequest.copy(str, str7, str8, str9, str10, str11, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQonversionUserId() {
        return this.qonversionUserId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOriginalTransactionId() {
        return this.originalTransactionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTrigger() {
        return this.trigger;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getReconcile() {
        return this.reconcile;
    }

    @NotNull
    public final QonversionSyncRequest copy(@NotNull String requestId, @NotNull String qonversionUserId, @NotNull String entitlementId, @Nullable String transactionId, @Nullable String originalTransactionId, @NotNull String trigger, boolean reconcile) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(qonversionUserId, "qonversionUserId");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return new QonversionSyncRequest(requestId, qonversionUserId, entitlementId, transactionId, originalTransactionId, trigger, reconcile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QonversionSyncRequest)) {
            return false;
        }
        QonversionSyncRequest qonversionSyncRequest = (QonversionSyncRequest) other;
        return Intrinsics.areEqual(this.requestId, qonversionSyncRequest.requestId) && Intrinsics.areEqual(this.qonversionUserId, qonversionSyncRequest.qonversionUserId) && Intrinsics.areEqual(this.entitlementId, qonversionSyncRequest.entitlementId) && Intrinsics.areEqual(this.transactionId, qonversionSyncRequest.transactionId) && Intrinsics.areEqual(this.originalTransactionId, qonversionSyncRequest.originalTransactionId) && Intrinsics.areEqual(this.trigger, qonversionSyncRequest.trigger) && this.reconcile == qonversionSyncRequest.reconcile;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final String getOriginalTransactionId() {
        return this.originalTransactionId;
    }

    @NotNull
    public final String getQonversionUserId() {
        return this.qonversionUserId;
    }

    public final boolean getReconcile() {
        return this.reconcile;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getTransactionId() {
        return this.transactionId;
    }

    @NotNull
    public final String getTrigger() {
        return this.trigger;
    }

    public int hashCode() {
        int iHashCode = ((((this.requestId.hashCode() * 31) + this.qonversionUserId.hashCode()) * 31) + this.entitlementId.hashCode()) * 31;
        String str = this.transactionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originalTransactionId;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.trigger.hashCode()) * 31) + Boolean.hashCode(this.reconcile);
    }

    @NotNull
    public String toString() {
        return "QonversionSyncRequest(requestId=" + this.requestId + ", qonversionUserId=" + this.qonversionUserId + ", entitlementId=" + this.entitlementId + ", transactionId=" + this.transactionId + ", originalTransactionId=" + this.originalTransactionId + ", trigger=" + this.trigger + ", reconcile=" + this.reconcile + ")";
    }

    public /* synthetic */ QonversionSyncRequest(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? false : z);
    }
}
