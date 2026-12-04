package com.mathsolvenow.web.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineRequirements;", "", "", "secureBridge", "documentStartScript", "accountIsolation", "<init>", "(ZZZ)V", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lcom/mathsolvenow/web/engine/WebEngineRequirements;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSecureBridge", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getDocumentStartScript", "c", "getAccountIsolation", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebEngineRequirements {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean secureBridge;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean documentStartScript;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean accountIsolation;

    public WebEngineRequirements() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ WebEngineRequirements copy$default(WebEngineRequirements webEngineRequirements, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = webEngineRequirements.secureBridge;
        }
        if ((i & 2) != 0) {
            z2 = webEngineRequirements.documentStartScript;
        }
        if ((i & 4) != 0) {
            z3 = webEngineRequirements.accountIsolation;
        }
        return webEngineRequirements.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSecureBridge() {
        return this.secureBridge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDocumentStartScript() {
        return this.documentStartScript;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAccountIsolation() {
        return this.accountIsolation;
    }

    @NotNull
    public final WebEngineRequirements copy(boolean secureBridge, boolean documentStartScript, boolean accountIsolation) {
        return new WebEngineRequirements(secureBridge, documentStartScript, accountIsolation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebEngineRequirements)) {
            return false;
        }
        WebEngineRequirements webEngineRequirements = (WebEngineRequirements) other;
        return this.secureBridge == webEngineRequirements.secureBridge && this.documentStartScript == webEngineRequirements.documentStartScript && this.accountIsolation == webEngineRequirements.accountIsolation;
    }

    public final boolean getAccountIsolation() {
        return this.accountIsolation;
    }

    public final boolean getDocumentStartScript() {
        return this.documentStartScript;
    }

    public final boolean getSecureBridge() {
        return this.secureBridge;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.secureBridge) * 31) + Boolean.hashCode(this.documentStartScript)) * 31) + Boolean.hashCode(this.accountIsolation);
    }

    @NotNull
    public String toString() {
        return "WebEngineRequirements(secureBridge=" + this.secureBridge + ", documentStartScript=" + this.documentStartScript + ", accountIsolation=" + this.accountIsolation + ")";
    }

    public WebEngineRequirements(boolean z, boolean z2, boolean z3) {
        this.secureBridge = z;
        this.documentStartScript = z2;
        this.accountIsolation = z3;
    }

    public /* synthetic */ WebEngineRequirements(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
