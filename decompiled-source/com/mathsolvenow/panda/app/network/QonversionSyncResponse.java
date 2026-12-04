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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JH\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010\u0014¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/app/network/QonversionSyncResponse;", "", "Lcom/mathsolvenow/panda/app/network/QonversionSyncResult;", "result", "", "retryable", "", "retryAfterSeconds", "", "bindingRef", "subscriptionRef", "<init>", "(Lcom/mathsolvenow/panda/app/network/QonversionSyncResult;ZJLjava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/mathsolvenow/panda/app/network/QonversionSyncResult;", "component2", "()Z", "component3", "()J", "component4", "()Ljava/lang/String;", "component5", "copy", "(Lcom/mathsolvenow/panda/app/network/QonversionSyncResult;ZJLjava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/network/QonversionSyncResponse;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/app/network/QonversionSyncResult;", "getResult", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getRetryable", "c", "J", "getRetryAfterSeconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getBindingRef", "e", "getSubscriptionRef", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QonversionSyncResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("result")
    @Nullable
    private final QonversionSyncResult result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("retryable")
    private final boolean retryable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("retryAfterSeconds")
    private final long retryAfterSeconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("bindingRef")
    @Nullable
    private final String bindingRef;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("subscriptionRef")
    @Nullable
    private final String subscriptionRef;

    public QonversionSyncResponse(@Nullable QonversionSyncResult qonversionSyncResult, boolean z, long j, @Nullable String str, @Nullable String str2) {
        this.result = qonversionSyncResult;
        this.retryable = z;
        this.retryAfterSeconds = j;
        this.bindingRef = str;
        this.subscriptionRef = str2;
    }

    public static /* synthetic */ QonversionSyncResponse copy$default(QonversionSyncResponse qonversionSyncResponse, QonversionSyncResult qonversionSyncResult, boolean z, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            qonversionSyncResult = qonversionSyncResponse.result;
        }
        if ((i & 2) != 0) {
            z = qonversionSyncResponse.retryable;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            j = qonversionSyncResponse.retryAfterSeconds;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str = qonversionSyncResponse.bindingRef;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = qonversionSyncResponse.subscriptionRef;
        }
        return qonversionSyncResponse.copy(qonversionSyncResult, z2, j2, str3, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QonversionSyncResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRetryable() {
        return this.retryable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRetryAfterSeconds() {
        return this.retryAfterSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBindingRef() {
        return this.bindingRef;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubscriptionRef() {
        return this.subscriptionRef;
    }

    @NotNull
    public final QonversionSyncResponse copy(@Nullable QonversionSyncResult result, boolean retryable, long retryAfterSeconds, @Nullable String bindingRef, @Nullable String subscriptionRef) {
        return new QonversionSyncResponse(result, retryable, retryAfterSeconds, bindingRef, subscriptionRef);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QonversionSyncResponse)) {
            return false;
        }
        QonversionSyncResponse qonversionSyncResponse = (QonversionSyncResponse) other;
        return this.result == qonversionSyncResponse.result && this.retryable == qonversionSyncResponse.retryable && this.retryAfterSeconds == qonversionSyncResponse.retryAfterSeconds && Intrinsics.areEqual(this.bindingRef, qonversionSyncResponse.bindingRef) && Intrinsics.areEqual(this.subscriptionRef, qonversionSyncResponse.subscriptionRef);
    }

    @Nullable
    public final String getBindingRef() {
        return this.bindingRef;
    }

    @Nullable
    public final QonversionSyncResult getResult() {
        return this.result;
    }

    public final long getRetryAfterSeconds() {
        return this.retryAfterSeconds;
    }

    public final boolean getRetryable() {
        return this.retryable;
    }

    @Nullable
    public final String getSubscriptionRef() {
        return this.subscriptionRef;
    }

    public int hashCode() {
        QonversionSyncResult qonversionSyncResult = this.result;
        int iHashCode = (((((qonversionSyncResult == null ? 0 : qonversionSyncResult.hashCode()) * 31) + Boolean.hashCode(this.retryable)) * 31) + Long.hashCode(this.retryAfterSeconds)) * 31;
        String str = this.bindingRef;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subscriptionRef;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QonversionSyncResponse(result=" + this.result + ", retryable=" + this.retryable + ", retryAfterSeconds=" + this.retryAfterSeconds + ", bindingRef=" + this.bindingRef + ", subscriptionRef=" + this.subscriptionRef + ")";
    }

    public /* synthetic */ QonversionSyncResponse(QonversionSyncResult qonversionSyncResult, boolean z, long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qonversionSyncResult, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 30L : j, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }
}
