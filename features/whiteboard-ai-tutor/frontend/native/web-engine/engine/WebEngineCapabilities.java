package com.mathsolvenow.web.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "", "", "documentStartScript", "originScopedMessages", "accountIsolation", "<init>", "(ZZZ)V", "Lcom/mathsolvenow/web/engine/WebEngineRequirements;", "requirements", "satisfies", "(Lcom/mathsolvenow/web/engine/WebEngineRequirements;)Z", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getDocumentStartScript", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOriginScopedMessages", "c", "getAccountIsolation", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebEngineCapabilities {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean documentStartScript;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean originScopedMessages;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean accountIsolation;

    public WebEngineCapabilities() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ WebEngineCapabilities copy$default(WebEngineCapabilities webEngineCapabilities, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = webEngineCapabilities.documentStartScript;
        }
        if ((i & 2) != 0) {
            z2 = webEngineCapabilities.originScopedMessages;
        }
        if ((i & 4) != 0) {
            z3 = webEngineCapabilities.accountIsolation;
        }
        return webEngineCapabilities.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDocumentStartScript() {
        return this.documentStartScript;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOriginScopedMessages() {
        return this.originScopedMessages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAccountIsolation() {
        return this.accountIsolation;
    }

    @NotNull
    public final WebEngineCapabilities copy(boolean documentStartScript, boolean originScopedMessages, boolean accountIsolation) {
        return new WebEngineCapabilities(documentStartScript, originScopedMessages, accountIsolation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebEngineCapabilities)) {
            return false;
        }
        WebEngineCapabilities webEngineCapabilities = (WebEngineCapabilities) other;
        return this.documentStartScript == webEngineCapabilities.documentStartScript && this.originScopedMessages == webEngineCapabilities.originScopedMessages && this.accountIsolation == webEngineCapabilities.accountIsolation;
    }

    public final boolean getAccountIsolation() {
        return this.accountIsolation;
    }

    public final boolean getDocumentStartScript() {
        return this.documentStartScript;
    }

    public final boolean getOriginScopedMessages() {
        return this.originScopedMessages;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.documentStartScript) * 31) + Boolean.hashCode(this.originScopedMessages)) * 31) + Boolean.hashCode(this.accountIsolation);
    }

    public final boolean satisfies(@NotNull WebEngineRequirements requirements) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        return (!requirements.getDocumentStartScript() || this.documentStartScript) && (!requirements.getSecureBridge() || this.originScopedMessages) && (!requirements.getAccountIsolation() || this.accountIsolation);
    }

    @NotNull
    public String toString() {
        return "WebEngineCapabilities(documentStartScript=" + this.documentStartScript + ", originScopedMessages=" + this.originScopedMessages + ", accountIsolation=" + this.accountIsolation + ")";
    }

    public WebEngineCapabilities(boolean z, boolean z2, boolean z3) {
        this.documentStartScript = z;
        this.originScopedMessages = z2;
        this.accountIsolation = z3;
    }

    public /* synthetic */ WebEngineCapabilities(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
