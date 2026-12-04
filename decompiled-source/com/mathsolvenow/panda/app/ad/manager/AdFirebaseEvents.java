package com.mathsolvenow.panda.app.ad.manager;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJn\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b2\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b4\u0010\u000f¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "", "", "loadSuccess", "loadFail", "showSuccess", "showFail", "showReject", "clicked", "closed", "requestSent", "requestToCloseTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/ad/manager/AdFirebaseEvents;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getLoadSuccess", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getLoadFail", "c", "getShowSuccess", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getShowFail", "e", "getShowReject", "f", "getClicked", "g", "getClosed", "h", "getRequestSent", "i", "getRequestToCloseTime", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdFirebaseEvents {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String loadSuccess;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String loadFail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String showSuccess;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String showFail;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String showReject;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String clicked;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String requestSent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String requestToCloseTime;

    public AdFirebaseEvents(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @Nullable String str8, @Nullable String str9) {
        Intrinsics.checkNotNullParameter(str, "loadSuccess");
        Intrinsics.checkNotNullParameter(str2, "loadFail");
        Intrinsics.checkNotNullParameter(str3, "showSuccess");
        Intrinsics.checkNotNullParameter(str4, "showFail");
        Intrinsics.checkNotNullParameter(str5, "showReject");
        Intrinsics.checkNotNullParameter(str6, "clicked");
        Intrinsics.checkNotNullParameter(str7, "closed");
        this.loadSuccess = str;
        this.loadFail = str2;
        this.showSuccess = str3;
        this.showFail = str4;
        this.showReject = str5;
        this.clicked = str6;
        this.closed = str7;
        this.requestSent = str8;
        this.requestToCloseTime = str9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoadSuccess() {
        return this.loadSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoadFail() {
        return this.loadFail;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShowSuccess() {
        return this.showSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowFail() {
        return this.showFail;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowReject() {
        return this.showReject;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClicked() {
        return this.clicked;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClosed() {
        return this.closed;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRequestSent() {
        return this.requestSent;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRequestToCloseTime() {
        return this.requestToCloseTime;
    }

    @NotNull
    public final AdFirebaseEvents copy(@NotNull String loadSuccess, @NotNull String loadFail, @NotNull String showSuccess, @NotNull String showFail, @NotNull String showReject, @NotNull String clicked, @NotNull String closed, @Nullable String requestSent, @Nullable String requestToCloseTime) {
        Intrinsics.checkNotNullParameter(loadSuccess, "loadSuccess");
        Intrinsics.checkNotNullParameter(loadFail, "loadFail");
        Intrinsics.checkNotNullParameter(showSuccess, "showSuccess");
        Intrinsics.checkNotNullParameter(showFail, "showFail");
        Intrinsics.checkNotNullParameter(showReject, "showReject");
        Intrinsics.checkNotNullParameter(clicked, "clicked");
        Intrinsics.checkNotNullParameter(closed, "closed");
        return new AdFirebaseEvents(loadSuccess, loadFail, showSuccess, showFail, showReject, clicked, closed, requestSent, requestToCloseTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdFirebaseEvents)) {
            return false;
        }
        AdFirebaseEvents adFirebaseEvents = (AdFirebaseEvents) other;
        return Intrinsics.areEqual(this.loadSuccess, adFirebaseEvents.loadSuccess) && Intrinsics.areEqual(this.loadFail, adFirebaseEvents.loadFail) && Intrinsics.areEqual(this.showSuccess, adFirebaseEvents.showSuccess) && Intrinsics.areEqual(this.showFail, adFirebaseEvents.showFail) && Intrinsics.areEqual(this.showReject, adFirebaseEvents.showReject) && Intrinsics.areEqual(this.clicked, adFirebaseEvents.clicked) && Intrinsics.areEqual(this.closed, adFirebaseEvents.closed) && Intrinsics.areEqual(this.requestSent, adFirebaseEvents.requestSent) && Intrinsics.areEqual(this.requestToCloseTime, adFirebaseEvents.requestToCloseTime);
    }

    @NotNull
    public final String getClicked() {
        return this.clicked;
    }

    @NotNull
    public final String getClosed() {
        return this.closed;
    }

    @NotNull
    public final String getLoadFail() {
        return this.loadFail;
    }

    @NotNull
    public final String getLoadSuccess() {
        return this.loadSuccess;
    }

    @Nullable
    public final String getRequestSent() {
        return this.requestSent;
    }

    @Nullable
    public final String getRequestToCloseTime() {
        return this.requestToCloseTime;
    }

    @NotNull
    public final String getShowFail() {
        return this.showFail;
    }

    @NotNull
    public final String getShowReject() {
        return this.showReject;
    }

    @NotNull
    public final String getShowSuccess() {
        return this.showSuccess;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.loadSuccess.hashCode() * 31) + this.loadFail.hashCode()) * 31) + this.showSuccess.hashCode()) * 31) + this.showFail.hashCode()) * 31) + this.showReject.hashCode()) * 31) + this.clicked.hashCode()) * 31) + this.closed.hashCode()) * 31;
        String str = this.requestSent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestToCloseTime;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdFirebaseEvents(loadSuccess=" + this.loadSuccess + ", loadFail=" + this.loadFail + ", showSuccess=" + this.showSuccess + ", showFail=" + this.showFail + ", showReject=" + this.showReject + ", clicked=" + this.clicked + ", closed=" + this.closed + ", requestSent=" + this.requestSent + ", requestToCloseTime=" + this.requestToCloseTime + ")";
    }

    public /* synthetic */ AdFirebaseEvents(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
    }
}
