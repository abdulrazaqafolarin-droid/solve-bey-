package com.mathsolvenow.panda.ui.login.qr;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0013¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;", "", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;", "stage", "", "email", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;", "error", "", "mobileToWeb", "<init>", "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;Z)V", "component1", "()Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;", "component4", "()Z", "copy", "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;Z)Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;", "getStage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getEmail", "c", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;", "getError", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getMobileToWeb", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QrLoginState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final QrLoginStage stage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String email;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final QrLoginError error;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean mobileToWeb;

    public QrLoginState() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ QrLoginState copy$default(QrLoginState qrLoginState, QrLoginStage qrLoginStage, String str, QrLoginError qrLoginError, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            qrLoginStage = qrLoginState.stage;
        }
        if ((i & 2) != 0) {
            str = qrLoginState.email;
        }
        if ((i & 4) != 0) {
            qrLoginError = qrLoginState.error;
        }
        if ((i & 8) != 0) {
            z = qrLoginState.mobileToWeb;
        }
        return qrLoginState.copy(qrLoginStage, str, qrLoginError, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QrLoginStage getStage() {
        return this.stage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QrLoginError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMobileToWeb() {
        return this.mobileToWeb;
    }

    @NotNull
    public final QrLoginState copy(@NotNull QrLoginStage stage, @NotNull String email, @Nullable QrLoginError error, boolean mobileToWeb) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(email, "email");
        return new QrLoginState(stage, email, error, mobileToWeb);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrLoginState)) {
            return false;
        }
        QrLoginState qrLoginState = (QrLoginState) other;
        return this.stage == qrLoginState.stage && Intrinsics.areEqual(this.email, qrLoginState.email) && this.error == qrLoginState.error && this.mobileToWeb == qrLoginState.mobileToWeb;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final QrLoginError getError() {
        return this.error;
    }

    public final boolean getMobileToWeb() {
        return this.mobileToWeb;
    }

    @NotNull
    public final QrLoginStage getStage() {
        return this.stage;
    }

    public int hashCode() {
        int iHashCode = ((this.stage.hashCode() * 31) + this.email.hashCode()) * 31;
        QrLoginError qrLoginError = this.error;
        return ((iHashCode + (qrLoginError == null ? 0 : qrLoginError.hashCode())) * 31) + Boolean.hashCode(this.mobileToWeb);
    }

    @NotNull
    public String toString() {
        return "QrLoginState(stage=" + this.stage + ", email=" + this.email + ", error=" + this.error + ", mobileToWeb=" + this.mobileToWeb + ")";
    }

    public QrLoginState(@NotNull QrLoginStage qrLoginStage, @NotNull String str, @Nullable QrLoginError qrLoginError, boolean z) {
        Intrinsics.checkNotNullParameter(qrLoginStage, "stage");
        Intrinsics.checkNotNullParameter(str, "email");
        this.stage = qrLoginStage;
        this.email = str;
        this.error = qrLoginError;
        this.mobileToWeb = z;
    }

    public /* synthetic */ QrLoginState(QrLoginStage qrLoginStage, String str, QrLoginError qrLoginError, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? QrLoginStage.SCANNING : qrLoginStage, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : qrLoginError, (i & 8) != 0 ? false : z);
    }
}
